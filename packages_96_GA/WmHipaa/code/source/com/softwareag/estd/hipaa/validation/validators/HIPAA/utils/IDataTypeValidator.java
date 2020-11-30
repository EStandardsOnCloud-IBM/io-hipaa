package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public interface IDataTypeValidator {
	
	public HipaaError validate(String data, String format,HIPAAXSDValidationInfo validationInfo);

	public String getFormattingMetaData(HIPAAXSDValidationInfo validationInfo);
}
