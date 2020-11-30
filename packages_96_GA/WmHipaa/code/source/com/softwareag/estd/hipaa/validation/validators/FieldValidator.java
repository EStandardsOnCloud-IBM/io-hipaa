package com.softwareag.estd.hipaa.validation.validators;

import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public interface FieldValidator extends RuleValidator{
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo);
	public HipaaError validate(String data, IData[] datas, HIPAAXSDValidationInfo validationInfo);

}
