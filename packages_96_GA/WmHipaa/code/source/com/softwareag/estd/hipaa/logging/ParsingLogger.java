/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.logging;

import com.softwareag.estd.hipaa.logging.resources.HipaaParsingRes;

public class ParsingLogger extends BaseLogger {
	
	
	private static ParsingLogger instance = null;
	
	private ParsingLogger() {
		BUNDLE_NAME = HipaaParsingRes.class.getName();
		FACILITY_CODE = 2;
	}
	
	public synchronized static ParsingLogger getInstance() {
		if (instance == null) {
			instance = new ParsingLogger();
		}
		return instance;
	}
	
}
