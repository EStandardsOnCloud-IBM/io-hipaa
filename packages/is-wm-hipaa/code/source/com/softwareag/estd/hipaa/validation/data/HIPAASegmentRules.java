package com.softwareag.estd.hipaa.validation.data;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAASegmentRules implements HIPAAInfo {
	
	private List<HIPAARuleInfo> rules = new ArrayList<HIPAARuleInfo>();
	private List<FieldInfo> fieldInfoRules = new ArrayList<FieldInfo>();

	public List<FieldInfo> getFieldInfoRules() {
		return fieldInfoRules;
	}

	public List<HIPAARuleInfo> getRules() {
		return rules;
	}

	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if(!"SegmentRules".equals(nodeName)) {
			throw new HipaaException("Expecting only nodes of name SegmentRules but found node with name = " + nodeName);
		}
		
		NodeList ruleNodes = node.getChildNodes();
		for (int i = 0; i < ruleNodes.getLength(); i++) {
			Node ruleNode = ruleNodes.item(i);
			String ruleNodeName = ruleNode.getNodeName();
			if("RuleInfo".equals(ruleNodeName) ) {
				HIPAARuleInfo ruleInfo = new HIPAARuleInfo();
				ruleInfo.populateInfoFromXMLNode(ruleNode);
				rules.add(ruleInfo);
			}
			if ("FieldInfo".equals(ruleNodeName)) {
				FieldInfo fieldInfo = new FieldInfo();
				fieldInfo.populateInfoFromXMLNode(ruleNode);
				fieldInfoRules.add(fieldInfo);
			}
		}
		
	}

}
