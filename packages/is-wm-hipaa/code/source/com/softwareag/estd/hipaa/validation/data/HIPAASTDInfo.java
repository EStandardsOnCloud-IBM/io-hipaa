package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAASTDInfo implements HIPAAInfo {

  private String name;

  private String number;

  private String dataType;

  private Integer maximumLength;

	private String startsWith;

  public String getName() {
    return name;
  }

  public void setName(String infoName) {
    this.name = infoName;
  }

  public String getNumber() {
    return number;
  }

  public void setNumber(String number) {
    this.number = number;
  }

  public String getDataType() {
    return dataType;
  }

  public void setDataType(String dataType) {
    this.dataType = dataType;
  }

  public Integer getMaximumLength() {
    return maximumLength;
  }

  public void setMaximumLength(Integer maximumLength) {
    this.maximumLength = maximumLength;
  }

	public String getStartsWith() {
		return startsWith;
	}

	public void setStartsWith(String startsWith) {
		this.startsWith = startsWith;
	}

	@Override
  public void populateInfoFromXMLNode(Node node) {
    String nodeName = node.getNodeName();
    if (!"x12:STD_Info".equals(nodeName)) {
      throw new HipaaException("Only HIPAA info nodes of x12:STD_Info are allowed");
    }

    NamedNodeMap attributesMap = node.getAttributes();
    Node namedItem = attributesMap.getNamedItem("Name");
    if (namedItem == null) {
      throw new HipaaException("attribute with Name is mandatory for STDinfo rule");
    }

    setName(namedItem.getNodeValue());

    Node numberItem = attributesMap.getNamedItem("Number");
    if (numberItem == null) {
      throw new HipaaException("attribute with Number is manddatory for STDinfo rule");
    }
    setNumber(numberItem.getNodeValue());

    Node dataItem = attributesMap.getNamedItem("DataType");

    if (null != dataItem) {
      setDataType(dataItem.getNodeValue());
    }

    Node lengthItem = attributesMap.getNamedItem("MaximumLength");
    if (lengthItem != null) {
      String nodeValue = lengthItem.getNodeValue();
      try {
        maximumLength = Integer.parseInt(nodeValue);
      } catch (NumberFormatException e) {
        throw new HipaaException("Maximum length value[" + nodeValue + "] of xsd node [" + nodeName
            + "] is not an integer.");
      }
    }

		Node startsWithItem = attributesMap.getNamedItem("StartsWith");

		if (null != startsWithItem) {
			setStartsWith(startsWithItem.getNodeValue());
		}

  }

}
