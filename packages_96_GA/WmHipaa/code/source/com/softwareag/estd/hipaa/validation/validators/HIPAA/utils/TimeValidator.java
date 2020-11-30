package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class TimeValidator implements IDataTypeValidator {

	@Override
	public HipaaError validate(String data, String format,HIPAAXSDValidationInfo validationInfo) {
		boolean isValid=  isTimeValid(data, format);
		HipaaError error = null;

		if (!isValid) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9007, data);
			error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME, null, errMsg, null,
			                validationInfo.getElementName());
		}

		return error;

	}
	
	private boolean isTimeValid(String time, String timeFormat) {
		boolean isValid = true;
		//TODO: Implementss methods for other time formats.
		if("T1".equalsIgnoreCase(timeFormat)) {
			isValid = checkT1TimeFormat(time);
		}
		return isValid;
	}
	
	private static boolean checkT1TimeFormat(String data) {
		boolean isValid = false;
		String[] t1Format = new String[] {"HHmm", "HHmmss", "HHmmssS", "HHmmssSS"};

		for (String string : t1Format) {
			if(data.length() == string.length()) {
				SimpleDateFormat formatter = new SimpleDateFormat(string);
				formatter.setLenient(false);
				try {
				  formatter.parse(data);
				  isValid = true;
				} catch (ParseException e) {
					isValid = false;
				}
				break;
			}
		}
		
		return isValid;
		
	}

	@Override
	public String getFormattingMetaData(HIPAAXSDValidationInfo validationInfo) {
		HIPAARuleInfo ruleInfo = validationInfo.getRuleInfo();
		if(ruleInfo == null) {
			throw new HipaaException("Rule info for time format is not present in the xsd " + validationInfo.getSchemaNode());
		}
		return ruleInfo.getTimeFormat();
	}
	
}
