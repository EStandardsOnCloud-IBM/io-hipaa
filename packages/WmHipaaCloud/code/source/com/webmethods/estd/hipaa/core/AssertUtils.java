package com.webmethods.estd.hipaa.core;

import com.webmethods.estd.hipaa.core.logging.CoreLogMessages;
import com.webmethods.estd.hipaa.logging.BaseLogger;
import com.webmethods.estd.hipaa.logging.LoggerFactory;
import com.webmethods.sc.StringUtils;

public class AssertUtils
{

	private static final BaseLogger LOGGER = LoggerFactory.getCoreLogger();

	public static void assertNullOrEmpty(String value, String serviceName, String parameter)
	{
		if (StringUtils.isBlank(value))
		{
			throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.NULL_OR_EMPTY_PARAM,
					new Object[] { parameter, serviceName }));
		}
	}

}
