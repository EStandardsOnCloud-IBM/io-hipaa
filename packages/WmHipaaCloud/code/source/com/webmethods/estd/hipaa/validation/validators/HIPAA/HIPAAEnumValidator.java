package com.webmethods.estd.hipaa.validation.validators.HIPAA;

import java.util.List;

import com.webmethods.estd.hipaa.logging.LoggerFactory;
import com.webmethods.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.webmethods.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.webmethods.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.webmethods.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class HIPAAEnumValidator implements HIPAAFieldValidator {

	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {


		List<String> enumList = validationInfo.getSimpleTypeInfo().getEnumeration();

		if(enumList == null || enumList.isEmpty()) {
			return null;
		}

		if(enumList.contains(data)) {
			return null;
		}

		// not able to match the data from any of the enum values hence throwing the exception.
		String errorMsg = LoggerFactory.getValidationLogger().getMessage(9002, data);
		HipaaError error = HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_X12_ENUM, errorMsg, data);
		return error;
	}

	@Override
	public HipaaError validate(String data, IData[] datas,
			HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}

}
