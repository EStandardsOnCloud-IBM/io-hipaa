package com.softwareag.estd.hipaa.core.response;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransactionStatus;
import com.softwareag.estd.hipaa.core.services.tn.TNActivityLogType;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;
import com.softwareag.estd.hipaa.core.services.tn.TNTransactionStatus;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class ResponseProcessor
{
	private TNServices tnServices;

	public ResponseProcessor(TNServices tnServices)
	{
		this.tnServices = tnServices;
	}

	public BizDocEnvelope processResponse(IData pipeline, String senderID, String receiverID,
			String processingMode, String bizDocId)
	{
		updateRequestTransactionStatus(pipeline, bizDocId);
		addActivityLogToRequestTransaction(pipeline, bizDocId);
		return createResponseTransaction(pipeline, senderID, receiverID, processingMode);
	}

	public BizDocEnvelope createResponseTransaction(IData pipeline, String senderID, String receiverID,
			String processingMode)
	{
		String responseType = ValuesEmulator.getString(pipeline, CoreConstants.CORE_RESPONSE_TYPE);
		return tnServices
		        .submitMessage((IData) ValuesEmulator.get(pipeline, responseType), receiverID, senderID, getResponseMessage(pipeline), getResponseMesageType(pipeline, responseType),
 processingMode, getResponseUserStatus(pipeline), getResponseSystemStatus(pipeline), null);
	}

	private void addActivityLogToRequestTransaction(IData pipeline, String bizDocId)
	{
		tnServices.log(getActivityLogType(pipeline), bizDocId, getActivitLogMessage(pipeline));
	}

	private void updateRequestTransactionStatus(IData pipeline, String bizDocId)
	{
		tnServices.updateStatus(bizDocId, getRequestUserStatus(pipeline), getRequestSystemStatus(pipeline));
	}

	protected String getResponseSystemStatus(IData pipeline)
	{
		return TNTransactionStatus.STATUS_DONE;
	}

	protected String getResponseUserStatus(IData pipeline)
	{
		return CoreTransactionStatus.RESPONSE;
	}

	protected String getResponseMesageType(IData pipeline, String responseType)
	{
		String responseMessageType = ValuesEmulator.getString(pipeline, "responseMessageType");
		if (HipaaStringUtils.isEmpty(responseMessageType)) {
			return responseType;
		}
		return responseMessageType;
	}

	protected String getResponseMessage(IData pipeline)
	{
		String responseMessage = ValuesEmulator.getString(pipeline, "responseMessage");
		return responseMessage;
	}

	protected TNActivityLogType getActivityLogType(IData pipeline)
	{
		return TNActivityLogType.MESSAGE;
	}

	protected String getActivitLogMessage(IData pipeline)
	{
		String responseMessageType = ValuesEmulator.getString(pipeline, "responseMessageType");
		return "Received Response " + responseMessageType;
	}

	protected String getRequestUserStatus(IData pipeline)
	{
		return CoreTransactionStatus.RESPONSE_RECEIVED;
	}
	
	protected String getRequestSystemStatus(IData pipeline)
	{
		return TNTransactionStatus.STATUS_DONE;
	}
}
