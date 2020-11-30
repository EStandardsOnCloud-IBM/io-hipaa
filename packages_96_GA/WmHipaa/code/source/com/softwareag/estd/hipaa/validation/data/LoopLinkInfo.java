package com.softwareag.estd.hipaa.validation.data;

import com.softwareag.estd.hipaa.common.HIPAAConstants;


public class LoopLinkInfo {
	String secondaryLinkId;
	String uniqId;
	String secondaryLoopId;
	String secondarySegmentId;
	String secondaryElementId;
	String primaryLoopId;
	String primarySegmentName;
	String primaryElementName;
	String primaryElementNameValue;
	private String formula;

	public LoopLinkInfo(String primaryLinkValue, String secondaryLinkValue, String uniqId, String formula) {
		this.secondaryLinkId = secondaryLinkValue;
		this.uniqId = uniqId;
		this.formula = formula;
		String primaryLinks[] = primaryLinkValue.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
		String secondaryLinks[] = secondaryLinkValue.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
		switch (primaryLinks.length) {
			case 1:
				this.primaryLoopId = primaryLinks[0];
				break;
			case 2:
				this.primaryLoopId = primaryLinks[0];
				this.primarySegmentName = primaryLinks[1];
				break;
			case 3:
				this.primaryLoopId = primaryLinks[0];
				this.primarySegmentName = primaryLinks[1];
				this.primaryElementName = primaryLinks[2];
				break;
		}
		switch (secondaryLinks.length) {
			case 1:
				this.secondaryLoopId = secondaryLinks[0];
				break;
			case 2:
				this.secondaryLoopId = secondaryLinks[0];
				this.secondarySegmentId = secondaryLinks[1];
				break;
			case 3:
				this.secondaryLoopId = secondaryLinks[0];
				this.secondarySegmentId = secondaryLinks[1];
				this.secondaryElementId = secondaryLinks[2];
				break;
		}

	}

	public String getSecondaryLoopId() {
		return secondaryLoopId;
	}

	public String getSecondarySegmentId() {
		return secondarySegmentId;
	}

	public String getSecondaryElementId() {
		return secondaryElementId;
	}

	public String getPrimaryLoopId() {
		return primaryLoopId;
	}

	public String getPrimarySegmentName() {
		return primarySegmentName;
	}

	public String getPrimaryElementName() {
		return primaryElementName;
	}

	public String getUniqId() {
		return uniqId;
	}

	public String getFormula() {
		return formula;
	}

	public void setPrimaryElementNameValue(String primaryElementNameValue) {
		this.primaryElementNameValue = primaryElementNameValue;
	}

	public String getSecondaryLinkId() {
		return secondaryLinkId;
	}
}
