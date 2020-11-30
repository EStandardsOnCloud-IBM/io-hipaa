package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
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

public class HIPAASituationalFixedValueValidator extends HIPAASegmentValidator{

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		return validateRuleSyntax(data,ruleInfo, hipaaValidationInfo);
	}

	
	private HipaaError validateRuleSyntax( IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {


	//	hipaaError.setFieldDetails(detailsNode);
		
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
		ThenInfo thenInfo = conditionInfo.getThenInfo();
		if(thenInfo == null) {
			throw new HipaaException("thenInfo is mandatory for situational required rule " + ruleInfo.getXsdNode());
		}
		
		String fieldName = ifInfo.getKey();
		String fieldValue = ifInfo.getValue();
		
		
		String IfFieldIDataKey = syntaxFieldMap.get(fieldName);
		String IDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, IfFieldIDataKey);
		// If the negation check is present and the corresponding value is null, set to
		// empty string value.
		if (fieldValue.startsWith("~") && IDataFieldValue == null) {
			IDataFieldValue = "";
		} else if (IDataFieldValue == null) {
			return null;
		}
		String thenKeyName = thenInfo.getKey();
		String thenValue = thenInfo.getValue();
		String thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
		String thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, thenFieldIDataKey);


		String errMsg =
		        LoggerFactory.getValidationLogger().getMessage(9016, IfFieldIDataKey, IDataFieldValue,
		                thenFieldIDataKey, thenValue);
		HipaaError hipaaError =
		        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE,
		                ruleInfo.getSNIPLevel(), errMsg, thenValue, null, hipaaValidationInfo.getElementName(), null,
		                hipaaValidationInfo);
		setErrorPosition(syntaxFieldMap, hipaaError, thenInfo.getKey());
		
		// WMH-443 : setting element key which triggered situational requirement
		hipaaError.setSituationalTriggerElement(IfFieldIDataKey);
		hipaaError.setSyntax(syntax);
		
		if (fieldValue.startsWith("~")) {
			thenKeyName = thenInfo.getKey();
			thenValue = thenInfo.getValue();
			thenFieldIDataKey = syntaxFieldMap.get(thenKeyName);
			thenIDataFieldValue = HIPAASegmentValidationUtils.getFieldValueFromIData(data, thenFieldIDataKey);
			fieldValue = fieldValue.replaceFirst("~", "");
			if (!fieldValue.equals(IDataFieldValue)) {
				if (!HipaaStringUtils.isEmpty(thenValue) && thenValue.equals(thenIDataFieldValue)) {
					// Rule4: If field01 is not <value>, then field 02 should not be then value.
					errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9058, thenFieldIDataKey, IfFieldIDataKey, fieldValue, thenFieldIDataKey, thenIDataFieldValue);
					hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(IfFieldIDataKey);
					hipaaError.setSyntax(syntax);
					return hipaaError;
				}
			} 
			return null;
		}
		
		if (thenValue.equals("Optional")) {
			if (!fieldValue.equals(IDataFieldValue) && !HipaaStringUtils.isEmpty(thenIDataFieldValue)) {
				// if ((fieldValue.equals(IDataFieldValue) && HipaaStringUtils.isEmpty(thenIDataFieldValue)))
				// {
				// hipaaError.setErrorFieldData(IDataFieldValue);
				// return hipaaError;
				// } else
				errMsg =
				        LoggerFactory.getValidationLogger().getMessage(9024, IfFieldIDataKey, fieldValue,
				                thenFieldIDataKey, thenValue);
				hipaaError.setErrorMsg(errMsg);
				hipaaError.setErrorFieldData(thenIDataFieldValue);
				return hipaaError;
			}
		} else if (fieldValue.indexOf(IDataFieldValue) != -1) {
			// Rule1: if field01 is equal to <value1> then field02 should equal to <value2>
			if (!HipaaStringUtils.isEmpty(thenValue) && thenValue.contains("%%")) {
				List<String> thenValueList = Arrays.asList(thenValue.split("%%"));
				if (!thenValueList.contains(thenIDataFieldValue)) {
					// Rule5: If field01 is <value>, then field 02 should be one the value from thenValue list.
					errMsg =
					        LoggerFactory.getValidationLogger().getMessage(9062, thenFieldIDataKey, IfFieldIDataKey, fieldValue, thenFieldIDataKey, thenValueList.toString());
					hipaaError =
					        HIPAAErrorUtils
					                .createError(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, ruleInfo.getSNIPLevel(), errMsg, thenIDataFieldValue, null, hipaaValidationInfo
					                        .getElementName(), null, hipaaValidationInfo);
					hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
					hipaaError.setSegmentName(thenFieldIDataKey);
					// WMH-443 : setting element key which triggered situational requirement
					hipaaError.setSituationalTriggerElement(IfFieldIDataKey);
					hipaaError.setSyntax(syntax);
					return hipaaError;
				}
			} else if (thenIDataFieldValue == null || !thenValue.equals(thenIDataFieldValue)) {
				hipaaError.setErrorFieldData(thenIDataFieldValue);
				return hipaaError;
			} 
		} else if (!HipaaStringUtils.isEmpty(IDataFieldValue) && fieldValue.equals(IDataFieldValue)) {
			// Rule1: if field01 is equal to <value1> then field02 should equal to <value2>
			if (HipaaStringUtils.isEmpty(thenIDataFieldValue) || !thenValue.equals(thenIDataFieldValue)) {
				errMsg = LoggerFactory.getValidationLogger().getMessage(9016, IfFieldIDataKey, IDataFieldValue,
						thenFieldIDataKey, thenValue);
				hipaaError.setErrorMsg(errMsg);
				hipaaError.setErrorFieldData(thenIDataFieldValue);
				hipaaError.setPosition(HIPAAValidationUtils.getFieldPosition(thenFieldIDataKey));
				return hipaaError;
			}

		}

		return null;
	}

}
