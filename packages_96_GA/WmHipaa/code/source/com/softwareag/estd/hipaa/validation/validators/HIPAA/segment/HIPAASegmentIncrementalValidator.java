package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.data.ThenInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAASegmentIncrementalValidator extends HIPAASegmentValidator {

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(data, ruleInfo);

		return validateRuleSyntax(data, ruleFieldValuesMap, ruleInfo, hipaaValidationInfo);
	}

	private HipaaError validateRuleSyntax(IData data, Map<String, String> ruleFieldValuesMap, HIPAARuleInfo ruleInfo,
	        HIPAAXSDValidationInfo hipaaValidationInfo) {

		if (ruleFieldValuesMap == null || ruleFieldValuesMap.isEmpty()) {
			return null;
		}

		Collection<String> values = ruleFieldValuesMap.values();
		HashSet<String> hashValues = new HashSet<String>(values);

		if (hashValues.size() == 1 && hashValues.contains(null)) {
			return null;
		}

		for (Entry<String, String> entry : ruleFieldValuesMap.entrySet()) {
			String value = entry.getValue();
			String[] allValues = value.split("%%");
			int cnt = 0;
			for (int i = 0; i < allValues.length; i++) {
				if (Integer.valueOf(allValues[i]) != cnt) {
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9036, entry.getKey(), entry.getKey().split("%%")[0]);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(null, HIPAAErrorCodes.ERROR_HIPAA_INCREMENTAL, null, errMsg, allValues[i], hipaaValidationInfo
					                        .getElementName());
					setErrorPosition(ruleFieldValuesMap, hipaaError, null);
					return hipaaError;
				}
				cnt++;
			}
		}

		return null;
	}

}
