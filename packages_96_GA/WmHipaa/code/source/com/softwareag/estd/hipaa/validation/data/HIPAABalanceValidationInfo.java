package com.softwareag.estd.hipaa.validation.data;

import java.util.HashMap;
import java.util.LinkedHashMap;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;

public class HIPAABalanceValidationInfo implements HIPAAInfo {

	private HashMap<String, BalanceValidObj> segmentInfoItemMap = new HashMap<>();
	private HashMap<String, LoopLinkInfo> loopLinkInfoItemMap = new LinkedHashMap<>();

	// To handle loop related balance validation link information
	public HashMap<String, LoopLinkInfo> getLoopLinkInfoItemMap() {
		return loopLinkInfoItemMap;
	}

	// To handle segment or element related balance validation information
	public HashMap<String, BalanceValidObj> getSegmentInfoItemMap() {
		return segmentInfoItemMap;
	}

	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if (!"BalValid_Info_List".equals(nodeName)) {
			throw new HipaaException("Only HIPAA info nodes of BalValid_Info_List are allowed");
		}

		NodeList codeSourceChilds = node.getChildNodes();
		for (int j = 0; j < codeSourceChilds.getLength(); j++) {
			Node child = codeSourceChilds.item(j);
			if ("Balance".equals(child.getNodeName())) {
				NamedNodeMap attributesMap = child.getAttributes();

				Node primaryLinkInfoItem = attributesMap.getNamedItem("PrimaryLinkInfo");
				// Its a loop link information used while checking for snip level 3 errors
				if (primaryLinkInfoItem != null) {
					Node secondaryLinkInfoItem = attributesMap.getNamedItem("SecondaryLinkInfo");
					if (secondaryLinkInfoItem == null) {
						throw new HipaaException(
						        "attribute with SecondaryLinkInfo is mandatory if PrimaryLinkInfo is present in BalValid_Info_List");
					}
					Node uniqIdLinkInfoItem = attributesMap.getNamedItem("UniqId");
					if (uniqIdLinkInfoItem == null) {
						throw new HipaaException(
						        "attribute with UniqId is mandatory if PrimaryLinkInfo is present in BalValid_Info_List");
					}
					Node formulaInfoItem = attributesMap.getNamedItem("Formula");
					String formula = null;
					if (formulaInfoItem != null) {
						formula = formulaInfoItem.getNodeValue();
					}
					LoopLinkInfo loopLinkInfo =
					        new LoopLinkInfo(primaryLinkInfoItem.getNodeValue(), secondaryLinkInfoItem.getNodeValue(),
					                uniqIdLinkInfoItem.getNodeValue(), formula);
					// update the looplink map from the schema
					loopLinkInfoItemMap.put(uniqIdLinkInfoItem.getNodeValue(), loopLinkInfo);
					continue;
				}
				// Its a segment related information used while checking for snip level 3 errors
				Node segmentInfoItem = attributesMap.getNamedItem("SegInfo");
				if (segmentInfoItem == null) {
					throw new HipaaException("attribute with SegInfo is mandatory for BalValid_Info_List");
				}

				Node uniqIdItem = attributesMap.getNamedItem("UniqId");
				Node formulaItem = attributesMap.getNamedItem("Formula");
				Node identifiedByItem = attributesMap.getNamedItem("IdentifiedBy");
				BalanceValidObj balancValidObj =
				        new BalanceValidObj(segmentInfoItem.getNodeValue(), uniqIdItem, formulaItem,
				                identifiedByItem);
				String key =
				        HIPAAValidationUtils.getKeyValueForBalValidation(segmentInfoItem.getNodeValue(), uniqIdItem);
				// update the schema information map to use it while parsing the message file
				segmentInfoItemMap.put(key, balancValidObj);
			}
		}
	}
}
