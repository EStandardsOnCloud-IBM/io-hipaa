package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAAImplElementFormatInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class DecimalValidator implements IDataTypeValidator {

	@Override
	public HipaaError validate(String data, String format, HIPAAXSDValidationInfo validationInfo) {

		double value;
		try {
			value = Double.parseDouble(data);
		} catch (Exception e) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9005, data);
			HipaaError error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, null, errMsg, null,
			                validationInfo.getElementName());
			return error;
		}

		if (data.trim().startsWith("+")) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9020, data);
			HipaaError error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, null, errMsg, null,
			                validationInfo.getElementName());
			return error;
		}

		if (data.toLowerCase().contains("e")) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9021, data);
			HipaaError error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, null, errMsg, null,
			                validationInfo.getElementName());
			return error;
		}

		HIPAASTDInfo stdInfo = validationInfo.getStdInfo();
		
		if (null != stdInfo && HIPAAConstants.DECIMAL_TYPE_782.equals(stdInfo.getNumber())) {
			HIPAAImplElementFormatInfo elementFormatInfo = validationInfo.getHipaaImplElementFormatInfo();
			String nonNegative = elementFormatInfo != null ? elementFormatInfo.getNonNegative() : "false";
			
			if (value > 99999999.99 || value < -99999999.99) {
				if ("true".equals(nonNegative)) {
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9074, HIPAAUtils.processNamePrefix(validationInfo.getElementName()), data);
					HipaaError error =
					        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, null, errMsg,
					                null, validationInfo.getElementName());
					return error;
				}
				String errMsg = LoggerFactory.getValidationLogger().getMessage(9022, data);
				HipaaError error =
				        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, null, errMsg,
				                null, validationInfo.getElementName());
				return error;
			}
		}

		return null;
	}

	@Override
	public String getFormattingMetaData(HIPAAXSDValidationInfo validationInfo) {
		return null;
	}

}
