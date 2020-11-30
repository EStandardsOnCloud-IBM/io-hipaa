package com.softwareag.estd.hipaa.logging;

import com.softwareag.estd.hipaa.core.logging.CoreLogger;

public class LoggerFactory
{

	private LoggerFactory()
	{
		super();
	}

	public static BaseLogger getGeneralLogger()
	{
		return GeneralLogger.getInstance();
	}

	public static BaseLogger getValidationLogger()
	{
		return ValidationLogger.getInstance();
	}

	public static BaseLogger getParsingLogger()
	{
		return ParsingLogger.getInstance();
	}

	public static BaseLogger getReportingLogger()
	{
		return ReportingLogger.getInstance();
	}

	public static BaseLogger getCodeSourceLogger()
	{
		return CodeSourceLogger.getInstance();
	}

	public static BaseLogger getCoreLogger()
	{
		return CoreLogger.getInstance();
	}
}
