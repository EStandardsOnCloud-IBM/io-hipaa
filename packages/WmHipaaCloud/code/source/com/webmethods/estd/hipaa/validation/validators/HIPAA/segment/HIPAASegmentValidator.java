package com.webmethods.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Map;
import java.util.Map.Entry;

import com.webmethods.estd.hipaa.parser.HipaaMessageDelimiters;
import com.webmethods.estd.hipaa.validation.data.HIPAARuleInfo;
import com.webmethods.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.webmethods.estd.hipaa.validation.error.HipaaError;
import com.webmethods.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.webmethods.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.webmethods.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.webmethods.estd.hipaa.validation.validators.RuleValidator;
import com.wm.data.IData;


public abstract class HIPAASegmentValidator implements RuleValidator{
	
	private HipaaMessageDelimiters hipaaMsgDelimiters;
	private HIPAASegmentValidationInfo hipaaSegmentValidationInfo;
	private TPATransactionInfo tpaTransaction;
	
	public abstract HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo);
	
	void setErrorPosition(Map<String, String> ruleFieldValues,
			HipaaError hipaaError, String key) {
		
		Entry<String, String> firstEntry = ruleFieldValues.entrySet().iterator().next();
		String fieldKey = firstEntry.getKey();
		String segmentName = firstEntry.getKey();
		if (key != null && !key.isEmpty()) {
			fieldKey = key;
			segmentName = ruleFieldValues.get(key) != null ? ruleFieldValues.get(key) : segmentName;
		}
		hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(fieldKey));
		hipaaError.setSegmentName(segmentName);
	}

	public void setMessageDelimiters(HipaaMessageDelimiters hipaaMsgDelimiters) {
		this.hipaaMsgDelimiters = hipaaMsgDelimiters;		
	}
	
	public HipaaMessageDelimiters getHipaaMessageDelimiters() {
		return hipaaMsgDelimiters;
	}
	
	public void setHIPAASegmentValidationInfo(HIPAASegmentValidationInfo hipaaSegmentValidationInfo) {
		this.hipaaSegmentValidationInfo = hipaaSegmentValidationInfo;		
	}
	
	public HIPAASegmentValidationInfo getHIPAASegmentValidationInfo() {
		return hipaaSegmentValidationInfo;
	}

	public TPATransactionInfo getTpaTransaction() {
		return tpaTransaction;
	}

	public void setTpaTransaction(TPATransactionInfo tpaTransaction) {
		this.tpaTransaction = tpaTransaction;
	}
}
