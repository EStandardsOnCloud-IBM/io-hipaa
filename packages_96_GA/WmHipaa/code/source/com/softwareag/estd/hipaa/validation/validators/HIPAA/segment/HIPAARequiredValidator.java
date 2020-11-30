package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;

import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAARequiredValidator extends HIPAASegmentValidator{

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(
				data, ruleInfo);
				
		return validateRuleSyntax(ruleFieldValuesMap, ruleInfo, hipaaValidationInfo);
	}

	
	private HipaaError validateRuleSyntax(Map<String, String> ruleFieldValuesMap, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {

		String errMsg = LoggerFactory.getValidationLogger().getMessage(9013, ruleInfo.getSyntax());
		HipaaError hipaaError =
		        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, errMsg, null,
		                hipaaValidationInfo.getElementName());
		if(ruleFieldValuesMap == null || ruleFieldValuesMap.isEmpty()) {
			setErrorPosition(ruleFieldValuesMap, hipaaError, null);
			return hipaaError;
		}
		
		Collection<String> values = ruleFieldValuesMap.values();
		HashSet<String> hashValues = new HashSet<String>(values);
		
		if(hashValues.size() == 1 && hashValues.contains(null)) {
			setErrorPosition(ruleFieldValuesMap, hipaaError, null);
			return hipaaError;
		}
		
		return null;
	}
	
	

}
