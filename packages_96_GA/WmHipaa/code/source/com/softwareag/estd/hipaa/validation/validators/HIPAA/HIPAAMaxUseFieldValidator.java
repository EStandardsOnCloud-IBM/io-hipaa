package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.validation.data.HIPAAMaxUseInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.FieldValidator;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class HIPAAMaxUseFieldValidator implements FieldValidator {

	@Override
	public HipaaError validate(String fieldName, IData[] datas, HIPAAXSDValidationInfo validationInfo) {
		HipaaError hipaaError = null;
		HIPAAMaxUseInfo maxUseInfo = validationInfo.getHipaaMaxUseInfo();
		if (maxUseInfo != null) {
			int maxUse = Integer.valueOf(maxUseInfo.getValue());
			Map<Object, Integer> allValues = new HashMap<Object, Integer>();
			if (maxUse > 0) {
				for (IData data : datas) {
					Object value = (Object) ValuesEmulator.get(data, fieldName);
					Integer valueCount = allValues.get(value);
					if (valueCount == null) {
						allValues.put(value, 1);
					} else {
						if (valueCount >= maxUse) {
							String errorMsg = "This Element has exceeded the max usage of " + maxUse + " in the loop.";
							hipaaError =
							        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_MAX_USE_EXCEEDED, errorMsg,
							                fieldName + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR
							        + value);
							break;
						} else {
							valueCount++;
							allValues.put(value, valueCount);
						}
					}
				}
			}
		}
		return hipaaError;
	}

	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}

}
