package com.softwareag.estd.hipaa.core.logging;

import com.softwareag.estd.hipaa.logging.BaseLogger;

public class CoreLogger extends BaseLogger
{
	private static BaseLogger instance = new CoreLogger();

	private CoreLogger()
	{
		BUNDLE_NAME = CoreLogMessagesBundle.class.getName();
		FACILITY_CODE = 5;
	}

	public synchronized static BaseLogger getInstance()
	{
		return instance;
	}
}
