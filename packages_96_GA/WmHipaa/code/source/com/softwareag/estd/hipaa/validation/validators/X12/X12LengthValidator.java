package com.softwareag.estd.hipaa.validation.validators.X12;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class X12LengthValidator implements X12FieldValidator {

	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		// we are skipping null check validation for length as it might not be populated in the IData.
		int length = data.length();

		int minLengthValue = validationInfo.getSimpleTypeInfo().getMinLength();
		
		String elementName = HipaaStringUtils.processNamePrefix(validationInfo.getElementName());

		if (length < minLengthValue) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9011, elementName, length, minLengthValue);
			return HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_X12_MIN_LENGTH, errMsg, data);
		}

		int maxLength = validationInfo.getSimpleTypeInfo().getMaxLength();
		HIPAASTDInfo stdInfo = validationInfo.getStdInfo();
		if (null != stdInfo && null != stdInfo.getMaximumLength()) {
			maxLength = stdInfo.getMaximumLength();
		}
		if (length > maxLength) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9012, elementName, length, maxLength);
			return HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, errMsg, data);
		}
		return null;

	}

	@Override
	public HipaaError validate(String data, IData[] datas, HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}
}
