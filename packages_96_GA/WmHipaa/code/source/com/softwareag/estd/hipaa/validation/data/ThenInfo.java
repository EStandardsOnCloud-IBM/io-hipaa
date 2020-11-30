package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;

public class ThenInfo implements HIPAAInfo {
	
	private String key;
	private String value;
	

	public String getKey() {
		return key;
	}


	public void setKey(String key) {
		this.key = key;
	}


	public String getValue() {
		return value;
	}


	public void setValue(String value) {
		this.value = value;
	}


	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if(!"then".equals(nodeName)) {
			throw new HipaaException("Only nodes with node name then are supported " + HIPAAXMLUtils.nodeToString(node));
		}
		
		NamedNodeMap attributes = node.getAttributes();
		if(attributes.getLength()!=1) {
			throw new HipaaException("Only one attribute is supported for then condition" + HIPAAXMLUtils.nodeToString(node));
		}
		Node item = attributes.item(0);
		setKey(item.getNodeName());
		setValue(item.getNodeValue());

	}

}
