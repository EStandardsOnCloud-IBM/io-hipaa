package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAASegmentQualifierInfo implements HIPAAInfo {
	
	String qualifierPosition;
	String qualifierList[];

	@Override
	public void populateInfoFromXMLNode(Node node) {
		
		String nodeName = node.getNodeName();
		if (!"SegmentQualifier".equals(nodeName)) {
			throw new HipaaException("Expecting only SegmentQulaifier types of node but got  " + nodeName);
		}

		NamedNodeMap attributes = node.getAttributes();
		Node namedNode = attributes.getNamedItem("QualifierFieldPosition");
		if (namedNode == null) {
			throw new HipaaException("qualifierFieldPosition must be present");
		}
		
		qualifierPosition =  namedNode.getNodeValue();
		namedNode = attributes.getNamedItem("SegmentQualiferList");
		
		if (namedNode != null) {
			qualifierList = namedNode.getNodeValue().split(",");
		}
	}

	public String getQualifierPosition() {
		return qualifierPosition;
	}

	public String[] getQualifierList() {
		return qualifierList;
	}

}
