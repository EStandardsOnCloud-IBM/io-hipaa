package com.softwareag.estd.hipaa.common;

import java.util.HashMap;

public interface HIPAAConstants {

	

	public String VALIDATOR_X12_LENGTH = "VALIDATOR_X12_LENGTH";
	public String VALIDATOR_HIPAA_LENGTH = "VALIDATOR_HIPAA_LENGTH";
	public String VALIDATOR_HIPAA_DATATYPE = "VALIDATOR_HIPAA_DATATYPE";
	public String VALIDATOR_HIPAA_CODESOURCE = "VALIDATOR_HIPAA_CODESOURCE";
	public String VALIDATOR_X12_ENUM = "VALIDATOR_X12_ENUM";
	public String VALIDATOR_HIPAA_NOT_USED = "VALIDATOR_HIPAA_NOT_USED";
	public String DECIMAL_TYPE_782 = "782";
	public Object HIPPA_278_VERSION = "005010X217";
	public String VALIDATOR_HIPAA_STARTSWITH = "VALIDATOR_HIPAA_STARTSWITH";
	public static String VALIDATOR_HIPAA_NONZERO_FIELD = "VALIDATOR_HIPAA_NONZERO_FIELD";
	
	public static String RESPONSE_CODE_278 = "11";
	public static String VALIDATOR_RULE_CATAGORY_REQUIRED = "Required";
	public static String VALIDATOR_RULE_CATAGORY_PAIRED = "Paired";
	public static String VALIDATOR_RULE_CATAGORY_EXCLUSION = "Exclusion";
	public static String VALIDATOR_RULE_FIELD_CONTENT = "FieldContentValidation";
	public static String VALIDATOR_RULE_CATAGORY_CONDITIONAL = "Conditional";
	public static String VALIDATOR_RULE_CATAGORY_LISTCONDITIONAL = "ListConditional";
	public static String VALIDATOR_RULE_CATAGORY_DATEFORMAT = "DateFormat";
	public static String VALIDATOR_RULE_CATAGORY_CODESOURCE = "SegmentCodeSource";
	public static String VALIDATOR_RULE_SITUATIONAL_REQUIRED = "SituationalRequired";
	public static String VALIDATOR_RULE_SITUATIONAL_FIXED_VALUE = "SituationalFixedValue";
	public static String VALIDATOR_RULE_INCREMENTAL = "Incremental";
	public static String VALIDATOR_HIPAA_IDENTIFICATION_NUMBER = "IDNumberFormat";	
	public static String VALIDATOR_RULE_NONSPECIFIC_SEGMENT_DESC = "NonSpecificProcedureCode";
	public static String VALIDATOR_RULE_SITUATIONAL_UNIQUEVALUE = "UniqueValue";
	public static String VALIDATOR_HIPAA_IMPL_GUIDE_FIELD_FORMAT = "ElementFormat";
	
	
	public static String RULE_INFO_ELEMENT = "RuleInfo";
	
	public static final String DEFAULT_CHARSET_ENCODING = "UTF-8";
	public static final int BUFFER_READ_SIZE = 1024; // TODO: move it to config file. 
	
 
	public static final String LOOP = "Loop";
	public static final String NSLOOP = "ns:Loop";
	public static final String VALUE_NAMESPACE = "ns:";
	public static final String AUDIT_STATUS_PASSED = "Passed";
	public static final String AUDIT_STATUS_FAILED = "Failed";
	
	public static final String PARENT_CHILD_FIELD_NAME_SEPERATOR = "%%";
	public static final String FIELD_NAME_EXTRACTOR = "_";
	
	public static final String FIELD_NOT_USED = "No";
	public final static String IDTYPE_MUTUALLYDEFINED = "ZZ";
	public final static String IDTYPE_TN_MUTUALLYDEFINED = "99";
	
	// Unique Identification number format and abbreviations.
	public static final String SOCIAL_SECURITY_NUMBER = "SSN";
	public static final String EMPLOYEE_IDENTIFICATION_NUMBER = "EIN";
	public static final String SOCIAL_SECURITY_NUMBER_837 = "SSN_837";
	public static final String EMPLOYEE_IDENTIFICATION_NUMBER_837 = "EIN_837";
	public static final String FEDERAL_TAXPAYER_IDENTIFICATION_NUMBER = "FTIN";
	public static final String HEALTH_PLAN_ID = "HPI";
	public static final String NATIONAL_PROVIDER_ID = "NPI";
	public static final String VALUE_GREATER_THEN_ONE = "GT1_REGEX";
	public static final String SOCIAL_SECURITY_NUMBER_FORMAT = " for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.";
	public static final String EMPLOYEE_IDENTIFICATION_NUMBER_FORMAT = " for Employer's Identification Number consists of 9 digits, two fields separated by hyphens: 00-0000000.";
	public static final String SOCIAL_SECURITY_NUMBER_FORMAT_837 = " for Social Security Number consists of 9 digits with no separators.";
	public static final String EMPLOYEE_IDENTIFICATION_NUMBER_FORMAT_837 = " for Employer's Identification Number consists of 9 digits with no separators.";
	public static final String FEDERAL_TAXPAYER_IDENTIFICATION_NUMBER_FORMAT = " for Federal Taxpayer's Identification Number consists of '9 digits or '000-00-0000' or '00-0000000''.";
	public static final String UPIN_NUMBER_FORMAT = " for UPIN number consists of '1 alpha and 5 digit or one of the values RES000, VAD000, PHS000, RET000, INT000, SLF000, OTH000'.";
	public static final String UPIN_NUMBER = "UPIN";
	public static final String ZIPCODE_FORMAT = " for zip code consists of either 5 digit or 9 digits";
	public static final String ZIPCODE = "ZIPCODE";
	public static final String UPIN_REGEX = "^([A-Z]{1}\\d{5})|(RES000)|(VAD000)|(PHS000)|(RET000)|(INT000)|(SLF000)|(OTH000)$";
	public static final String EIN_REGEX = "^(?!00)\\d{2}-\\d{7}$|^(?!00\\d{7})(?!000000000)\\d{9}$";
	public static final String SSN_REGEX = "^(?!000|666|9\\d{2})\\d{3}-(?!00)\\d{2}-(?!0000)\\d{4}$|^(?!000000000|666|9\\d{8})(?!000\\d{6})(?![0-6][0-6][0-6]00\\d{4})(?![0-6][0-6][0-6][0-6][0-6]0000)\\d{9}$";
	//public static final String EIN_REGEX_837 = "^(?!00\\d{7})(?!000000000)\\d{9}$";
	public static final String EIN_REGEX_837 = "^(\\d{9}$)";
	public static final String SSN_REGEX_837 = "^(?!\\b(\\d)\\1+\\b)(?!123456789|219099999|078051120)(?!666|000|9\\d{2})\\d{3}(?!00)\\d{2}(?!0{4})\\d{4}$";
	public static final String FTIN_REGEX = "^\\\\d{3}-\\\\d{2}-\\\\d{4}$|^\\\\d{2}-\\\\d{7}$|^\\\\d{9}$";
	public static final String GT1_REGEX = "^[2-9][0-9]*$";
	public static final String VALUE_EMAIL_ADDRESS = "EMAILADDRESS";
	public static final String EMAIL_REGEX = "^([a-zA-Z0-9_\\-\\.]+)@([a-zA-Z0-9_\\-\\.]+)\\.([a-zA-Z]{2,5})$";
	public static final String ZIPCODE_REGEX = "^(\\d{5}(?:\\d{4})?$)";
	public static final String USZIPPLUS4 = "USZIPPLUS4";
	public static final String USZIPPLUS4_REGEX = EIN_REGEX_837;
	public static final String USZIPPLUS4_FORMAT = " for US zip code consists of 9 digit";
	public static final String CAZIP = "CAZIP";
	public static final String CAZIP_REGEX = "^[A-Z0-9]{6}$";
	public static final String CAZIP_FORMAT = " for Canada zip code consists of 6 characters excluding puntuations and blanks"; // https://x12.org/index.php/resources/requests-for-interpretation/rfi-1731-n4-foreign-zip-code-requirem

	public static final HashMap<String, String> validIDNumberFormat = new HashMap<String, String>() {
		private static final long serialVersionUID = 1L;

		{
			put(SOCIAL_SECURITY_NUMBER, SOCIAL_SECURITY_NUMBER_FORMAT);
			put(EMPLOYEE_IDENTIFICATION_NUMBER, EMPLOYEE_IDENTIFICATION_NUMBER_FORMAT);
			put(SOCIAL_SECURITY_NUMBER_837, SOCIAL_SECURITY_NUMBER_FORMAT_837);
			put(EMPLOYEE_IDENTIFICATION_NUMBER_837, EMPLOYEE_IDENTIFICATION_NUMBER_FORMAT_837);
			put(FEDERAL_TAXPAYER_IDENTIFICATION_NUMBER, FEDERAL_TAXPAYER_IDENTIFICATION_NUMBER_FORMAT);
			put(UPIN_NUMBER, UPIN_NUMBER_FORMAT);
			put(ZIPCODE, ZIPCODE_FORMAT);
			put(USZIPPLUS4, USZIPPLUS4_FORMAT);
			put(CAZIP, CAZIP_FORMAT);
		}
	};
	
	//As specified in Eligibility and Benefits 270/271 Normalizing patient last Name rule
	public static final String SPECIAL_CHARS = "[!&'()*+,-./:;?=\\x22\\s]+";
	public static final String REGEX =
	        "(([\\s|,|/])(JR|SR|I|II|III|IV|V|RN|MD|MR|MS|DR|MRS|PHD|REV|ESQ))*([.|!|&|'|(|)|*|+|,|-|/|:|;|?|=|\\x22])*(\\s|$)";
	public static final String BASIC_CHARACTER_SET = "[A-Z0-9!&'()*+,-./:;?=\\x22\\s]+";
	
	// For core message validation
	public static final String ERROR_FOUND = "ErrorFound";
	public static final String RESPONSE_999 = "999";
	public static final String TA1 = "TA1";
	public static final String CORE_SERVICE = "CORE_SERVICE";
	
	//for HIPAA 277A responses for 837 messages vhegde as interface variables are by default public static final
	 String VALUE_A3 = "A3:";
	 String VALUE_A1 = "A1:";
	 String VALUE_HN = "HN";
	 String STR_VALUE_ZERO = "0";
	 String EMPTY_STRING = "";
	 String TRANSACTION_837="837";
	 String HIPAA_277A_RESPONSE ="277A";
	 String VALUE_2 = "2";
	 String VALUE_RD8 = "RD8";
	 String VALUE_472 = "472";
	 String VALUE_19 = "19";
	 String VALUE_YU = "YU";
	 String VALUE_90 = "90";
	 String VALUE_YY = "YY";
	 String VALUE_AA = "AA";
	 String VALUE_21 = "21";
	 String VALUE_20 = "20";
	 String VALUE_2000B = "2000B";
	 String HIPAA_STC_03 = "005010X214";
	 String IEA_CONTROL_NUMBER = "000000000";
	 String VALUE_00 = "00";
	 String VALUE_TH = "TH";
	 String VALUE_08 = "08";
	 String VALUE_0085 = "0085";
	 String TRANSACTION_VALUE_277 = "277";
	 String HIPAA_VALUE_009 = "009";
	 String HIPAA_VALUE_050 = "050";
	 String HIPAA_VALUE_40 = "40";
	 String HIPAA_VALUE_PR = "PR";
	 String HIPAA_CONSTANT_NM109 = "NM109";
	 String HIPAA_FIELD_NM108 = "NM108";
	 String HIPAA_SEGMENT_SBR = "SBR";
	 String HIPAA_FIELD_CLM022 = "CLM02";
	 String ERROR_HIPAA_MAX_LENGTH = "ERROR_HIPAA_MAX_LENGTH";
	 String ERROR_INVALID_HL_PARENT = "ERROR_INVALID_HL_PARENT";
	 String ERROR_HIPAA_INVALID_HL_SEGMENT = "ERROR_HIPAA_INVALID_HL_SEGMENT";
	 String ERROR_HIPAA_REQUIRED = "ERROR_HIPAA_REQUIRED";
	 String ERROR_X12_ENUM = "ERROR_X12_ENUM";
	 String CLAIM_837_REJECTED = "U";
	 String INVALID_INFO = "INVALID_INFO";
	 String INVALID_CLAIM = "INVALID_CLAIM";
	 String ENTITY_CODE = "ENTITY_CODE";
	 String ERROR_LOOP_837_2010CA = "2010CA";
	 String HIPAA_SEGMENT_OI = "OI";
	 String BHTASTRIC = "BHT*";
	 String HIPAA_SEGMENT_CLM = "CLM*";
	 String HIPAA_SEGMENT_DTP_472 = "DTP*472*";
	 String HIPAA_SEGMENT_REF_D9 = "REF*D9*";
	 String HIPAA_SEGMENT_NM1_85 = "NM1*85*";
	 String HIPAA_SEGMENT_NM1_IL = "NM1*IL*";
	 String HIPAA_SEGMENT_NM1_QC = "NM1*QC*";
	 String HIPAA_SEGMENT_NM1_41 = "NM1*41";
	 String HIPAA_SEGMENT_NM1_40 = "NM1*40";
	 String HIPAA_SEGMENT_WQ = "WQ";
	 String HIPAA_SEGMENT_IEA = "IEA";
	 String HIPAA_SEGMENT_GE = "GE";
	 String HIPAA_SEGMENT_GS = "GS";
	 String HIPAA_SEGMENT_ISA = "ISA";
	 String HIPAA_SEGMENT_ST = "ST";
	 String HIPAA_SEGMENT_SE = "SE";
	 String HIPAA_SEGMENT_STC = "STC";
	 String SEG_SEPERATOR = "-";
	 String HIPAA_SEGMENT_REF = "REF";
	 String HIPAA_SEGMENT_QTY = "QTY";
	 String HIPAA_SEGMENT_AMT = "AMT";
	 String HIPAA_SEGMENT_BHT = "BHT";
	 String HIPAA_SEGMENT_TRN = "TRN";
	 String DATA_SEG_DELIMITER = "\\*";
	 String STR_VALUE_ONE = "1";
	 String HIPAA_SEGMENT_HL = "HL";
	 String HIPAA_SEGMENT_D8 = "D8";
	 String HIPAA_SEGMENT_DTP = "DTP";
	 String HIPAA_SEGMENT_NM1 = "NM1";
	 String ERROR_HIPAA_MAX_COUNT_EXCEEDED = "ERROR_HIPAA_MAX_COUNT_EXCEEDED";
	 String ERROR_X12_MIN_LENGTH = "ERROR_X12_MIN_LENGTH";
	 String ERROR_HIPAA_NOT_USED = "ERROR_HIPAA_NOT_USED";
	 String ERROR_HIPAA_SITUATIONAL_REQUIRED = "ERROR_HIPAA_SITUATIONAL_REQUIRED";
	 String ERROR_HIPAA_UNIDENTIFIEDDATA = "ERROR_HIPAA_UNIDENTIFIEDDATA";
	 String ERROR_HIPAA_PAIRED = "ERROR_HIPAA_PAIRED";
	 String ENTITY_CLAIM_INDICATOR = "ENTITY_CLAIM_INDICATOR";
	 String ENTITY_LAST_NAME = "ENTITY_LAST_NAME";
	 String ENTITY_ACK = "ENTITY_ACK";
	 String SERVICE_DATE = "SERVICE_DATE";
	 String SUBMITTED_CHARGES = "SUBMITTED_CHARGES";
	 String VALUE_DOT = ".";
	 String VALUE_NEGATIVE_SIGN = "-";
	 char CHAR_HASH = '#';
	 
	 // WMH-292: This property is added to distinguish between Hipaa and HipaaLink module.
	 // An exception generates while trying to update Hipaa TPA as TN tries to invoke HipaaLink
	 // module service without verifying the presence of HipaaLink module.
	public String HIPAA_MODULE_VERSION = "wm.hipaa.module.version";
	
	// WMH-339: Constants for hipaa xsd schemas.
	public String WM_HIPAA_PACKAGE = "WmHipaa";
	public String SCHEMA_RESOURCES_DIR = "schema";
	public String WM_PACKAGES_DIR = "packages";
	public String PACKAGE_RESOURCES_DIR = "resources";
	 
	 // Html report severity config parameters
	public final static String REPORT_SEVERITY_INFO = "wm.hipaa.htmlreport.show.information";
	public final static String REPORT_SEVERITY_WARNING = "wm.hipaa.htmlreport.show.warning";
	public final static String REPORT_SEVERITY_ERROR = "wm.hipaa.htmlreport.show.error";
	public final static String REPORT_SEVERITY_IGNORE = "wm.hipaa.htmlreport.show.ignore";
	
	public static final String CONFIGURATION_FILE_PATH = "packages/WmHipaa/config/config.cnf";
	
	// WMH-304: Constants for ST segment control number validation.
	public String ST_CONTROL_NUMBER_UNIQUE_LEVEL = "Group";
	public String ST_CONTROL_NUMBER_UNIQUE_ORDER = "Incremental";
	public String ROUNDOFF_PATTERN_KEY = "wm.hipaa.pattern.roundOff";
	public String ROUNDOFF_PATTERN_DEFAULT = "#.#";
	public String ROUNDOFF_PATTERN_REGEX = "^(#\\.(#{1,3}))$";


	
	// WMH-385 Constants for GS, Line Feed and Carriage Return
	public final static String VALUE_GS = "GS";
	public final static String LINE_FEED_STRING = "\n";
	public final static String CARRIAGE_RETURN_STRING = "\r";
	public final static String CRLF_STRING = "\r\n";
	public final static String REGEX_CRLF = "[\\r\\n]+|\\r+|\\n+";
	public final static String REGEX_DIGITS_ONLY = "\\d+";
	
	// Segment Names
	public final String[] SEGMENT_NAMES = { "HL", "NM1", "REF", "N3", "N4", "PRV", "DMG", "INS", "HI", "DTP", "EQ",
			"AMT", "III", "TRN", "AAA", "PER", "MPI", "EB", "HSD", "MSG", "LS", "LE", "BPR", "CUR", "DTM", "N1", "N2",
			"N3", "N4", "RDM", "ENT", "ADX", "RMR", "IT1", "SAC", "SLN", "SVC", "STC", "UM", "HSD", "CRC", "CL1", "CR1",
			"CR2", "CR5", "CR6", "PWK", "MSG", "SV1", "SV2", "SV3", "TOO", "HCR", "BGN", "ACT", "EC", "ICM", "HLH",
			"LUI", "DSB", "DTP", "IDC", "LX", "PLA", "COB", "LE", "TS3", "TS2", "CLP", "CAS", "MIA", "MOA", "LQ", "PLB",
			"SBR", "PAT" };

	
	public final static String FIELD_AMT_2320_FORMULA_MAP_KEY = "Loop_2320%%AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount";
	public final static String CAS_VALUES_2320 = "2320_CAS_VALUES";
	public final static String CAS_VALUES_2430 = "2430_CAS_VALUES";
	public final static String CLM02_VAL_FORMULA_KEY = "Loop_2300%%CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount%%Bal_CLM_Total";
	public final static String CLM02_FIELD = "CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount";
	
	public final static String LX_LINE_COUNTER_FORMAT_INCREMENTAL = VALIDATOR_RULE_INCREMENTAL;
	public final static String LX_LINE_COUNTER_FORMAT_UNIQUE = "Unique";
	public final static String VALIDATOR_RULE_SERIAL_OCCURENCE = "SerialOccurence";
	public final static String SNIP_ERR_SEVERITY_IGNORE = "Ignore";
}
