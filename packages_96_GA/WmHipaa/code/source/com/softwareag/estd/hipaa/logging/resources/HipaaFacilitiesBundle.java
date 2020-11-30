/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.logging.resources;

import java.util.ListResourceBundle;

import com.softwareag.estd.hipaa.logging.HipaaLogger;

public class HipaaFacilitiesBundle extends ListResourceBundle {

	public static final String FAC_GENERAL = "General";
	
	public static final String FAC_VALIDATION = "Validation";

	public static final String FAC_PARSING = "Parsing";
	
	public static final String FAC_REPORTING = "Reporting";
	
	public static final String FAC_CODESOURCE = "CodeSource";
	
	public static final String HIPAA_COMP_DESC = "WmHipaa Package";
	
	public static final String FAC_CORE = "Core";

	@Override
	protected Object[][] getContents() {
		return CONTENTS;
	}

	static final Object[][] CONTENTS = { { String.valueOf(HipaaLogger.FAC_GENERAL), "General" },
	        { String.valueOf(HipaaLogger.FAC_VALIDATION), "Validation" }, { String.valueOf(HipaaLogger.FAC_PARSING), "Parsing" },
	        { String.valueOf(HipaaLogger.FAC_REPORTING), "Reporting" }, { String.valueOf(HipaaLogger.FAC_CODESOURCE), "CodeSource" },
	        { String.valueOf(HipaaLogger.FAC_CORE), "Core" } };

}
