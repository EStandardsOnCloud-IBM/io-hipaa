package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAAConditionalValidator extends HIPAASegmentValidator{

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
		
		// get the first field
		Entry<String, String> firstField = ruleFieldValuesMap.entrySet().iterator().next();
		if(firstField.getValue() == null) {
			return null;
		}

		// first field is present all the remaining must be present too.
		Collection<String> values = ruleFieldValuesMap.values();
		if(values.contains(null)) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9013, ruleInfo.getSyntax());
			HipaaError hipaaError =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL, null, errMsg, null,
			                hipaaValidationInfo.getElementName());
			setErrorPosition(ruleFieldValuesMap, hipaaError, null);
			return hipaaError;
		}
		return null;
	}
	
	void setErrorPosition(Map<String, String> ruleFieldValues, HipaaError hipaaError, String key) {
		Collection<String> keys = ruleFieldValues.keySet();
		Iterator<String> iterKeys = keys.iterator();
		String firstKey = iterKeys.next();
		String secondKey = iterKeys.next();
		String fieldKey = secondKey;
		String segmentName = secondKey;
		if (key != null && !key.isEmpty()) {
			fieldKey = key;
			segmentName = ruleFieldValues.get(key) != null ? ruleFieldValues.get(key) : segmentName;
		}
		hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(fieldKey));
		hipaaError.setSegmentName(segmentName);
	}

}
