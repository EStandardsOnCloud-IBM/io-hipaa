package com.softwareag.estd.hipaa.core;

import com.softwareag.estd.hipaa.core.logging.CoreLogMessages;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.Service;
import com.wm.data.IData;
import com.wm.lang.ns.NSName;

public class TransportUtils
{
	private static BaseLogger LOGGER = LoggerFactory.getCoreLogger();
	
	public static IData executeService(final String serviceName, final IData iData)
	{
		try
		{
			return Service.doInvoke(NSName.create(serviceName), iData);
		}
		catch (Throwable e)
		{
			LOGGER.logError(CoreLogMessages.SERVICE_EXECUTION_FAILED,e,serviceName);
			throw new CoreTransportException(e);
		}
	}

}
