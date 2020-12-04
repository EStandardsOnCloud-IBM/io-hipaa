package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class NumericValidator implements IDataTypeValidator {

	@Override
	public HipaaError validate(String data, String dataType,HIPAAXSDValidationInfo validationInfo) {
		boolean isValid = false;
		
		try {
			//Data should not have a dot(.) or should not start with plus (+)
			if (data.contains(".") || data.startsWith("+")) {
				isValid = false;
			} else {
				Double.parseDouble(data);
				isValid = true;
			}
		} catch (Exception e) {
			isValid = false;
		}
		
		HipaaError error = null;

		if (!isValid) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9006, data, dataType);
			error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_NUMERIC, null, errMsg, null,
			                validationInfo.getElementName());
		}
		return error;
	}

	@Override
	public String getFormattingMetaData(HIPAAXSDValidationInfo validationInfo) {
		return validationInfo.getStdInfo().getDataType();
	}
	
	
}
