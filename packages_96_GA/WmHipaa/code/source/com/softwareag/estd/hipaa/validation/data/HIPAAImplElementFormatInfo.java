package com.softwareag.estd.hipaa.validation.data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAAImplElementFormatInfo implements HIPAAInfo {

	private String nonNegative;
	private String format;
	private String maxDecimalLen;
	private List<String> validCodeList =  new ArrayList<String>(); 
	
	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
	    if (!"ElementFormatInfo".equals(nodeName)) {
	      throw new HipaaException("Only HIPAA info nodes of ElementFormatInfo are allowed");
	    }

	    NamedNodeMap attributesMap = node.getAttributes();
	    Node namedItem = attributesMap.getNamedItem("NonNegative");
	    if (namedItem != null) {
	      setNonNegative(namedItem.getNodeValue());
	    }
	    
	    namedItem = attributesMap.getNamedItem("MaxDecimalLen");
	    if (namedItem != null) {
	      setMaxDecimalLen(namedItem.getNodeValue());
	    }
	    
	    namedItem = attributesMap.getNamedItem("CodeList");
	    if (namedItem != null) {
	    	String[] codeList = namedItem.getNodeValue().split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
	      	validCodeList.addAll(Arrays.asList(codeList));
	    }
	    
	    namedItem = attributesMap.getNamedItem("Format");
	    if (namedItem != null) {
	    	setFormat(namedItem.getNodeValue());
	    }
	}

	public String getNonNegative() {
		return nonNegative;
	}

	public void setNonNegative(String nonNegative) {
		this.nonNegative = nonNegative;
	}

	public String getMaxDecimalLen() {
		return maxDecimalLen;
	}

	public void setMaxDecimalLen(String maxDecimalLen) {
		this.maxDecimalLen = maxDecimalLen;
	}

	public List<String> getValidCodeList() {
		return validCodeList;
	}

	public void setValidCodeList(List<String> validCodeList) {
		this.validCodeList = validCodeList;
	}

	public String getFormat() {
		return format;
	}

	public void setFormat(String format) {
		this.format = format;
	}
}
