package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAATR3Info implements HIPAAInfo {

  private String used;

  private Integer maximumLength;
  
  private String nonZero;

  public String getUsed() {
    return used;
  }

  public void setUsed(String used) {
    this.used = used;
  }

  public Integer getMaximumLength() {
    return maximumLength;
  }

  public void setMaximumLength(Integer maximumLength) {
    this.maximumLength = maximumLength;
  }

  @Override
  public void populateInfoFromXMLNode(Node node) {
    String nodeName = node.getNodeName();
    if (!"x12:TR3_Info".equals(nodeName)) {
      throw new HipaaException("Only HIPAA info nodes of x12:TR3_Info are allowed");
    }

    NamedNodeMap attributesMap = node.getAttributes();
    Node namedItem = attributesMap.getNamedItem("NonZero");
    if (namedItem != null) {
      setNonZero(namedItem.getNodeValue());
    }
    
    namedItem = attributesMap.getNamedItem("Used");
    if (namedItem != null) {
      setUsed(namedItem.getNodeValue());
    }

    namedItem = attributesMap.getNamedItem("MaximumLength");
    if (namedItem != null) {
      String length = namedItem.getNodeValue();
      try {
        maximumLength = Integer.parseInt(length);
      } catch (NumberFormatException e) {
        throw new HipaaException("The MaximumLength value[" + length + "] of xsd node[" + nodeName
            + "] is not an integer.");
      }
    }

  }

public String getNonZero() {
	return nonZero;
}

public void setNonZero(String nonZero) {
	this.nonZero = nonZero;
}

}
