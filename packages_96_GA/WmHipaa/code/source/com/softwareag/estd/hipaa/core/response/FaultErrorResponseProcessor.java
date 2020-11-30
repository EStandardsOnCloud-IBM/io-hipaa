package com.softwareag.estd.hipaa.core.response;

import com.softwareag.estd.hipaa.core.CoreTransactionStatus;
import com.softwareag.estd.hipaa.core.services.tn.TNActivityLogType;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;
import com.softwareag.estd.hipaa.core.services.tn.TNTransactionStatus;
import com.webmethods.sc.StringUtils;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class FaultErrorResponseProcessor extends ResponseProcessor
{

	public FaultErrorResponseProcessor(TNServices tnServices)
	{
		super(tnServices);
	}
	
	protected String getResponseSystemStatus(IData pipeline)
	{
		return TNTransactionStatus.STATUS_DONE;
	}

	protected String getResponseUserStatus(IData pipeline)
	{
		return CoreTransactionStatus.FAULT_ERROR;
	}

	protected String getResponseMesageType(IData pipeline)
	{
		return "Fault";
	}

	protected String getResponseMessage(IData pipeline)
	{
		String responseMessage = "Unknown";
		IData fault = (IData) ValuesEmulator.get(pipeline, "fault");
		if(null != fault)
		{
			IData code = (IData) ValuesEmulator.get(fault, "code");
			String faultCode = ValuesEmulator.getString(code, "localName");
			
			IData[] reasons = (IData[]) ValuesEmulator.get(fault, "reasons");
			String faultMessage = StringUtils.EMPTY;
			for (IData reason : reasons)
			{
				faultMessage += ValuesEmulator.get(reason, "*body") + System.lineSeparator();
			}
			
			responseMessage = "Fault Code:"+faultCode+System.lineSeparator()+"Fault Message:"+faultMessage;
		}
		return responseMessage;
	}

	protected TNActivityLogType getActivityLogType(IData pipeline)
	{
		return TNActivityLogType.ERROR;
	}

	protected String getActivitLogMessage(IData pipeline)
	{
		return "Received Fault Error";
	}

	protected String getRequestUserStatus(IData pipeline)
	{
		return CoreTransactionStatus.FAULT_ERROR;
	}
	
	protected String getRequestSystemStatus(IData pipeline)
	{
		return TNTransactionStatus.STATUS_DONE_WITH_ERROR;
	}
	
}
