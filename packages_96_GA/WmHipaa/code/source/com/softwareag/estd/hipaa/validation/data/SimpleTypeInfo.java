package com.softwareag.estd.hipaa.validation.data;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class SimpleTypeInfo implements HIPAAInfo{

	private String restrictionBase;
	private int minLength;
	private int maxLength;
	
	private List<String> enumeration = new ArrayList<String>();



	public String getRestrictionBase() {
		return restrictionBase;
	}



	public void setRestrictionBase(String restrictionBase) {
		this.restrictionBase = restrictionBase;
	}



	public int getMinLength() {
		return minLength;
	}



	public void setMinLength(int minLength) {
		this.minLength = minLength;
	}



	public int getMaxLength() {
		return maxLength;
	}



	public void setMaxLength(int maxLength) {
		this.maxLength = maxLength;
	}



	public List<String> getEnumeration() {
		return enumeration;
	}

	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if(!"xs:simpleType".equals(nodeName)) {
			throw new HipaaException("Expecting nodes with node name as xs:simpleType but found node with name " + nodeName);
		}
		NodeList childNodes = node.getChildNodes();
		for (int i = 0; i < childNodes.getLength(); i++) {
			
			Node child = childNodes.item(i);
			String childName = child.getNodeName();
			if("xs:restriction".equals(childName)) {
				NamedNodeMap atttriMap = child.getAttributes();
				Node baseItem = atttriMap.getNamedItem("base");
				if(baseItem!=null) {
					setRestrictionBase(baseItem.getNodeValue());
				}
				
				NodeList restrictionChilds = child.getChildNodes();
				for (int j = 0; j < restrictionChilds.getLength(); j++) {
					Node restrictionChild = restrictionChilds.item(j);
					if("xs:minLength".equals(restrictionChild.getNodeName())) {
						setMinLength(Integer.parseInt(restrictionChild.getAttributes().getNamedItem("value").getNodeValue()));
					}
					
					if("xs:maxLength".equals(restrictionChild.getNodeName())){
						setMaxLength(Integer.parseInt(restrictionChild.getAttributes().getNamedItem("value").getNodeValue()));
					}
					if("xs:enumeration".equals(restrictionChild.getNodeName())) {
						enumeration.add(restrictionChild.getAttributes().getNamedItem("value").getNodeValue());
					}
				}
			}
		}
	}

}
