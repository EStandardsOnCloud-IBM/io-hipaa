/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.logging;

import com.softwareag.estd.hipaa.logging.resources.HipaaGeneralMsgRes;

public class GeneralLogger extends BaseLogger {

	
	private static GeneralLogger instance = null;
	
	private GeneralLogger() {
		BUNDLE_NAME = HipaaGeneralMsgRes.class.getName();
		FACILITY_CODE = 0;
	}
	
	public synchronized static GeneralLogger getInstance() {
		if (instance == null) {
			instance = new GeneralLogger();
		}
		return instance;
	}
}
