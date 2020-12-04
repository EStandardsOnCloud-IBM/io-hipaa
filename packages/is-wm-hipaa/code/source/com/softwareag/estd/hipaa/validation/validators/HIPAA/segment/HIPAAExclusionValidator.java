package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAAExclusionValidator extends HIPAASegmentValidator{

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(
				data, ruleInfo);
				
		return validateRuleSyntax(ruleFieldValuesMap, ruleInfo, hipaaValidationInfo);
	}

	
	private HipaaError validateRuleSyntax(Map<String, String> ruleFieldValues, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {

		if(ruleFieldValues == null || ruleFieldValues.isEmpty()) {
			return null;
		}
		
		Collection<String> values = ruleFieldValues.values();
		values.remove(null);	
		
		// expecting only one value for the field
		if(values.size()>1) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9013, ruleInfo.getSyntax());
			HipaaError hipaaError =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, null, errMsg, null,
			                hipaaValidationInfo.getElementName());
			setErrorPosition(ruleFieldValues, hipaaError, null);
			if (ruleInfo.getSNIPLevel().equals("2"))
				hipaaError.setNotUsedElementPresent(true);
			// hipaaError.setFieldDetails(detailsNode);
			return hipaaError;
		}
		
		return null;
	}
	
	public static void main(String[] args) {
		HashMap<String, String> testMap = new HashMap<String, String>();
		testMap.put("testing", null);
		testMap.put("testing1", "test");
		testMap.put("testing2", "test");
		Collection<String> value = testMap.values();
		//System.out.println(value);
		value.remove(null);
		//System.out.println(value);
	}

}
