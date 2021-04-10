package com.softwareag.estd.hipaa.validation.error;

import com.softwareag.estd.hipaa.common.HIPAAConstants;

import java.util.HashMap;
import java.util.Map;

public class HIPAAErrorCodes {

	private HIPAAErrorCodes() {
		super();
	}

	private static Map<String, ErrorCodeCatagory> errorCodeSnipLevelMap = new HashMap<String, ErrorCodeCatagory>();
	private static Map<String, String> regexSpecificErrorCodeMap = new HashMap<String, String>();

	public static final String ERROR_X12_MIN_LENGTH = "ERROR_X12_MIN_LENGTH";
	public static final String ERROR_X12_MAX_LENGTH = "ERROR_X12_MAX_LENGTH";
	public static final String ERROR_X12_ENUM = "ERROR_X12_ENUM";

	public static final String ERROR_HIPAA_DATATYPE_DATE = "ERROR_HIPAA_DATATYPE_DATE";
	public static final String ERROR_HIPAA_DATATYPE_NUMERIC = "ERROR_HIPAA_DATATYPE_NUMERIC";
	public static final String ERROR_HIPAA_DATATYPE_TIME = "ERROR_HIPAA_DATATYPE_TIME";
	public static final String ERROR_HIPAA_DATATYPE_ALPHANUMERIC = "ERROR_HIPAA_DATATYPE_ALPHANUMERIC";
	public static final String ERROR_HIPAA_DATATYPE_DECIMAL = "ERROR_HIPAA_DATATYPE_DECIMAL";
	public static final String ERROR_HIPAA_NOT_USED = "ERROR_HIPAA_NOT_USED";
	public static final String ERROR_HIPAA_MAX_LENGTH = "ERROR_HIPAA_MAX_LENGTH";

	public static final String ERROR_HIPAA_INVALID_HL_SEGMENT = "ERROR_HIPAA_INVALID_HL_SEGMENT";
	public static final String ERROR_HIPAA_REQUIRED = "ERROR_HIPAA_REQUIRED";
	public static final String ERROR_HIPAA_INVALID_ISA_SEGMENT = "ERROR_HIPAA_INVALID_ISA_SEGMENT";
	public static final String ERROR_HIPAA_PAIRED = "ERROR_HIPAA_PAIRED";
	public static final String ERROR_HIPAA_EXCLUSION = "ERROR_HIPAA_EXCLUSION";
	public static final String ERROR_HIPAA_CONDITIONAL = "ERROR_HIPAA_CONDITIONAL";
	public static final String ERROR_HIPAA_LIST_CONDITIONAL = "ERROR_HIPAA_LIST_CONDITIONAL";
	public static final String ERROR_HIPAA_DATEFORMAT = "ERROR_HIPAA_DATEFORMAT";
	public static final String ERROR_HIPAA_CODE_SOURCE = "ERROR_HIPAA_CODE_SOURCE";

	public static final String ERROR_HIPAA_SITUATIONAL_FIXED_VALUE = "ERROR_HIPAA_SITUATIONAL_FIXED_VALUE";
	public static final String ERROR_HIPAA_SITUATIONAL_REQUIRED = "ERROR_HIPAA_SITUATIONAL_REQUIRED";

	public static final String ERROR_HIPAA_MAX_COUNT_EXCEEDED = "ERROR_HIPAA_MAX_COUNT_EXCEEDED";
	public static final String ERROR_HIPAA_MIN_COUNT_UNDERFLOW = "ERROR_HIPAA_MIN_COUNT_UNDERFLOW";
	public static final String ERROR_HIPAA_UNIDENTIFIEDDATA = "ERROR_HIPAA_UnidentifiedData";
	public static final String ERROR_HIPAA_MAX_USE_EXCEEDED = "ERROR_HIPAA_MAX_USE_EXCEEDED";

	public static final String ERROR_HIPAA_MISMATCH = "ERROR_HIPAA_MISMATCH";
	
	public static final String ERROR_HIPAA_FIELD_CONTENT = "ERROR_HIPAA_FIELD_CONTENT";
	
	public static final String ERROR_HIPAA_UNIQUE = "ERROR_HIPAA_UNIQUE";

	/*** TA1 ERROR CODES ***/
	public static final String SUCCESS_CODE = "SUCCESS_CODE";

	public static final String ERROR_CONTROL_NUMBER_MISMATCH = "ERROR_CONTROL_NUMBER_MISMATCH";
	public static final String ERROR_MISMATCH_GROUP_ID_CODE_TXN_CONV_REF = "ERROR_MISMATCH_GROUP_ID_CODE_TXN_CONV_REF";

	// 002,003,004 not yet implemented
	public static final String ERROR_SENDER_QUALIFIER = "ERROR_SENDER_QUALIFIER";
	public static final String ERROR_SENDER_ID = "ERROR_SENDER_ID";
	public static final String ERROR_RECEIVER_QUALIFIER = "ERROR_RECEIVER_QUALIFIER";
	public static final String ERROR_RECEIVER_ID = "ERROR_RECEIVER_ID";
	// 009 not yet implemented
	public static final String ERROR_UNKNOWN_RECEIVER_ID = "ERROR_UNKNOWN_RECEIVER_ID";
	public static final String ERROR_AUTH_QUALIFIER = "ERROR_AUTH_QUALIFIER";
	public static final String ERROR_AUTH_INFORMATION = "ERROR_AUTH_INFORMATION";
	public static final String ERROR_SECURITY_QUALIFIER = "ERROR_SECURITY_QUALIFIER";
	public static final String ERROR_SECURITY_INFORMATION = "ERROR_SECURITY_INFORMATION";
	public static final String ERROR_DATEFORMAT = "ERROR_DATEFORMAT";
	public static final String ERROR_TIMEFORMAT = "ERROR_TIMEFORMAT";
	public static final String ERROR_INTERCHANGE_STD_ID = "ERROR_INTERCHANGE_STD_ID";
	public static final String ERROR_INTERCHANGE_VERSION_ID = "ERROR_INTERCHANGE_VERSION_ID";
	public static final String ERROR_CONTROL_NUMBER = "ERROR_CONTROL_NUMBER";
	public static final String ERROR_ACK_REQUEST = "ERROR_ACK_REQUEST";
	public static final String ERROR_TEST_INDICATOR = "ERROR_TEST_INDICATOR";
	public static final String ERROR_NUMBER_INCLUDED_GROUPS = "ERROR_NUMBER_INCLUDED_GROUPS";
	public static final String ERROR_INVALID_GS_CONTENT = "ERROR_INVALID_GS_CONTENT";
	public static final String ERROR_INVALID_NUMBER_OF_GROUPS = "ERROR_INVALID_NUMBER_OF_GROUPS";
	public static final String ERROR_INVALID_COMPONENT_SEPARATOR = "ERROR_INVALID_COMPONENT_SEPARATOR";
	public static final String ERROR_INVALID_HL_PARENT = "ERROR_INVALID_HL_PARENT";
	public static final String ERROR_INVALID_HL_PARENT_CHILD_CODE = "ERROR_INVALID_HL_PARENT_CHILD_CODE";
	public static final String ERROR_HIPAA_INCREMENTAL = "ERROR_HIPAA_INCREMENTAL";
	public static final String ERROR_HIPAA_STARTSWITH = "ERROR_HIPAA_STARTSWITH";
	public static final String ERROR_HIPAA_NONZERO_FIELD = "ERROR_HIPAA_NONZERO_FIELD";
	// 022 through 027 not yet implemented
	/*** TA1 ERROR Codes Completed ***/

	/*** Transaction Validation Errors **/
	public static final String ERROR_HIPAA_EXTRA_ELEMENTS = "ERROR_HIPAA_EXTRA_ELEMENTS";
	public static final String ERROR_HIPAA_EXTRA_SUB_ELEMENTS = "ERROR_HIPAA_EXTRA_SUB_ELEMENTS";
	public static final String ERROR_TXN_SET_NOT_SUPPORTED = "ERROR_TXN_SET_NOT_SUPPORTED";
	public static final String ERROR_TXN_SET_TRAILER_NOT_FOUND = "ERROR_TXN_SET_TRAILER_NOT_FOUND";
	public static final String ERROR_TXN_SET_CONTROLNUMBER_MISMATCH = "ERROR_TXN_SET_CONTROLNUMBER_MISMATCH";
	public static final String ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH = "ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH";
	public static final String ERROR_TXN_SET_SEGMENTS_IN_ERRORS = "ERROR_TXN_SET_SEGMENTS_IN_ERRORS";
	public static final String ERROR_TXN_SET_IDENTIFIER_NOTFOUND = "ERROR_TXN_SET_IDENTIFIER_NOTFOUND";
	public static final String ERROR_TXN_SET_CONTROLNUMBER_NOT_FOUND = "ERROR_TXN_SET_CONTROLNUMBER_NOT_FOUND";

	/*** Transaction Validation Errors Completed **/

	/*** Group Validation Errors **/
	public static final String ERROR_GROUP_NOT_SUPPORTED = "ERROR_GROUP_NOT_SUPPORTED";
	public static final String ERROR_GROUP_VERSION_NOT_SUPPORTED = "ERROR_GROUP_VERSION_NOT_SUPPORTED";
	public static final String ERROR_GROUP_TRAILER_MISSING = "ERROR_GROUP_TRAILER_MISSING";
	public static final String ERROR_GROUP_CRLNUMBER_MISMATCH = "ERROR_GROUP_CRLNUMBER_MISMATCH";
	public static final String ERROR_GROUP_INCLUDED_TXNS = "ERROR_GROUP_INCLUDED_TXNS";
	public static final String ERROR_GROUP_INVLAID_CONTROLNUMBER = "ERROR_INVLAID_GROUP_CONTROLNUMBER";

	/*** Group Validation Errors Completed **/

	public static final String SEVERITY_INFO = "Information";
	public static final String SEVERITY_WARNING = "Warning";
	public static final String SEVERITY_ERROR = "Error";
	public static final String SEVERITY_IGNORE = "Ignore";
	// this map should be moved to a auxillary configuration file for maintainability later.

	/*** Interchange Validation Errors **/
	public static final String ERROR_INTERCHANGE_INVALID_DUNS = "ERROR_INTERCHANGE_INVALID_DUNS";
	public static final String ERROR_INTERCHANGE_INVALID_DUNS4 = "ERROR_INTERCHANGE_INVALID_DUNS4+";
	public static final String ERROR_INTERCHANGE_INVALID_FTI = "ERROR_INTERCHANGE_INVALID_FEDERAL_TAXPAYER_IDENTIFCATION";
	public static final String ERROR_INTERCHANGE_INVALID_HIN = "ERROR_INTERCHANGE_INVALID_HIN";
	public static final String ERROR_INTERCHANGE_INVALID_NAIC = "ERROR_INTERCHANGE_INVALID_NAIC";

	public static final String ERROR_INVALID_ID_NUMBER = "ERROR_INVALID_ID_NUMBER";

	public static final String ERROR_HIPAA_DATATYPE_DECIMAL_EXTRA_TRAILING_ZEROS = "ERROR_HIPAA_DATATYPE_DECIMAL_EXTRA_ZEROS";

	public static final String ERROR_HIPAA_FIELD_INVALID_DATA = "ERROR_HIPAA_FIELD_INVALID_DATA";
	public static final String ERROR_HIPAA_FIELD_INVALID_CODE = "ERROR_HIPAA_FIELD_INVALID_CODE";

	public static final String EXTRA_DATA_ELEMENT_DELIMETER = "EXTRA_DATA_ELEMENT_DELIMETER";
	public static final String EXTRA_COMPONENT_DELIMETER = "EXTRA_COMPONENT_DELIMETER";

	public static final String ERROR_INVALID_LX_LINE_COUNTER = "ERROR_INVALID_LX_LINE_COUNTER";

	public static final String ERROR_HIPAA_IMPL_DPND_NOT_USED = "ERROR_HIPAA_IMPL_DPND_NOT_USED";
	public static final String ERROR_INVALID_US_ZIP_CODE = "ERROR_INVALID_US_ZIP_CODE";
	public static final String ERROR_INVALID_US_ZIPPLUS4_CODE = "ERROR_INVALID_US_ZIPPLUS4_CODE";
	public static final String ERROR_INVALID_CA_ZIP_CODE = "ERROR_INVALID_CA_ZIP_CODE";
	public static final String ERROR_HIPAA_FIELD_SERIES_MAX_OCCUR = "ERROR_HIPAA_FIELD_SERIES_MAX_OCCUR";

	
	/*** Interchange Validation Errors Completed **/

	

	static {
		errorCodeSnipLevelMap.put(ERROR_HIPAA_FIELD_INVALID_DATA,
		        new ErrorCodeCatagory(ERROR_HIPAA_FIELD_INVALID_DATA, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_FIELD_INVALID_CODE,
		        new ErrorCodeCatagory(ERROR_HIPAA_FIELD_INVALID_CODE, SEVERITY_ERROR, "2"));
		
		errorCodeSnipLevelMap.put(EXTRA_DATA_ELEMENT_DELIMETER,
		        new ErrorCodeCatagory(EXTRA_DATA_ELEMENT_DELIMETER, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(EXTRA_COMPONENT_DELIMETER,
		        new ErrorCodeCatagory(EXTRA_COMPONENT_DELIMETER, SEVERITY_ERROR, "1"));
		
		
		errorCodeSnipLevelMap.put(ERROR_X12_MIN_LENGTH,
		        new ErrorCodeCatagory(ERROR_X12_MIN_LENGTH, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_X12_MAX_LENGTH,
		        new ErrorCodeCatagory(ERROR_X12_MAX_LENGTH, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_X12_ENUM, new ErrorCodeCatagory(ERROR_X12_ENUM, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_DATATYPE_ALPHANUMERIC, new ErrorCodeCatagory(
		        ERROR_HIPAA_DATATYPE_ALPHANUMERIC, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_DATATYPE_DATE, new ErrorCodeCatagory(ERROR_HIPAA_DATATYPE_DATE,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_DATATYPE_DECIMAL, new ErrorCodeCatagory(ERROR_HIPAA_DATATYPE_DECIMAL,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_DATATYPE_DECIMAL_EXTRA_TRAILING_ZEROS, new ErrorCodeCatagory(ERROR_HIPAA_DATATYPE_DECIMAL_EXTRA_TRAILING_ZEROS,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_NOT_USED,
		        new ErrorCodeCatagory(ERROR_HIPAA_NOT_USED, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_STARTSWITH, new ErrorCodeCatagory(ERROR_HIPAA_STARTSWITH, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_NONZERO_FIELD, new ErrorCodeCatagory(ERROR_HIPAA_NONZERO_FIELD, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_DATATYPE_NUMERIC, new ErrorCodeCatagory(ERROR_HIPAA_DATATYPE_NUMERIC,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_DATATYPE_TIME, new ErrorCodeCatagory(ERROR_HIPAA_DATATYPE_TIME,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_FIELD_CONTENT, new ErrorCodeCatagory(ERROR_HIPAA_FIELD_CONTENT,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_UNIQUE, new ErrorCodeCatagory(ERROR_HIPAA_UNIQUE,
		        SEVERITY_ERROR, "2"));

		
		errorCodeSnipLevelMap.put(ERROR_HIPAA_MAX_LENGTH, new ErrorCodeCatagory(ERROR_HIPAA_MAX_LENGTH, SEVERITY_ERROR,
		        "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_MAX_USE_EXCEEDED, new ErrorCodeCatagory(ERROR_HIPAA_MAX_USE_EXCEEDED,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_INCREMENTAL, new ErrorCodeCatagory(ERROR_HIPAA_INCREMENTAL, SEVERITY_ERROR, "1"));

		errorCodeSnipLevelMap.put(ERROR_HIPAA_REQUIRED,
		        new ErrorCodeCatagory(ERROR_HIPAA_REQUIRED, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_PAIRED, new ErrorCodeCatagory(ERROR_HIPAA_PAIRED, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_EXCLUSION, new ErrorCodeCatagory(ERROR_HIPAA_EXCLUSION, SEVERITY_ERROR,
		        "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_CONDITIONAL, new ErrorCodeCatagory(ERROR_HIPAA_CONDITIONAL,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_LIST_CONDITIONAL, new ErrorCodeCatagory(ERROR_HIPAA_LIST_CONDITIONAL,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_SITUATIONAL_REQUIRED, new ErrorCodeCatagory(
		        ERROR_HIPAA_SITUATIONAL_REQUIRED, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, new ErrorCodeCatagory(
		        ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, SEVERITY_ERROR, "2"));

		errorCodeSnipLevelMap.put(ERROR_HIPAA_DATEFORMAT, new ErrorCodeCatagory(ERROR_HIPAA_DATEFORMAT, SEVERITY_ERROR,
		        "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_CODE_SOURCE, new ErrorCodeCatagory(ERROR_HIPAA_CODE_SOURCE,
		        SEVERITY_ERROR, "5"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_INVALID_HL_SEGMENT, new ErrorCodeCatagory(ERROR_HIPAA_INVALID_HL_SEGMENT,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_HL_PARENT, new ErrorCodeCatagory(ERROR_INVALID_HL_PARENT,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_HL_PARENT_CHILD_CODE, new ErrorCodeCatagory(
		        ERROR_INVALID_HL_PARENT_CHILD_CODE, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_MAX_COUNT_EXCEEDED, new ErrorCodeCatagory(ERROR_HIPAA_MAX_COUNT_EXCEEDED,
		        SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_MIN_COUNT_UNDERFLOW, new ErrorCodeCatagory(
		        ERROR_HIPAA_MIN_COUNT_UNDERFLOW, SEVERITY_ERROR, "1"));

		errorCodeSnipLevelMap.put(ERROR_CONTROL_NUMBER_MISMATCH, new ErrorCodeCatagory(ERROR_CONTROL_NUMBER_MISMATCH,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_SENDER_QUALIFIER, new ErrorCodeCatagory(ERROR_SENDER_QUALIFIER, SEVERITY_ERROR,
		        "1"));
		errorCodeSnipLevelMap.put(ERROR_SENDER_ID, new ErrorCodeCatagory(ERROR_SENDER_ID, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_RECEIVER_QUALIFIER, new ErrorCodeCatagory(ERROR_RECEIVER_QUALIFIER,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_RECEIVER_ID, new ErrorCodeCatagory(ERROR_RECEIVER_ID, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_UNKNOWN_RECEIVER_ID, new ErrorCodeCatagory(ERROR_UNKNOWN_RECEIVER_ID,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_AUTH_QUALIFIER,
		        new ErrorCodeCatagory(ERROR_AUTH_QUALIFIER, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_AUTH_INFORMATION, new ErrorCodeCatagory(ERROR_AUTH_INFORMATION, SEVERITY_ERROR,
		        "1"));
		errorCodeSnipLevelMap.put(ERROR_SECURITY_QUALIFIER, new ErrorCodeCatagory(ERROR_SECURITY_QUALIFIER,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_SECURITY_INFORMATION, new ErrorCodeCatagory(ERROR_SECURITY_INFORMATION,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_DATEFORMAT, new ErrorCodeCatagory(ERROR_DATEFORMAT, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TIMEFORMAT, new ErrorCodeCatagory(ERROR_TIMEFORMAT, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_INTERCHANGE_STD_ID, new ErrorCodeCatagory(ERROR_INTERCHANGE_STD_ID,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_INTERCHANGE_VERSION_ID, new ErrorCodeCatagory(ERROR_INTERCHANGE_VERSION_ID,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_CONTROL_NUMBER,
		        new ErrorCodeCatagory(ERROR_CONTROL_NUMBER, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_ACK_REQUEST, new ErrorCodeCatagory(ERROR_ACK_REQUEST, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TEST_INDICATOR,
		        new ErrorCodeCatagory(ERROR_TEST_INDICATOR, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_NUMBER_INCLUDED_GROUPS, new ErrorCodeCatagory(ERROR_NUMBER_INCLUDED_GROUPS,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_GS_CONTENT, new ErrorCodeCatagory(ERROR_INVALID_GS_CONTENT,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_NUMBER_OF_GROUPS, new ErrorCodeCatagory(ERROR_INVALID_NUMBER_OF_GROUPS,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_COMPONENT_SEPARATOR, new ErrorCodeCatagory(
		        ERROR_INVALID_COMPONENT_SEPARATOR, SEVERITY_ERROR, "1"));

		errorCodeSnipLevelMap.put(ERROR_HIPAA_UNIDENTIFIEDDATA, new ErrorCodeCatagory(ERROR_HIPAA_UNIDENTIFIEDDATA,
		        SEVERITY_ERROR, "1"));

		errorCodeSnipLevelMap.put(ERROR_TXN_SET_IDENTIFIER_NOTFOUND, new ErrorCodeCatagory(
		        ERROR_TXN_SET_IDENTIFIER_NOTFOUND, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_EXTRA_SUB_ELEMENTS, new ErrorCodeCatagory(ERROR_HIPAA_EXTRA_SUB_ELEMENTS,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_EXTRA_ELEMENTS, new ErrorCodeCatagory(ERROR_HIPAA_EXTRA_ELEMENTS,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TXN_SET_NOT_SUPPORTED, new ErrorCodeCatagory(ERROR_TXN_SET_NOT_SUPPORTED,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TXN_SET_TRAILER_NOT_FOUND, new ErrorCodeCatagory(
		        ERROR_TXN_SET_TRAILER_NOT_FOUND, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TXN_SET_CONTROLNUMBER_NOT_FOUND, new ErrorCodeCatagory(
		        ERROR_TXN_SET_CONTROLNUMBER_NOT_FOUND, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TXN_SET_CONTROLNUMBER_MISMATCH, new ErrorCodeCatagory(
		        ERROR_TXN_SET_CONTROLNUMBER_MISMATCH, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH, new ErrorCodeCatagory(
		        ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_TXN_SET_SEGMENTS_IN_ERRORS, new ErrorCodeCatagory(
		        ERROR_TXN_SET_SEGMENTS_IN_ERRORS, SEVERITY_ERROR, "1"));

		errorCodeSnipLevelMap.put(ERROR_GROUP_NOT_SUPPORTED, new ErrorCodeCatagory(ERROR_GROUP_NOT_SUPPORTED,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_GROUP_VERSION_NOT_SUPPORTED, new ErrorCodeCatagory(
		        ERROR_GROUP_VERSION_NOT_SUPPORTED, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_GROUP_TRAILER_MISSING, new ErrorCodeCatagory(ERROR_GROUP_TRAILER_MISSING,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_GROUP_CRLNUMBER_MISMATCH, new ErrorCodeCatagory(ERROR_GROUP_CRLNUMBER_MISMATCH,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_GROUP_INCLUDED_TXNS, new ErrorCodeCatagory(ERROR_GROUP_INCLUDED_TXNS,
		        SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_GROUP_INVLAID_CONTROLNUMBER, new ErrorCodeCatagory(
		        ERROR_GROUP_INVLAID_CONTROLNUMBER, SEVERITY_ERROR, "1"));
		errorCodeSnipLevelMap.put(ERROR_MISMATCH_GROUP_ID_CODE_TXN_CONV_REF, new ErrorCodeCatagory(
		        ERROR_MISMATCH_GROUP_ID_CODE_TXN_CONV_REF, SEVERITY_ERROR, "2"));

		errorCodeSnipLevelMap.put(ERROR_HIPAA_MISMATCH,
		        new ErrorCodeCatagory(ERROR_HIPAA_MISMATCH, SEVERITY_ERROR, "3"));
		
		errorCodeSnipLevelMap.put(ERROR_INVALID_ID_NUMBER, new ErrorCodeCatagory(ERROR_INVALID_ID_NUMBER, SEVERITY_ERROR, "2"));
		
		errorCodeSnipLevelMap.put(ERROR_INTERCHANGE_INVALID_DUNS, new ErrorCodeCatagory(ERROR_INTERCHANGE_INVALID_DUNS, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_INTERCHANGE_INVALID_DUNS4, new ErrorCodeCatagory(ERROR_INTERCHANGE_INVALID_DUNS4, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_INTERCHANGE_INVALID_HIN, new ErrorCodeCatagory(ERROR_INTERCHANGE_INVALID_HIN, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_INTERCHANGE_INVALID_FTI, new ErrorCodeCatagory(ERROR_INTERCHANGE_INVALID_FTI, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_INTERCHANGE_INVALID_NAIC, new ErrorCodeCatagory(ERROR_INTERCHANGE_INVALID_DUNS, SEVERITY_ERROR, "5"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_LX_LINE_COUNTER, new ErrorCodeCatagory(ERROR_INVALID_LX_LINE_COUNTER, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_IMPL_DPND_NOT_USED, new ErrorCodeCatagory(ERROR_HIPAA_IMPL_DPND_NOT_USED, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_US_ZIPPLUS4_CODE, new ErrorCodeCatagory(ERROR_INVALID_US_ZIPPLUS4_CODE, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_CA_ZIP_CODE, new ErrorCodeCatagory(ERROR_INVALID_CA_ZIP_CODE, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_INVALID_US_ZIP_CODE, new ErrorCodeCatagory(ERROR_INVALID_US_ZIP_CODE, SEVERITY_ERROR, "2"));
		errorCodeSnipLevelMap.put(ERROR_HIPAA_FIELD_SERIES_MAX_OCCUR, new ErrorCodeCatagory(ERROR_HIPAA_FIELD_SERIES_MAX_OCCUR, SEVERITY_ERROR, "2"));

		
		
		// Regex specific error code mapping
		regexSpecificErrorCodeMap.put(HIPAAConstants.USZIPPLUS4, ERROR_INVALID_US_ZIPPLUS4_CODE);
		regexSpecificErrorCodeMap.put(HIPAAConstants.CAZIP, ERROR_INVALID_CA_ZIP_CODE);
		regexSpecificErrorCodeMap.put(HIPAAConstants.ZIPCODE, ERROR_INVALID_US_ZIP_CODE);
	}

	public static String getRegexSpecificErrorCode(String regexConst) {
		return regexSpecificErrorCodeMap.get(regexConst);
	}

	public static ErrorCodeCatagory getErrorCodeCategoey(String errorCode) {
		return errorCodeSnipLevelMap.get(errorCode);
	}

}
