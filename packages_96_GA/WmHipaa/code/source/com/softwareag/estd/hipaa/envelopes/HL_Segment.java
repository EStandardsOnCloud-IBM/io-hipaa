package com.softwareag.estd.hipaa.envelopes;

import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaSegment;


public class HL_Segment extends HipaaSegment {

	private String segmentData;
	private String hierarchIdNb ;
	private String parentId;
	private String hierarchLevelCode;
	private String hierarchChildCode;
	private HipaaMessageDelimiters delimiters;

	public HL_Segment(String segmentData, String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentData,segmentName, delimiters);
		this.segmentData = segmentData;
		this.delimiters = delimiters;
	}

	public String getHierarchIdNb() {
		return hierarchIdNb;
	}

	public void setHierarchIdNb(String hierarchIdNb) {
		this.hierarchIdNb = hierarchIdNb;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getHierarchLevelCode() {
		return hierarchLevelCode;
	}

	public void setHierarchLevelCode(String hierarchLevelCode) {
		this.hierarchLevelCode = hierarchLevelCode;
	}

	public String getHierarchChildCode() {
		return hierarchChildCode;
	}

	public void setHierarchChildCode(String hierarchChildCode) {
		this.hierarchChildCode = hierarchChildCode;
	}

	public void initialize() {
		String[] hlSegmentFields = getFields(delimiters.getDataElementDelimiter());
		for (int i=1;i<hlSegmentFields.length;i++) {
			switch(i){
			case 1:
				setHierarchIdNb(hlSegmentFields[i]);
				break;
			case 2:	
				setParentId(hlSegmentFields[i]);
				break;
			case 3:
				setHierarchLevelCode(hlSegmentFields[i]);
				break;
			case 4:
					setHierarchChildCode(String.valueOf(hlSegmentFields[i].charAt(0)));
				break;
			}
		}
	}
}
