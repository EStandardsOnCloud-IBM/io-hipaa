package com.softwareag.estd.hipaa.caching;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfoFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;

public class HIPAAXSDCacheManager {

	private HIPAAXSDCacheManager() {
		super();
	}

	static Map<String, HashMap<String, HIPAAXSDValidationInfo>> xsdValidationInfoMap = new HashMap<String, HashMap<String,HIPAAXSDValidationInfo>>();

	public static Map<String, HashMap<String, HIPAAXSDValidationInfo>> getXsdValidationInfoMap() {
		return xsdValidationInfoMap;
	}

	public static synchronized void loadValidationInfo(String xsdPath) throws HipaaException{
		HashMap<String, HIPAAXSDValidationInfo> validationMap = new HashMap<String, HIPAAXSDValidationInfo>();
		xsdValidationInfoMap.put(xsdPath, validationMap);
		Document xsdDocument;
		try {
			xsdDocument = getDocument(xsdPath);
		} catch (Exception e) {
			throw new HipaaException(e);
		}

		NodeList annotationNodes = xsdDocument.getElementsByTagName("xs:annotation");
		for (int i = 0; i < annotationNodes.getLength(); i++) {
			Node annotationNode = annotationNodes.item(i);
			Node elementNode = annotationNode.getParentNode();
			if(elementNode == null) {
				throw new HipaaException("Expecting a parent xs:element as parent node for app info" 
			+ HIPAAXMLUtils.nodeToString(annotationNode));
			}
			if(!"xs:element".equals(elementNode.getNodeName())) {
				continue;
			}
			
			Node namedItem = elementNode.getAttributes().getNamedItem("name");
			if(namedItem == null) {
				throw new HipaaException("Expecting a atttribute with name key for annotation info" + HIPAAXMLUtils.nodeToString(elementNode));
			}
			
			String xmlElementName = namedItem.getNodeValue();
			HIPAAXSDValidationInfo validationInfo = HIPAARuleInfoFactory.createValidationInfoFromNode(elementNode);
			if(isSimpleType(elementNode)) {
				
				// For three or more level elements segment check (RGHADPESTBL-3572).
				xmlElementName = getPathToRootElement(elementNode);
			} 
			validationMap.put(xmlElementName, validationInfo);
		}
		
		populateMAXAndMINOccurs(xsdDocument, validationMap);

	}
	
	private static String getPathToRootElement(Node element) {
		Node parentNode = element.getParentNode();
		int maxLoop= 0;
		int fieldSepartor = 0;
		NamedNodeMap attributes = element.getAttributes();
		String absolutePath = attributes.getNamedItem("name").getNodeValue();
		while(parentNode != null) {	
			if("xs:element".equals(parentNode.getNodeName())) {
				attributes = parentNode.getAttributes();
				absolutePath = attributes.getNamedItem("name").getNodeValue() + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + absolutePath;
				/*if (++fieldSepartor == 1) {
					return absolutePath;
				}*/
			}				
			parentNode = parentNode.getParentNode();
			if(maxLoop++>20) {
				throw new HipaaException("Cannot find parent for the element" + HIPAAXMLUtils.nodeToString(element));
			}
		}
		return absolutePath;
	}

	private static void populateMAXAndMINOccurs(Document xsdDocument, Map<String, HIPAAXSDValidationInfo> validationMap) {
		NodeList allElements = xsdDocument.getElementsByTagName("xs:element");
		for (int i = 0; i < allElements.getLength(); i++) {
			Node item = allElements.item(i);
			NamedNodeMap attributesMap = item.getAttributes();
			Node refItem = attributesMap.getNamedItem("ref");
			String elementName = null;
			if(refItem==null && isSimpleType(item)) {
				Node namedItem = attributesMap.getNamedItem("name");
				if(namedItem==null) {
					continue;
				}
				// For three or more level elements segment check (RGHADPESTBL-3572).
				elementName = getPathToRootElement(item);
				
			} else if(refItem!=null){
				elementName = refItem.getNodeValue();	
			} else {
				continue;
			}
			HIPAAXSDValidationInfo hipaaValidationInfo = validationMap.get(elementName);
			populateInfo(attributesMap, hipaaValidationInfo);
		}
	}
	
	
	private static void populateInfo(NamedNodeMap attributesMap, HIPAAXSDValidationInfo hipaaValidationInfo){
		Node minItem = attributesMap.getNamedItem("minOccurs");
		if(minItem!=null && minItem.getNodeValue()!=null) {
			hipaaValidationInfo.setMinOccurs(minItem.getNodeValue());
		}
		Node maxItem = attributesMap.getNamedItem("maxOccurs");
		if(maxItem!=null && maxItem.getNodeValue()!=null) {
			hipaaValidationInfo.setMaxOccurs(maxItem.getNodeValue());
		}
	}
	
	private static String getParentName(Node element) {
		Node parentNode = element.getParentNode();
		int maxLoop= 0;
		while(!"xs:element".equals(parentNode.getNodeName())) {			
			parentNode = parentNode.getParentNode();
			if(maxLoop++>20) {
				throw new HipaaException("Cannot find parent for the element" + HIPAAXMLUtils.nodeToString(element));
			}
		}
		NamedNodeMap attributes = parentNode.getAttributes();
		return attributes.getNamedItem("name").getNodeValue();
	}
	
	private static boolean isSimpleType(Node element) {
		NodeList childNodes = element.getChildNodes();
		for (int i = 0; i < childNodes.getLength(); i++) {
			Node item = childNodes.item(i);
			if("xs:simpleType".equals(item.getNodeName())) {
				return true;
			}
		}
		
		return false;
	}

	private static Document getDocument(String xsdPath)
			throws ParserConfigurationException, SAXException,
			IOException, HipaaApplicationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setIgnoringElementContentWhitespace(true);
		factory.setIgnoringComments(true);
		DocumentBuilder builder = factory.newDocumentBuilder();
		InputStream stream = null;
		Document xsdDocument = null;
		try {
			try {
				stream = HIPAAXMLUtils.readFileDataAsStream(xsdPath);
			} catch (Exception e) {
				throw new HipaaApplicationException(e);
			}
			xsdDocument = builder.parse(stream);
		}finally {
			if(stream!=null) {
				stream.close();
			}
		}
		return xsdDocument;
	}

	public static void main(String[] args) {
		loadValidationInfo("276-A1.xsd");
		//System.out.println(getXsdValidationInfoMap());
	}

}
