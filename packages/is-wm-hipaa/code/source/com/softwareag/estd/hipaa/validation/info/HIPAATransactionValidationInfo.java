/**
 * This class represents the Transaction object, this can be used by Error module,Parser and Validator frameworks.
 * @author rago
 */
package com.softwareag.estd.hipaa.validation.info;

import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElements;
import javax.xml.bind.annotation.XmlTransient;

import com.softwareag.estd.hipaa.message.HIPAATransactionWrapper;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;

@XmlAccessorType(XmlAccessType.FIELD)
public class HIPAATransactionValidationInfo extends HIPAAValidationInfo{
	@XmlAttribute(name = "TransactionErrors", required = true)
	private int noOfTransactionErrors;
	
	@XmlAttribute(name = "Version", required = true)
	private String version;
	
	@XmlAttribute(name = "ControlNumber", required = true)
	private String iindetifier = super.getIdentifier();
	
	@XmlElement(name = "ValidationResult", required = true)
	private String validationResult;

	private transient TPATransactionInfo tpaTransactionInfo;
	
	public String getValidationResult() {
		return validationResult;
	}

	public void setValidationResult(String validationResult) {
		this.validationResult = validationResult;
	}

	/**
	 * returns the Interchange identifier of the segment
	 * @return
	 */
	public String getIdentifier() {
		return this.iindetifier;
	}
	
	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public int getNoOfTransactionErrors() {
		return noOfTransactionErrors;
	}

	@XmlTransient
	private HIPAATransactionWrapper transactionWrapper;

	public HIPAATransactionWrapper getTransactionWrapper() {
		return transactionWrapper;
	}

	public void setTransactionWrapper(HIPAATransactionWrapper transactionWrapper) {
		this.transactionWrapper = transactionWrapper;
	}

	@XmlElements({
        @XmlElement(name = "Segment", required = true, type = HIPAASegmentValidationInfo.class),
     })	
    List<HIPAASegmentValidationInfo> segmentInfoList = new LinkedList<HIPAASegmentValidationInfo>();

	
	public HIPAATransactionValidationInfo(String controlNumber) {
		super(controlNumber);
	}

	public void addSegmentInfo(HIPAASegmentValidationInfo info) {
		segmentInfoList.add(info);
	}


	public List<HIPAASegmentValidationInfo> getSegmentInfoList() {
		return segmentInfoList;
	}
	
	public HIPAATransactionValidationInfo(){}
	
	
	public void prepareReport() {
		noOfTransactionErrors = 0;
		LinkedList<HIPAASegmentValidationInfo> infoList = new LinkedList<HIPAASegmentValidationInfo>(); 
		List<HIPAASegmentValidationInfo> componentInfoList2 = getSegmentInfoList();
		for (HIPAASegmentValidationInfo comValidationInfo : componentInfoList2) {
			comValidationInfo.prepareReport();
			if (comValidationInfo.getNoOfAllErrors() > 0) {
				infoList.add(comValidationInfo);
				updateAllErrorSeverityCount(comValidationInfo);
			}
		}
		updateAllErrorSeverityCount();
		segmentInfoList = infoList;		
		noOfTransactionErrors = getNoOfAllErrors();
		int noOfActualErrors = getNoOfActualErrors();
		if (noOfActualErrors == 0) {
			validationResult = "Passed";
		} else {
			validationResult = "Failed";
		}
	}

	public TPATransactionInfo getTpaTransactionInfo() {
		return tpaTransactionInfo;
	}

	public void setTpaTransactionInfo(TPATransactionInfo tpaTransactionInfo) {
		this.tpaTransactionInfo = tpaTransactionInfo;
	}

	public boolean hasError() {
		if (getErrors().size() > 0) {
			return true;
		}
		List<HIPAASegmentValidationInfo> componentInfoList2 = getSegmentInfoList();
		for (HIPAASegmentValidationInfo comValidationInfo : componentInfoList2) {
			if (comValidationInfo.hasError()) {
				return true;
			}
		}
		return false;
	}
}
