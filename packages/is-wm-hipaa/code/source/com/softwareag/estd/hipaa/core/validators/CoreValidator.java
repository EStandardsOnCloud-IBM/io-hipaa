package com.softwareag.estd.hipaa.core.validators;

import java.util.Arrays;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransactionStatus;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.logging.CoreLogMessages;
import com.softwareag.estd.hipaa.core.logging.CoreLogger;
import com.softwareag.estd.hipaa.core.message.RequestCoreObject;
import com.softwareag.estd.hipaa.core.message.ResponseCoreObject;
import com.softwareag.estd.hipaa.core.response.CoreResponsePayloadManager;
import com.softwareag.estd.hipaa.core.services.CoreServicesFactory;
import com.softwareag.estd.hipaa.core.services.tn.TNTransactionStatus;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.tpa.TPACoreParameters;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.softwareag.estd.hipaa.validation.tpa.TPAInterchangeInfo;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

/**
 * An Abstract class which stores the incoming message in TN,delegates the
 * validation to the child class,updates the response payload with 999/TA1 if
 * there are any errors,invokes the processing rule for the bizdoc, stores the
 * response in TN and relates the request and response documents
 * 
 * @author krna
 */
/**
 * @author BKH
 *
 */
public abstract class CoreValidator {

	private static BaseLogger LOGGER = LoggerFactory.getCoreLogger();
	private static final String DEFAULT_CORE_RESPONSE_TIMEOUT_MILLIS = "20000";

	public ResponseCoreObject saveAndValidate(IData pipelineData) throws CoreTransportException {
		LOGGER.logDebug("saveAndValidate():- Saving the message");
		String requestEnvelopType = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_ENVELOPE_TYPE);
		IData requestBodyIdata = (IData) ValuesEmulator.get(pipelineData, requestEnvelopType);
		// Save the request message in TN
		BizDocEnvelope requestBizDocEnvp = saveBizDoc(requestBodyIdata, CoreTransactionStatus.RECEIVED_REQUEST,
				TNTransactionStatus.STATUS_DONE);
		ResponseCoreObject responseObj = validateMessage(pipelineData);
		if (responseObj.getErrorObject().isSuccess()) {
			LOGGER.logDebug("saveAndValidate():- Validating the hipaa message");
			// Create a 999 message if there is an error
			if (!validateAndAdd999MessageIfError(responseObj)) {
				LOGGER.logDebug(
						"saveAndValidate():- Invoking thread to receive payload by through processing rule for the request enevelope type "
								+ requestEnvelopType);
				TPAInterchangeInfo tpaInterchangeInfo = null;
				String realtimeResponseTimeout = "";
				try {
					tpaInterchangeInfo = TPAHandler.getInstance().getTPAInterchangeInfo(requestBizDocEnvp.getSenderId(),
							requestBizDocEnvp.getReceiverId(), CoreConstants.CONTROL_VERSION);
					TPACoreParameters coreParameters = tpaInterchangeInfo.getCoreParameters();
					realtimeResponseTimeout = coreParameters.getResponsePayloadTimeoutInSec();
				} catch (HipaaApplicationException e) {
					LOGGER.logDebug("saveAndValidate():- Error while getting realtimeResponseTimeout value from TPA "
							+ e.getMessage());
				}
				if (HipaaStringUtils.isEmpty(realtimeResponseTimeout)) {
					realtimeResponseTimeout = DEFAULT_CORE_RESPONSE_TIMEOUT_MILLIS;
				}
				LOGGER.logDebug( "saveAndValidate():- Trying to receive payload for payload ID --> "
						+ ValuesEmulator.getString(requestBodyIdata, CoreConstants.CORE_PAYLOAD_ID));
				String responsePayload = startReceiveResponseThread(Long.parseLong(realtimeResponseTimeout),
						requestBizDocEnvp, ValuesEmulator.getString(requestBodyIdata, CoreConstants.CORE_PAYLOAD_ID));
				if (HipaaStringUtils.isEmpty(responsePayload)) {
					responseObj.getErrorObject().setErrorCode(CoreConstants.CORE_RESPONSE_TIMEOUT);
					responseObj.getErrorObject().setErrorMessage("Payload is not received within timeout.");
				} 
				responseObj.setPayload(responsePayload);
			}
		}
		// Save the response message in TN
		BizDocEnvelope responseBizDocEnvp = saveBizDoc(responseObj.getResponseCoreIData(), CoreTransactionStatus.SENT,
				TNTransactionStatus.STATUS_DONE);
		// Relate the request and response TN messages
		CoreServicesFactory.getTnServices().relateDocuments(requestBizDocEnvp, responseBizDocEnvp, "Request_Response");
		CoreServicesFactory.getTnServices().changeStatus(requestBizDocEnvp.getInternalId(),
				CoreTransactionStatus.SENT_RESPONSE);
		LOGGER.logDebug("Exiting saveAndValidate()");
		return responseObj;
	}

	/**
	 * This method create response payload receiver thread and waits for the reponse payload for CORE specified 
	 * timeout.
	 *  
	 * @param long realtimeResponseTimeout
	 * @param BizDocEnvelope requestBizDocEnvp
	 * @param String payloadID
	 */
	private String startReceiveResponseThread(long realtimeResponseTimeout, BizDocEnvelope requestBizDocEnvp,
			String payloadID) {
		String payload = null;
		CoreResponsePayloadManager resPayloadMngr = CoreResponsePayloadManager.getInstance();
		try {
			LOGGER.logDebug(1000, "startReceiveResponseThread():- Creating new thread to receive response payload.");
			if (!resPayloadMngr.getResponsePayloadThreadMap().containsKey(payloadID)) {
				Object lock = new Object();
				resPayloadMngr.createAndStartThread(payloadID, requestBizDocEnvp, lock);
	
				try {
					synchronized (lock) {
						LOGGER.logDebug(1000,"startReceiveResponseThread():- Waiting for response payload for payloadID -->> "
								+ payloadID + " till " + realtimeResponseTimeout + " timeout.");
						lock.wait(realtimeResponseTimeout);
					}
				} catch (Exception e) {
				}
				payload = resPayloadMngr.getPayload(payloadID);
				if (!HipaaStringUtils.isEmpty(payload)) {
					LOGGER.logDebug(1000, "startReceiveResponseThread():- Received response payload for payloadID -->> "
							+ payloadID);
				}
			} else {
				LOGGER.logDebug(1000, "startReceiveResponseThread():- Duplicate request when already execution is in progress for payloadID -->> "
						+ payloadID);
			}
		} catch (Exception ex) {
			LOGGER.logDebug("startReceiveResponseThread():- Error occurred while receiving response payload for payloadID -->> "
					+ payloadID + " exception trace -->> " + ex.getMessage());
			
			throw ex;
		} finally {
			resPayloadMngr.stopThread(payloadID);
		}
		return payload;
	}

	/**
	 * This method validates the payload of the core message by executing the
	 * validate service and updates the response payload with 999/TA1 message
	 * type if there is any error while validation
	 * 
	 * @param ResponseCoreObject
	 */
	// TODO Update for batch core messages
	public boolean validateAndAdd999MessageIfError(ResponseCoreObject responseObj) throws CoreTransportException {
		RequestCoreObject requestCoreObj = responseObj.getRequestCoreObject();
		String payload = requestCoreObj.getPayload();
		IData outputIData = IDataFactory.create();
		// Required to get the information on error
		ValuesEmulator.put(outputIData, HIPAAConstants.CORE_SERVICE, "true");
		try {
			HipaaService.getInstance().validate(payload, null, outputIData);
		} catch (Exception e) {
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(e),e);
			throw new CoreTransportException(CoreLogger.getInstance()
					.getMessage(CoreLogMessages.SERVICE_EXECUTION_FAILED, "Validate message payload"), e);
		}
		boolean errorFoundInGroup = ValuesEmulator.getBoolean(outputIData, HIPAAConstants.ERROR_FOUND);
		String[] iaOutputListString = (String[]) ValuesEmulator.get(outputIData, HIPAAConstants.RESPONSE_999);
		String[] ta1ListString = (String[]) ValuesEmulator.get(outputIData, HIPAAConstants.TA1);
		LOGGER.logDebug("validateAndAdd999MessageIfError():- ErrorFoundinGroup = " + errorFoundInGroup);
		if (errorFoundInGroup) {
			String errorPayload = "";
			if (!HipaaStringUtils.isEmpty(iaOutputListString)) {
				LOGGER.logDebug("validateAndAdd999MessageIfError():-iaOutput");
				errorPayload = Arrays.toString(iaOutputListString);
				responseObj.setPayload(errorPayload.substring(1,errorPayload.length() - 1));
				responseObj.getErrorObject().setErrorElementName(CoreConstants.CORE_999_RESPONSE);
			} else if (!HipaaStringUtils.isEmpty(ta1ListString)) {
				LOGGER.logDebug("validateAndAdd999MessageIfError():-ta1List");
				errorPayload = Arrays.toString(ta1ListString);
				responseObj.setPayload(errorPayload.substring(1,errorPayload.length() - 1));
				responseObj.getErrorObject().setErrorElementName(CoreConstants.CORE_TA1_RESPONSE);
			} else {
				LOGGER.logDebug("validateAndAdd999MessageIfError():-Payload Failure");
				responseObj.getErrorObject().setErrorCode(CoreConstants.CORE_FAILURE_NOTUNDERSTOOD);
				responseObj.getErrorObject().setErrorElementName(CoreConstants.CORE_PAYLOAD);
				CoreValidatorUtils.setErrorObject(responseObj.getErrorObject(), CoreConstants.CORE_PAYLOAD,
						requestCoreObj.getPayload());
			}
		}
		// Clean the pipeline
		ValuesEmulator.remove(outputIData, HIPAAConstants.CORE_SERVICE);
		return errorFoundInGroup;
	}

	/**
	 * Child class should implement the below method in order to validate
	 * messages of different message type
	 * 
	 * @param pipeline
	 *            data
	 * @return ResponseCoreObject with error code if any
	 */

	public abstract ResponseCoreObject validateMessage(IData pipelineData) throws CoreTransportException;

	/**
	 * This method stores the core message in TN after asserting for null values
	 * 
	 * @param IData
	 *            containing core message, userStatus, process status
	 * @return TN bizDocId of the stored message.
	 */

	// TODO modify this method for batch messages,changing user status and
	// process status
	private BizDocEnvelope saveBizDoc(IData pipelineData, String userStatus, String processStatus)
			throws CoreTransportException {
		// Save the core message in TN
		String senderID = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_SENDER_ID);
		String receiverID = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_RECEIVER_ID);
		String payload = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_PAYLOAD);
		String responseMessageType = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_PAYLOAD_TYPE);
		String processingMode = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_PROCESSING_MODE);
		// String errorCode = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_ERROR_CODE);

		// AssertUtils.assertNullOrEmpty(responseMessageType, "receive", CoreConstants.CORE_PAYLOAD_TYPE);
		// AssertUtils.assertNullOrEmpty(senderID, "receive", CoreConstants.CORE_SENDER_ID);
		// AssertUtils.assertNullOrEmpty(receiverID, "receive", CoreConstants.CORE_RECEIVER_ID);
		// This must be an error
		// if (HipaaStringUtils.isEmpty(payload)) {
		// if (StringUtils.isBlank(errorCode)) {
		// AssertUtils.assertNullOrEmpty(payload, "SOAP/HTTP Receive", CoreConstants.CORE_PAYLOAD);
		// }
		// }
		return CoreServicesFactory.getTnServices().submitMessage(pipelineData, senderID, receiverID, payload,
 responseMessageType, processingMode, userStatus, processStatus, null);

	}

}
