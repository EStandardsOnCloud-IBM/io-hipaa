package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class FieldInfo extends HIPAARuleInfo {
	
	private String category;
	private String SNIPLevel;
	private String fieldPos;
	private String value;
	private String minOccur;
	private String maxOccur;

	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if(!"FieldInfo".equals(nodeName)) {
			throw new HipaaException("Expecting only FieldInfo types of node but got  "  + nodeName);
		}
		
		//setXsdNode(HIPAAXMLUtils.nodeToString(node));
		NamedNodeMap attriMap = node.getAttributes();
		Node namedItem = attriMap.getNamedItem("SNIPLevel");
		if(namedItem!=null) {
			setSNIPLevel(namedItem.getNodeValue());
		}

		Node cat = attriMap.getNamedItem("Category");
		if(cat != null) {
			setCategory(cat.getNodeValue());
		}
		
		Node fieldPos = attriMap.getNamedItem("FieldPos");
		if(fieldPos!=null) {
			setFieldPos(fieldPos.getNodeValue());
		}
		
		Node value = attriMap.getNamedItem("Value");
		if(value!=null) {
			setValue(value.getNodeValue());
		}

		Node minOccur = attriMap.getNamedItem("MinOccur");
		if (minOccur != null) {
			setMinOccur(minOccur.getNodeValue());
		}
		
		Node maxOccur = attriMap.getNamedItem("MaxOccur");
		if (maxOccur != null) {
			setMaxOccur(maxOccur.getNodeValue());
		}
	}


	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSNIPLevel() {
		return SNIPLevel;
	}

	public void setSNIPLevel(String sNIPLevel) {
		SNIPLevel = sNIPLevel;
	}

	public String getFieldPos() {
		return fieldPos;
	}

	public void setFieldPos(String fieldPos) {
		this.fieldPos = fieldPos;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getMinOccur() {
		return minOccur;
	}

	public void setMinOccur(String minOccur) {
		this.minOccur = minOccur;
	}


	public String getMaxOccur() {
		return maxOccur;
	}


	public void setMaxOccur(String maxOccur) {
		this.maxOccur = maxOccur;
	}
}
