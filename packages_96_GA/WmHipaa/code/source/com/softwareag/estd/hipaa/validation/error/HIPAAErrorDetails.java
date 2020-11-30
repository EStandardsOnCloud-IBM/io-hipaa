package com.softwareag.estd.hipaa.validation.error;

import javax.xml.bind.annotation.XmlTransient;

public class HIPAAErrorDetails {

	@XmlTransient
	String fieldDetails;
	
	public String getFieldDetails() {
		return fieldDetails;
	}
	public void setFieldDetails(String fieldDetails) {
		this.fieldDetails = fieldDetails;
	}
}
