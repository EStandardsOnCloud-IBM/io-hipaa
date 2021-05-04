package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.data.FieldInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class HIPAASerialOccurenceValidator extends HIPAASegmentValidator {
	private String segName;
	IData initialData;
	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		initialData =  data;
		segName = getHIPAASegmentValidationInfo().getSegmentName();
		validateRules(data, ruleInfo, hipaaValidationInfo);
		return null;
	}
	
	private void validateRules(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		
		FieldInfo fieldInfo = (FieldInfo) ruleInfo;
		String[] keys = ValuesEmulator.getKeys(data);
		// Validate serial occurrence of the fields
		validateFieldSerialOccurence(fieldInfo, data, keys, hipaaValidationInfo);
		// Validate fields min occurrence required if data contains value specified in rule
		validateFieldMinMaxOccurs(fieldInfo, data, keys, hipaaValidationInfo);
	}

	private void validateFieldMinMaxOccurs(FieldInfo fieldInfo, IData data, String[] keys, HIPAAXSDValidationInfo hipaaValidationInfo) {
		String filedValInSchema = fieldInfo.getValue();
		String fieldPosInSchema = fieldInfo.getFieldPos();
		if (keys == null && filedValInSchema == null && fieldPosInSchema == null)
			return;
		
		int fieldPosInData = -1;
		int occurenenceCounter = 0;
		for (int i = 0 ; i < keys.length ; i++) {
			Object fieldData = ValuesEmulator.get(data, keys[i]);
			try {
				// Implementing for composite values currently.
				if (fieldData instanceof IData) {
					String[] fieldKeys = ValuesEmulator.getKeys((IData)fieldData);
					int pos = Integer.parseInt(fieldPosInSchema);
					String tempData = (String) ValuesEmulator.get((IData)fieldData, fieldKeys[pos-1] );
					if (tempData != null && tempData.equals(filedValInSchema)) {
						if (occurenenceCounter == 0) 
							fieldPosInData = i;
						occurenenceCounter++;
					}
				}	
			} catch (Exception e) {		
				LoggerFactory.getValidationLogger().logTrace("Exception in HIPAASerialOccurenceValidator.validateFieldMinOccurs. Details : " + HIPAAUtils.getStackTraceMessage(e));
			}
		}
		int minOccur = -1;
		int maxOccur = -1;
		try {
			minOccur = fieldInfo.getMinOccur() != null ? Integer.parseInt(fieldInfo.getMinOccur()): -1;
			maxOccur = fieldInfo.getMaxOccur() != null ? Integer.parseInt(fieldInfo.getMaxOccur()) : -1;
		} catch (NumberFormatException e){
			LoggerFactory.getValidationLogger().logTrace("Exception in HIPAASerialOccurenceValidator.validateFieldMinOccurs. Details : " + HIPAAUtils.getStackTraceMessage(e));
		}
		if (fieldPosInData != -1 && ((minOccur != -1 && occurenenceCounter < minOccur) || (maxOccur != -1 && occurenenceCounter > maxOccur))) {
			String errMsg = LoggerFactory.getValidationLogger().getMessage(9083,segName);	
			//updateError(data, HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, errMsg, "", ""+fieldPosInData,  hipaaValidationInfo);
			updateError(data, HIPAAErrorCodes.ERROR_HIPAA_FIELD_SERIES_MAX_OCCUR, errMsg, "", ""+fieldPosInData,  hipaaValidationInfo);
		}
	}

	private HipaaError updateError(IData data, String errorCode, String errMsg, String fieldData, String pos, HIPAAXSDValidationInfo hipaaValidationInfo) {
		String segmentData = HipaaValidationProcessor.convertToHipaa(data, segName, getHipaaMessageDelimiters());
		/*HipaaError hipaaError = HIPAAErrorUtils.createError(errorCode,
				null, errMsg, fieldData, segmentData, segName, pos,
				hipaaValidationInfo);*/
		HipaaError hipaaError = HIPAAErrorUtils.createError(getTpaTransaction(),errorCode,
				null, errMsg, fieldData, segmentData, segName);
		hipaaError.setPosition(pos);
		hipaaError.setXsdInfo(hipaaValidationInfo);
		HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
		dataElementInfo.setIindetifier(pos);
		dataElementInfo.getErrors().add(hipaaError);
		getHIPAASegmentValidationInfo().addDataElementInfo(dataElementInfo);
		return hipaaError;
	}

	private void validateFieldSerialOccurence(FieldInfo fieldInfo, IData data, String[] keys, HIPAAXSDValidationInfo hipaaValidationInfo) {
		if (keys == null)
			return;
		String prvKey = "";
		Object prvFieldData = null;
		for (int i = 0 ; i < keys.length ; i++) {
			Object fieldData = ValuesEmulator.get(data, keys[i]);
			if (fieldData != null && prvFieldData == null && i > 0) {
				
				String errMsg = LoggerFactory.getValidationLogger().getMessage(9082,HIPAAUtils.processNamePrefix(keys[i]), HIPAAUtils.processNamePrefix(prvKey) );			
				HipaaError hipaaError = updateError(data, HIPAAErrorCodes.ERROR_HIPAA_IMPL_DPND_NOT_USED, errMsg, "", i+1 + "",  hipaaValidationInfo);
				hipaaError.setNotUsedElementPresent(true);
				break;
			}		
			prvFieldData = fieldData;
			prvKey = keys[i];
		}
	}
}
