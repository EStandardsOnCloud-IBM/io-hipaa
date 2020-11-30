/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.logging;

import com.softwareag.estd.hipaa.logging.resources.HipaaCodeSourceRes;

public class CodeSourceLogger extends BaseLogger {
	
	
	private static CodeSourceLogger instance = null;
	
	private CodeSourceLogger() {
		BUNDLE_NAME = HipaaCodeSourceRes.class.getName();
		FACILITY_CODE = 4;
	}
	
	public synchronized static CodeSourceLogger getInstance() {
		if (instance == null) {
			instance = new CodeSourceLogger();
		}
		return instance;
	}
	
}
