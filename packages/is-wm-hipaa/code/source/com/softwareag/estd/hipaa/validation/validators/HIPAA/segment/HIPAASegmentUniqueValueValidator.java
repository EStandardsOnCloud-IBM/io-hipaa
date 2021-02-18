/**
* Copyright (c) 2013-2018 Software AG, Darmstadt, Germany 
* and/or Software AG USA Inc., Reston, VA, USA, and/or 
* its subsidiaries and or/its affiliates and/or their 
* licensors.
* Use, reproduction, transfer, publication or disclosure 
* is prohibited except as specifically provided for in your 
* License Agreement with Software AG.
*/
package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

/**
 * This is a validator which will validate the unique value is present across
 * the fields.
 *
 */
public class HIPAASegmentUniqueValueValidator extends HIPAASegmentValidator {

	private static final BaseLogger VALIDATION_LOGGER = LoggerFactory.getValidationLogger();

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(data, ruleInfo);

		return validateUniqueValues(ruleFieldValuesMap, ruleInfo, data, hipaaValidationInfo);
	}

	private HipaaError validateUniqueValues(Map<String, String> ruleFieldValuesMap, HIPAARuleInfo ruleInfo, IData data,
			HIPAAXSDValidationInfo hipaaValidationInfo) {

		HipaaError err = null;
		List<HipaaError> errors = new ArrayList<>();
		String errMsg = null;
		List<String> values = new ArrayList<>();
		// Iterate each of the field value and create an error object if the value is
		// not unique
		// when compared to the preceding field values
		for (Map.Entry<String, String> entry : ruleFieldValuesMap.entrySet()) {
			String key = entry.getKey();
			String value = entry.getValue();
			if (null != value) {
				if (!values.contains(value)) {
					values.add(value);
				} else {
					errMsg = VALIDATION_LOGGER.getMessage(9081, key);
					err = HIPAAErrorUtils.createError(getTpaTransaction(), HIPAAErrorCodes.ERROR_HIPAA_UNIQUE, null, errMsg, value,
							key);
					err.setPosition(HIPAAValidationUtils.getFieldPosition(err.getSegmentName()));
					// error.setRequiredElementMissing(true);
					err.setSyntax(ruleInfo.getSyntax());
					errors.add(err);
				}
			}
		}
		// Log Errors
		logErrors(data, hipaaValidationInfo, errors);
		return null;
	}

	private void logErrors(IData data, HIPAAXSDValidationInfo hipaaValidationInfo, List<HipaaError> errors) {
		HIPAASegmentValidationInfo segmentInfo = getHIPAASegmentValidationInfo();
		for (HipaaError error : errors) {
			if (error != null) {
				String childName = error.getSegmentName();
				String segmentName = hipaaValidationInfo.getElementName();
				String fullName = HIPAAUtils.getXSDInfoLookupNodename(segmentName, childName);
				error.setSegmentName(fullName);
				String convertedHipaaData = HipaaValidationProcessor.convertToHipaa(data, segmentName,
						getHipaaMessageDelimiters());
				// For Segment rules, there is no particular data which is failing, it is the
				// cross segment rules which are failing, so hipaa data and field data are same.
				error.setHipaaData(convertedHipaaData);
				HIPAADataElementValidationInfo dataInfo = new HIPAADataElementValidationInfo(error.getPosition());
				if (HIPAAValidationUtils.isSubFieldIData(fullName)) {
					HIPAAComponentValidationInfo compInfo = new HIPAAComponentValidationInfo(error.getPosition());
					compInfo.getErrors().add(error);
					dataInfo.getComponentInfoList().add(compInfo);
					dataInfo.setIindetifier(HIPAAValidationUtils.getFieldPosition(error.getSegmentName().substring(0,
							error.getSegmentName().lastIndexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) - 2)));
				} else {
					dataInfo.getErrors().add(error);
				}
				segmentInfo.getDataElementInfoList().add(dataInfo);
			}
		}
	}
}
