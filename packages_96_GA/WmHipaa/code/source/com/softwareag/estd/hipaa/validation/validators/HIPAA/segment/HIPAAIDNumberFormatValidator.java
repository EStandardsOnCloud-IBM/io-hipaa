package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAAIDNumberFormatValidator extends HIPAASegmentValidator {
	
	private static final Map<String, String> idNumberFormatRegexMap = new HashMap<String,String>() {
		{
			put (HIPAAConstants.SOCIAL_SECURITY_NUMBER, HIPAAConstants.SSN_REGEX);
			put (HIPAAConstants.EMPLOYEE_IDENTIFICATION_NUMBER, HIPAAConstants.EIN_REGEX);
			put (HIPAAConstants.SOCIAL_SECURITY_NUMBER_837, HIPAAConstants.SSN_REGEX_837);
			put (HIPAAConstants.EMPLOYEE_IDENTIFICATION_NUMBER_837, HIPAAConstants.EIN_REGEX_837);
			put (HIPAAConstants.FEDERAL_TAXPAYER_IDENTIFICATION_NUMBER, HIPAAConstants.FTIN_REGEX);
			put (HIPAAConstants.UPIN_NUMBER, HIPAAConstants.UPIN_REGEX);
		}
	} ;

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(
				data, ruleInfo);


		return validateNumberFormat(ruleFieldValuesMap, ruleInfo,data, hipaaValidationInfo);
	}

	private HipaaError validateNumberFormat(Map<String, String> ruleFieldValuesMap, HIPAARuleInfo ruleInfo, IData data,
			HIPAAXSDValidationInfo hipaaValidationInfo) {
		HipaaError error = null;
		Collection<String> values = ruleFieldValuesMap.values();
		if(values.size()!=2){
			throw new HipaaException("Could not get the expected fields for ruleInfo " + ruleInfo.getXsdNode() + " for pipeline data" + data);
		}
		Iterator<String> iter = values.iterator();
		String firstFieldValue = iter.next();
		String secondFieldValue = iter.next();
		
		String idNumberFormat = ruleInfo.getIdNumberFormatListMap().get(firstFieldValue);
		
		if (HipaaStringUtils.isBlank(idNumberFormat)) {			
			//Return a null error. No validation required to be done.
			return error;
		}

		if (HIPAAConstants.HEALTH_PLAN_ID.equals(idNumberFormat)
				|| HIPAAConstants.NATIONAL_PROVIDER_ID.equals(idNumberFormat)) {
			if (!isValidNPIOrHPIFormat(secondFieldValue)) {
				secondFieldValue = HipaaStringUtils.isEmpty(secondFieldValue) ? "" : secondFieldValue;
				String errMsg = LoggerFactory.getValidationLogger().getMessage(9076, secondFieldValue,
						ruleFieldValuesMap.keySet().iterator().next(), firstFieldValue);
				error = HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, null, errMsg,
						secondFieldValue, hipaaValidationInfo.getElementName());
				setErrorPosition(ruleFieldValuesMap, error);
		
			}
			return error;
		}
		
		if(HipaaStringUtils.isEmpty(secondFieldValue)) {
			return error;
		}
		
		boolean isMatched = HipaaStringUtils.matchStringPattern(secondFieldValue, idNumberFormatRegexMap.get(idNumberFormat));
		
		if (!isMatched) {
			
			//String errMsg = LoggerFactory.getValidationLogger().getMessage(9039, secondFieldValue, idNumberFormat);
			String errMsg = "The data " + secondFieldValue +" is not in valid format. Expected format" + HIPAAConstants.validIDNumberFormat.get(idNumberFormat);
			
			error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, null, errMsg,
			                secondFieldValue, hipaaValidationInfo.getElementName());
			setErrorPosition(ruleFieldValuesMap, error);
		}
		
		return error;
	}
	
	public boolean isValidNPIOrHPIFormat(String id) {
		if (!HipaaStringUtils.isEmpty(id)) {
			boolean optionalPrefixPresent = id.startsWith("80840");
			String idPart = optionalPrefixPresent ? id.substring(5) : id;
			int dataLen = id.length();
			int idPartLen = idPart.length();
			if (idPartLen < 10 || dataLen < 10 || dataLen > 15 || (optionalPrefixPresent && idPartLen < 10)
					|| (!optionalPrefixPresent && idPartLen > 10)) {
				return false;
			}
			try {
				char checkDigit = idPart.charAt(idPart.length() - 1);
				String digit = calculateCheckDigit(idPart.substring(0, idPart.length() - 1));
				digit = digit.charAt(0) != '0' ? 10 - Integer.parseInt(""+digit.charAt(0)) + "" : digit;
				return checkDigit == digit.charAt(0);
			} catch (Exception exc) {
			}
		}
		return false;
	}
	
	private static String calculateCheckDigit(String idpart) {
		String digit;
		/* convert to array of int for simplicity */
		int[] digits = new int[idpart.length()];
		for (int i = 0; i < idpart.length(); i++) {
			digits[i] = Character.getNumericValue(idpart.charAt(i));
		}
		
		/* double every other starting from right - jumping from 2 in 2 */
		for (int i = digits.length - 1; i >= 0; i -= 2)	{
			digits[i] += digits[i];
			
			/* taking the sum of digits grater than 10 - simple trick by substract 9 */
			if (digits[i] >= 10) {
				digits[i] = digits[i] - 9;
			}
		}
		int sum = 0;
		for (int i = 0; i < digits.length; i++) {
			sum += digits[i];
		}
		/* add constant 24 for the optional prefix */
		sum = sum + 24;
		
		/* convert to string to be easier to take the last digit */
		digit = sum + "";
		return digit.substring(digit.length() - 1);
	}

	void setErrorPosition(Map<String, String> ruleFieldValues,
			HipaaError hipaaError) {
		Iterator<Entry<String, String>> itr = ruleFieldValues.entrySet().iterator();
		Entry<String, String> firstEntry = itr.next();
		Entry<String, String> secondEntry = itr.next();
		hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(secondEntry.getKey()));
		hipaaError.setSegmentName(secondEntry.getKey());
	}

}
