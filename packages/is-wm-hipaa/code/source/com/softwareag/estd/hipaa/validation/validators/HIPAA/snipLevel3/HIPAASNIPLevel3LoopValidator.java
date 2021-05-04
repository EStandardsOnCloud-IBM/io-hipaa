package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.BalanceValidObj;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAABalanceValidationInfoElement;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;

public class HIPAASNIPLevel3LoopValidator {

	// Used to store all the segment related balance validation info which does not have formula element
	HashMap<String, ArrayList<HIPAABalanceValidationInfoElement>> snipLevel3Map = new HashMap<>();
	// Used to store all the Loop related balance validation info which has formula element and also used
	// while validating for snip level 3 errors based by parsing each of the key
	HashMap<String, ArrayList<HIPAABalanceValidationInfoElement>> formulaSegmentHashMap = new HashMap<>();
	// This is used to link the loop segment and element value to which it maps(both has to be part of same
	// parent loop)
	HashMap<String, HashMap<String, HIPAABalanceValidationInfoElement>> forumlaLinkMap = new HashMap<>();

	// This is used to store all the values present in a single segement (say CAS03,CAS05,CAS08...)
	Map<String, HashMap<String, ArrayList<String[]>>> loopLinkDataMap =
	        new HashMap<String, HashMap<String, ArrayList<String[]>>>();
	// This is used to store loop link elements (say primary loop/segment/element to secondary
	// loop/segment/element value)
	Map<String, HashMap<String, ArrayList<String>>> elemLinkDataMap =
	        new HashMap<String, HashMap<String, ArrayList<String>>>();

	String currentLoopIdentifier;
	private String clm02Val;

	public String getClm02Val() {
		return clm02Val;
	}

	public void setClm02Val(String clm02Val) {
		this.clm02Val = clm02Val;
	}

	public String getCurrentLoopIdentifier() {
		return currentLoopIdentifier;
	}

	public HIPAASNIPLevel3LoopValidator(String primEementLinkIdDataValue) {
		this.currentLoopIdentifier = primEementLinkIdDataValue;
	}

	public ArrayList<String[]> getLoopLinkDataMap(String uniqID, String key) {
		HashMap<String, ArrayList<String[]>> allKeyValuePair = loopLinkDataMap.get(uniqID);
		ArrayList<String[]> allValues=null;
		if(allKeyValuePair != null) {
			allValues= allKeyValuePair.get(key);
		}
		return allValues;
	}
	
	public void updateLoopLinkDataMap(String uniqID, String primEementLinkIdDataValue, String[] values) {
		HashMap<String, ArrayList<String[]>> allkeyValuePairs = loopLinkDataMap.get(uniqID);
		if (allkeyValuePairs == null) {
			allkeyValuePairs = new HashMap<>();
		}
		ArrayList<String[]> allValues = allkeyValuePairs.get(primEementLinkIdDataValue);
		if (allValues == null) {
			allValues = new ArrayList<>(24);
		}
		allValues.add(values);
		allkeyValuePairs.put(primEementLinkIdDataValue, allValues);
		loopLinkDataMap.put(uniqID, allkeyValuePairs);
	}

	public void addBalValInfo(HIPAABalanceValidationInfoElement balanceValidInfoElem) {
		BalanceValidObj balInfoObj = balanceValidInfoElem.getBalanceValidObj();
		if (balanceValidInfoElem.getFormula() != null) {
			String key =
			        HIPAAValidationUtils.getKeyValueForBalValidation(balInfoObj.getSegmentInfo(),
			                balInfoObj.getUniqueId());
			// ArrayList<HIPAABalanceValidationInfoElement> arrayList = snipLevel3Map.get(key);
			// if (arrayList == null) {
			// arrayList = new ArrayList<HIPAABalanceValidationInfoElement>();
			// }
			// snipLevel3Map.put(key, arrayList);
			ArrayList<HIPAABalanceValidationInfoElement> balValidInfoItems = formulaSegmentHashMap.get(key);
			if (balValidInfoItems == null) {
				balValidInfoItems = new ArrayList<>();
			}
			balValidInfoItems.add(balanceValidInfoElem);
			formulaSegmentHashMap.put(key, balValidInfoItems);
		} else {
			// If there is no formula present in the balance validation object then use uniqId as the key
			String key = balInfoObj.getUniqueId();
			ArrayList<HIPAABalanceValidationInfoElement> arrayList = snipLevel3Map.get(key);
			if (arrayList == null) {
				arrayList = new ArrayList<HIPAABalanceValidationInfoElement>();
			}
			arrayList.add(balanceValidInfoElem);
			snipLevel3Map.put(key, arrayList);
		}
	}

	public void validate() {
		// For all the formulas which are present in the schema, we need to loop
		setClm02Val(formulaSegmentHashMap.get(HIPAAConstants.CLM02_VAL_FORMULA_KEY).get(0).getValue());
		Set<String> allKeys = formulaSegmentHashMap.keySet();
		for (String key : allKeys) {
			// Get each of the segment which are associated with the formula
			ArrayList<HIPAABalanceValidationInfoElement> balanceValidatorElementList = formulaSegmentHashMap.get(key);
			for (HIPAABalanceValidationInfoElement balanceValidatorElem : balanceValidatorElementList) {
				if (balanceValidatorElem.getFormula() != null) {
					HIPAASNIPLevel3ValidatorInterface validator =
					        HIPAASNIPLevel3ValidatorFactory.getValidtor(this, balanceValidatorElem);
					validator.validate();
				}
			}
		}
	}


	String getChildrenKey(String key) {
		return key.substring(key.lastIndexOf("(") + 1, key.lastIndexOf(")"));
	}

	public void updateError(String errorMsg, HIPAABalanceValidationInfoElement balanceValidatorElem, String finalValue) {
		HipaaError hipaaError =
		        HIPAAErrorUtils.createError(balanceValidatorElem.getTpaTransactioninfo(),
		                HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, null, errorMsg, finalValue,
		                balanceValidatorElem.getHipaaData(), balanceValidatorElem.getElementName());
		String fieldPosition = HIPAAValidationUtils.getFieldPosition(balanceValidatorElem.getElementName());
		hipaaError.setPosition(fieldPosition);
		HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
		dataElementInfo.getErrors().add(hipaaError);
		balanceValidatorElem.getSegmentValidationInfo().addDataElementInfo(dataElementInfo);
	}

	public void updateSegElemLinkDataMap(String uniqIdDataValue, String elementLinkIdDataValue,
	        String seconElemLinkIdDataValue) {
		HashMap<String, ArrayList<String>> allkeyValuePairs = elemLinkDataMap.get(uniqIdDataValue);
		if (allkeyValuePairs == null) {
			allkeyValuePairs = new HashMap<>();
		}
		ArrayList<String> allValues = allkeyValuePairs.get(elementLinkIdDataValue);
		if (allValues == null) {
			allValues = new ArrayList<>(24);
		}
		allValues.add(seconElemLinkIdDataValue);
		allkeyValuePairs.put(elementLinkIdDataValue, allValues);
		elemLinkDataMap.put(uniqIdDataValue, allkeyValuePairs);

	}

	public Float getSegElemLinkDataMapSum(String uniqIdDataValue, String elementLinkIdDataValue) {
		HashMap<String, ArrayList<String>> allElemValues = elemLinkDataMap.get(uniqIdDataValue);
		Float sum = (float) 0;
		if (allElemValues != null) {
			ArrayList<String> values = allElemValues.get(elementLinkIdDataValue);
			if (values == null || values.size() == 0) {
				return sum;
			}
			for (int i = 0; i < values.size(); i++) {
				sum = sum + Float.valueOf(values.get(i));
			}
		}
		return sum;
	}

	public HIPAABalanceValidationInfoElement getForumlaLinkMapValues(String uniqueLinkId,
	        String primEementLinkIdDataValue) {
		HashMap<String, HIPAABalanceValidationInfoElement> mapValues = forumlaLinkMap.get(uniqueLinkId);
		if (mapValues == null) {
			return null;
		}
		return mapValues.get(primEementLinkIdDataValue);
	}

	public void updatFormulaLinkMap(String uniqueLinkId, String primEementLinkIdDataValue,
	        HIPAABalanceValidationInfoElement balanceValidInfoElem) {
		HashMap<String, HIPAABalanceValidationInfoElement> mapValues = getForumlaLinkMapValues(uniqueLinkId);
		if (mapValues == null) {
			mapValues = new HashMap<>();
		}
		mapValues.put(primEementLinkIdDataValue, balanceValidInfoElem);
		forumlaLinkMap.put(uniqueLinkId, mapValues);

	}

	public HashMap<String, HIPAABalanceValidationInfoElement> getForumlaLinkMapValues(String uniqueLinkId) {
		return forumlaLinkMap.get(uniqueLinkId);
	}

	public HashMap<String, ArrayList<HIPAABalanceValidationInfoElement>> getSnipLevel3Map() {
		return snipLevel3Map;
	}

	public HashMap<String, HashMap<String, HIPAABalanceValidationInfoElement>> getForumlaLinkMap() {
		return forumlaLinkMap;
	}

	public void setCurrentLoopIdentifier(String primEementLinkIdDataValue) {
		this.currentLoopIdentifier = primEementLinkIdDataValue;

	}
	
	/**
	 * Compares the calculated value and source value using either the configuration 'wm.hipaa.pattern.roundOff' if set
	 * or using the source value. It uses default "#.#" pattern if the configuration is set and fraction part length
	 * of source value is greater then fraction part length of calculated value.
	 * 
	 * @param pattern
	 * @param data
	 * @return
	 */
	public static String generateErrMsgIfNotEqual(Double calculatedVal, String srcVal, int errorCode, Object obj1, Object obj2,
			Object obj3) {
		String errorMsg = null;
		try {
			// Fetching configuration 'wm.hipaa.pattern.roundOff'
			String pattern = HipaaConfig.getValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
			if (HipaaStringUtils.isEmpty(srcVal)) {
				if(calculatedVal != 0) {
					return errorMsg = LoggerFactory.getValidationLogger().getMessage(errorCode, obj1, srcVal, calculatedVal,
							obj2, obj3);
				}
			}
			// Replacing comma in source value if present. eg. 23,100.94
			srcVal = srcVal.replace(",", "");

			// Setting default pattern "#.#" if the configuration is set and fraction part
			// length
			// of source value is greater then fraction part length of calculated value.
			int srcDecPartLen = srcVal.indexOf(HIPAAConstants.VALUE_DOT) != -1
					? srcVal.length() - srcVal.indexOf(HIPAAConstants.VALUE_DOT) - 1
					: 0;
			String expectdVal = String.valueOf(calculatedVal);
			if (pattern != null && srcVal.contains(HIPAAConstants.VALUE_DOT)
					&& expectdVal.contains(HIPAAConstants.VALUE_DOT)) {
				int expectedDecPartLen = expectdVal.indexOf(HIPAAConstants.VALUE_DOT) != -1
						? expectdVal.length() - expectdVal.indexOf(HIPAAConstants.VALUE_DOT) - 1
						: 0;
				if (srcDecPartLen > expectedDecPartLen) {
					pattern = HIPAAConstants.ROUNDOFF_PATTERN_DEFAULT;
				}
			}

			LoggerFactory.getGeneralLogger().logTrace(1000, "Pattern used for round off is : " + pattern);
			double roundedOffSrc = 0;
			double roundedOffCal = 0;
			// Rounding off using the pattern set using configuration and comparing the
			// rounded off value.
			if (!HipaaStringUtils.isEmpty(pattern)) {
				roundedOffCal = Double.parseDouble(HIPAAUtils.roundOffUsingPattern(calculatedVal, pattern));
				roundedOffSrc = Double
						.parseDouble(HIPAAUtils.roundOffUsingPattern(Double.parseDouble(srcVal), pattern));

			}
			// Rounding off using the source value present in input hipaa message and
			// comparing the rounded off value.
			else {
				roundedOffCal = Double.parseDouble(HIPAAUtils.roundOffUsingSource(calculatedVal, srcDecPartLen));
				roundedOffSrc = Double
						.parseDouble(HIPAAUtils.roundOffUsingSource(Double.parseDouble(srcVal), srcDecPartLen));
			}
			if (roundedOffSrc != roundedOffCal) {
				errorMsg = LoggerFactory.getValidationLogger().getMessage(errorCode, obj1, srcVal, roundedOffCal,
						obj2, obj3);
			}
		} catch (Exception e) {
			LoggerFactory.getGeneralLogger().logTrace(1000, "An exception occured while comparing calculatedVal : "
					+ calculatedVal + " soruceValue : " + srcVal + " error : " + HIPAAUtils.getStackTraceMessage(e));
		}
		return errorMsg;
	}
}
