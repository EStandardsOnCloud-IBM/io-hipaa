package com.softwareag.estd.hipaa.validation.info;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElements;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class HIPAAValidationInfo {
	

	public void setIindetifier(String iindetifier) {
		this.iindetifier = iindetifier;
	}

	//@XmlAttribute(name = "IDentifier", required = true)
	private String iindetifier;
	
	@XmlElements({
        @XmlElement(name = "Error", required = true, type = HipaaError.class),
     })	
	private Set<HipaaError> errors = new LinkedHashSet<HipaaError>();
	
	private transient int noOfNormalErrors;
	private transient int noOfIgnoredErrors;
	private transient int noOfWarningErrors;
	private transient int noOfInfoErrors;
	private transient int noOfAllErrors;
	private transient int noOfActualErrors;


	/**
	 * returns the Interchange identifier of the segment
	 * @return
	 */
	public String getIdentifier() {
		return iindetifier;
	}

	/**
	 * Pass the Interchange Control Number to the constructor
	 * @param interchangeCtrlNumber
	 */
	public HIPAAValidationInfo(String controlNumber) 
	{
		this.iindetifier = controlNumber;
	}

	public int getNoOfNormalErrors() {
		return noOfNormalErrors;
	}

	public int getNoOfIgnoredErrors() {
		return noOfIgnoredErrors;
	}

	public int getNoOfWarningErrors() {
		return noOfWarningErrors;
	}

	public int getNoOfInfoErrors() {
		return noOfInfoErrors;
	}

	public int getNoOfAllErrors() {
		return noOfAllErrors;
	}

	public int getNoOfActualErrors() {
		return noOfActualErrors;
	}

	public final Set<HipaaError> getErrors() {
		errors.remove(null);
		return errors;
	}
	
	public HIPAAValidationInfo(){}

	public void updateAllErrorSeverityCount() {
		for (HipaaError error : errors) {
			String severity = error.getSeverity();
			switch (severity) {
				case HIPAAErrorCodes.SEVERITY_ERROR:
					noOfNormalErrors = noOfNormalErrors + 1;
					noOfAllErrors = noOfAllErrors + 1;
					noOfActualErrors = noOfActualErrors + 1;
					break;
				case HIPAAErrorCodes.SEVERITY_IGNORE:
					noOfIgnoredErrors = noOfIgnoredErrors + 1;
					noOfAllErrors = noOfAllErrors + 1;
					break;
				case HIPAAErrorCodes.SEVERITY_INFO:
					noOfInfoErrors = noOfInfoErrors + 1;
					noOfAllErrors = noOfAllErrors + 1;
					break;
				case HIPAAErrorCodes.SEVERITY_WARNING:
					noOfWarningErrors = noOfWarningErrors + 1;
					noOfAllErrors = noOfAllErrors + 1;
					break;
				default:
					noOfAllErrors = noOfAllErrors + 1;
					noOfActualErrors = noOfActualErrors + 1;
					break;
			}
		}
	}

	public void updateAllErrorSeverityCount(HIPAAValidationInfo validationInfo) {
		if (validationInfo.getNoOfAllErrors() > 0) {
			noOfNormalErrors = noOfNormalErrors + validationInfo.getNoOfNormalErrors();
			noOfIgnoredErrors = noOfIgnoredErrors + validationInfo.getNoOfIgnoredErrors();
			noOfInfoErrors = noOfInfoErrors + validationInfo.getNoOfInfoErrors();
			noOfWarningErrors = noOfWarningErrors + validationInfo.getNoOfWarningErrors();
			noOfAllErrors = noOfAllErrors + validationInfo.getNoOfAllErrors();
			noOfActualErrors = noOfActualErrors + validationInfo.getNoOfActualErrors();
		}
	}
}
