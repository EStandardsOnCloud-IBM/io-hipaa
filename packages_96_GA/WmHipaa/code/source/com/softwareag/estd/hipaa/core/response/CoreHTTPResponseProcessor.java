package com.softwareag.estd.hipaa.core.response;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.logging.CoreLogMessages;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;
import com.softwareag.estd.hipaa.core.validators.CoreValidatorUtils;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class CoreHTTPResponseProcessor extends ResponseProcessor {

	private TNServices tnServices;
	private static final BaseLogger LOGGER = LoggerFactory.getCoreLogger();

	public CoreHTTPResponseProcessor(TNServices tnServices) {
		super(tnServices);
		this.tnServices = tnServices;
	}

	@Override
	public BizDocEnvelope createResponseTransaction(IData pipeline, String senderID, String receiverID, String processingMode) {
		return tnServices
		        .submitMessage(pipeline, receiverID, senderID, getResponseMessage(pipeline), getResponseMesageType(pipeline, null), processingMode, getResponseUserStatus(pipeline), getResponseSystemStatus(pipeline), null);
	}

	@Override
	public BizDocEnvelope processResponse(IData pipeline, String senderID, String receiverID, String processingMode, String bizDocId) {
		String responseMessageType = ValuesEmulator.getString(pipeline, CoreConstants.CORE_RESPONSE_TYPE);
		IData responsePipeline = (IData) ValuesEmulator.get(pipeline, responseMessageType);
		IData responseIData = handleHTTPResponse(responsePipeline, pipeline);
		return super.processResponse(responseIData, senderID, receiverID, processingMode, bizDocId);
	}

	/**
	 * Converts received http response stream to IData params
	 * 
	 * @param responsePipeline
	 *            ,inputPipeLine
	 * @return IData
	 */
	public final IData handleHTTPResponse(IData responsePipeline, IData inputPipeLine) throws CoreTransportException {
		LOGGER.logDebug("handleHTTPResponse():- Handling the http response");
		IData bodyData = (IData) ValuesEmulator.get(responsePipeline, CoreConstants.HTTP_BODY);
		IData headerData = (IData) ValuesEmulator.get(responsePipeline, CoreConstants.IS_CONN_INPUT_HEADER);
		String statusCode = ValuesEmulator.getString(headerData, CoreConstants.HTTP_STATUS);
		LOGGER.logDebug("handleHTTPResponse():- Received StausCode:- " + statusCode);
		ValuesEmulator.put(inputPipeLine, CoreConstants.HTTP_STATUS_CODE, statusCode);
		String statusMessage = ValuesEmulator.getString(headerData, CoreConstants.HTTP_STATUS_MESSAGE);
		LOGGER.logDebug("handleHTTPResponse():- Received StausMessage:- " + statusMessage);
		InputStream stream = null;
		IData responseIdata = IDataFactory.create();
		if (bodyData != null) {
			stream = (InputStream) ValuesEmulator.get(bodyData, CoreConstants.MIME_STREAM);
			ValuesEmulator.put(inputPipeLine, CoreConstants.HTTP_STATUS_MESSAGE, statusMessage);
		}
		if (stream != null) {
			if (statusCode != null && statusCode.equals(CoreConstants.HTTP_STATUS_200)) {
				responseIdata = CoreValidatorUtils.createMIMEPartPipelineData(stream);
				ValuesEmulator
				        .put(inputPipeLine, "responseMessageType", ValuesEmulator.get(responseIdata, CoreConstants.CORE_PAYLOAD_TYPE));
				ValuesEmulator.put(inputPipeLine, "responseMessage", ValuesEmulator.get(responseIdata, CoreConstants.CORE_PAYLOAD));
				ValuesEmulator.put(inputPipeLine, "errorCode", ValuesEmulator.get(responseIdata, CoreConstants.CORE_ERROR_CODE));
				ValuesEmulator.put(inputPipeLine, "errorMessage", ValuesEmulator.get(responseIdata, CoreConstants.CORE_ERROR_MESSAGE));
				ValuesEmulator.put(inputPipeLine, CoreConstants.CORE_OUTPUT_ISENVELOPE_ERROR, ValuesEmulator
				        .get(responseIdata, CoreConstants.CORE_PAYLOAD_TYPE).equals(CoreConstants.CORE_ENVELOPE_ERROR));
				LOGGER.logDebug("handleHTTPResponse():- errorMessage:- " + statusMessage);
			} else {
				ByteArrayOutputStream byteOutputStream = CoreValidatorUtils.createReservationIfRequired(stream);
				byte[] inputStreamBytes = byteOutputStream.toByteArray();
				String bodyContent = new String(inputStreamBytes);
				ValuesEmulator.put(inputPipeLine, "responseMessageType", "");
				ValuesEmulator.put(inputPipeLine, "responseMessage", "");
				ValuesEmulator.put(inputPipeLine, "errorCode", CoreConstants.CORE_UNKNOWN_ERROR);
				LOGGER.logDebug("handleHTTPResponse():- errorMessage:- " + bodyContent);
				ValuesEmulator.put(inputPipeLine, "errorMessage", bodyContent);
				responseIdata = inputPipeLine;
			}
		} else if (!HipaaStringUtils.isEmpty(statusMessage)) {
			ValuesEmulator.put(inputPipeLine, "errorCode", CoreConstants.CORE_UNKNOWN_ERROR);
			LOGGER.logDebug("handleHTTPResponse():- errorMessage:- " + statusMessage);
			ValuesEmulator.put(inputPipeLine, "errorMessage", statusMessage);
			responseIdata = inputPipeLine;
		} else {
			throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.HTTP_NO_STREAM_ERROR));
		}
		LOGGER.logDebug("Exiting handleHTTPResponse()");
		return responseIdata;
	}

	@Override
	protected String getResponseMessage(IData pipeline) {
		String responseMessage = ValuesEmulator.getString(pipeline, CoreConstants.CORE_PAYLOAD);
		return responseMessage;
	}

	@Override
	protected String getResponseMesageType(IData pipeline, String responsetype) {
		String responseMessageType = ValuesEmulator.getString(pipeline, CoreConstants.CORE_PAYLOAD_TYPE);
		if (HipaaStringUtils.isEmpty(responseMessageType)) {
			return responsetype;
		}
		return responseMessageType;
	}

}
