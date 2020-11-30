package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class AlphaNumericValidator implements IDataTypeValidator {
	
	public HipaaError validate(String data, String format,HIPAAXSDValidationInfo validationInfo) {
		HipaaError error = null;
		
		//Check if the data has any significant characters, ie it has atleast one non space character
		//If the data has only spaces it is not valid
		String tepmdata = data.trim();
		if (tepmdata.length() == 0) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9019, data);
			error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, null, errMsg,
			                null, validationInfo.getElementName());
			return error;
		}
		
		//Check for the alphanumeric semantics
		boolean isValid = isAlphaNumeric(data);
		if (!isValid) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9004, data);
			error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, null, errMsg,
			                null, validationInfo.getElementName());
		}
		return error;
	}
	
	private boolean isAlphaNumeric(String data) {

		
		//x20 is space
		//x24 is $
		//x5c is \
		//x60 is `
		//x22 is "
		
		//TODO: Add the rest of the non ascii characters to this list.
		String HIPAA_AN_CHARACTERSET = "[A-Za-z0-9!*&'()+,-./:;?\\x20=%@_{}|<\\x5c>\\x24#\\x60\\x22~^\\[\\]]+";
		if (data.matches(HIPAA_AN_CHARACTERSET)) {
			return true;
		}
		return false;
	}

	@Override
	public String getFormattingMetaData(HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}
	

}
