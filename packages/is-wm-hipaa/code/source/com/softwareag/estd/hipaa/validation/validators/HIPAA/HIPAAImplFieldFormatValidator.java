package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.data.HIPAAImplElementFormatInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.softwareag.estd.hipaa.validation.validators.FieldValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASegmentValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAAImplFieldFormatValidator extends HIPAASegmentValidator implements FieldValidator{
	
	HipaaMessageDelimiters hipaaMsgDelimiters;
	IData segmentData;
	IData initialData = null;
	Map<Integer, Integer> segmentNumberMap = null;
	HIPAADataElementValidationInfo dataElementValidationInfo = null;
	TPATransactionInfo tpaInfo = null;
	String nodeName = null;
	
	private static final Map<String, String> fieldFormatRegexMap = new HashMap<String,String>() {
		{
			put (HIPAAConstants.VALUE_GREATER_THEN_ONE, HIPAAConstants.GT1_REGEX);
			put (HIPAAConstants.VALUE_EMAIL_ADDRESS, HIPAAConstants.EMAIL_REGEX);
			put (HIPAAConstants.ZIPCODE, HIPAAConstants.ZIPCODE_REGEX);
			put (HIPAAConstants.USZIPPLUS4, HIPAAConstants.USZIPPLUS4_REGEX);
			put (HIPAAConstants.CAZIP, HIPAAConstants.CAZIP_REGEX);
		}
	} ;

	public void setSegmentInfo(String nodeName, HIPAADataElementValidationInfo dataElementValidationInfo, Map<Integer, Integer> segmentNumberMap,
			TPATransactionInfo tpaInfo, HipaaMessageDelimiters hipaaMsgDelimiters, IData segmentData, IData initialData) {
		this.dataElementValidationInfo = dataElementValidationInfo;
		this.segmentNumberMap = segmentNumberMap;
		this.tpaInfo = tpaInfo;
		this.hipaaMsgDelimiters = hipaaMsgDelimiters;
		this.segmentData = segmentData;
		this.initialData = initialData;
		this.nodeName = nodeName;
	}
	
	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(
				data, ruleInfo);
		return validateFieldFormat(ruleFieldValuesMap, ruleInfo,data, hipaaValidationInfo);
	}
	
	private HipaaError validateFieldFormat(Map<String, String> ruleFieldValuesMap, HIPAARuleInfo ruleInfo, IData data,
			HIPAAXSDValidationInfo hipaaValidationInfo) {
		HipaaError error = null;
		Collection<String> values = ruleFieldValuesMap.values();
		if(values.size()!=2){
			throw new HipaaException("Could not get the expected fields for ruleInfo " + ruleInfo.getXsdNode() + " for pipeline data" + data);
		}
		Iterator<String> itr = values.iterator();
		String firstFieldValue = itr.next();
		String secondFieldValue = itr.next();
	
		firstFieldValue = HipaaStringUtils.isBlank(firstFieldValue) ? "NULL" : firstFieldValue;
		String fieldFormat = ruleInfo.getElementDataFormatMap().get(firstFieldValue);
		
		if (HipaaStringUtils.isBlank(fieldFormat)) {			
			//Return a null error. No validation required.
			return error;
		}
		
		Set<String> fieldInfo = ruleFieldValuesMap.keySet();
		Iterator<String> fieldInfoItr = fieldInfo.iterator();
		String firstFieldkey= fieldInfoItr.next();
		String secondFieldkey= fieldInfoItr.next();

		String errorCode = HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA;
		// Rule1: Validating field format
		if (fieldFormat.endsWith("!n") && fieldFormat.length() > 2) {
			try {
				int length = Integer.parseInt(fieldFormat.substring(0, fieldFormat.indexOf("!n")));
				if (HipaaStringUtils.isEmpty(secondFieldValue) || !HipaaStringUtils.isNumeric(secondFieldValue)
						|| secondFieldValue.length() != length) {
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9068, firstFieldkey, firstFieldValue,
							secondFieldkey, length);
					error = HIPAAErrorUtils.createError(null, errorCode, null,
							errMsg, secondFieldValue, secondFieldkey);
					error.setPosition(HIPAAValidationUtils.getFieldPosition(secondFieldkey));
				}
			} catch (Exception exc) {
			}
		} else if (fieldFormat.equals("n") && !HipaaStringUtils.isInteger(secondFieldValue)) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9069, firstFieldkey, firstFieldValue,
					secondFieldkey);
			error = HIPAAErrorUtils.createError(null, errorCode, null, errMsg,
					secondFieldValue, secondFieldkey);
			error.setPosition(HIPAAValidationUtils.getFieldPosition(secondFieldkey));
		} else {
			String regex = fieldFormatRegexMap.get(fieldFormat);
			if (!HipaaStringUtils.isEmpty(regex) && !HipaaStringUtils.isEmpty(secondFieldValue) && !HipaaStringUtils.matchStringPattern(secondFieldValue, regex)) {
				String errMsg = null;
				if (HIPAAConstants.VALUE_EMAIL_ADDRESS.equals(fieldFormat)) 
					errMsg = LoggerFactory.getValidationLogger().getMessage(9079, secondFieldkey, secondFieldValue,
						firstFieldkey, firstFieldValue);
				else 
					errMsg = LoggerFactory.getValidationLogger().getMessage(9039, secondFieldValue, HIPAAConstants.validIDNumberFormat.get(fieldFormat));				
				String errCode = HIPAAErrorCodes.getRegexSpecificErrorCode(fieldFormat);
				errorCode = errCode != null ? errCode : errorCode;
				error = HIPAAErrorUtils.createError(null, errorCode, null, errMsg,
						secondFieldValue, secondFieldkey);
				error.setPosition(HIPAAValidationUtils.getFieldPosition(secondFieldkey));
			}
		}	
		return error;
	}
	
	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		HipaaError error = null;
		HIPAAImplElementFormatInfo  elementFormatInfo = validationInfo.getHipaaImplElementFormatInfo();
		if (elementFormatInfo != null && !HipaaStringUtils.isEmpty(data)) {
			
			// If field pattern is present.
			if (!HipaaStringUtils.isEmpty(elementFormatInfo.getFormat())) {
				error = checkIfPatternMatch(data, elementFormatInfo, validationInfo);
				HIPAAValidationUtils.updateDataElementError(error, validationInfo, nodeName, initialData, segmentData,
						dataElementValidationInfo, tpaInfo, hipaaMsgDelimiters);
			}
						
			// Field data should be 0 or a positive number.
			if (!HipaaStringUtils.isEmpty(elementFormatInfo.getNonNegative())) {
				error = checkIfFieldIsNegative(data, elementFormatInfo, validationInfo);
				HIPAAValidationUtils.updateDataElementError(error, validationInfo, nodeName, initialData, segmentData,
						dataElementValidationInfo, tpaInfo, hipaaMsgDelimiters);
			}
			
			// Field data should contain the decimal value as per defined rule.
			if (!HipaaStringUtils.isEmpty(elementFormatInfo.getMaxDecimalLen())) {
				error = checkFieldLength(data, elementFormatInfo, validationInfo);
				HIPAAValidationUtils.updateDataElementError(error, validationInfo, nodeName, initialData, segmentData,
						dataElementValidationInfo, tpaInfo, hipaaMsgDelimiters);
			}
		
			List<String> codeList = elementFormatInfo.getValidCodeList();
			// Field data should contain the code value as per defined rule.
			if (codeList != null && codeList.size() > 0) {
				error = checkCodeList(data, elementFormatInfo, validationInfo);
				HIPAAValidationUtils.updateDataElementError(error, validationInfo, nodeName, initialData, segmentData,
						dataElementValidationInfo, tpaInfo, hipaaMsgDelimiters);
			}
		}
		return null;
	}

	private HipaaError checkIfPatternMatch(String data, HIPAAImplElementFormatInfo elementFormatInfo,
			HIPAAXSDValidationInfo validationInfo) {
		String regex = fieldFormatRegexMap.get(elementFormatInfo.getFormat());
		if (!HipaaStringUtils.isEmpty(regex) && !HipaaStringUtils.matchStringPattern(data, regex)) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9077, validationInfo.getElementName(), data, regex);
			if (HIPAAConstants.VALUE_GREATER_THEN_ONE.equals(elementFormatInfo.getFormat())) {
				errMsg = LoggerFactory.getValidationLogger().getMessage(9078, validationInfo.getElementName(), data);
			} else if (HIPAAConstants.validIDNumberFormat.containsKey(HIPAAConstants.ZIPCODE)) {
				errMsg = "The data " + data +" is not in valid format. Expected format" + HIPAAConstants.validIDNumberFormat.get(HIPAAConstants.ZIPCODE);
			}
			return HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, null, errMsg, data, validationInfo
	                .getElementName());
		}
		return null;
	}

	private HipaaError checkCodeList(String data, HIPAAImplElementFormatInfo elementFormatInfo,
			HIPAAXSDValidationInfo validationInfo) {
		List<String> validcodes = elementFormatInfo.getValidCodeList();
		if (!validcodes.contains(data)) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9064, validationInfo.getElementName(), data, validcodes.toString());
			return HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, null, errMsg, data, validationInfo
	                .getElementName());
		}
		return null;
	}

	private HipaaError checkFieldLength(String data, HIPAAImplElementFormatInfo elementFormatInfo,
			HIPAAXSDValidationInfo validationInfo) {
		try {
			String decLen = elementFormatInfo.getMaxDecimalLen();
			int decimalPartLength = 0;
			int integralPartLength = 0;
			if (decLen.contains(HIPAAConstants.VALUE_DOT)) {
				integralPartLength = Integer.parseInt(decLen.substring(0,decLen.indexOf(HIPAAConstants.VALUE_DOT)));
				decimalPartLength = Integer.parseInt(decLen.substring(decLen.indexOf(HIPAAConstants.VALUE_DOT)+1));
			} else {
				decimalPartLength = Integer.parseInt(decLen.substring(decLen.indexOf(HIPAAConstants.VALUE_DOT)+1));
			}
			String integralDataPart = data;
			if (data.contains(HIPAAConstants.VALUE_DOT)) {
				integralDataPart = data.substring(data.indexOf(HIPAAConstants.VALUE_DOT));
				String decimalPart = data.substring(data.indexOf(HIPAAConstants.VALUE_DOT)+1);
				if (decimalPart != null && decimalPart.length() > decimalPartLength) {
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9065, validationInfo.getElementName(), data, decimalPartLength);
					return HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, null, errMsg, data, validationInfo
			                .getElementName());
				}
			} 
			if (integralDataPart != null && integralDataPart.length() > integralPartLength && integralPartLength > 0) {
				String errMsg = LoggerFactory.getValidationLogger().getMessage(9073, validationInfo.getElementName(), data, integralPartLength);
				return HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, null, errMsg, data, validationInfo
		                .getElementName());
			}
			
		} catch (Exception exc) {
		}
		return null;
	}

	private HipaaError checkIfFieldIsNegative(String data, HIPAAImplElementFormatInfo elementFormatInfo,
			HIPAAXSDValidationInfo validationInfo) {
		try {
			boolean nonNegative = Boolean.parseBoolean(elementFormatInfo.getNonNegative());
			if (data.startsWith(HIPAAConstants.VALUE_NEGATIVE_SIGN) && nonNegative) {
				String errMsg = LoggerFactory.getValidationLogger().getMessage(9066, validationInfo.getElementName(), data);
				return HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, null, errMsg, data, validationInfo
		                .getElementName());
			}
		} catch (Exception exc) {
		}
		return null;
	}
	

	@Override
	public HipaaError validate(String data, IData[] datas, HIPAAXSDValidationInfo validationInfo) {
		return null;
	}
}
