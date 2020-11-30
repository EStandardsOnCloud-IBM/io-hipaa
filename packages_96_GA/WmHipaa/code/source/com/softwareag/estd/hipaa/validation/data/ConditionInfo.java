package com.softwareag.estd.hipaa.validation.data;

import java.util.ArrayList;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;

public class ConditionInfo implements HIPAAInfo{
	
	private ArrayList<AndIfInfo> andIfInfoList = new ArrayList<>();
	private ThenInfo thenInfo;
	private IfInfo ifInfo;
	
	public ArrayList<AndIfInfo> getAndIfInfoList() {
		return andIfInfoList;
	}

	// Currently there is only one Andif condition in ifInfo
	public AndIfInfo getAndIfInfo() {
		if (andIfInfoList.size() > 0) {
			return andIfInfoList.get(0);
		}
		return null;
	}

	public void setAndIfInfoList(AndIfInfo andIfInfo) {
		andIfInfoList.add(andIfInfo);
	}

	public void setIfInfo(IfInfo ifInfo) {
		this.ifInfo = ifInfo;
	}

	public IfInfo getIfInfo() {
		return ifInfo;
	}

	public ThenInfo getThenInfo() {
		return thenInfo;
	}

	public void setThenInfo(ThenInfo thenInfo) {
		this.thenInfo = thenInfo;
	}
	
	
	@Override
	public void populateInfoFromXMLNode(Node node) {
		String nodeName = node.getNodeName();
		if(!"condition".equals(nodeName)) {
			throw new HipaaException("only condition nodes are expected " + HIPAAXMLUtils.nodeToString(node));
		}
		
		NodeList childNodes = node.getChildNodes();
		for (int i = 0; i < childNodes.getLength(); i++) {
			Node item = childNodes.item(i);
			String name = item.getNodeName();
			if("if".equals(name)) {
				IfInfo ifInfo2 = new IfInfo();
				ifInfo2.populateInfoFromXMLNode(item);
				setIfInfo(ifInfo2);
			}
			if ("andIf".equals(name)) {
				AndIfInfo andifInfo = new AndIfInfo();
				andifInfo.populateInfoFromXMLNode(item);
				setAndIfInfoList(andifInfo);
			}
			
			if("then".equals(name)) {
				ThenInfo thenInfo2 = new ThenInfo();
				thenInfo2.populateInfoFromXMLNode(item);
				setThenInfo(thenInfo2);
			}
		}
	}
}
