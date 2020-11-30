/**
 * This class represents the Segment object, this can be used by Error module,Parser and Validator frameworks.
 * @author rago
 */
package com.softwareag.estd.hipaa.validation.info;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;

@XmlAccessorType(XmlAccessType.FIELD)
public class HIPAAComponentValidationInfo extends HIPAAValidationInfo implements Comparable<HIPAAComponentValidationInfo>{

	@XmlAttribute(name = "ComponentErrors", required = true)
	private int noOfComponentErrors;
	
	@XmlAttribute(name = "Identifer", required = true)
	private String iindetifier = super.getIdentifier();
	

	/**
	 * returns the Interchange identifier of the segment
	 * @return
	 */
	public String getIdentifier() {
		this.iindetifier = super.getIdentifier();
		return this.iindetifier;
	}
	
	public void setIindetifier(String iindetifier) {
		super.setIindetifier(iindetifier);
		this.iindetifier = iindetifier;
	}
	
	public int getNoOfComponentErrors() {
		return getNoOfAllErrors();
	}

	// lets have the Component count from the dataelement level.
	public HIPAAComponentValidationInfo(String subFieldCount) {
		super(subFieldCount);
		// TODO Auto-generated constructor stub
	}
	
	public HIPAAComponentValidationInfo() {}

	public void prepareReport() {
		updateAllErrorSeverityCount();
		noOfComponentErrors = getNoOfAllErrors();
	}

	public boolean hasError() {
		if (getErrors().size() > 0) {
			return true;
		}
		return false;
	}
	
	@Override
	public int compareTo(HIPAAComponentValidationInfo o) {
		int id1 = 0;
		int id2 = 0;
		try {
			id1 = Integer.parseInt(this.getIdentifier());
			id2 = Integer.parseInt(o.getIdentifier());
		} catch (Exception e) {
			
		}
		return id1 < id2 ? -1 : id1 > id2 ? 1 : 0;
	}
}
