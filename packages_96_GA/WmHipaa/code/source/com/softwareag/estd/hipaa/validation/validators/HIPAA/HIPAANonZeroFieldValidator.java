package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAATR3Info;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class HIPAANonZeroFieldValidator implements HIPAAFieldValidator {

	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		HIPAATR3Info tr3Info = validationInfo.getHipaatr3Info();
		if (tr3Info != null && !HipaaStringUtils.isEmpty(tr3Info.getNonZero()) ) {
			String nonZero = tr3Info.getNonZero();
			double fieldData = 0D;
			try {
				fieldData = Double.valueOf(data);
			} catch (Exception e) {				
			}
			if ("Yes".equals(nonZero) && (fieldData == 0.0)) {
				String errMsg = LoggerFactory.getValidationLogger().getMessage(9057, validationInfo.getElementName());
				HipaaError error =
				        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_NONZERO_FIELD, null, errMsg, data, validationInfo
				                .getElementName());
				return error;
			}
		}
		return null;
	}

	@Override
	public HipaaError validate(String data, IData[] datas, HIPAAXSDValidationInfo validationInfo) {
		return null;
	}
}
