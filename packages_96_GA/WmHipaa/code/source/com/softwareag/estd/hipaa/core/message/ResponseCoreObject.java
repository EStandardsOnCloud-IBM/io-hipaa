package com.softwareag.estd.hipaa.core.message;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.UUID;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

/**
 * This class is the representation of Core message response
 * 
 * @author krna
 */

public class ResponseCoreObject {
	private RequestCoreObject requestCoreObject;
	private ErrorCoreObject errorObject;
	private IData responseCoreIData;
	private String payload;

	public ResponseCoreObject(RequestCoreObject requestBodyObject, ErrorCoreObject errorObject) {
		this.requestCoreObject = requestBodyObject;
		this.errorObject = errorObject;
		if (requestBodyObject != null) {
			errorObject.setErrorElementName(requestBodyObject.getPayloadType());
		}
	}

	public RequestCoreObject getRequestCoreObject() {
		return requestCoreObject;
	}

	public ErrorCoreObject getErrorObject() {
		return errorObject;
	}

	public String getPayload() {
		return payload;
	}

	public void setPayload(String payload) {
		this.payload = payload;
	}

	/**
	 * Creates the IData object(Pipeline) for the response core object
	 * 
	 * @return IData object
	 */

	public IData getResponseCoreIData() {
		if (this.responseCoreIData != null) {
			return this.responseCoreIData;
		}
		IData responseIData = IDataFactory.create();
		String errorCode = errorObject.getErrorCode();
		// If the requestCore object itself not present
		if (requestCoreObject != null) {
			String responsePayLoadType = CoreConstants.allowedPayloadType.get(errorObject.getErrorElementName());
			if (!errorObject.isSuccess()) {
				responsePayLoadType = CoreConstants.CORE_ENVELOPE_ERROR;
				if (errorCode.equals(CoreConstants.CORE_FAILURE_ILLEGAL) || errorCode.equals(CoreConstants.CORE_FAILURE_REQUIRED)
				        || errorCode.equals(CoreConstants.CORE_FAILURE_NOTUNDERSTOOD)) {
					errorCode = errorObject.getErrorElementName() + errorCode;
				}
			}
			ValuesEmulator.put(responseIData, CoreConstants.CORE_PAYLOAD_TYPE, responsePayLoadType);
			ValuesEmulator.put(responseIData, CoreConstants.CORE_PROCESSING_MODE, requestCoreObject.getProcessingMode());
			ValuesEmulator.put(responseIData, CoreConstants.CORE_PAYLOAD_ID, UUID.randomUUID().toString());
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CoreConstants.CORE_TIMESTAMP_FORMAT);
			simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
			ValuesEmulator.put(responseIData, CoreConstants.CORE_TIME_STAMP, simpleDateFormat.format(new Date()));
			ValuesEmulator.put(responseIData, CoreConstants.CORE_SENDER_ID, requestCoreObject.getReceiverId());
			ValuesEmulator.put(responseIData, CoreConstants.CORE_RECEIVER_ID, requestCoreObject.getSenderID());
			ValuesEmulator.put(responseIData, CoreConstants.CORE_CORERULE_VERSION, requestCoreObject.getCoreRuleVersion());
		}
		ValuesEmulator.put(responseIData, CoreConstants.CORE_ERROR_CODE, errorCode);
		ValuesEmulator.put(responseIData, CoreConstants.CORE_ERROR_MESSAGE, errorObject.getErrorMessage());
		ValuesEmulator.put(responseIData, CoreConstants.CORE_PAYLOAD, getPayload());
		this.responseCoreIData = responseIData;
		return this.responseCoreIData;
	}

}
