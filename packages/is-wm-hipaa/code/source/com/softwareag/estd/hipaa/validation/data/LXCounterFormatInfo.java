package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.exception.HipaaException;

public class LXCounterFormatInfo implements HIPAAInfo{
	
	String counterFormat = HIPAAConstants.LX_LINE_COUNTER_FORMAT_INCREMENTAL;
	String counterResetSegment = null;

	@Override
	public void populateInfoFromXMLNode(Node node) {

		String nodeName = node.getNodeName();
		if (!"LXCounterFormatInfo".equals(nodeName)) {
			throw new HipaaException(
					"Expecting only LXCounterFormatInfo types of node but got  " + nodeName);
		}

		NamedNodeMap attributes = node.getAttributes();
		Node namedNode = attributes.getNamedItem("CounterFormat");
		if (namedNode != null) {
			counterFormat = namedNode.getNodeValue();
		}

		namedNode = attributes.getNamedItem("CounterResetSegment");
		if (namedNode != null) {
			counterResetSegment = namedNode.getNodeValue();
		}
	}

	public String getCounterFormat() {
		return counterFormat;
	}
	public String getCounterResetSegment() {
		return counterResetSegment;
	}
}
