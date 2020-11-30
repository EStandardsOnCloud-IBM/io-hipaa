package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.codesource.CodeSetManager;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

public class HIPAASegmentCodeSourceValidator extends HIPAASegmentValidator {

	private static final BaseLogger VALIDATION_LOGGER = LoggerFactory.getValidationLogger();



	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {	
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(
				data, ruleInfo);


		return validatecodeSource(ruleFieldValuesMap, ruleInfo,data, hipaaValidationInfo);
	}

	
	
	private HipaaError validatecodeSource(
			Map<String, String> ruleFieldValuesMap,
			HIPAARuleInfo ruleInfo,IData data, HIPAAXSDValidationInfo hipaaValidationInfo) {

		HipaaError error = null;
		Collection<String> values = ruleFieldValuesMap.values();
		if(values.size()!=2){
			throw new HipaaException("Could not get the expected fields for ruleInfo " + ruleInfo.getXsdNode() + " for pipeline data" + data);
		}
		Iterator<String> iter = values.iterator();
		String firstFieldValue = iter.next();
		String secondFieldValue = iter.next();
		
		if(HipaaStringUtils.isEmpty(secondFieldValue)) {
			return null;
		}
		
		//Lookup for the corresponding codesource
		String codeSource = ruleInfo.getCodeSourceListMap().get(firstFieldValue);
		
		if (HipaaStringUtils.isBlank(codeSource)) {			
			//Return a null error. No validation required to be done.
			return error;
		}
		
		CodeSetManager manager = CodeSetManager.getInstance();
		
		boolean isPresent = false;
		String errMsg = null;
		try {
			isPresent = manager.isCodePresent(secondFieldValue, codeSource);
		} catch(Exception e) {
			errMsg = VALIDATION_LOGGER.getMessage(9015, secondFieldValue, codeSource);
			VALIDATION_LOGGER.logDebug(9015, errMsg);
			isPresent = false;
			errMsg = e.getMessage();
		}
		
		if (!isPresent) {
			if (errMsg == null) {
				errMsg = LoggerFactory.getValidationLogger().getMessage(9003, secondFieldValue, codeSource);
			}
			error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, null, errMsg,
			                secondFieldValue, hipaaValidationInfo.getElementName());
			LinkedHashMap<String, String> tempMap = new LinkedHashMap<String, String>();
			Iterator<String> keyItr = ruleFieldValuesMap.keySet().iterator();
			String firstKey = keyItr.next();
			String secondKey = keyItr.next();
			tempMap.put(secondKey,  secondFieldValue);
			tempMap.put(firstKey, firstFieldValue);
			setErrorPosition(tempMap, error, null);
		}
		return error;
	}

}
