/**
 * This class represents the Interchange object, this can be used by Error module,Parser and Validator frameworks.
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

import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;

@XmlAccessorType(XmlAccessType.FIELD)
public class HIPAAInterchangeValidationInfo extends HIPAAValidationInfo {
	public String getValidationResult() {
		return validationResult;
	}

	@XmlAttribute(name = "ControlNumber", required = true)
	private String iindetifier = super.getIdentifier();
	
	/**
	 * returns the Interchange identifier of the segment
	 * @return
	 */
	public String getIdentifier() {
		return this.iindetifier;
	}
	
	public void setValidationResult(String validationResult) {
		this.validationResult = validationResult;
	}

	@XmlAttribute(name = "InterchangeErrors", required = true)
	private int noOfInterchangeErrors;
	
	@XmlAttribute(name = "Version", required = true)
	private String version;
	
	@XmlElement(name = "ValidationResult", required = true)
	private String validationResult;

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public int getNoOfInterchangeErrors() {
		return noOfInterchangeErrors;
	}

	public void setNoOfInterchangeErrors(int noOfInterchangeErrors) {
		this.noOfInterchangeErrors = noOfInterchangeErrors;
	}
	
	@XmlTransient
	private HIPAAEnvelopeWrapper envelopeWrapper;

	public HIPAAEnvelopeWrapper getEnvelopeWrapper() {
		return envelopeWrapper;
	}

	public void setEnvelopeWrapper(HIPAAEnvelopeWrapper envelopeWrapper) {
		this.envelopeWrapper = envelopeWrapper;
	}

	@XmlElements({
        @XmlElement(name = "Group", required = true, type = HIPAAGroupValidationInfo.class),
     })	
	private List<HIPAAGroupValidationInfo> groupInfoList = new LinkedList<HIPAAGroupValidationInfo>();

	public HIPAAInterchangeValidationInfo(){}
	
	public HIPAAInterchangeValidationInfo(String controlNumber) {
		super(controlNumber);
	}
	
	public List<HIPAAGroupValidationInfo> getGroupInfoList() {
		return groupInfoList;
	}

	
	public void addGroupInfo(HIPAAGroupValidationInfo groupValidationInfo) {
		groupInfoList.add(groupValidationInfo);
	}
	
	public void prepareReport() {	
		noOfInterchangeErrors = 0;
		List<HIPAAGroupValidationInfo> componentInfoList2 = getGroupInfoList();
		for (HIPAAGroupValidationInfo comValidationInfo : componentInfoList2) {
			comValidationInfo.prepareReport();
			updateAllErrorSeverityCount(comValidationInfo);
		}
		updateAllErrorSeverityCount();
		noOfInterchangeErrors = getNoOfAllErrors();
		int noOfActualInterchangeErrors = getNoOfActualErrors();
		if (noOfActualInterchangeErrors == 0) {
			validationResult = "Passed";
		} else {
			validationResult = "Failed";
		}
	}

	public boolean hasError() {
		if (getErrors().size() > 0) {
			return true;
		}
		List<HIPAAGroupValidationInfo> componentInfoList2 = getGroupInfoList();
		for (HIPAAGroupValidationInfo comValidationInfo : componentInfoList2) {
			if (comValidationInfo.hasError()) {
				return true;
			}
		}
		return false;
	}
	

}
