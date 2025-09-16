package com.webmethods.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

import com.webmethods.estd.hipaa.logging.LoggerFactory;
import com.webmethods.estd.hipaa.validation.data.HIPAARuleInfo;
import com.webmethods.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.webmethods.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.webmethods.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.webmethods.estd.hipaa.validation.error.HipaaError;
import com.webmethods.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAAPairedValidator extends HIPAASegmentValidator{

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(
				data, ruleInfo);
				
		return validateRuleSyntax(ruleFieldValuesMap, ruleInfo, hipaaValidationInfo);
	}

	
	private HipaaError validateRuleSyntax(Map<String, String> ruleFieldValuesMap, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		
		if(ruleFieldValuesMap == null || ruleFieldValuesMap.isEmpty()) {
			return null;
		}
		
		Collection<String> values = ruleFieldValuesMap.values();
		HashSet<String> hashValues = new HashSet<String>(values);
		
		if(hashValues.size() == 1 && hashValues.contains(null)) {
			return null;
		}
		
		for (Entry<String, String> entry : ruleFieldValuesMap.entrySet()) {
			String value = entry.getValue();
			if(value == null) {
				String errMsg = LoggerFactory.getValidationLogger().getMessage(9013, ruleInfo.getSyntax());
				HipaaError hipaaError =
				        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_PAIRED, null, errMsg,
				                "",
				                hipaaValidationInfo.getElementName());
				setErrorPosition(ruleFieldValuesMap, hipaaError, entry.getKey());
				hipaaError.setSegmentName(entry.getKey());
				return hipaaError;
			}
		}
		
		return null;
	}




}
