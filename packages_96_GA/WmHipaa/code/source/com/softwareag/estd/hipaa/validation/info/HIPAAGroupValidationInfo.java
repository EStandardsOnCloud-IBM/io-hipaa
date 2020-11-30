/**
 * This class represents the Group object, this can be used by Error module,Parser and Validator frameworks.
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

import com.softwareag.estd.hipaa.message.HIPAAGroupWrapper;

@XmlAccessorType(XmlAccessType.FIELD)
public class HIPAAGroupValidationInfo extends HIPAAValidationInfo{
	
	@XmlAttribute(name = "GroupErrors", required = true)
	private int noOfGroupErrors;
	
	@XmlElement(name = "ValidationResult", required = true)
	private String validationResult;
	
	public String getValidationResult() {
		return validationResult;
	}

	public void setValidationResult(String validationResult) {
		this.validationResult = validationResult;
	}

	@XmlAttribute(name = "Version", required = true)
	private String version;
	
	@XmlAttribute(name = "ControlNumber", required = true)
	private String iindetifier = super.getIdentifier();
	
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
	public int getNoOfGroupErrors() {
		return noOfGroupErrors;
	}
	
	@XmlTransient
	private HIPAAGroupWrapper groupWrapper;

	public HIPAAGroupWrapper getGroupWrapper() {
		return groupWrapper;
	}
	public void setGroupWrapper(HIPAAGroupWrapper groupWrapper) {
		this.groupWrapper = groupWrapper;
	}
	public void setNoOfGroupErrors(int noOfInterchangeErrors) {
		this.noOfGroupErrors = noOfInterchangeErrors;
	}
	public HIPAAGroupValidationInfo(String controlNumber) {
		super(controlNumber);
	}

	public HIPAAGroupValidationInfo(){}
	
	@XmlElements({
        @XmlElement(name = "Transaction", required = true, type = HIPAATransactionValidationInfo.class),
     })	
	List<HIPAATransactionValidationInfo> transactionInfoList = new LinkedList<HIPAATransactionValidationInfo>();

	
	private transient boolean reportGenerated = false;
	
	public void addTransactionValidationInfo(HIPAATransactionValidationInfo info) {
		transactionInfoList.add(info);
	}


	public List<HIPAATransactionValidationInfo> getTransactionInfoList() {
		return transactionInfoList;
	}

	public void prepareReport() {
		if (!reportGenerated) {
			noOfGroupErrors = 0;
			List<HIPAATransactionValidationInfo> componentInfoList2 = getTransactionInfoList();
			for (HIPAATransactionValidationInfo comValidationInfo : componentInfoList2) {
				comValidationInfo.prepareReport();
				updateAllErrorSeverityCount(comValidationInfo);
			}
			updateAllErrorSeverityCount();
			noOfGroupErrors = getNoOfAllErrors();
			int noOfActualErros = getNoOfActualErrors();
			if (noOfActualErros == 0) {
				validationResult = "Passed";
			} else {
				validationResult = "Failed";
			}
			reportGenerated = true;
		}
	}

	public boolean hasError() {
		if (getErrors().size() > 0) {
			return true;
		}
		List<HIPAATransactionValidationInfo> componentInfoList2 = getTransactionInfoList();
		for (HIPAATransactionValidationInfo comValidationInfo : componentInfoList2) {
			if (comValidationInfo.hasError()) {
				return true;
			}
		}
		return false;
	}
}
