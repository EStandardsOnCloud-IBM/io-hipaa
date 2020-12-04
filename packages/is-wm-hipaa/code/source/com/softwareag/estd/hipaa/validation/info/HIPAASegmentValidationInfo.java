/**
 * This class represents the Segment object, this can be used by Error module,Parser and Validator frameworks.
 * @author rago
 */
package com.softwareag.estd.hipaa.validation.info;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElements;

@XmlAccessorType(XmlAccessType.FIELD)
public class HIPAASegmentValidationInfo extends HIPAAValidationInfo implements Comparable<HIPAASegmentValidationInfo> {

	@XmlAttribute(name = "SegmentErrors", required = true)
	private int noOfSegmentErrors;
	
	@XmlAttribute(name = "Identifer", required = true)
	private String iindetifier = super.getIdentifier();
	
	/**
	 * returns the Interchange identifier of the segment
	 * @return
	 */
	public String getIdentifier() {
		return this.iindetifier;
	}
	
	private String segmentName;
	private String loopId;
	
	
	public int getNoOfSegmentErrors() {
		return noOfSegmentErrors;
	}


	public String getLoopId() {
		return loopId;
	}

	public void setLoopId(String loopId) {
		this.loopId = loopId;
	}

	public String getSegmentName() {
		return segmentName;
	}

	public void setSegmentName(String segmentName) {
		this.segmentName = segmentName;
	}
	

	@XmlElements({
        @XmlElement(name = "DataElement", required = true, type = HIPAADataElementValidationInfo.class),
     })	
    List<HIPAADataElementValidationInfo> dataElementInfoList = new LinkedList<HIPAADataElementValidationInfo>();
	
	// lets have the segment count from the transaction level.
	public HIPAASegmentValidationInfo(String segmentCount) {
		super(segmentCount);
		// TODO Auto-generated constructor stub
	}

	public void addDataElementInfo(HIPAADataElementValidationInfo info) {
		dataElementInfoList.add(info);
	}

	public List<HIPAADataElementValidationInfo> getDataElementInfoList() {
		return dataElementInfoList;
	}

	
	public HIPAASegmentValidationInfo(){}
	
	public void prepareReport() {
		noOfSegmentErrors = 0;
		LinkedList<HIPAADataElementValidationInfo> infoList = new LinkedList<HIPAADataElementValidationInfo>(); 
		List<HIPAADataElementValidationInfo> componentInfoList2 = getDataElementInfoList();
		for (HIPAADataElementValidationInfo comValidationInfo : componentInfoList2) {
			comValidationInfo.prepareReport();
			if (comValidationInfo.getNoOfAllErrors() > 0) {
				infoList.add(comValidationInfo);
				updateAllErrorSeverityCount(comValidationInfo);
			}
		}
		updateAllErrorSeverityCount();
		noOfSegmentErrors = getNoOfAllErrors();
		dataElementInfoList = infoList;		
	}

	public boolean hasError() {
		if (getErrors().size() > 0) {
			return true;
		}
		List<HIPAADataElementValidationInfo> componentInfoList2 = getDataElementInfoList();
		for (HIPAADataElementValidationInfo comValidationInfo : componentInfoList2) {
			if (comValidationInfo.hasError()) {
				return true;
			}
		}
		return false;
	}


	@Override
	public int compareTo(HIPAASegmentValidationInfo o) {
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
