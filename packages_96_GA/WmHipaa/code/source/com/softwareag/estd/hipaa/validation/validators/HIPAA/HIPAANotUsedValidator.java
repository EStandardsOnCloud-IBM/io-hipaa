package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.validation.data.HIPAATR3Info;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.X12.X12FieldValidator;
import com.wm.data.IData;

public class HIPAANotUsedValidator implements X12FieldValidator{

	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		HIPAATR3Info hipaatr3Info = validationInfo.getHipaatr3Info();
		if(hipaatr3Info == null) {
			return null;
		}
		
		String used = hipaatr3Info.getUsed();
		if(HIPAAConstants.FIELD_NOT_USED.equalsIgnoreCase(used)) {
			String errorMsg = "This Element is marked as 'Excluded' and therefore must not be present in the data.";
			HipaaError hipaaError = HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, errorMsg, data);
			hipaaError.setNotUsedElementPresent(true);
			return hipaaError;
		}
		
		return null;
	}

	@Override
	public HipaaError validate(String data, IData[] datas,
			HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}

}
