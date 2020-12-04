package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAASegmentDateValidator extends HIPAASegmentValidator {

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(
				data, ruleInfo);
		return validateRuleSyntax(ruleFieldValuesMap, ruleInfo, hipaaValidationInfo);
	}
	
	private HipaaError validateRuleSyntax(Map<String, String> ruleFieldValues, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {

		
		if(ruleFieldValues == null || ruleFieldValues.size()!=2) {
			return null;
		}
		
		// get the first field
		Iterator<Entry<String, String>> iterator = ruleFieldValues.entrySet().iterator();
		Entry<String, String> firstField = iterator.next();
		Entry<String, String> secondField = iterator.next();
		if(firstField.getValue() == null || secondField.getValue() == null) {
			return null;
		}
		HipaaError error = validateDateFormat(secondField, firstField, hipaaValidationInfo);;
		if (error !=null) { 
			setErrorPosition(ruleInfo.getSyntaxFieldMap(), error, secondField.getKey());
			error.setSegmentName(secondField.getKey());
			// WMH-443 : setting element key which triggered situational requirement
			error.setSituationalTriggerElement(firstField.getKey());
			error.setSyntax(ruleInfo.getSyntax());
		}

		return error;
	}
	
	private static HipaaError validateDateFormat(Entry<String, String> date, Entry<String, String> dateQualifier, HIPAAXSDValidationInfo hipaaValidationInfo) {
		HipaaError error = null;
		String dateQualifierKey = dateQualifier.getKey();
		if (dateQualifierKey.contains(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR)) {
			dateQualifierKey = dateQualifierKey.substring(dateQualifierKey.lastIndexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR)+2);
		}
		if ("D8".equalsIgnoreCase(dateQualifier.getValue())) {
			if (!HIPAAUtils.validateD8DateFormat(date.getValue())) {
				/*String errMsg = LoggerFactory.getValidationLogger().getMessage(
						9008, date.getKey(), date.getValue(), "CCYYMMDD",
						dateQualifier.getKey(), dateQualifier.getValue());*/
				String errMsg = LoggerFactory.getValidationLogger().getMessage(
						9008, date.getValue(), "CCYYMMDD",
						dateQualifierKey, dateQualifier.getValue());
				error =
				        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, null, errMsg, date.getValue(),
				                date.getKey());
			}
		} else if ("RD8".equalsIgnoreCase(dateQualifier.getValue()) && !validateRD8DateFormat(date.getValue())) {
				/*String errMsg = LoggerFactory.getValidationLogger().getMessage(
						9008, date.getKey(), date.getValue(),
						"CCYYMMDD-CCYYMMDD", dateQualifier.getKey(),
						dateQualifier.getValue());*/
			String errMsg = LoggerFactory.getValidationLogger().getMessage(
					9008, date.getValue(),
					"CCYYMMDD-CCYYMMDD", dateQualifierKey,
					dateQualifier.getValue());
			error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, null, errMsg, date.getValue(),
			                date.getKey());
        }
		return error;
	}
	
	private static boolean validateRD8DateFormat(String data) {
		boolean isValid = false;
		String[] split = data.split("-");
		if (split.length == 2) {
			boolean firstDateValid = HIPAAUtils.validateD8DateFormat(split[0]);
			if (firstDateValid) {
				boolean secondDateValid = HIPAAUtils.validateD8DateFormat(split[1]);
				if (secondDateValid) {
					isValid = true;
					return HIPAAUtils.validateStartEndDate(split[0],split[1]);
				}
			}
		} 
		return isValid;
	}
}
