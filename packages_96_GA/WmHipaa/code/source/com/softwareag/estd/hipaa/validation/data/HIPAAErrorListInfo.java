package com.softwareag.estd.hipaa.validation.data;

import java.util.HashMap;
import java.util.Map;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAAErrorListInfo {

	Map<String, String> errorSnipLevelMap = new HashMap<>();
	private String xsdNode;

	public String getXsdNode() {
		return xsdNode;
	}

	public void setXsdNode(String xsdNode) {
		this.xsdNode = xsdNode;
	}

	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if (!"ErrorListInfo".equals(nodeName)) {
			throw new HipaaException("Expecting only ErrorListInfo types of node but got  " + nodeName);
		}

		setXsdNode(HIPAAXMLUtils.nodeToString(node));
		NodeList codeSourceChilds = node.getChildNodes();
		for (int j = 0; j < codeSourceChilds.getLength(); j++) {
			Node child = codeSourceChilds.item(j);
			if ("if".equals(child.getNodeName())) {
				NamedNodeMap ifAttMap = child.getAttributes();
				errorSnipLevelMap.put(ifAttMap.getNamedItem("Error").getNodeValue(), ifAttMap.getNamedItem("SNIPLevel")
				        .getNodeValue());
			}
		}

	}

	public String getSnipLevel(String errorCode) {
		return errorSnipLevelMap.get(errorCode);
	}

}
