package com.webmethods.estd.hipaa.validation.validators;

import com.webmethods.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.webmethods.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public interface FieldValidator extends RuleValidator{
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo);
	public HipaaError validate(String data, IData[] datas, HIPAAXSDValidationInfo validationInfo);

}
