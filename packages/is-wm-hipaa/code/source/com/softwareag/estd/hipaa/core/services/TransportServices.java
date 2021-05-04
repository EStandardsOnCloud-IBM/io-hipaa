package com.softwareag.estd.hipaa.core.services;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import javax.mail.internet.MimeMultipart;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.core.AssertUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransactionStatus;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.TransportUtils;
import com.softwareag.estd.hipaa.core.doctype.DocTypesRepo;
import com.softwareag.estd.hipaa.core.logging.CoreLogMessages;
import com.softwareag.estd.hipaa.core.message.SecurityAuthObject;
import com.softwareag.estd.hipaa.core.response.ResponseProcessor;
import com.softwareag.estd.hipaa.core.response.ResponseProcessors;
import com.softwareag.estd.hipaa.core.services.tn.TNActivityLogType;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;
import com.softwareag.estd.hipaa.core.validators.CoreValidatorUtils;
import com.softwareag.estd.hipaa.core.ws.WSConnector;
import com.softwareag.estd.hipaa.core.ws.WSConnectors;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.tpa.TPACoreParameters;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.softwareag.estd.hipaa.validation.tpa.TPAInterchangeInfo;
import com.webmethods.sc.StringUtils;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
import com.wm.net.NetException;

public class TransportServices
{
	private static final BaseLogger LOGGER = LoggerFactory.getCoreLogger();

	private TNServices tnServices;

	private DocTypesRepo docTypesRepo;

	public final void send(IData pipeline, String serviceName) throws CoreTransportException
	{
		LOGGER.logDebug("send():- Initiating send");
		String envelopeStandard = ValuesEmulator.getString(pipeline, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD);
		String senderID = ValuesEmulator.getString(pipeline, CoreConstants.CORE_SENDER_ID);
		String receiverID = ValuesEmulator.getString(pipeline, CoreConstants.CORE_RECEIVER_ID);
		String inputMessage = ValuesEmulator.getString(pipeline, CoreConstants.CORE_INPUT_MESSAGE);
		String inputMessageType = ValuesEmulator.getString(pipeline, CoreConstants.CORE_INPUT_MESSAGE_TYPE);
		String url = ValuesEmulator.getString(pipeline, CoreConstants.CORE_URL);
		String processingMode = ValuesEmulator.getString(pipeline, CoreConstants.CORE_PROCESSING_MODE);

		AssertUtils.assertNullOrEmpty(inputMessageType, serviceName, CoreConstants.CORE_INPUT_MESSAGE_TYPE);
		AssertUtils.assertNullOrEmpty(inputMessage, serviceName, CoreConstants.CORE_INPUT_MESSAGE);
		AssertUtils.assertNullOrEmpty(senderID, serviceName, CoreConstants.CORE_SENDER_ID);
		AssertUtils.assertNullOrEmpty(receiverID, serviceName, CoreConstants.CORE_RECEIVER_ID);
		validateUrl(senderID, receiverID, url, pipeline);
			
		AssertUtils.assertNullOrEmpty(processingMode, serviceName, CoreConstants.CORE_PROCESSING_MODE);
		AssertUtils.assertNullOrEmpty(envelopeStandard, serviceName, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD);

		if (null == docTypesRepo.getDocType(inputMessageType, processingMode))
		{
			throw new CoreTransportException(LOGGER.getMessage(
					CoreLogMessages.INVALID_INPUT_MESSAGE_TYPE, inputMessageType, processingMode));
		}

		String requestType = CoreValidatorUtils.getRequestType(envelopeStandard, processingMode);
		IData requestInput = CoreValidatorUtils.createInput(pipeline, requestType);
		SecurityAuthObject inputAuthObj = generateSecurityAuthObject(pipeline);
		ValuesEmulator.put(pipeline, "input", requestInput);
		LOGGER.logDebug("send():- Submitting the message to TN");
		BizDocEnvelope requestBizDocEnvp =
		        tnServices
		                .submitMessage((IData) ValuesEmulator.get(requestInput, requestType), senderID, receiverID, inputMessage, inputMessageType,
 processingMode, CoreTransactionStatus.CREATED, null, inputAuthObj);
		tnServices.log(TNActivityLogType.MESSAGE, requestBizDocEnvp.getInternalId(), "Sent " + inputMessageType);
		tnServices.updateStatus(requestBizDocEnvp.getInternalId(), CoreTransactionStatus.WAITING_FOR_RESPONSE, null);

		try {
		// TODO Re-factor this code once batch is added
		if (requestType.equals(CoreConstants.CORE_REALTIME_HTTP_REQUEST)) {
				IData responseData = coreHttpEnvelopeSend(pipeline, CoreConstants.CORE_REALTIME_HTTP_REQUEST);
				String responseType = ValuesEmulator.getString(pipeline, CoreConstants.CORE_RESPONSE_TYPE);
				ValuesEmulator.put(pipeline, responseType, responseData);
		} else {
			WSConnector connector = WSConnectors.getWSConnector(inputMessageType);
			if (connector == null) {
				LOGGER.error("Input message type " + inputMessageType + " not supported", new CoreTransportException(""));
				return;
			}
			connector.send(pipeline);
			String responseType = CoreConstants.CORE_REALTIME_RESPONSE_ENVELOPE;
			boolean isFault = ValuesEmulator.getBoolean(pipeline, CoreConstants.CORE_OUTPUT_ISFAULT);
			if (isFault) {
				responseType = CoreConstants.CORE_OUTPUT_FAULT;
			}
			ValuesEmulator.put(requestInput, CoreConstants.CORE_RESPONSE_TYPE, responseType);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_RESPONSE_TYPE, responseType);
		}


			BizDocEnvelope responseBizDocEnvp =
			        processResponse(pipeline, senderID, receiverID, processingMode, requestBizDocEnvp.getInternalId());
			// Relate the request and response TN messages
			CoreServicesFactory.getTnServices().relateDocuments(requestBizDocEnvp, responseBizDocEnvp, "Request_Response");
			CoreServicesFactory.getTnServices().invokeProcessingRule(responseBizDocEnvp);
		} finally {
			// clear the pipeline
			String responseMessageType = ValuesEmulator.getString(pipeline, CoreConstants.CORE_RESPONSE_TYPE);
			boolean isFault = ValuesEmulator.getBoolean(pipeline, CoreConstants.CORE_OUTPUT_ISFAULT);
			// Dont remove the fault message from response pipeline
			if (!isFault) {
				ValuesEmulator.remove(pipeline, responseMessageType);
			}
			ValuesEmulator.remove(pipeline, CoreConstants.CORE_RESPONSE_TYPE);
			ValuesEmulator.remove(pipeline, "input");
		}
		LOGGER.logDebug("Exiting send()");
	}

	private SecurityAuthObject generateSecurityAuthObject(IData pipeline) {
		SecurityAuthObject secObj = null;
		IData auth = (IData) ValuesEmulator.get(pipeline, CoreConstants.CORE_AUTHENTICATION);
		if (null != auth) {
			IData messageAuth = (IData) ValuesEmulator.get(auth, CoreConstants.CORE_MESSAGE);
			if (null != messageAuth) {
				String messageUserName = ValuesEmulator.getString(messageAuth, CoreConstants.CORE_USERNAME);
				String password = ValuesEmulator.getString(messageAuth, CoreConstants.CORE_PASSWORD);
				secObj = new SecurityAuthObject(messageUserName, password);
			}
		}
		return secObj;
	}

	private void validateUrl(String senderID, String receiverID, String url, IData pipeline) throws CoreTransportException {
		if (HipaaStringUtils.isEmpty(url)) {
			LOGGER.logDebug("validateUrl():- Validating the URL");
			try {
	            TPAInterchangeInfo tpaInterchangeInfo = TPAHandler.getInstance().getTPAInterchangeInfo(senderID, receiverID, CoreConstants.CONTROL_VERSION);
	            TPACoreParameters coreParameters = tpaInterchangeInfo.getCoreParameters();
	            String receiverUrl = coreParameters.getReceiverUrl();
	            if (StringUtils.isBlank(receiverUrl))
	            {
					// LOGGER.logError(CoreLogMessages.URL_NOT_FOUND,senderID,receiverID);
					throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.URL_NOT_FOUND, senderID, receiverID));
	            }
	            ValuesEmulator.put(pipeline, CoreConstants.CORE_URL, receiverUrl);
            } catch (HipaaApplicationException e) {
				// LOGGER.logError(CoreLogMessages.EXCEPTION_WHILE_GETTING_TPA,e,senderID,receiverID);
            	throw new CoreTransportException(LOGGER.getMessage(
    					CoreLogMessages.EXCEPTION_WHILE_GETTING_TPA, senderID, receiverID),e);
            }
		}
		LOGGER.logDebug("Exiting validateUrl()");
    }

	private BizDocEnvelope processResponse(IData pipeline, String senderID, String receiverID,
			String processingMode, String bizDocId)
	{
		LOGGER.logDebug("processResponse():- Processing the response");
		String responseMessageType = ValuesEmulator.getString(pipeline, CoreConstants.CORE_RESPONSE_TYPE);
		ResponseProcessor responseProcessor = ResponseProcessors.getResponseProcessor(responseMessageType);
		BizDocEnvelope bizdoc = responseProcessor.processResponse(pipeline, senderID, receiverID, processingMode, bizDocId);
		LOGGER.logDebug("Exiting processResponse()");
		return bizdoc;
	}

	public void setTnServices(TNServices tnServices)
	{
		this.tnServices = tnServices;
	}

	public void setDocTypesRepo(DocTypesRepo docTypesRepo)
	{
		this.docTypesRepo = docTypesRepo;
	}

	private IData coreHttpEnvelopeSend(IData pipeline, String processingType) throws CoreTransportException {
		LOGGER.logDebug("coreHttpEnvelopeSend():- Started creating http input from the user input");
		IData CoreMessageInputData = (IData) ValuesEmulator.get(pipeline, "input");// CoreValidatorUtils.createInput(pipeline,
																				   // processingType);
		IData requestData = (IData) ValuesEmulator.get(CoreMessageInputData, processingType);
		String[] allKeys = ValuesEmulator.getKeys(requestData);

		MimeMultipart multiPart = new MimeMultipart(CoreConstants.MIME_FORM_DATA);
		CoreValidatorUtils.addMimeBodyPart(requestData, allKeys, multiPart);

		// Add authentication body parts
		IData authData = (IData) ValuesEmulator.get(CoreMessageInputData, CoreConstants.IS_CONN_INPUT_AUTH);
		if (authData != null) {
			IData authMessageData = (IData) ValuesEmulator.get(authData, CoreConstants.IS_CONN_INPUT_MESSAGE_AUTH);
			if (authMessageData != null) {
				allKeys = ValuesEmulator.getKeys(authMessageData);
				CoreValidatorUtils.addMimeBodyPart(authMessageData, allKeys, multiPart);
			}
		}
		ByteArrayInputStream stream = CoreValidatorUtils.createInputStreamFromMultipart(multiPart);

		IData httpSendPipeline = createPubClientHTTPSendPipeline(pipeline, stream, multiPart);
		IData responseData = IDataFactory.create();
		try{
			LOGGER.logDebug("coreHttpEnvelopeSend():- Started sending the core message");
			responseData = TransportUtils.executeService("pub.client:http", httpSendPipeline);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_RESPONSE_TYPE, CoreConstants.CORE_REALTIME__HTTP_RESPONSE);
		}catch(CoreTransportException ct){
			// Handle errors here
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(ct), ct);
			Throwable cause = ct.getCause();
			if(cause!=null && cause instanceof NetException){
				InputStream errorStream = ((NetException)cause).getResponseInputStream();
				IData errorStreamIData = IDataFactory.create();
				ValuesEmulator.put(errorStreamIData, CoreConstants.MIME_STREAM,errorStream);
				ValuesEmulator.put(responseData, CoreConstants.HTTP_BODY, errorStreamIData);
				ValuesEmulator.put(responseData, CoreConstants.IS_CONN_INPUT_HEADER, IDataFactory.create());
				ValuesEmulator.put(pipeline, CoreConstants.CORE_RESPONSE_TYPE, CoreConstants.CORE_UNKNOWN);
			} else {
				IData headerData = IDataFactory.create();
				ValuesEmulator.put(headerData, CoreConstants.HTTP_STATUS_MESSAGE, ct.getLocalizedMessage());
				ValuesEmulator.put(responseData, CoreConstants.IS_CONN_INPUT_HEADER, headerData);
				ValuesEmulator.put(pipeline, CoreConstants.CORE_RESPONSE_TYPE, CoreConstants.CORE_UNKNOWN);
			}
		}
		LOGGER.logDebug("Exiting coreHttpEnvelopeSend()");
		return responseData;

	}

	private IData createPubClientHTTPSendPipeline(IData pipeline, ByteArrayInputStream stream, MimeMultipart multiPart) {
		IData httpSendPipeline = IDataFactory.create();
		ValuesEmulator.put(httpSendPipeline, CoreConstants.IS_CONN_INPUT_URL, ValuesEmulator.get(pipeline, CoreConstants.CORE_URL));
		ValuesEmulator.put(httpSendPipeline, CoreConstants.IS_CONN_INPUT_METHOD, "post");
		ValuesEmulator.put(httpSendPipeline, CoreConstants.IS_CONN_INPUT_LOADAS, "stream");

		IData httpSendData = IDataFactory.create();
		ValuesEmulator.put(httpSendData, CoreConstants.MIME_STREAM, stream);
		ValuesEmulator.put(httpSendPipeline, CoreConstants.IS_CONN_INPUT_DATA, httpSendData);

		IData authData = (IData) ValuesEmulator.get(pipeline, CoreConstants.CORE_AUTHENTICATION);
		if (authData != null) {
			IData authTranportData = (IData) ValuesEmulator.get(authData, CoreConstants.CORE_TRANSPORT_AUTH);
			if (authTranportData != null) {
				String authTranportUserName = ValuesEmulator.getString(authTranportData, CoreConstants.CORE_USERNAME);
				String authTranportPasswd = ValuesEmulator.getString(authTranportData, CoreConstants.CORE_PASSWORD);
				IData httpAuthSendData = IDataFactory.create();
				ValuesEmulator.put(httpAuthSendData, CoreConstants.IS_CONN_INPUT_USER, authTranportUserName);
				ValuesEmulator.put(httpAuthSendData, CoreConstants.IS_CONN_INPUT_PASS, authTranportPasswd);
				ValuesEmulator.put(httpAuthSendData, CoreConstants.IS_CONN_INPUT_TYPE, "Basic");
				ValuesEmulator.put(httpSendPipeline, CoreConstants.IS_CONN_INPUT_AUTH, httpAuthSendData);
			}
		}

		IData httpSendHeaders = IDataFactory.create();
		ValuesEmulator.put(httpSendHeaders, CoreConstants.MIME_CONTENT_TYPE, multiPart.getContentType());
		ValuesEmulator.put(httpSendHeaders, CoreConstants.MIME_VERSION, "1.0");
		ValuesEmulator.put(httpSendPipeline, CoreConstants.IS_CONN_INPUT_HEADERS, httpSendHeaders);
		return httpSendPipeline;
	}


}
