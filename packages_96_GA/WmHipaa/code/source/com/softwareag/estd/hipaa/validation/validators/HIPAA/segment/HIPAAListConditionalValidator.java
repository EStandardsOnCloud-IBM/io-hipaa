package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAAListConditionalValidator extends HIPAASegmentValidator{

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
		
		Entry<String, String> firstField = ruleFieldValuesMap.entrySet().iterator().next();
		if(firstField.getValue() == null) {
			return null;
		}
		
		// If first field is present then atleast one of the other elements must be present. 
		Collection<String> values = ruleFieldValuesMap.values();
		Iterator<String> iter = values.iterator();
		
		//Skip the first field because it is not used in the check
		iter.next();
		boolean dataPresent = false;
		while(iter.hasNext()) {
			String s = iter.next();
			if (!HipaaStringUtils.isEmpty(s)) {
				dataPresent = true;
			}
		}
		
		if (!dataPresent) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9013, ruleInfo.getSyntax());
			HipaaError hipaaError =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_LIST_CONDITIONAL, null, errMsg, null,
			                hipaaValidationInfo.getElementName());
			setErrorPosition(ruleFieldValuesMap, hipaaError, ruleInfo.getConditionInfo().getThenInfo().getKey());
			return hipaaError;
		} 
		return null;
	}
}
