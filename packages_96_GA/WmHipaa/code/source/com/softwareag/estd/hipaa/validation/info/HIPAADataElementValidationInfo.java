/**
 * This class represents the Segment object, this can be used by Error module,Parser and Validator frameworks.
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

@XmlAccessorType(XmlAccessType.FIELD)
public class HIPAADataElementValidationInfo extends HIPAAValidationInfo implements Comparable<HIPAADataElementValidationInfo>{

	public HIPAADataElementValidationInfo() {
	}
	
	@XmlAttribute(name = "Identifer", required = true)
	private String iindetifier = super.getIdentifier();
	
	/**
	 * returns the Interchange identifier of the segment
	 * @return
	 */
	public String getIdentifier() {
		return this.iindetifier;
	}
	
	public void setIindetifier(String iindetifier) {
		super.setIindetifier(iindetifier);
		this.iindetifier = iindetifier;
	}
	
	@XmlAttribute(name = "DataElementErrors", required = true)
	private int dataElemetErrors;
	
	public int getDataElemetErrors() {
		return dataElemetErrors;
	}

	@XmlElements({
        @XmlElement(name = "Component", required = true, type = HIPAAComponentValidationInfo.class),
     })	
	List<HIPAAComponentValidationInfo> componentInfoList = new LinkedList<HIPAAComponentValidationInfo>();
	
	private transient int noOfInvalidDataElelementErrors;
	
	public int getNoOfInvalidDataElelementErrors() {
		return noOfInvalidDataElelementErrors;
	}
	// lets have the component count from the segment level.
	public HIPAADataElementValidationInfo(String fieldCount) {
		super(fieldCount);
	}
	

	public void addComponentInfo(HIPAAComponentValidationInfo info) {
		componentInfoList.add(info);
	}
	
	public List<HIPAAComponentValidationInfo> getComponentInfoList() {
		return componentInfoList;
	}
	
	public void prepareReport() {
		LinkedList<HIPAAComponentValidationInfo> infoList = new LinkedList<HIPAAComponentValidationInfo>(); 
		List<HIPAAComponentValidationInfo> componentInfoList2 = getComponentInfoList();
		for (HIPAAComponentValidationInfo comValidationInfo : componentInfoList2) {
			comValidationInfo.prepareReport();
			if (comValidationInfo.getNoOfAllErrors() > 0) {
				infoList.add(comValidationInfo);
				updateAllErrorSeverityCount(comValidationInfo);
			}
		}
		updateAllErrorSeverityCount();
		dataElemetErrors = getNoOfAllErrors();
		componentInfoList = infoList;
	}

	public boolean hasError() {
		if (getErrors().size() > 0) {
			return true;
		}
		List<HIPAAComponentValidationInfo> componentInfoList2 = getComponentInfoList();
		for (HIPAAComponentValidationInfo comValidationInfo : componentInfoList2) {
			if (comValidationInfo.hasError()) {
				return true;
			}
		}
		return false;
	}
	
	@Override
	public int compareTo(HIPAADataElementValidationInfo o) {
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
