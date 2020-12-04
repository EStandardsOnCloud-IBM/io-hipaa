package com.softwareag.estd.hipaa.core.response;

import com.softwareag.estd.hipaa.core.CoreTransactionStatus;
import com.softwareag.estd.hipaa.core.services.tn.TNActivityLogType;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;
import com.softwareag.estd.hipaa.core.services.tn.TNTransactionStatus;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class CoreEnvelopeErrorResponseProcessor extends ResponseProcessor
{

	public CoreEnvelopeErrorResponseProcessor(TNServices tnServices)
	{
		super(tnServices);
	}
	
	protected String getResponseSystemStatus(IData pipeline)
	{
		return TNTransactionStatus.STATUS_DONE;
	}

	protected String getResponseUserStatus(IData pipeline)
	{
		return CoreTransactionStatus.ENVELOPE_ERROR;
	}

	protected String getResponseMesageType(IData pipeline)
	{
		String responseMessageType = ValuesEmulator.getString(pipeline, "responseMessageType");
		return responseMessageType;
	}

	protected String getResponseMessage(IData pipeline)
	{
		String responseMessage = "Error Code:" + ValuesEmulator.getString(pipeline, "errorCode")
				+ System.lineSeparator() + "Error Message:"
				+ ValuesEmulator.getString(pipeline, "errorMessage");
		return responseMessage;
	}

	protected TNActivityLogType getActivityLogType(IData pipeline)
	{
		return TNActivityLogType.ERROR;
	}

	protected String getActivitLogMessage(IData pipeline)
	{
		return "Received Envelope Error";
	}

	protected String getRequestUserStatus(IData pipeline)
	{
		return CoreTransactionStatus.ENVELOPE_ERROR;
	}
	
	protected String getRequestSystemStatus(IData pipeline)
	{
		return TNTransactionStatus.STATUS_DONE_WITH_ERROR;
	}

}
