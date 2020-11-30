package com.softwareag.estd.hipaa.validation.tpa;

public class CustomSeverity {
	private String severity;
	private String customMessage;
	
	public CustomSeverity(String severity, String customMessage) {
		this.severity = severity;
		this.customMessage = customMessage;
	}

	public String getSeverity() {
		return severity;
	}

	public String getCustomMessage() {
		return customMessage;
	}
}
