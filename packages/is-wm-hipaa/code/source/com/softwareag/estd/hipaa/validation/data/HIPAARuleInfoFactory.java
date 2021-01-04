package com.softwareag.estd.hipaa.validation.data;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;

public class HIPAARuleInfoFactory {
	
	private HIPAARuleInfoFactory() {
		super();
	}

	public static HIPAAXSDValidationInfo createValidationInfoFromNode(Node element) {
		
		String nodeName = element.getNodeName();
		if(!"xs:element".equals(nodeName)) {
			throw new HipaaException("Expecting only node with name xs:element but found node with name = " + nodeName);
		}
		HIPAAXSDValidationInfo validationInfo = new HIPAAXSDValidationInfo();
		validationInfo.setSchemaNode(HIPAAXMLUtils.nodeToString(element));
		//check the element name attribute and set it as the node name
		if (element.getAttributes() != null	&& element.getAttributes().getLength() > 0) {
			Node elementNameAttrib = element.getAttributes().getNamedItem("name");
			if (elementNameAttrib != null) {
				validationInfo.setElementName(elementNameAttrib.getNodeValue());
			}
		}
		NodeList childNodes = element.getChildNodes();
		for (int i = 0; i < childNodes.getLength(); i++) {
			Node child = childNodes.item(i);
			if("xs:annotation".equals(child.getNodeName())) {
				NodeList annotationChilds = child.getChildNodes();
				for (int j = 0; j < annotationChilds.getLength(); j++) {
					Node annoChild = annotationChilds.item(j);
					if("xs:appinfo".equals(annoChild.getNodeName())) {
						populateAppInfo(validationInfo,annoChild);
					}
				}
			}
			
			if("xs:simpleType".equals(child.getNodeName())) {
				SimpleTypeInfo simpleTypeInfo = new SimpleTypeInfo();
				simpleTypeInfo.populateInfoFromXMLNode(child);
				validationInfo.setSimpleTypeInfo(simpleTypeInfo);
			}
		}
		
		
		return   validationInfo;
	}

	private static void populateAppInfo(HIPAAXSDValidationInfo validationInfo,Node appInfo) {
		NodeList children = appInfo.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node child = children.item(i);
			String childName = child.getNodeName();
			if("SegmentRules".equals(childName)) {
				HIPAASegmentRules rules = new HIPAASegmentRules();
				rules.populateInfoFromXMLNode(child);
				validationInfo.setSegmentRules(rules);				
			}
			
			if("x12:STD_Info".equals(childName)) {
				HIPAASTDInfo stdInfo = new HIPAASTDInfo();
				stdInfo.populateInfoFromXMLNode(child);
				validationInfo.setStdInfo(stdInfo);
			}
			
			if("RuleInfo".equals(childName)) {
				HIPAARuleInfo ruleInfo = new HIPAARuleInfo();
				ruleInfo.populateInfoFromXMLNode(child);
				validationInfo.setRuleInfo(ruleInfo);
			}
			
			if("x12:TR3_Info".equals(childName)) {
				HIPAATR3Info hipaatr3Info = new HIPAATR3Info();
				hipaatr3Info.populateInfoFromXMLNode(child);
				validationInfo.setHipaatr3Info(hipaatr3Info);
			}
			if("maxUse".equals(childName)) {
				HIPAAMaxUseInfo hipaaMaxUseInfo = new HIPAAMaxUseInfo();
				hipaaMaxUseInfo.populateInfoFromXMLNode(child);
				validationInfo.setHipaaMaxUseInfo(hipaaMaxUseInfo);
			}

			if ("ErrorListInfo".equals(childName)) {
				HIPAAErrorListInfo hipaaErrorListInfo = new HIPAAErrorListInfo();
				hipaaErrorListInfo.populateInfoFromXMLNode(child);
				validationInfo.setHipaaErrorListInfo(hipaaErrorListInfo);
			}
			
			if ("BalValid_Info_List".equals(childName)) {
				HIPAABalanceValidationInfo hipaaBalValidInfo = new HIPAABalanceValidationInfo();
				hipaaBalValidInfo.populateInfoFromXMLNode(child);
				validationInfo.setHipaaBalanceValidationInfo(hipaaBalValidInfo);
			}
			
			if ("SegmentQualifier".equals(childName)) {
				HIPAASegmentQualifierInfo hipaaSegmentQualifierInfo = new HIPAASegmentQualifierInfo();
				hipaaSegmentQualifierInfo.populateInfoFromXMLNode(child);
				validationInfo.setHipaaSegmentQualifierInfo(hipaaSegmentQualifierInfo);
			}
			
			// WMH-304: Creating transaction set control number info object
			// and populating its information.
			if ("TransactionSetControlNumberInfo".equals(childName)) {
				TransactionSetControlNumberInfo transactionSetCtrlInfo = new TransactionSetControlNumberInfo();
				transactionSetCtrlInfo.populateInfoFromXMLNode(child);
				validationInfo.setTxnSetCtrlNumInfo(transactionSetCtrlInfo);
			}
			
			if ("ElementFormatInfo".equals(childName)) {
				HIPAAImplElementFormatInfo implElementFormatInfo = new HIPAAImplElementFormatInfo();
				implElementFormatInfo.populateInfoFromXMLNode(child);
				validationInfo.setHipaaImplElementFormatInfo(implElementFormatInfo);
			}
			
			// WMH-541: Issue 8 Add LX line counter information.
			if ("LXCounterFormatInfo".equals(childName)) {
				LXCounterFormatInfo lxCounterFormatInfo = new LXCounterFormatInfo();
				lxCounterFormatInfo.populateInfoFromXMLNode(child);
				validationInfo.setLXCounterFormatInfo(lxCounterFormatInfo);
			}
		}
	}
 }
