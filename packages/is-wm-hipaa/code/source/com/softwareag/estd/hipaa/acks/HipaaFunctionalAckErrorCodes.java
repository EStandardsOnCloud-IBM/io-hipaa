package com.softwareag.estd.hipaa.acks;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class HipaaFunctionalAckErrorCodes {

	private HipaaFunctionalAckErrorCodes() {
		// TODO Auto Generated-Stub
	}

	final static List<String> IMPL_PATTERN_MATCH_FAILURE_ERROR_CODES = Arrays.asList(
			HIPAAErrorCodes.ERROR_HIPAA_NONZERO_FIELD, HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT,
			HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL_EXTRA_TRAILING_ZEROS, HIPAAErrorCodes.ERROR_HIPAA_FIELD_SERIES_MAX_OCCUR);
	final static List<String> CODE_VALUE_NOT_USED_ERROR_CODES = Arrays.asList();
	final static List<String> IMPL_DPND_DATA_ELEMENT_ERROR_CODES = Arrays.asList(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, HIPAAErrorCodes.ERROR_HIPAA_IMPL_DPND_NOT_USED);
	final static List<String> TOO_MANY_REPETITIONS_ERROR_CODES = Arrays.asList();
	final static List<String> TOO_MANY_COMPONENTS_ERROR_CODES = Arrays
			.asList(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS);
	final static List<String> IMPL_NOT_USED_DATA_ELEMENT_PRESENT_ERROR_CODES = Arrays.asList(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, HIPAAErrorCodes.ERROR_HIPAA_NOT_USED);
	final static List<String> IMPL_TOO_FEW_REPETITIONS_ERROR_CODES = Arrays.asList();
	
	final static List<String> SITUATIONAL_VALIDATOR_ERROR_CODES = Arrays.asList(
			HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED,
			HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT);

	static Map<String, String> errorCodes = new HashMap<String,String>();
	
	static
	{
		errorCodes.put("SUCCESS_CODE", "000");
		errorCodes.put("ERROR_CONTROL_NUMBER_MISMATCH", "001");
		//002,003,004 not yet implemented
		errorCodes.put("ERROR_SENDER_QUALIFIER" ,"005");
		errorCodes.put("ERROR_SENDER_ID","006");
		errorCodes.put("ERROR_RECEIVER_QUALIFIER" ,"007");
		errorCodes.put("ERROR_RECEIVER_ID" ,"008");
		//009 not yet implemented
		errorCodes.put("ERROR_UNKNOWN_RECEIVER_ID" ,"009");
		errorCodes.put("ERROR_AUTH_QUALIFIER" ,"010");
		errorCodes.put("ERROR_AUTH_INFORMATION" ,"011");
		errorCodes.put("ERROR_SECURITY_QUALIFIER" ,"012");
		errorCodes.put("ERROR_SECURITY_INFORMATION" ,"013");
		errorCodes.put("ERROR_DATEFORMAT" ,"014");
		errorCodes.put("ERROR_TIMEFORMAT" ,"015");
		errorCodes.put("ERROR_INTERCHANGE_STD_ID" ,"016");
		errorCodes.put("ERROR_INTERCHANGE_VERSION_ID" ,"017");
		errorCodes.put("ERROR_CONTROL_NUMBER" ,"018");
		errorCodes.put("ERROR_ACK_REQUEST" ,"019");
		errorCodes.put("ERROR_TEST_INDICATOR" ,"020");
		errorCodes.put("ERROR_NUMBER_INCLUDED_GROUPS" ,"021");
		errorCodes.put("ERROR_INVALID_GS_CONTENT" ,"024");
		errorCodes.put("ERROR_INVALID_NUMBER_OF_GROUPS" ,"021");
		errorCodes.put("ERROR_INVALID_COMPONENT_SEPARATOR" ,"027");
	}
	
	public static String getSegmentErrorCode (String errorCode,boolean isLoop)
	{
	
		switch(errorCode)
		{
			case HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA : return "1";
			//Not done for code 2, unexpected segment
			case HIPAAErrorCodes.ERROR_HIPAA_REQUIRED : return "3";
			case HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED : return getMaxCountErrorCode(isLoop);
			
			//TODO Error codes 6 and 7 are not clear
			//error code 8 will be filled in by the  HipaaFunctionalAck class
			default : return "0";
		}
	}

	private static String getMaxCountErrorCode(boolean isLoop)
	{
		if(isLoop) {
			return "4";
		} else {
			return "5";
		}
	}
	
	public static String getDataElementErrorCode (HipaaError error)
	{
		String errorCode = error.getErrorCode();
		switch(errorCode)
		{
			case HIPAAErrorCodes.ERROR_HIPAA_REQUIRED : return "1";
			case HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL : return "2";
			case HIPAAErrorCodes.ERROR_HIPAA_PAIRED : return "2";
			case HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED : return "3";
			case HIPAAErrorCodes.ERROR_HIPAA_EXTRA_ELEMENTS : return "3";
			case HIPAAErrorCodes.ERROR_X12_MIN_LENGTH : return "4";
			case HIPAAErrorCodes.ERROR_X12_MAX_LENGTH : return "5";
			case HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH : return "5";
			case HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_NUMERIC:return "6";
			case HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC :return "6";
			case HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL : return "6";
			case HIPAAErrorCodes.ERROR_X12_ENUM : return "7";
			case HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE : return "7";
			case HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT: return "7";
			case HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE: return "7";
			case HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE : return "8";
			case HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT : return "8";
			case HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME : return "9";
			default : return checkOtherIK4ErrorCodes(error);
		}
	}
	
	public static String getTA1ErrorCode(String errorCode)
	{
		return errorCodes.get(errorCode);
	}
	
	public static String getAk5ErrorCode(String errorCode)
	{
		switch(errorCode)
		{
			case HIPAAErrorCodes.ERROR_TXN_SET_NOT_SUPPORTED : return "1";
			case HIPAAErrorCodes.ERROR_TXN_SET_TRAILER_NOT_FOUND :return "2";
			case HIPAAErrorCodes.ERROR_TXN_SET_CONTROLNUMBER_MISMATCH: return "3";
			case HIPAAErrorCodes.ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH :return "4";
			case HIPAAErrorCodes.ERROR_TXN_SET_SEGMENTS_IN_ERRORS : return "5";
			case HIPAAErrorCodes.ERROR_TXN_SET_IDENTIFIER_NOTFOUND: return "6";
			case HIPAAErrorCodes.ERROR_TXN_SET_CONTROLNUMBER_NOT_FOUND :return "7";
			case HIPAAErrorCodes.ERROR_MISMATCH_GROUP_ID_CODE_TXN_CONV_REF :return "19";
			default : return "0";
		}
	}
	
	public static String getAk9ErrorCode(String errorCode)
	{
		switch(errorCode)
		{
			case HIPAAErrorCodes.ERROR_GROUP_NOT_SUPPORTED : return "1";
			case HIPAAErrorCodes.ERROR_GROUP_VERSION_NOT_SUPPORTED :return "2";
			case HIPAAErrorCodes.ERROR_GROUP_TRAILER_MISSING : return "3";
			case HIPAAErrorCodes.ERROR_GROUP_CRLNUMBER_MISMATCH :return "4";
			case HIPAAErrorCodes.ERROR_GROUP_INCLUDED_TXNS : return "5";
			case HIPAAErrorCodes.ERROR_GROUP_INVLAID_CONTROLNUMBER: return "6";
			default : return "1";
		}
	}
	
	public static String getTA1ErrorCodeForPosition(String position)
	{
		switch(position)
		{
			case "01" :return "010";
			case "02" :return "011";
			case "03" :return "012";
			case "04" :return  "013";
			case "05" :return"005";
			case "06" : return"006";
			case "07" : return"007";
			case "08" : return"008";
			case "09" : return"014";
			case "10" : return"015";
			case "11" : return"016";
			case "12" : return"017";
			case "13" : return"018";
			case "14" : return"019";
			case "15" : return"020";
			case "16" : return"027";
			default :  return "000";
		}
	}
	
	private static String checkOtherIK4ErrorCodes(HipaaError error) {
		String errorCode = error.getErrorCode();
		String code = "I12";
		if (IMPL_PATTERN_MATCH_FAILURE_ERROR_CODES.contains(errorCode)) {
			code = "I12";
		} else if (TOO_MANY_REPETITIONS_ERROR_CODES.contains(errorCode)) {
			code = "12";
		} else if (TOO_MANY_COMPONENTS_ERROR_CODES.contains(errorCode)) {
			code = "13";
		} else if (IMPL_NOT_USED_DATA_ELEMENT_PRESENT_ERROR_CODES.contains(errorCode)) {
			code = "10";
			if (error.isNotUsedElementPresent())
				code = "I10";
		} else if (IMPL_TOO_FEW_REPETITIONS_ERROR_CODES.contains(errorCode)) {
			code = "I11";
		} else if (IMPL_DPND_DATA_ELEMENT_ERROR_CODES.contains(errorCode)) {
			if (error.isRequiredElementMissing()) {
				code = "I9";
			} else if (error.isNotUsedElementPresent()) {
				code = "I13";
			}
		} else if (CODE_VALUE_NOT_USED_ERROR_CODES.contains(errorCode)) {
			code = "I6";
		} 
		return code;
	}
	
	
	
	/**
	 * This method verifies if the error is triggered due to some situational
	 * requirement.
	 * 
	 * @param errorCode
	 * @return
	 */
	public static boolean checkIfCTXSegmentRequired(String errorCode) {
		if (!HipaaStringUtils.isEmpty(errorCode)) {
			return SITUATIONAL_VALIDATOR_ERROR_CODES.contains(errorCode);
		}
		return false;
	}
}
