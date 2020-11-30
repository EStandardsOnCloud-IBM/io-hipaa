package com.softwareag.estd.hipaa.core.ws;

import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.core.CoreConstants;

public class WSConnectors
{
	private static Map<String, WSConnector> connectors;
	
	static
	{
		connectors = new HashMap<>();
		RealtimeTransaction realtimeTransaction = new RealtimeTransaction();
		connectors.put(CoreConstants.CORE_270_REQUEST, realtimeTransaction);
	}
	
	public static WSConnector getWSConnector(String inputMessageType)	
	{
		return connectors.get(inputMessageType);
	}
	
}
