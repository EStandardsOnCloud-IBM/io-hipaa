package com.softwareag.estd.hipaa.logging;

import com.softwareag.estd.hipaa.logging.resources.HipaaReportingRes;

public class ReportingLogger extends BaseLogger {

	
	
	
	private static ReportingLogger instance = null;
	
	private ReportingLogger() {
		FACILITY_CODE = 3;
		BUNDLE_NAME = HipaaReportingRes.class.getName();
	}
	
	public synchronized static ReportingLogger getInstance() {
		if (instance == null) {
			instance = new ReportingLogger();
		}
		return instance;
	}
}
