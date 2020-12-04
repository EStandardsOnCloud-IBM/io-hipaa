package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class DataTypeValidationHelper {


	private static final String ALPHANUMERIC_TYPEVALIDATOR_AN = "AN";
	private static final String DATE_TYPEVALIDATOR = "DT";
	private static final String DECIMAL_TYPEVALIDATOR = "R";
	private static final String NUMERIC_TYPEVALIDATOR = "N";
	private static final String TIME_TYPEVALIDATOR = "TM";
	private static Map<String , IDataTypeValidator> dataTypeValidators = new HashMap<String, IDataTypeValidator>();

	static {
		dataTypeValidators.put(ALPHANUMERIC_TYPEVALIDATOR_AN, new AlphaNumericValidator());
		dataTypeValidators.put(DATE_TYPEVALIDATOR, new DateValidator());
		dataTypeValidators.put(DECIMAL_TYPEVALIDATOR, new DecimalValidator());
		dataTypeValidators.put(NUMERIC_TYPEVALIDATOR, new NumericValidator());
		dataTypeValidators.put(TIME_TYPEVALIDATOR, new TimeValidator());
	}

	public HipaaError validate(String validatorType, String data, HIPAAXSDValidationInfo validationInfo) {
		if (validatorType.startsWith("N")) {
			validatorType = "N";
		}
		IDataTypeValidator validator = dataTypeValidators.get(validatorType);
		if (validator != null) {
			String format = validator.getFormattingMetaData(validationInfo);
			return validator.validate(data, format,validationInfo);
		}
		return null;
	}
}
