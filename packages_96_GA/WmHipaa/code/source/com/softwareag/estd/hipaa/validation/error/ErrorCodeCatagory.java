package com.softwareag.estd.hipaa.validation.error;

public class ErrorCodeCatagory {

	private String errorCode;
	private String severity;
	private String snipLevel;
	private String category; //This specifies whether the error is Non-Rejecting or Rejecting (From TPA Configuration)
	
	public ErrorCodeCatagory(String errorCode, String severity, String snipLevel) {
		this.errorCode = errorCode;
		this.severity = severity;
		this.snipLevel = snipLevel;
	}
	
	public ErrorCodeCatagory(String errorCode, String severity, String snipLevel,String category) {
		this.errorCode = errorCode;
		this.severity = severity;
		this.snipLevel = snipLevel;
		this.category = category;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public String getSeverity() {
		return severity;
	}

	public String getSnipLevel() {
		return snipLevel;
	}
	
	public String getCategory() {
		return category;
	}
	
	
}
