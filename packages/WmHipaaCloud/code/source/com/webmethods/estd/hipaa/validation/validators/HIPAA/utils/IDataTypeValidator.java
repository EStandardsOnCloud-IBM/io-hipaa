package com.webmethods.estd.hipaa.validation.validators.HIPAA.utils;

import com.webmethods.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.webmethods.estd.hipaa.validation.error.HipaaError;

public interface IDataTypeValidator {
	
	public HipaaError validate(String data, String format,HIPAAXSDValidationInfo validationInfo);

	public String getFormattingMetaData(HIPAAXSDValidationInfo validationInfo);
}
