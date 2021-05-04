package com.softwareag.estd.hipaa.logging;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class BaseLogger {

	protected int FACILITY_CODE = 0;
	protected String BUNDLE_NAME = null;

	public BaseLogger() {
		BUNDLE_NAME = "com.softwareag.estd.hipaa.logging.resources.HipaaGeneralMsgRes";
	}
	
	public static void init() throws HipaaException {
		HipaaLogger.init();
	}
	
	public void logInfo(final int minor, final String... arg) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.INFO, FACILITY_CODE, minor, arg, null);
	}
	
	public void logDebug(final int minor, final String... arg) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.DEBUG, FACILITY_CODE, minor,  arg, null);
	}

	public void logDebug(final String defaultMessage) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.DEBUG, FACILITY_CODE, 1000, new String[] { defaultMessage }, null);
	}
	
	public void logTrace(final int minor, final String... arg) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.TRACE, FACILITY_CODE, minor,  arg, null);
	}

	public void logTrace(final String defaultMessage) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.TRACE, FACILITY_CODE, 1000, new String[] { defaultMessage }, null);
	}

	public void logWarning(final int minor, final String... arg) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.WARNING, FACILITY_CODE, minor,  arg , null);
	}
	
	public void logWarning(final int minor, final Throwable thr, String... args) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.WARNING, FACILITY_CODE, minor, args, null);
		HipaaLogger.log(HipaaLogger.WARNING, thr);
	}
	
	public void logWarning(final Throwable thr) {
		HipaaLogger.log(HipaaLogger.WARNING, thr);
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.WARNING, thr.getMessage());
	}

	public void logCritical(final int minor, final String... arg) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.CRITICAL, FACILITY_CODE, minor, arg , null);
	}

	public void logCritical(final Throwable thr) {
		HipaaLogger.log(HipaaLogger.CRITICAL, thr);
	}

	public void logError(final int minor, final String... args) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.ERROR, FACILITY_CODE, minor, args, null);
	}

	public void logError(final int minor, final Throwable thr, String... args) {
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.ERROR, FACILITY_CODE, minor, args, null);
		HipaaLogger.log(HipaaLogger.ERROR, thr);
	}

	public void logError(final Throwable thr) {
		HipaaLogger.log(HipaaLogger.ERROR, thr);
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.ERROR, thr.getMessage());
	}
	
	public String getMessage(final int minor,  final Object... args) {
		return HipaaLogger.getMessage(BUNDLE_NAME,FACILITY_CODE, minor, args);
	}

	public void error(String message, Throwable thr)
	{
		HipaaLogger.log(HipaaLogger.ERROR, thr);
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.ERROR, message);
	}

	public void warn(String message, Throwable thr)
	{
		HipaaLogger.log(HipaaLogger.WARNING, thr);
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.WARNING, message);
	}
	
	public void logError(String message, final Throwable thr) {
		HipaaLogger.log(HipaaLogger.ERROR, thr);
		HipaaLogger.log(BUNDLE_NAME, HipaaLogger.DEBUG, FACILITY_CODE, 1000, new String[] { message }, null);
	}

}
