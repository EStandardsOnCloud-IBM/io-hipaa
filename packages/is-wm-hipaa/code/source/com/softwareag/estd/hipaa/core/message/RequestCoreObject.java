package com.softwareag.estd.hipaa.core.message;

import com.softwareag.estd.hipaa.core.CoreConstants;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

/**
 * This class is the representation of Core message request
 * 
 * @author krna
 */

public class RequestCoreObject {

	private String payloadType;
	private String processingMode;
	private String payloadId;
	private String timeStamp;
	private String senderID;
	private String receiverId;
	private String coreRuleVersion;
	private String payload;
	private String payloadLength;
	private String checkSum;
	private String userName;
	private String password;

	public RequestCoreObject(IData requestBodyPipelineData) {
		payloadType = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_PAYLOAD_TYPE);
		processingMode = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_PROCESSING_MODE);
		payloadId = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_PAYLOAD_ID);
		timeStamp = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_TIME_STAMP);
		senderID = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_SENDER_ID);
		receiverId = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_RECEIVER_ID);
		coreRuleVersion = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_CORERULE_VERSION);
		payload = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_PAYLOAD);
		payloadLength = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_PAYLOAD_LENGTH);
		checkSum = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_CHECKSUM);
		userName = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_USERNAME);
		password = ValuesEmulator.getString(requestBodyPipelineData, CoreConstants.CORE_PASSWORD);
	}

	public String getPayloadType() {
		return payloadType;
	}

	public String getProcessingMode() {
		return processingMode;
	}

	public String getPayloadId() {
		return payloadId;
	}

	public String getTimeStamp() {
		return timeStamp;
	}

	public String getSenderID() {
		return senderID;
	}

	public String getReceiverId() {
		return receiverId;
	}

	public String getCoreRuleVersion() {
		return coreRuleVersion;
	}

	public String getPayload() {
		return payload;
	}

	public String getPayloadLength() {
		return payloadLength;
	}

	public String getCheckSum() {
		return checkSum;
	}

	public String getUserName() {
		return userName;
	}

	public String getPassword() {
		return password;
	}

}
