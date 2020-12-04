package com.softwareag.estd.hipaa.validation.error;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlTransient;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.tpa.CustomSeverity;
import com.softwareag.estd.hipaa.validation.tpa.TPASeverityDefinitionInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

/**
 * The custom error messags which the user will configure in the TPA will be populated later
 * by the reporting module. The validation framework will not handle that.
 * The validation framework will have the error code versus severity mapping, to displa
 * @author ROHA
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class HipaaError extends HIPAAErrorDetails{

	// the snip levels should be populated by the validator creating the error.
	// it can choose to pick the snip level from the xsd node is required.
	@XmlElement(name = "ErrorCode", required = true)	
	String errorCode;
	@XmlElement(name = "ErrorMessage", required = true)	
	String errorMsg;
	@XmlElement(name = "Data", required = true)	
	String hipaaData;
	@XmlElement(name = "FieldData", required = true)
	String fieldData;
	@XmlElement(name = "SNIPLevel", required = true)
	String snipLevel;
	@XmlElement(name = "SegmentName", required = true)
	String segmentName;
	@XmlElement(name = "Position", required = true)
	String position;
	@XmlElement(name = "Severity", required = true)
	String severity;
	@XmlElement(name = "CustomMessage", required = false)
	String customMessage;
	@XmlTransient
	HIPAAXSDValidationInfo xsdInfo;
	
	@XmlTransient
	String xsdLookupKey;
	@XmlTransient
	String situationalTriggerElement;
	@XmlTransient
	String syntax;
	
	// Implementation dependent rules
	@XmlTransient
	boolean notUsedElementPresent;
	@XmlTransient
	boolean requiredElementMissing;
	
	public boolean isNotUsedElementPresent() {
		return notUsedElementPresent;
	}

	public void setNotUsedElementPresent(boolean notUsedElementPresent) {
		this.notUsedElementPresent = notUsedElementPresent;
	}

	public boolean isRequiredElementMissing() {
		return requiredElementMissing;
	}

	public void setRequiredElementMissing(boolean requiredElementMissing) {
		this.requiredElementMissing = requiredElementMissing;
	}

	
	public void setSyntax(String syntax) {
		this.syntax = syntax;
	}

	public String getSituationalTriggerElement() {
		return situationalTriggerElement;
	}

	public void setSituationalTriggerElement(String situationalTriggerElement) {
		this.situationalTriggerElement = situationalTriggerElement;
	}

	public String getXsdLookupKey() {
		return xsdLookupKey;
	}

	public void setXsdLookupKey(String xsdLookupKey) {
		this.xsdLookupKey = xsdLookupKey;
	}

	public String getSyntax() {
		return syntax;
	}

	public HipaaError() {

	}

	public HipaaError(String errorCode) {
		String defaultSnipLevel = HIPAAErrorCodes.getErrorCodeCategoey(errorCode).getSnipLevel();
		this.errorCode = errorCode;
		this.snipLevel = defaultSnipLevel;
		// Based on SNIP level,severity/custom message is set either from TPA config or from the default value
		setSeverity(getSeverity());
		setCustomMessage(getCustomMessage());
	}

	public HipaaError(String errorCode, String snipLevel, TPATransactionInfo tpaTransactionInfo) {
		this.errorCode = errorCode;
		this.snipLevel = snipLevel;
		this.tpaTransaction = tpaTransactionInfo;
		// Based on SNIP level,severity/custom message is set either from TPA config or from the default value
		setSeverity(getSeverity());
		setCustomMessage(getCustomMessage());
	}

	public String getPosition() {
		return position;
	}


	public void setPosition(String position) {
		this.position = position;
	}

	

	public HIPAAXSDValidationInfo getXsdInfo() {
		return xsdInfo;
	}


	public void setXsdInfo(HIPAAXSDValidationInfo xsdInfo) {
		this.xsdInfo = xsdInfo;
	}


	public String getSegmentName() {
		return segmentName;
	}


	public void setSegmentName(String segmentName) {
		this.segmentName = segmentName;
	}


	//String severity;
	private transient TPATransactionInfo tpaTransaction = null;


	public void setTPAInfo(TPATransactionInfo tpaTransaction) {
		this.tpaTransaction = tpaTransaction;
	}


	public String getSeverity() {
		if (tpaTransaction != null) {
			TPASeverityDefinitionInfo severityDefinition = tpaTransaction.getSeverityDefinition();
			if (severityDefinition != null) {
				CustomSeverity severityLevel = severityDefinition.getSeverityLevel(getSnipLevel(), errorCode);
				if (severityLevel != null) {
					severity = severityLevel.getSeverity();
				}
			}
		} 
		if (HipaaStringUtils.isBlank(severity) && errorCode != null) {
			ErrorCodeCatagory errorCodeCategoey = HIPAAErrorCodes.getErrorCodeCategoey(errorCode);
			severity = errorCodeCategoey.getSeverity();
		}
		return severity;
	}

	public String getCustomMessage() {
		if (tpaTransaction != null && HipaaStringUtils.isEmpty(customMessage)) {
			TPASeverityDefinitionInfo severityDefinition = tpaTransaction.getSeverityDefinition();
			if (severityDefinition != null) {
				CustomSeverity severityLevel = severityDefinition.getSeverityLevel(snipLevel, errorCode);
				if (severityLevel != null) {
					customMessage = severityLevel.getCustomMessage();
				}
			}

		}
		return customMessage;
	}

	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}


	private void setCustomMessage(String customMessage) {
		this.customMessage = customMessage;
	}

	public String getHipaaData() {
		return hipaaData;
	}
	public void setHipaaData(String hipaaData) {
		this.hipaaData = hipaaData;
	}


	public String getErrorFieldData() {
		return fieldData;
	}
	public void setErrorFieldData(String fieldData) {
		this.fieldData = fieldData;
	}

	public String getSnipLevel() {
		if (snipLevel != null && snipLevel.trim().length() != 0) {
			return snipLevel;
		}
		ErrorCodeCatagory category = HIPAAErrorCodes.getErrorCodeCategoey(errorCode);
		snipLevel = category.getSnipLevel();
		return snipLevel;
	}

	public void setSnipLevel(String snipLevel) {
		this.snipLevel = snipLevel;
		// Based on SNIP level,severity/custom message is set either from TPA config or from the default value
		setSeverity(getSeverity());
		setCustomMessage(getCustomMessage());
	}

	private void setSeverity(String severity) {
		this.severity = severity;
	}

	public String toString() {
		StringBuilder buffer = new StringBuilder();
		buffer.append("Error Code = ");
		buffer.append(errorCode);
		buffer.append("\n");

		buffer.append("Error Message = ");
		buffer.append(errorMsg);
		buffer.append("\n");

		buffer.append("Hipaa Line  = ");
		buffer.append(hipaaData);
		buffer.append("\n");
		buffer.append("Field Data = ");
		buffer.append(fieldData);
		buffer.append("\n");

		if(getFieldDetails()!=null) {
			buffer.append("Field Details = ");
			buffer.append(fieldDetails);
			buffer.append("\n");
		}
		return buffer.toString();
	}

	public IData toIData() {
		IData errorIData = IDataFactory.create();

		ValuesEmulator.put(errorIData, "Error Code", errorCode);
		ValuesEmulator.put(errorIData, "Error Message", errorMsg);
		if (fieldDetails != null) {
			ValuesEmulator.put(errorIData, "Field Details",
					fieldDetails);
		}
		ValuesEmulator.put(errorIData, "Hipaa Line", hipaaData);
		ValuesEmulator.put(errorIData, "Field Data", fieldData);
		return errorIData;
	}

	public TPATransactionInfo getTPAInfo() {
		return tpaTransaction;
	}

}
