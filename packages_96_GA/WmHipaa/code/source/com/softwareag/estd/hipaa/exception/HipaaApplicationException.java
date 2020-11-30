/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.exception;


public class HipaaApplicationException extends Exception{

	private static final long serialVersionUID = 1L;
	private final String description;

	
	
	public HipaaApplicationException(String message) {
		super(message);
		description = super.getMessage();
	}

	public HipaaApplicationException(Exception e) {
		super(e);
		description = super.getMessage();
	}

	public HipaaApplicationException(String errorMsg, Exception e) {
		super(errorMsg, e);
		description = super.getMessage();
	}

	public String getDescription() {
		return description;
	}
}
