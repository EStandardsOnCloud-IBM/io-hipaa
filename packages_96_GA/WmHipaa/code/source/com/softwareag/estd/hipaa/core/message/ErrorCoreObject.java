package com.softwareag.estd.hipaa.core.message;

import com.softwareag.estd.hipaa.core.CoreConstants;

/**
 * ErrorCode object which will be used in Response object. Error related information will be stored in this
 * object
 * 
 * @author krna
 */

public class ErrorCoreObject {
	String errorCode;
	String errorElementName;
	String errorElementValue;
	String errorMessage = "";

	public ErrorCoreObject() {
	}

	public ErrorCoreObject(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public String getErrorElementName() {
		return errorElementName;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public void setErrorElementName(String errorElementName) {
		this.errorElementName = errorElementName;
	}

	public void setErrorElementValue(String errorElementValue) {
		this.errorElementValue = errorElementValue;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public boolean isSuccess() {
		return errorCode.equals(CoreConstants.CORE_SUCCESS);
	}
}
