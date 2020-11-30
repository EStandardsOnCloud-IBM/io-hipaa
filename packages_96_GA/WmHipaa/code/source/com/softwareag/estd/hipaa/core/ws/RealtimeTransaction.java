package com.softwareag.estd.hipaa.core.ws;

import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.TransportUtils;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class RealtimeTransaction implements WSConnector
{
	//TODO If new WSConnector type is adding make WSConnector as abstract and make template method pattern to avoid duplicate code.
	
	@Override
	public void send(IData iData)
 {
		IData input = (IData) ValuesEmulator.get(iData, "input");
		IData authData = (IData) ValuesEmulator.get(input, "auth");
		if (authData != null && ValuesEmulator.get(authData, CoreConstants.IS_CONN_INPUT_MESSAGE_AUTH) != null) {
			TransportUtils.executeService(CoreConstants.CORE_SECURITY_SEND_CONNECTOR_REALTIME, input);
		} else {
			TransportUtils.executeService(CoreConstants.CORE_SEND_CONNECTOR_REALTIME, input);
		}
		copyOutput(input, iData);

	}

	private void copyOutput(IData connectorResult, IData pipeline)
	{
		boolean isEnvelopeError = false;
		boolean isFault = false;
		
		IData response = (IData) ValuesEmulator.get(connectorResult, CoreConstants.CORE_REALTIME_RESPONSE_ENVELOPE);
		if(null != response)
		{	
			ValuesEmulator.put(pipeline, CoreConstants.CORE_REALTIME_RESPONSE_ENVELOPE, response);
			String responseMessageType = ValuesEmulator.getString(response, CoreConstants.CORE_PAYLOAD_TYPE);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_OUTPUT_RESPONSE_MESSAGE_TYPE, responseMessageType);
			String responseMessage = ValuesEmulator.getString(response, CoreConstants.CORE_PAYLOAD);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_OUTPUT_RESPONSE_MESSAGE, responseMessage);
			if (CoreConstants.CORE_ENVELOPE_ERROR.equals(responseMessageType))
			{
				isEnvelopeError = true;
				String errorCode = ValuesEmulator.getString(response, CoreConstants.CORE_ERROR_CODE);
				ValuesEmulator.put(pipeline, CoreConstants.CORE_OUTPUT_ERRORCODE, errorCode);
				String errorMessage = ValuesEmulator.getString(response, CoreConstants.CORE_ERROR_MESSAGE);
				ValuesEmulator.put(pipeline, CoreConstants.CORE_OUTPUT_ERRORMESSAGE, errorMessage);
			}
		}
		IData fault = (IData) ValuesEmulator.get(connectorResult, CoreConstants.CORE_OUTPUT_FAULT);
		if(null != fault)
		{
			isFault = true;
			ValuesEmulator.put(pipeline, CoreConstants.CORE_OUTPUT_FAULT, fault);
		}
		// No response from the partner
		if (response == null && fault == null) {
			throw new CoreTransportException("Response message is empty");
		}
		ValuesEmulator.put(pipeline, CoreConstants.CORE_OUTPUT_ISENVELOPE_ERROR, isEnvelopeError);
		ValuesEmulator.put(pipeline, CoreConstants.CORE_OUTPUT_ISFAULT, isFault);
		
	}
}
