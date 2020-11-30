package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAATR3Info;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.X12.X12FieldValidator;
import com.wm.data.IData;

public class HIPAALengthValidator implements X12FieldValidator {

	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		HIPAATR3Info hipaatr3Info = validationInfo.getHipaatr3Info();
		Integer maxLength = null;
		if (null != hipaatr3Info && null != hipaatr3Info.getMaximumLength()) {
			maxLength = hipaatr3Info.getMaximumLength();
		}
		
		String elementName = HipaaStringUtils.processNamePrefix(validationInfo.getElementName());


		String actualValue = data;
		if (null != maxLength) {
			HIPAASTDInfo stdInfo = validationInfo.getStdInfo();
			boolean is782 = false;
			
			if (null != stdInfo && HIPAAConstants.DECIMAL_TYPE_782.equals(stdInfo.getNumber())) {
				data = data.trim();
				// removing sign
				data = data.replaceAll("^[\\+,-]", "");
				// removing leading zeros
				data = data.replaceAll("^0*", "");

				if (data.contains(".")) {
					// removing trailing zeros
					data = data.replaceAll("0*$", "");
					// removing decimal point
					data = data.replaceFirst("\\.", "");
				}
				// Maximum length allowed is 10. tr3info value is 11.
				maxLength--;
				is782 = true;
			}
			
			if (data.length() > maxLength) {
				String errorMsg = null;
				if (is782) 
					errorMsg =
				        LoggerFactory.getValidationLogger().getMessage(9023, actualValue, data.length(),
				                maxLength);
				else
					errorMsg =
			        LoggerFactory.getValidationLogger().getMessage(9012, elementName, data.length(),
			                maxLength);
				HipaaError hipaaError =
				        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, errorMsg, data);
				return hipaaError;
			}
			
			// check whether trailing zeros count is more than two
			if (is782 && actualValue.contains(".")) {
				String decimalValue = actualValue.substring(actualValue.indexOf('.') + 1);
				int zeros = count(decimalValue);

				if (zeros > 2) {
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9034, actualValue);
					HipaaError hipaaError = HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL_EXTRA_TRAILING_ZEROS,
							errMsg, actualValue);
					return hipaaError;
				}

			}

		}
		return null;
	}

	/**
	 * @param num
	 * @return count of trailing zeros
	 */
	public static int count(String num) {
		int counter = 0;
		char[] numArray = num.toCharArray();
		for (int i = 0; i < numArray.length; i++) {
			if (numArray[i] == '0') {
				counter++;
			} else
				break;
		}
		return counter;
	}
	
	@Override
	public HipaaError validate(String data, IData[] datas, HIPAAXSDValidationInfo validationInfo) {
		return null;
	}

}
