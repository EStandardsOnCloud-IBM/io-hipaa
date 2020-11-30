package com.softwareag.estd.hipaa.validation.tpa;

import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class TPAAcknowledgementOptionInfo {

	public static final String ACK_824 = "824";
	public static final String ACK_277U = "277U";
	public static final String ACK_277A = "277A";
	
	private IData ackOption = null;

	public TPAAcknowledgementOptionInfo(IData data) {
		ackOption = data;
	}
	public String get824() {
		return (String)ValuesEmulator.get(ackOption, ACK_824); 
	}
	
	public String get277U() {
		return (String)ValuesEmulator.get(ackOption, ACK_277U);
	}
	
	public String get277A() {
		return (String)ValuesEmulator.get(ackOption, ACK_277A);
	}
}
