package com.softwareag.estd.hipaa.validation.error;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;

public class HIPAAErrorUtils {

	/**
	 * To create a HIPAA Error object and sets the snip level to the default value of the errorCode
	 * 
	 * @param hipaa
	 *            error code (not null), error message, ErrorFieldData,
	 * @return a hipaa error object
	 */
	public static HipaaError createError(String errorCode, String errorMsg, String errorFieldData) {
		return createError(null, errorCode, null, errorMsg, errorFieldData);
	}

	/**
	 * To create a HIPAA Error object
	 * 
	 * @param hipaa
	 *            error code (not null), snip level(null means default value), error message, errorFieldData,
	 *            Segment data, segment name, error position, xsdValidationInfo
	 * @return a hipaa error object
	 */
	public static HipaaError createError(String hipaaerrorCode, String snipLevel, String errormsg,
	        String errorFieldData, String segmentData, String segmentName, String position,
	        HIPAAXSDValidationInfo xsdValidationInfo) {
		HipaaError error = createError(null, hipaaerrorCode, null, errormsg, errorFieldData, segmentData, segmentName);
		error.setPosition(position);
		error.setXsdInfo(xsdValidationInfo);
		return error;
	}

	/**
	 * To create a HIPAA Error object
	 * 
	 * @param TPATransactionInfo
	 *            (null means its not a transaction error), hipaa error code (not null), snip level(null means
	 *            default value), error message, errorFieldData
	 * @return a hipaa error object
	 */
	public static HipaaError createError(TPATransactionInfo tpaTransactionInfo, String errorCode, String snipLevel,
	        String errorMsg, String erroFieldData) {
		if (HipaaStringUtils.isEmpty(snipLevel)) {
			snipLevel = HIPAAErrorCodes.getErrorCodeCategoey(errorCode).getSnipLevel();
		}
		HipaaError error = new HipaaError(errorCode, snipLevel, tpaTransactionInfo);
		error.setErrorMsg(errorMsg);
		error.setErrorFieldData(erroFieldData);
	    return error;
    }

	/**
	 * To create a HIPAA Error object
	 * 
	 * @param TPATransactionInfo
	 *            (null means its not a transaction error), hipaa error code (not null), snip level(null means
	 *            default value), error message, errorFieldData, Segment Name
	 * @return a hipaa error object
	 */
	public static HipaaError createError(TPATransactionInfo tpaTransactionInfo, String errorCode, String snipLevel,
	        String errorMsg, String erroFieldData, String segmentName) {
		HipaaError error = createError(tpaTransactionInfo, errorCode, snipLevel, errorMsg, erroFieldData);
		error.setSegmentName(segmentName);
		return error;

	}

	/**
	 * To create a HIPAA Error object
	 * 
	 * @param TPATransactionInfo
	 *            (null means its not a transaction error), hipaa error code (not null), snip level(null means
	 *            default value), error message, errorFieldData, hipaa Data(segmentData), Segment Name
	 * @return a hipaa error object
	 */

	public static HipaaError createError(TPATransactionInfo tpaTransactionInfo, String errorCode, String snipLevel,
	        String errorMsg, String erroFieldData, String hipaaData, String segmentName) {
		HipaaError error = createError(tpaTransactionInfo, errorCode, snipLevel, errorMsg, erroFieldData);
		error.setHipaaData(hipaaData);
		error.setSegmentName(segmentName);
		return error;

	}
	
	/**
	 * To create a HIPAA Error object
	 * 
	 * @param TPATransactionInfo
	 *            (null means its not a transaction error), hipaa error code (not null), snip level(null means
	 *            default value), error message, errorFieldData, hipaa Data(segmentData), Segment Name,Error
	 *            position
	 * @return a hipaa error object
	 */
	public static HipaaError createError(HIPAATransactionValidationInfo transactionValidationInfo,
	        String hipaaerrorCode, String snipLevel, String errorMsg, String errorFieldData, String segmentData,
	        String segmentName, String position) {
		segmentName = HipaaStringUtils.processNamePrefix(segmentName);
		HipaaError error =
		        createError(transactionValidationInfo.getTpaTransactionInfo(), hipaaerrorCode, snipLevel, errorMsg,
		                errorFieldData, segmentData, segmentName);
		error.setPosition(position);
		return error;
	}

	/**
	 * To create a Group HIPAA Error object
	 * 
	 * @param hipaa
	 *            error code (not null), snip level(null means default value), error message, errorFieldData,
	 *            hipaa Data(segmentData), Segment Name, Error position, xsd ValidationInfo,
	 *            GroupValidationInfo
	 * @return a hipaa error object
	 */
	public static void createGroupError(String errorCode, String snipLevel, String errormsg, String errorFieldData,
	        String segmentData, String segmentName, String position, HIPAAXSDValidationInfo xsdValidationInfo,
	        HIPAAGroupValidationInfo grpValidationInfo) {

		if (position != null && "06".equals(position)) {
			errorCode = HIPAAErrorCodes.ERROR_GROUP_INVLAID_CONTROLNUMBER;
		}
		HipaaError error =
		        createError(errorCode, snipLevel, errormsg, errorFieldData, segmentData, segmentName, position,
		                xsdValidationInfo);
		grpValidationInfo.getErrors().add(error);
	}

}
