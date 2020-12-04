package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class DateValidator implements IDataTypeValidator {
	
	private String RD8_FORMAT_KEY = "CCYYMMDD-CCYYMMDD";
	private String D8_FORMAT_KEY = "CCYYMMDD";
	private String RD8_FORMAT_VALUE = "yyyyMMdd-yyyyMMdd";
	private String D8_FORMAT_VALUE = "yyyyMMdd";

	@Override
	public HipaaError validate(String data, String dateFormat,HIPAAXSDValidationInfo validationInfo) {
		
		HashMap<String, String> hipaatojavaDateFormat = new HashMap<String, String>();
		hipaatojavaDateFormat.put(D8_FORMAT_KEY, D8_FORMAT_VALUE);
		hipaatojavaDateFormat.put(RD8_FORMAT_KEY, RD8_FORMAT_VALUE);
		hipaatojavaDateFormat.put("YYMMDD", "yyMMdd");
		
		if (!HipaaStringUtils.isBlank(data) && data.length() != dateFormat.length()) {
			return createDateFormatError(data, dateFormat,validationInfo);
		}
		SimpleDateFormat format = new SimpleDateFormat(hipaatojavaDateFormat.get(dateFormat));
		format.setLenient(false);
		boolean isValid = true;
		try {
			//format.parse(data);
			if (RD8_FORMAT_KEY.equals(dateFormat)) {
				String[] dateRangeVal = data.split("-");
				isValid = HIPAAUtils.validateD8DateFormat(dateRangeVal[0]) ? HIPAAUtils.validateD8DateFormat(dateRangeVal[1]) : false;
				isValid = isValid ? HIPAAUtils.validateStartEndDate(dateRangeVal[0], dateRangeVal[1]) : isValid;
			} else {
						
				Date date = format.parse(data.trim());
				isValid = format.format(date).equals(data.trim());
			}
		    
		} catch (ParseException e) {
			isValid = false;
		}

		HipaaError error = null;

		if (!isValid) {
			error = createDateFormatError(data, dateFormat,validationInfo);
		}
		return error;
	}
	
	private HipaaError createDateFormatError(String data, String dateFormat, HIPAAXSDValidationInfo validationInfo) {
		String errMsg = LoggerFactory.getValidationLogger().getMessage(9001, data, dateFormat);
		HipaaError error =
		        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, null, errMsg, null,
		                validationInfo.getElementName());
		return error;
	}

	@Override
	public String getFormattingMetaData(HIPAAXSDValidationInfo validationInfo) {
		HIPAARuleInfo ruleInfo = validationInfo.getRuleInfo();
		if(ruleInfo ==null) {
			throw new HipaaException("Rule info for date format is not present in the xsd " + validationInfo.getSchemaNode());
		}
		return ruleInfo.getDateFormat();
	}
	
	public static void main (String args[]) {
//		DateValidator val = new DateValidator();
//		HipaaError validate = val.validate("2001091", "CCYYMMDD");
//		//System.out.println(validate.getErrorCode());
//		LoggerFactory.getCodeSourceLogger().logDebug(validate.getErrorCode());
	}
	
}
