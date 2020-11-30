/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.logging;

import com.softwareag.estd.hipaa.logging.resources.HipaaValidationMsgRes;

public class ValidationLogger extends BaseLogger {
	
	private static ValidationLogger instance = null;
	
	private ValidationLogger() {
		FACILITY_CODE = 1;
		 BUNDLE_NAME = HipaaValidationMsgRes.class.getName();
	}
	
	public static synchronized  ValidationLogger getInstance() {
		if (instance == null) {
			instance = new ValidationLogger();
		}
		return instance;
	}

}
