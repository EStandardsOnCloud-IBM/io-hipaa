package com.softwareag.estd.hipaa.validation.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAARuleInfo implements HIPAAInfo {

	private String SNIPLevel;
	private String category;
	private String syntax;
	private String dateFormat;
	private String timeFormat;
	private String formula;
	private ConditionInfo conditionInfo;
	private String xsdNode;


	private Map<String, String> syntaxFieldMap = new HashMap<String, String>();
	private Map<String, String> codeSourceListMap = new HashMap<String, String>();
	private Map<String, String> idNumberFormatListMap = new HashMap<String, String>();
	private List<String> codeList =  new ArrayList<String>();
	private Map<String, String> elementDataFormatMap = new HashMap<String, String>();


	public String getSNIPLevel() {
		return SNIPLevel;
	}
	public void setSNIPLevel(String sNIPLevel) {
		SNIPLevel = sNIPLevel;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getSyntax() {
		return syntax;
	}
	public void setSyntax(String syntax) {
		this.syntax = syntax;
	}
	
	public String getDateFormat() {
		return dateFormat;
	}
	public void setDateFormat(String dateFormat) {
		this.dateFormat = dateFormat;
	}
	public Map<String, String> getSyntaxFieldMap() {
		return syntaxFieldMap;
	}

	public String getTimeFormat() {
		return timeFormat;
	}
	public void setTimeFormat(String timeFormat) {
		this.timeFormat = timeFormat;
	}
	public Map<String, String> getCodeSourceListMap() {
		return codeSourceListMap;
	}
	public void setCodeList(List<String> codeList) {
		this.codeList = codeList;
	}

	public List<String> getCodeList() {
		return codeList;
	}
	
	public Map<String, String> getIdNumberFormatListMap() {
		return idNumberFormatListMap;
	}
	public ConditionInfo getConditionInfo() {
		return conditionInfo;
	}
	public void setConditionInfo(ConditionInfo conditionInfo) {
		this.conditionInfo = conditionInfo;
	}
	
	public String getXsdNode() {
		return xsdNode;
	}
	public void setXsdNode(String xsdNode) {
		this.xsdNode = xsdNode;
	}
	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if(!"RuleInfo".equals(nodeName)) {
			throw new HipaaException("Expecting only RuleInfo types of node but got  "  + nodeName);
		}
		
		setXsdNode(HIPAAXMLUtils.nodeToString(node));
		NamedNodeMap attriMap = node.getAttributes();
		Node namedItem = attriMap.getNamedItem("SNIPLevel");
		if(namedItem!=null) {
			setSNIPLevel(namedItem.getNodeValue());
		}

		Node cat = attriMap.getNamedItem("Category");
		if(cat != null) {
			setCategory(cat.getNodeValue());
		}
		
		

		Node syn = attriMap.getNamedItem("Syntax");
		if(syn!=null) {
			setSyntax(syn.getNodeValue());
		}
		
		if(!HipaaStringUtils.isEmpty(getSyntax()) && getCategory().toCharArray()[0] != getSyntax().toCharArray()[0] && 
				getCategory().toCharArray()[0] != getSyntax().toCharArray()[0]) {
				throw new HipaaException("Rule configuration is incorrect starting letter of category should match the starting of the syntax. "
						+ "for syntax = " + getSyntax() + " for category " + getCategory());
		}
		
		Node date = attriMap.getNamedItem("DateFormat");
		if(date!=null) {
			setDateFormat(date.getNodeValue());
		}
		
		Node time = attriMap.getNamedItem("TimeFormat");
		if(time!=null) {
			setTimeFormat(time.getNodeValue());
		}

		Node codeSource = attriMap.getNamedItem("CodeSource");
		if(codeSource!=null) {
			String codeSources = codeSource.getNodeValue();
			String[] codesourceList = codeSources.split(",");
			for (int i = 0; i < codesourceList.length; i++) {
				codeList.add(codesourceList[i]);
			}
		}
		Node formula = attriMap.getNamedItem("Formula");
		if (formula != null) {
			setFormula(formula.getNodeValue());
		}
		
		NodeList childNodes = node.getChildNodes();
		for (int i = 0; i < childNodes.getLength(); i++) {
			Node childNode = childNodes.item(i);
			if(childNode.getNodeName().equals(getSyntax())) {
				NamedNodeMap syntaxAtrriMap = childNode.getAttributes();
				for (int j = 0; j < syntaxAtrriMap.getLength(); j++) {
					Node item = syntaxAtrriMap.item(j);
					syntaxFieldMap.put(item.getNodeName(), item.getNodeValue());
				}
			}
			
			
			if("CodeSourceList".equals(childNode.getNodeName())) { 
				NodeList codeSourceChilds = childNode.getChildNodes();
				for (int j = 0; j < codeSourceChilds.getLength(); j++) {
					Node child = codeSourceChilds.item(j);
					if("if".equals(child.getNodeName())) {
						NamedNodeMap ifAttMap = child.getAttributes();
							codeSourceListMap.put(ifAttMap.getNamedItem("value").getNodeValue(), ifAttMap.getNamedItem("codeSource").getNodeValue());
					}
				}
			}
			
			if("IdNumberFormatList".equals(childNode.getNodeName())) { 
				NodeList codeSourceChilds = childNode.getChildNodes();
				for (int j = 0; j < codeSourceChilds.getLength(); j++) {
					Node child = codeSourceChilds.item(j);
					if("if".equals(child.getNodeName())) {
						NamedNodeMap ifAttMap = child.getAttributes();
						idNumberFormatListMap.put(ifAttMap.getNamedItem("value").getNodeValue(), ifAttMap.getNamedItem("IdNumberFormat").getNodeValue());
					}
				}
			}
			
			if("ElementFormatInfo".equals(childNode.getNodeName())) { 
				NodeList elementFormatInfo = childNode.getChildNodes();
				for (int j = 0; j < elementFormatInfo.getLength(); j++) {
					Node child = elementFormatInfo.item(j);
					if("if".equals(child.getNodeName())) {
						NamedNodeMap ifAttMap = child.getAttributes();
						elementDataFormatMap.put(ifAttMap.getNamedItem("value").getNodeValue(), ifAttMap.getNamedItem("format").getNodeValue());
					}
				}
			}
			
			if("condition".equals(childNode.getNodeName())) {
				ConditionInfo conditionInfo2 = new ConditionInfo();
				conditionInfo2.populateInfoFromXMLNode(childNode);
				setConditionInfo(conditionInfo2);
			}
		}
		
		if(!HipaaStringUtils.isEmpty(getSyntax()) && syntaxFieldMap.isEmpty()) {
			throw new HipaaException("Syntax details is mandatory for rule info " + getXsdNode());
		}


	}
	public String getFormula() {
		return formula;
	}
	public void setFormula(String formula) {
		this.formula = formula;
	}
	public Map<String, String> getElementDataFormatMap() {
		return elementDataFormatMap;
	}
	public void setElementDataFormatMap(Map<String, String> elementDataFormatMap) {
		this.elementDataFormatMap = elementDataFormatMap;
	}
}
