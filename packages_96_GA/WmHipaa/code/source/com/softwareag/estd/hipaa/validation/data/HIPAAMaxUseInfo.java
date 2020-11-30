package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAAMaxUseInfo implements HIPAAInfo {
	private String value;
	
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if(!"maxUse".equals(nodeName)) {
			throw new HipaaException("Only HIPAA info nodes of maxUse are allowed");
		}

		NamedNodeMap attributesMap = node.getAttributes();
		Node namedItem = attributesMap.getNamedItem("value");
		if(namedItem !=null) {
			setValue(namedItem.getNodeValue());
		}

	}

}
