package com.softwareag.estd.hipaa.validation.tpa;

import com.webmethods.sc.StringUtils;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class TPACoreParameters {

	private IData coreParamIData;

	public TPACoreParameters(IData coreParamIData) {
		this.coreParamIData = coreParamIData;
	}

	public String getReceiverUrl() {
		String receiverUrl = null;
		if (null != coreParamIData) {
			receiverUrl = ValuesEmulator.getString(coreParamIData, "ReceiverUrl");
		}
		if (null != receiverUrl) {
			return receiverUrl;
		}
		return StringUtils.EMPTY;
	}
	
	public String getResponsePayloadTimeoutInSec() {
		String resonseTimeoutInSec = null;
		if (null != coreParamIData) {
			resonseTimeoutInSec = ValuesEmulator.getString(coreParamIData, "RealtimeResponseTimeout");
		}
		if (null != resonseTimeoutInSec) {
			return resonseTimeoutInSec;
		}
		return StringUtils.EMPTY;
	}
}
