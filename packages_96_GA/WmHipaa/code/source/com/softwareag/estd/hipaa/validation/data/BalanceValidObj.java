package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.Node;

/**
 * BalanceValidObj object will be used to store snip level 3 information from the message schema
 * 
 * @author krna
 */
public class BalanceValidObj {
	private String uniqueId;
	private String formula;
	private String segmentInfo;
	private String identifiedBy;

	public BalanceValidObj(String segmentInfo, Node uniqIdItemNode, Node formulaItem, Node identifiedByItem) {
		this.segmentInfo = segmentInfo;
		if (uniqIdItemNode != null) {
			this.uniqueId = uniqIdItemNode.getNodeValue();
		}
		if (formulaItem != null) {
			this.formula = formulaItem.getNodeValue();
		}
		if (identifiedByItem != null) {
			this.identifiedBy = identifiedByItem.getNodeValue();
		}
	}

	public String getUniqueId() {
		return uniqueId;
	}

	public String getFormula() {
		return formula;
	}

	public String getSegmentInfo() {
		return segmentInfo;
	}

	public String getIdentifiedBy() {
		return identifiedBy;
	}
}
