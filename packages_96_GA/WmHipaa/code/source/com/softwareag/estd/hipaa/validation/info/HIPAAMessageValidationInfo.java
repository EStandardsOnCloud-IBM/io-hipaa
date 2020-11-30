package com.softwareag.estd.hipaa.validation.info;

import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElements;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "HIPAAMessageValidationInfo")
public class HIPAAMessageValidationInfo extends HIPAAValidationInfo{
	
	public HIPAAMessageValidationInfo(){}
	
	public HIPAAMessageValidationInfo(HIPAAMessageWrapper wrapper){
		this.messageWrapper = wrapper;
	}
	
	@XmlAttribute(name = "NumberOfAllErrors", required = true)
	private int numberOfAllErrors;
	
	@XmlElement(name = "ValidationResult", required = true)
	private String validationResult;
	
	@XmlTransient
	private HIPAAMessageWrapper messageWrapper;
	
	public HIPAAMessageWrapper getMessageWrapper() {
		return messageWrapper;
	}

	public void setMessageWrapper(HIPAAMessageWrapper messageWrapper) {
		this.messageWrapper = messageWrapper;
	}

	public String getValidationResult() {
		return validationResult;
	}

	public void setValidationResult(String validationResult) {
		this.validationResult = validationResult;
	}


	@XmlElements({
        @XmlElement(name = "Interchange", required = true, type = HIPAAInterchangeValidationInfo.class),
     })	
	private List<HIPAAInterchangeValidationInfo> interchangeInfoList = new LinkedList<HIPAAInterchangeValidationInfo>();

	@XmlAttribute(name = "NumberOfNormalErrors", required = true)
	private int numberOfNormalErrors;
	@XmlAttribute(name = "NumberOfIgnoredErrors", required = true)
	private int numberOfIgnoredErrors;
	@XmlAttribute(name = "NumberOfWarningErrors", required = true)
	private int numberOfWarningErrors;
	@XmlAttribute(name = "NumberOfInfoErrors", required = true)
	private int numberOfInfoErrors;

	public int getNumberOfIgnoredErrors() {
		return getNoOfIgnoredErrors();
	}

	public int getNumberOfWarningErrors() {
		return getNoOfWarningErrors();
	}

	public int getNumberOfInfoErrors() {
		return getNoOfInfoErrors();
	}

	public int getNumberOfNormalErrors() {
		return getNoOfNormalErrors();
	}

	public List<HIPAAInterchangeValidationInfo> getInterchangeInfoList() {
		return interchangeInfoList;
	}
	
	public boolean hasError() {
		List<HIPAAInterchangeValidationInfo> componentInfoList2 = getInterchangeInfoList();
		if (messageWrapper != null && messageWrapper.getErrors().size() > 0 || componentInfoList2.isEmpty()) {
			return true;
		}
		for (HIPAAInterchangeValidationInfo comValidationInfo : componentInfoList2) {
			if (comValidationInfo.hasError()) {
				return true;
			}
		}
		return false;
	}

	public void prepareReport() {
		numberOfAllErrors = 0;
		LinkedList<HIPAAInterchangeValidationInfo> infoList = new LinkedList<HIPAAInterchangeValidationInfo>();
		List<HIPAAInterchangeValidationInfo> componentInfoList2 = getInterchangeInfoList();
		// This could be happen when there are errors at the root level (message wrapper level) where
		// envelope objects could not be created
		if (messageWrapper != null && messageWrapper.getErrors().size() > 0) {
			getErrors().addAll(messageWrapper.getErrors());
			numberOfAllErrors = messageWrapper.getErrors().size();

		} else if (componentInfoList2.isEmpty()) {

			HipaaError hipaaError =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA, null,
			                "Invalid Interchange Envelope.", null);
			getErrors().add(hipaaError);
			numberOfAllErrors = 1;
		}
		for (HIPAAInterchangeValidationInfo comValidationInfo : componentInfoList2) {
			comValidationInfo.prepareReport();
			if (comValidationInfo.getNoOfAllErrors() > 0) {
				infoList.add(comValidationInfo);
				updateAllErrorSeverityCount(comValidationInfo);
			}
		}
		numberOfIgnoredErrors = getNoOfIgnoredErrors();
		numberOfInfoErrors = getNoOfInfoErrors();
		numberOfNormalErrors = numberOfAllErrors + getNoOfNormalErrors();
		numberOfWarningErrors = getNoOfWarningErrors();

		int noOfActualErrors = numberOfAllErrors + getNoOfActualErrors();
		numberOfAllErrors = numberOfAllErrors + getNoOfAllErrors();
		if (noOfActualErrors == 0) {
			validationResult = "Passed";
		} else {
			validationResult = "Failed";
		}
	}

	public int getTotalNumberOfErrors() {
		// TODO Auto-generated method stub
		return numberOfAllErrors;
	}

}
	