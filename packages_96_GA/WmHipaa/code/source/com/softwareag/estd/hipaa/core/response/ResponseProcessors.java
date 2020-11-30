package com.softwareag.estd.hipaa.core.response;

import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.services.CoreServicesFactory;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;

public class ResponseProcessors
{
	private static Map<String, ResponseProcessor> responseProcessors;
	
	private static final ResponseProcessor DEFAULT_RESPONSE_PROCESSOR;
	static
	{
		responseProcessors = new HashMap<>(2);
		TNServices tnServices = CoreServicesFactory.getTnServices();
		responseProcessors.put(null, new FaultErrorResponseProcessor(tnServices));
		responseProcessors.put(CoreConstants.CORE_ENVELOPE_ERROR, new CoreEnvelopeErrorResponseProcessor(tnServices));
		responseProcessors.put(CoreConstants.CORE_REALTIME__HTTP_RESPONSE, new CoreHTTPResponseProcessor(tnServices));
		responseProcessors.put(CoreConstants.CORE_REALTIME_RESPONSE_ENVELOPE, new ResponseProcessor(tnServices));
		responseProcessors.put(CoreConstants.CORE_UNKNOWN, new CoreHTTPErrorResponseProcessor(tnServices));
		DEFAULT_RESPONSE_PROCESSOR = new ResponseProcessor(tnServices);
	}

	public static ResponseProcessor getResponseProcessor(String responseMessageType)
	{
		ResponseProcessor responseProcessor = responseProcessors.get(responseMessageType);
		if(null != responseProcessor)
		{
			return responseProcessor;
		}
		
		return DEFAULT_RESPONSE_PROCESSOR;
	}

}
