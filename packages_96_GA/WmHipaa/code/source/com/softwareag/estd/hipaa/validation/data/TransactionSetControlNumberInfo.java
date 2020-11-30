package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class TransactionSetControlNumberInfo implements HIPAAInfo {

	String order = "Incremental";
	String validationLevel = "Group";

	@Override
	public void populateInfoFromXMLNode(Node node) {

		String nodeName = node.getNodeName();
		if (!"TransactionSetControlNumberInfo".equals(nodeName)) {
			throw new HipaaException(
					"Expecting only TransactionSetControlNumberInfo types of node but got  " + nodeName);
		}

		NamedNodeMap attributes = node.getAttributes();
		Node namedNode = attributes.getNamedItem("Order");
		if (namedNode != null) {
			order = namedNode.getNodeValue();
		}

		namedNode = attributes.getNamedItem("UniquenessLevel");
		if (namedNode != null) {
			validationLevel = namedNode.getNodeValue();
		}
	}

	public String getOrder() {
		return order;
	}

	public String getValidationLevel() {
		return validationLevel;
	}
}
