package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

public class LoopLinkInfoElement {

	private String primEementLinkIdDataValue;
	private String uniqueLinkId;
	private String segmentData;
	private String[] allSegementValues;
	private String formula;

	public LoopLinkInfoElement(String uniqueLinkId, String primEementLinkIdDataValue, String segmentData, String formula) {
	    this.uniqueLinkId = uniqueLinkId;
	    this.primEementLinkIdDataValue = primEementLinkIdDataValue;
	    this.segmentData = segmentData;
		this.formula = formula;
    }

	public String getPrimEementLinkIdDataValue() {
		return primEementLinkIdDataValue;
	}

	public String getUniqueLinkId() {
		return uniqueLinkId;
	}

	public String getSegmentData() {
		return segmentData;
	}

	public String[] getAllSegementValues() {
		return allSegementValues;
	}

	public String getFormula() {
		return formula;
	}

}
