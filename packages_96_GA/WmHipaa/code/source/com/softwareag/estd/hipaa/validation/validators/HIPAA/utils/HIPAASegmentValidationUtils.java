package com.softwareag.estd.hipaa.validation.validators.HIPAA.utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.wm.app.tn.portal.Base64Util;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
import com.wm.util.coder.IDataBinCoder;

public class HIPAASegmentValidationUtils {

	
	private HIPAASegmentValidationUtils() {
	}


	public static Map<String, String> createRuleFieldsDetailsMap(IData data,
			HIPAARuleInfo ruleInfo) {
		
		String ruleSyntaxValue = ruleInfo.getSyntax();
		if(ruleSyntaxValue ==null) {
			throw new HipaaException("Rule syntax value is mandatory for rule " + ruleInfo);
		}
		
		LinkedHashMap<String, String> ruleFieldValuesMap = new LinkedHashMap<String, String>();
		
		List<String> ruleFields = getRuleFields(ruleSyntaxValue);
		for (String fieldName : ruleFields) {
			String fieldValue = ruleInfo.getSyntaxFieldMap().get(fieldName);
			String fieldValueFromIData = getFieldValueFromIData(data, fieldValue);
			ruleFieldValuesMap.put(fieldValue, fieldValueFromIData);
		}
		return ruleFieldValuesMap;
	}

	public static IData createRuleFieldsDetailsIdata(IData data, HIPAARuleInfo ruleInfo) {
		String ruleSyntaxValue = ruleInfo.getSyntax();
		if (ruleSyntaxValue == null) {
			throw new HipaaException("Rule syntax value is mandatory for rule " + ruleInfo);
		}

		IData ruleFieldValuesMap = IDataFactory.create();

		List<String> ruleFields = getRuleFields(ruleSyntaxValue);
		for (String fieldName : ruleFields) {
			String fieldValue = ruleInfo.getSyntaxFieldMap().get(fieldName);
			Object fieldValueFromIData = getFieldValueFromIDataAsObject(data, fieldValue);
			ValuesEmulator.put(ruleFieldValuesMap, fieldValue, fieldValueFromIData);
		}
		return ruleFieldValuesMap;
	}
	
	
	public static String getFieldValueFromIData(IData data, String fieldName) {
		String[] keys = ValuesEmulator.getKeys(data);
		String retVal = null;
		String[] allFieldValues = null;
		if (data != null && !HipaaStringUtils.isEmpty(fieldName)) {
			allFieldValues = fieldName.split("%%");
		}
		// For incremental validation
		if (allFieldValues != null && allFieldValues.length > 1) {
			IData childData = data;
			// Presuming the length of allfieldValues as 4 or 3 in this case
			// i.e parentLoop%%childLoop%%segmentName%%FieldName
			// or parentLoop%%segmentName%%FieldName
			// Assumption:- from parentLoop, the value of fieldName should be incremental
			fieldName = allFieldValues[0];
			keys = ValuesEmulator.getKeys(childData);
			fieldName = getIDataFieldName(keys, fieldName);
			Object allChildIDatas = ValuesEmulator.get(childData, fieldName);
			retVal = "0";
			if (allChildIDatas instanceof IData[]) {
				IData[] childIDataArray = (IData[]) allChildIDatas;
				for (int i = 0; i < childIDataArray.length; i++) {
					childData = childIDataArray[i];
					for (int k = 1; k <= allFieldValues.length - 2; k++) {
						childData = getChildData(childData, allFieldValues, k);
					}
					fieldName = getFieldName(childData, allFieldValues, allFieldValues.length - 1);
					if (childData == null || HipaaStringUtils.isEmpty(fieldName)) {
						return null;
					}
					retVal = retVal + "%%" + ValuesEmulator.getString(childData, fieldName);
				}
				return retVal;
			} else {
				childData = (IData) allChildIDatas;
				for (int k = 1; k <= allFieldValues.length - 2; k++) {
					childData = getChildData(childData, allFieldValues, k);
				}
				fieldName = getFieldName(childData, allFieldValues, allFieldValues.length - 1);
				if (childData == null || HipaaStringUtils.isEmpty(fieldName)) {
					return null;
				}
				//return retVal + "%%" + ValuesEmulator.getString(childData, fieldName);
				//return ValuesEmulator.getString(childData, fieldName);
				return allFieldValues.length== 2 ? ValuesEmulator.getString(childData, fieldName) : retVal + "%%" + ValuesEmulator.getString(childData, fieldName);

			}
		} else {
			for (int i = 0; i < keys.length; i++) {
				String fieldNameValue = null;
				String[] split = keys[i].split(":");
				if (split.length == 2) {
					fieldNameValue = split[1];
				} else {
					fieldNameValue = keys[i];
				}

				if (fieldNameValue.equals(fieldName)) {
					retVal = ValuesEmulator.getString(data, keys[i]);
					break;
				} else {
					if (ValuesEmulator.get(data, keys[i]) instanceof IData) {
						retVal = getFieldValueFromIData((IData) ValuesEmulator.get(data, keys[i]), fieldName);
						if (!HipaaStringUtils.isEmpty(retVal)) {
							return retVal;
						}
					}
				}
			}
		}
		return retVal;
	}
	
	public static Object getFieldValueFromIDataAsObject(IData data, String fieldName) {
		String[] keys = ValuesEmulator.getKeys(data);
		Object retVal = null;
		String[] allFieldValues = null;
		if (data != null && !HipaaStringUtils.isEmpty(fieldName)) {
			allFieldValues = fieldName.split("%%");
		}
		// For incremental validation
		if (allFieldValues != null && allFieldValues.length > 1) {
			IData childData = data;
			// Presuming the length of allfieldValues as 4 or 3 in this case
			// i.e parentLoop%%childLoop%%segmentName%%FieldName
			// or parentLoop%%segmentName%%FieldName
			// Assumption:- from parentLoop, the value of fieldName should be incremental
			fieldName = allFieldValues[0];
			keys = ValuesEmulator.getKeys(childData);
			fieldName = getIDataFieldName(keys, fieldName);
			Object allChildIDatas = ValuesEmulator.get(childData, fieldName);
			retVal = "0";
			ArrayList<IData> objectArray=new ArrayList<IData>();
			if (allChildIDatas instanceof IData[]) {
				IData[] childIDataArray = (IData[]) allChildIDatas;
				for (int i = 0; i < childIDataArray.length; i++) {
					childData = childIDataArray[i];
					for (int k = 1; k <= allFieldValues.length - 2; k++) {
						childData = getChildData(childData, allFieldValues, k);
					}
					fieldName = getFieldName(childData, allFieldValues, allFieldValues.length - 1);
					if (childData == null || HipaaStringUtils.isEmpty(fieldName)) {
						return null;
					}
					objectArray.add((IData) ValuesEmulator.get(childData, fieldName));
					
				}
				IData[] resultList = new IData[objectArray.size()];
				resultList = objectArray.toArray(resultList);
				return resultList;
			} else {
				childData = (IData) allChildIDatas;
				for (int k = 1; k <= allFieldValues.length - 2; k++) {
					childData = getChildData(childData, allFieldValues, k);
				}
				fieldName = getFieldName(childData, allFieldValues, allFieldValues.length - 1);
				if (childData == null || HipaaStringUtils.isEmpty(fieldName)) {
					return null;
				}
				return ValuesEmulator.get(childData, fieldName);

			}
		} else {
			for (int i = 0; i < keys.length; i++) {
				String fieldNameValue = null;
				String[] split = keys[i].split(":");
				if (split.length == 2) {
					fieldNameValue = split[1];
				} else {
					fieldNameValue = keys[i];
				}

				if (fieldNameValue.equals(fieldName)) {
					retVal = ValuesEmulator.get(data, keys[i]);
					break;
				} else {
					if (ValuesEmulator.get(data, keys[i]) instanceof IData) {
						retVal = getFieldValueFromIDataAsObject((IData) ValuesEmulator.get(data, keys[i]), fieldName);
						if (!HipaaStringUtils.isEmpty(retVal)) {
							return retVal;
						}
					}
				}
			}
		}
		return retVal;
	}
	
	private static IData getChildData(IData childData, String[] allFieldValues, int i) {
		if (childData == null) {
			return null;
		}
		String fieldName = getFieldName(childData, allFieldValues, i);
		childData = (IData) ValuesEmulator.get(childData, fieldName);
		return childData;
	}

	private static String getFieldName(IData childData, String[] allFieldValues, int i) {
		if (childData == null) {
			return null;
		}
		String fieldName = allFieldValues[i];
		String[] keys = ValuesEmulator.getKeys(childData);
		fieldName = getIDataFieldName(keys, fieldName);
		return fieldName;
	}

	private static String getIDataFieldName(String[] keys, String fieldName) {
		if (keys != null) {
			for (int i = 0; i < keys.length; i++) {
				String fieldNameValue = null;
				String[] split = keys[i].split(":");
				if (split.length == 2) {
					fieldNameValue = split[1];
				} else {
					fieldNameValue = keys[i];
				}

				if (fieldName.equals(fieldNameValue)) {
					return keys[i];
				}
			}
		}
		return fieldName;
	}

	public static List<String> getRuleFields(String ruleSyntax) {
			String ruleFields = getFieldPartInSyntax(ruleSyntax);
			
			int incr = 2;
			if (ruleFields.indexOf('_') != -1) {
				incr = 4;
			}
			ArrayList<String> fieldsList = new ArrayList<String>();
			for(int j=0;j<ruleFields.length()-1;j=j+incr) {
				String value = null;
				int startIndex = 0;
				int length = 0;
				if ((j + incr) > ruleFields.length()) {
					startIndex = j;
					length = ruleFields.length() - j;
				} else {
					startIndex = j;
					length = incr;
				}
				 value = new String(ruleFields.toCharArray(),startIndex,length);
				fieldsList.add("Field_"+ value);
			}
			
			return fieldsList;
		}
	
	public static String getFieldPartInSyntax (String ruleSyntax) {
		
		char[] ruleSyntaxCharArray = ruleSyntax.toCharArray();
		for (Character val : ruleSyntaxCharArray) {
			if (Character.isDigit(val)) {
				ruleSyntax = ruleSyntax.substring(ruleSyntax.indexOf(val));
				break;
			}
		}
		return ruleSyntax;
		
	}
	public static List<IData> getSegmentsData(IData data, String segmentName) {

		ArrayList<IData> idataList = new ArrayList<>();
		String[] keys;
		String[] allFieldValues = null;
		if (data != null && !HipaaStringUtils.isEmpty(segmentName)) {
			allFieldValues = segmentName.split("%%");
		}
		if (allFieldValues != null && allFieldValues.length > 1) {
			IData childData = data;
			segmentName = allFieldValues[0];
			keys = ValuesEmulator.getKeys(childData);
			segmentName = HIPAASegmentValidationUtils.getIDataFieldName(keys, segmentName);
			Object allChildIDatas = ValuesEmulator.get(childData, segmentName);
			if (allChildIDatas instanceof IData[]) {
				IData[] childIDataArray = (IData[]) allChildIDatas;
				for (int i = 0; i < childIDataArray.length; i++) {
					childData = childIDataArray[i];
					for (int k = 1; k <= allFieldValues.length - 1; k++) {
						childData = HIPAASegmentValidationUtils.getChildData(childData, allFieldValues, k);
					}
					idataList.add(childData);
				}
			} else if (allChildIDatas instanceof IData) {
				idataList.add(HIPAASegmentValidationUtils.getChildData((IData)allChildIDatas, allFieldValues, 1));
			}
		} else {
			idataList.add((IData) ValuesEmulator.get(data, segmentName));
		}
		return idataList;

	}
}
