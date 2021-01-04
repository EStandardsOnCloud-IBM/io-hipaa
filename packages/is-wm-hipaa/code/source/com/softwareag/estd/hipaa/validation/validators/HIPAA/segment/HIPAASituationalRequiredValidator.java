package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.data.AndIfInfo;
import com.softwareag.estd.hipaa.validation.data.ConditionInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.data.IfInfo;
import com.softwareag.estd.hipaa.validation.data.ThenInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAASituationalRequiredValidator extends HIPAASegmentValidator{

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		return validateRuleSyntax(data,ruleInfo, hipaaValidationInfo);
	}

	
	private HipaaError validateRuleSyntax( IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {

		String syntax = ruleInfo.getSyntax();
		
		if(syntax == null) {
			throw new HipaaException("syntax is mandatory for situational required rule " + ruleInfo.getXsdNode());
		}
		
		List<String> ruleFields = HIPAASegmentValidationUtils.getRuleFields(syntax);

		if(ruleFields.isEmpty()) {
			throw new HipaaException("at least one rule info is required " + ruleInfo.getXsdNode());
		}
		
		// get the first field
		
		Map<String, String> syntaxFieldMap = ruleInfo.getSyntaxFieldMap();
		ConditionInfo conditionInfo = ruleInfo.getConditionInfo();

		
		if(conditionInfo == null) {
			throw new HipaaException("conditionInfo is mandatory for situational required rule " + ruleInfo.getXsdNode());
		}
		
		IfInfo ifInfo = conditionInfo.getIfInfo();
		if(ifInfo == null) {
			throw new HipaaException("ifInfo is mandatory for situational required rule " + ruleInfo.getXsdNode());
		}
		AndIfInfo andIfInfo = conditionInfo.getAndIfInfo();
		ThenInfo thenInfo = conditionInfo.getThenInfo();
		if(thenInfo == null) {
			throw new HipaaException("thenInfo is mandatory for situational required rule " + ruleInfo.getXsdNode());
		}
		
		String fieldName = ifInfo.getKey();
		String fieldValue = ifInfo.getValue();
		
		String ifFieldIDataKey = syntaxFieldMap.get(fieldName);
		String IDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, ifFieldIDataKey);
		
		// Rule1: if field01 is not equal to <value> then field02 is required
		// Also Inverse of it is true
		if (fieldValue.startsWith("~")) {
			String thenKeyName = thenInfo.getKey();
			String thenValue = thenInfo.getValue();
			String thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
			String thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, thenFieldIDataKey);
			fieldValue = fieldValue.replaceFirst("~", "");
			if (!fieldValue.equals(IDataFieldValue)) {
				if (thenValue.equals("Required") && HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9017, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, IDataFieldValue, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setRequiredElementMissing(true);
					return hipaaError;
				} else if (thenValue.equals("NotRequired") && !HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					// Rule3: If field01 is not <value>, then field 02 should not be present
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9063, ifFieldIDataKey, fieldValue, thenFieldIDataKey);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setNotUsedElementPresent(true);
					return hipaaError;
				} 
			} else {
				// Inverse of Rule1 is true
				// Rule2: if field01 is equal to <value> then field02 is not required
				if (thenValue.equals("Required") && !HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9035, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
				HipaaError hipaaError =
				        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null, hipaaValidationInfo
				                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setNotUsedElementPresent(true);
				return hipaaError;
				} else if (thenValue.equals("NotRequired") && HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					// Inverse of Rule3 is true
					// Rule: If field01 is <value>, then field 02 should present
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9017, ifFieldIDataKey, fieldValue, thenFieldIDataKey);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, "", null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setRequiredElementMissing(true);
					return hipaaError;

				}

			}
			return null;
		}
		
		if (IDataFieldValue == null) {
			int errorCode = 9030;
			String andIfFieldIDataKey = "";
			String andIfValue = "";
			// Adding Rule If field01 is not present then field02 is required
			// Adding Rule If field01 is not present and field02="<value>" then field03 is required
			if (fieldValue.equals("NotPresent")) {
				if (andIfInfo != null) {
					String andIfKey = andIfInfo.getKey();
					andIfValue = andIfInfo.getValue();
					andIfFieldIDataKey = syntaxFieldMap.get(andIfKey);
					String andIfIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, andIfFieldIDataKey);
					if (!andIfValue.equals(andIfIDataFieldValue)) {
						return null;
					}
					errorCode = 9031;
				}
				String thenKeyName = thenInfo.getKey();
				String thenValue = thenInfo.getValue();
				String thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
				String thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, thenFieldIDataKey);
				if (thenValue.equals("Required") && thenIDataFieldValue == null) {
					String errMsg =
					        LoggerFactory.getValidationLogger()
					                .getMessage(errorCode, ifFieldIDataKey, thenFieldIDataKey, andIfFieldIDataKey, andIfValue);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, "", null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setRequiredElementMissing(true);
					hipaaError.setSyntax(syntax);
					return hipaaError;
				} else if (thenValue.equals("NotRequired") && thenIDataFieldValue != null) {
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9061, ifFieldIDataKey,
							thenFieldIDataKey);
					HipaaError hipaaError = HIPAAErrorUtils.createError(
							HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg,
							thenIDataFieldValue, null, hipaaValidationInfo.getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// Set the errorFieldData
					HipaaMessageDelimiters hipaaMsgDelimiters = getHipaaMessageDelimiters();
					if (hipaaMsgDelimiters != null) {
						String convertedHipaaData = HipaaValidationProcessor.convertToHipaa(data, hipaaValidationInfo.getElementName(),
								hipaaMsgDelimiters);
						char segmentDelimiter = hipaaMsgDelimiters.getSegmentDelimiter();
						char dataElementDelimiter = hipaaMsgDelimiters.getDataElementDelimiter();
						if (convertedHipaaData != null) {
							String segmentData = convertedHipaaData.substring(0,
									convertedHipaaData.indexOf(segmentDelimiter));
							String[] dataElements = segmentData.split("\\" + dataElementDelimiter); // Escape the
																									// delimiter
							if (dataElements != null
									&& dataElements.length >= Integer.valueOf(hipaaError.getPosition())) {
								// Set the errorFieldData
								hipaaError.setErrorFieldData(dataElements[Integer.valueOf(hipaaError.getPosition())]);
							}
						}
					}
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setNotUsedElementPresent(true);
					hipaaError.setSyntax(syntax);
					return hipaaError;
				}
			}
			return null;
		}
		
/*		// Rule1: if field01 is not equal to <value> then field02 is required
		// Also Inverse of it is true
		if (fieldValue.startsWith("~")) {
			String thenKeyName = thenInfo.getKey();
			String thenValue = thenInfo.getValue();
			String thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
			String thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, thenFieldIDataKey);
			fieldValue = fieldValue.replaceFirst("~", "");
			if (!fieldValue.equals(IDataFieldValue)) {
				if (thenValue.equals("Required") && HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9017, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, IDataFieldValue, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					return hipaaError;
				} else if (thenValue.equals("NotRequired") && !HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					// Rule3: If field01 is not <value>, then field 02 should not be present
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9025, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					return hipaaError;
				} 
			} else {
				// Inverse of Rule1 is true
				// Rule2: if field01 is equal to <value> then field02 is not required
				if (thenValue.equals("Required") && !HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9035, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
				HipaaError hipaaError =
				        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null, hipaaValidationInfo
				                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
				return hipaaError;
				} else if (thenValue.equals("NotRequired") && HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					// Inverse of Rule3 is true
					// Rule: If field01 is <value>, then field 02 should present
					String errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9017, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, "", null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					return hipaaError;

				}

			}
			return null;
		}*/

	
		//Rule1: if field01 is present and is equal to one of the values present in the value list, then field02 is required
		String[] fieldValues = fieldValue.split("%%");
		if (fieldValues.length > 1) {
			List<String> fieldValueList = Arrays.asList(fieldValues);
			if (fieldValueList.contains(IDataFieldValue)) {
				String thenKeyName = thenInfo.getKey();
				String thenValue = thenInfo.getValue();

				String thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
				String thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, thenFieldIDataKey);
				if ((thenValue.equals("Required") && thenIDataFieldValue == null)) {
					String errMsg =
					        LoggerFactory
					                .getValidationLogger()
					                .getMessage(9017, ifFieldIDataKey, HipaaStringUtils.convertListToString(fieldValueList), thenFieldIDataKey);
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, "", null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setRequiredElementMissing(true);
					return hipaaError;
				} else if (thenValue.equals("NotRequired") && !HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					Object data1 = HIPAASegmentValidationUtils.getFieldValueFromIDataAsObject(data, thenFieldIDataKey);
					// TODO need to correct this
					String errorFieldData = thenIDataFieldValue;
					if (data1 instanceof IData) {
						errorFieldData = "";
					}
					//System.out.println("data " + HipaaValidationProcessor.convertToHipaa((IData) data1, thenFieldIDataKey,hipaaMsgDelimiters));
					String errMsg =
					        LoggerFactory
					                .getValidationLogger()
					                .getMessage(9059, ifFieldIDataKey, HipaaStringUtils.convertListToString(fieldValueList), thenFieldIDataKey);
					/*HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);*/
					HipaaError hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, errorFieldData, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setNotUsedElementPresent(true);
					return hipaaError;
				}
			}
		}
		// Rule: if field01 is present and is equal to not one of the values present in the
		// value list, then field02 is required/not required
		String[] fldValues = fieldValue.split("%~%"); //Separator is %~%
		if (fldValues.length > 1) {
			List<String> fieldValueList = Arrays.asList(fldValues);
			if (!fieldValueList.contains(IDataFieldValue)) {
				String thenKeyName = thenInfo.getKey();
				String thenValue = thenInfo.getValue();

				String thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
				String thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data,
						thenFieldIDataKey);
				if ((thenValue.equals("Required") && thenIDataFieldValue == null)) {
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9071, ifFieldIDataKey,
							HipaaStringUtils.convertListToString(fieldValueList), thenFieldIDataKey);
					HipaaError hipaaError = HIPAAErrorUtils.createError(
							HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg, "", null,
							hipaaValidationInfo.getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setRequiredElementMissing(true);
					return hipaaError;
				} else if (thenValue.equals("NotRequired") && !HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
					Object data1 = HIPAASegmentValidationUtils.getFieldValueFromIDataAsObject(data, thenFieldIDataKey);
					// TODO need to correct this
					String errorFieldData = thenIDataFieldValue;
					if (data1 instanceof IData) {
						errorFieldData = "";
					}
					// System.out.println("data " + HipaaValidationProcessor.convertToHipaa((IData)
					// data1, thenFieldIDataKey,hipaaMsgDelimiters));
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9072, ifFieldIDataKey,
							HipaaStringUtils.convertListToString(fieldValueList), thenFieldIDataKey);
					/*
					 * HipaaError hipaaError = HIPAAErrorUtils
					 * .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED,
					 * ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null,
					 * hipaaValidationInfo .getElementName(), null, hipaaValidationInfo);
					 */
					HipaaError hipaaError = HIPAAErrorUtils.createError(
							HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, ruleInfo.getSNIPLevel(), errMsg,
							errorFieldData, null, hipaaValidationInfo.getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
					hipaaError.setSyntax(syntax);
					hipaaError.setNotUsedElementPresent(true);
					return hipaaError;
				}
			}
		}
		//This covers 3 types of rules. Example rules are
		//Rule1: if field01 is present, then field02 is required
		//Rule2: If field01 is ACH, then field02 is required
		//Rule3: If field01 is ACH, then field 02 should not be present
		
		if(fieldValue.equalsIgnoreCase("IsPresent") || fieldValue.indexOf(IDataFieldValue) != -1) {
			
			String thenKeyName = thenInfo.getKey();
			String thenValue = thenInfo.getValue();
			String thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
			String thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, thenFieldIDataKey);
			//VIHE: adding this condition for, if field A is present then atleast field B or field C should present
			if (andIfInfo != null && thenValue.equals("Required") && thenIDataFieldValue == null)
			{
				String errMsg = "";
				HipaaError hipaaError = null;
				String andIfKey = andIfInfo.getKey();
				String andIfValue = andIfInfo.getValue();
				String andIfFieldIDataKey = syntaxFieldMap.get(andIfKey);
				String andIfIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, andIfFieldIDataKey);
				if (andIfValue !=null)
				{
					if (andIfValue.equals("NotPresent") && andIfIDataFieldValue == null ) {
						errMsg = LoggerFactory.getValidationLogger().getMessage(9056, ifFieldIDataKey, andIfFieldIDataKey, thenFieldIDataKey);
						hipaaError =
						        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED,
						                ruleInfo.getSNIPLevel(), errMsg, fieldValue, null,
						                hipaaValidationInfo.getElementName(), null, hipaaValidationInfo);
						setErrorPosition(syntaxFieldMap, hipaaError, thenInfo.getKey());
						// WMH-443 : setting element key which triggered situational requirement
						hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
						hipaaError.setRequiredElementMissing(true);
						hipaaError.setSyntax(syntax);
					}
					// Rule: If field01 is equal to value and field02 is present then field03 is required.
					else if (fieldValue.equals(IDataFieldValue) && andIfValue.equals("Present") && andIfIDataFieldValue != null ) {
						
						errMsg = LoggerFactory.getValidationLogger().getMessage(9060, ifFieldIDataKey,fieldValue, andIfFieldIDataKey, thenFieldIDataKey);
						hipaaError =
						        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED,
						                ruleInfo.getSNIPLevel(), errMsg, "", null,
						                hipaaValidationInfo.getElementName(), null, hipaaValidationInfo);
						setErrorPosition(syntaxFieldMap, hipaaError, thenInfo.getKey());
						// WMH-443 : setting element key which triggered situational requirement
						hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
						hipaaError.setRequiredElementMissing(true);
						hipaaError.setSyntax(syntax);
					}
				} 
				return hipaaError;
			}
			
			if((thenValue.equals("Required") && thenIDataFieldValue == null) || (thenValue.equals("NotRequired") && !HipaaStringUtils.isEmpty(thenIDataFieldValue))) {
				String errMsg = null;
				boolean notUsedElementPresent = false;
				boolean requiredElementMissing = false;
				if (fieldValue.equalsIgnoreCase("IsPresent")) {
					notUsedElementPresent = thenValue.equals("NotRequired")
							&& HipaaStringUtils.isEmpty(thenIDataFieldValue) ? true : false;
					errMsg = thenValue.equals("NotRequired")
							? LoggerFactory.getValidationLogger().getMessage(9075, ifFieldIDataKey, thenFieldIDataKey)
							: LoggerFactory.getValidationLogger().getMessage(9018, ifFieldIDataKey, thenFieldIDataKey);
				} else if (thenValue.equals("Required")) {
					requiredElementMissing = HipaaStringUtils.isEmpty(thenIDataFieldValue) ? true : false;
					errMsg = LoggerFactory.getValidationLogger().getMessage(9017, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
				} else if (thenValue.equals("NotRequired")) {
					notUsedElementPresent = HipaaStringUtils.isEmpty(thenIDataFieldValue) ? true : false;
					errMsg = LoggerFactory.getValidationLogger().getMessage(9025, ifFieldIDataKey, IDataFieldValue, thenFieldIDataKey);
				}
				String fieldData =  HipaaStringUtils.isEmpty(thenIDataFieldValue) ? "" : thenIDataFieldValue;
				HipaaError hipaaError =
				        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED,
				                ruleInfo.getSNIPLevel(), errMsg, fieldData, null,
				                hipaaValidationInfo.getElementName(), null, hipaaValidationInfo);
				setErrorPosition(syntaxFieldMap, hipaaError, thenInfo.getKey());
				// WMH-443 : setting element key which triggered situational requirement
				hipaaError.setSituationalTriggerElement(ifFieldIDataKey);
				hipaaError.setSyntax(syntax);
				hipaaError.setRequiredElementMissing(requiredElementMissing);
				hipaaError.setNotUsedElementPresent(notUsedElementPresent);
				return hipaaError;
			}
		}
		
		return null;
	}

}
