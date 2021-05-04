package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.acks.HipaaFunctionalAckErrorCodes;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.message.HIPAAGroupWrapper;
import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAACodeSourceValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAADataTypeValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.DateValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.TimeValidator;
import com.softwareag.estd.hipaa.validation.validators.X12.X12LengthValidator;

public class HIPAAISAGroupSegmentValidator {

	private String successCode = HipaaFunctionalAckErrorCodes.getTA1ErrorCode(HIPAAErrorCodes.SUCCESS_CODE);
	Set<String> idQualifiers =  HIPAAUtils.getIDQualifiers().keySet();
	BaseLogger logger =LoggerFactory.getValidationLogger();
	private String errorCode = "000";
	HIPAADataTypeValidator dataTypeValidator = new HIPAADataTypeValidator();
	X12LengthValidator lengthValidator = new X12LengthValidator();
	//private Set<HipaaError> hipaaErrors = new LinkedHashSet<HipaaError>();
	private static final String VAR_DATAELEMENT = "DataElement";
	private final String TAX_PAYOR_IDENTIFICATION_REGEX = "^\\d{3}-\\d{2}-\\d{4}$|^\\d{2}-\\d{7}$|^\\d{9}$";
	//Validate all the ISA fields based on the position
	static Map<String, String> ISAFieldPositionValueMap = new HashMap<String, String>();
	//private HashMap<Integer, Integer> ISAfieldLengthMap = new HashMap<Integer,Integer>(){
//		/**
//		 * 
//		 */
//		private static final long serialVersionUID = 1L;
//
//		{
//		put(0,3);put(1,2);put(2,10);put(3,2);put(4,10);put(5,2);put(6,15);put(7,2);put(8,15);
//		put(9,6);put(10,4);put(11,1);put(12,5);put(13,9);put(14,1);put(15,1);put(16,1);
//		};
//	};
	private ISASegment isaSegment;
	private IEASegment ieaSegment;
	public String validate(HIPAAInterchangeValidationInfo interchangeValidationInfo){
		HIPAAMessageWrapper messageWrapper = interchangeValidationInfo.getEnvelopeWrapper().getMessageWrapper();
		HipaaMessageDelimiters delimeters = messageWrapper.getDelimiters();
		char delimeter = delimeters.getDataElementDelimiter();
		isaSegment= interchangeValidationInfo.getEnvelopeWrapper().getIsaSegment();
		ieaSegment = interchangeValidationInfo.getEnvelopeWrapper().getIeaSegment();
		String[] isaFields = isaSegment.getFields(delimeter);
		if(isaFields.length < 17)
		{
			HipaaError error =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null,
			                "ISA segment does not contain all the required fields", Arrays.toString(isaFields),
			                isaSegment.constructSegment(), "ISA", "1", null);
			interchangeValidationInfo.getErrors().add(error);
			errorCode = error.getErrorCode();
			return errorCode;
		}
		isaSegment.setAuthInfoQualifierISA01(isaFields[1]);
		isaSegment.setAuthInfoISA02(isaFields[2]);
		isaSegment.setSecurityInfoQualifierISA03(isaFields[3]);
		isaSegment.setSecurityInfoISA04(isaFields[4]);
		isaSegment.setIDQualifierISA05(isaFields[5]);
		isaSegment.setSenderIDISA06(isaFields[6]);
		isaSegment.setIDQualifierISA07(isaFields[7]);
		isaSegment.setReceiverIDISA08(isaFields[8]);
		isaSegment.setDateISA09(isaFields[9]);
		isaSegment.setTimeISA10(isaFields[10]);
		isaSegment.setControlStandardsIDISA11(isaFields[11]);
		isaSegment.setControlVersionNumberISA12(isaFields[12]);
		isaSegment.setControlNumberISA13(isaFields[13]);
		isaSegment.setAckRequestedISA14(isaFields[14]);
		isaSegment.setTestIndicatorISA15(isaFields[15]);
		isaSegment.setComponentSeperatorISA16(isaFields[16]);
		
		validateISAFields(interchangeValidationInfo);
		if(ieaSegment == null ){
			HipaaError error =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null,
			                "IEA segment corresponding to ISA segment cannot be validated", null,
			                isaSegment.constructSegment(), "IEA", "1", null);
			interchangeValidationInfo.getErrors().add(error);
			errorCode = error.getErrorCode();
			return errorCode;
		}
		validateIEAFields(interchangeValidationInfo);
		checkForValidGroup(interchangeValidationInfo);
		logger.logInfo(8004,errorCode);
		return errorCode;
	}
	
	
	private void validateISAFields(HIPAAInterchangeValidationInfo interchangeValidationInfo)
	{
		for(int i=1;i<=16;i++)
		{
			String position = String.valueOf(i);
			if(position.length()==1) {
				position = "0"+i;
			}
			logger.logTrace(8001,"ISA");
		String isaField= null;
		String[] codeList = null;
		logger.logTrace(8007,position,"ISA");
		switch(position)
		{
		case "01": isaField = isaSegment.getAuthInfoQualifierISA01();
		codeList = new String[]{"00","03"};
		break;
		
		case "02": isaField = isaSegment.getAuthInfoISA02();
		break;
		
		case "03": isaField = isaSegment.getSecurityInfoQualifierISA03();
		codeList = new String[]{"00","01"};
		break;
		
		case "04": isaField = isaSegment.getSecurityInfoISA04();
		break;
		
		case "05": isaField = isaSegment.getIDQualifierISA05();
		codeList = new String[]{"01","14","20","27","28","29","30","33","ZZ"};
		break;
		
		case "06": isaField = isaSegment.getSenderIDISA06();
		break;
		
		case "07": 
		isaField =isaSegment.getIDQualifierISA07();
		codeList = new String[]{"01","14","20","27","28","29","30","33","ZZ"};
		break;
		
		case "08": isaField =isaSegment.getReceiverIDISA08();
		break;
		
		case "09": isaField = isaSegment.getDateISA09();
		break;
		
		case "10": isaField = isaSegment.getTimeISA10();
		break;
		
		case "11": isaField = isaSegment.getControlStandardsIDISA11();
		break;
		
		case "12": isaField = isaSegment.getControlVersionNumberISA12();
		codeList = new String[]{"00501"};
		break;
		
		case "13": isaField = isaSegment.getControlNumberISA13();
		break;
		
		case "14": isaField = isaSegment.getAckRequestedISA14();
		codeList = new String[]{"0","1"};
		break;
		
		case "15": isaField = isaSegment.getTestIndicatorISA15();
		codeList = new String[]{"P","T"};
		break;
		
		case "16":isaField = isaSegment.getComponentSeperatorISA16();
		break;
		
		default :
		break;
		
		}
		HIPAAXSDValidationInfo validationinfo = isaSegment.getValidationInfo(position);
		if(isaField == null || isaField.length() == 0)
		{
			logger.logError(8008,LoggerFactory.getParsingLogger().getMessage(3000, VAR_DATAELEMENT, "ISA"+position));
			createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED,LoggerFactory.getParsingLogger().
					getMessage(3000, VAR_DATAELEMENT, "ISA"+position),isaField,isaSegment.constructSegment(),"ISA",position,validationinfo,interchangeValidationInfo,true);
			return;
		
		}
		HipaaError error = null;
		error = lengthValidator.validate(isaField, validationinfo);
		if(error != null)
		{
			logger.logError(8008,error.getErrorMsg());
			createError(error.getErrorCode(), error.getErrorMsg(),isaField,isaSegment.constructSegment(),"ISA",position,validationinfo,interchangeValidationInfo,true);
		}
		else if ("06".equals(position))
		{
			error = validateIDQualifier(isaSegment.getIDQualifierISA05(),isaField, validationinfo, position);
		} 
		else if ("08".equals(position)) 
		{
			error = validateIDQualifier(isaSegment.getIDQualifierISA07(),isaField, validationinfo, position);
		}
		else if("09".equals(position))
		{
			error = new DateValidator().validate(isaField, "YYMMDD",validationinfo);
		}
		else if("10".equals(position))
		{
			error = new TimeValidator().validate(isaField,"T1",validationinfo);
		}
		else if("02".equals(position))
		{
			// ISA02 segments contains only spaces are valid only
			// if ISA01 contains "00"
			error = hasOnlySpaces(isaField) && "00".equalsIgnoreCase(isaSegment.getAuthInfoQualifierISA01())
					? null 
					: dataTypeValidator.validate(isaField, validationinfo);			
		}
		else if("04".equals(position))
		{
			// ISA04 segments contains only spaces are valid only
			// if ISA03 contains "00"
			error = hasOnlySpaces(isaField) && "00".equalsIgnoreCase(isaSegment.getSecurityInfoQualifierISA03())
					? null 
					: dataTypeValidator.validate(isaField, validationinfo);			
		}
		else
		{
			//ISA11 does not have a data type
			if(!"11".equals(position))
			{
				error = dataTypeValidator.validate(isaField, validationinfo);
			}
		}
		if(error != null)
		{
			logger.logError(8008,error.getErrorMsg());
			createError(error.getErrorCode(),error.getErrorMsg(),isaField,isaSegment.constructSegment(),"ISA",position,validationinfo,interchangeValidationInfo,true);
		}
		if(codeList != null)
		{
			boolean matchingCodeList = false;
			for (String string : codeList) {
				if(isaField.equals(string))
				{
					matchingCodeList = true;
					break;
				}
			}
			if(!matchingCodeList){
				String errMsg = LoggerFactory.getParsingLogger().getMessage(3004, "ISA"+position, isaField);
				logger.logError(8008,errMsg);
				createError(HIPAAErrorCodes.ERROR_X12_ENUM,errMsg ,isaField,isaSegment.constructSegment(),"ISA",position,validationinfo,interchangeValidationInfo,true);
			}
		}
			if ("13".equals(position)) {
				if (ieaSegment != null) {
					String ieaCtrlNumber = ieaSegment.getIEA02ControlNumber();
					if (isaField != null && ieaCtrlNumber != null && !isaField.equals(ieaCtrlNumber)) {
						String errMsg = LoggerFactory.getValidationLogger().getMessage(1005);
						logger.logError(1005);
						createError(HIPAAErrorCodes.ERROR_CONTROL_NUMBER_MISMATCH, errMsg, isaField,
						        isaSegment.constructSegment(), "ISA", "13", validationinfo, interchangeValidationInfo,
						        false);
						if (errorCode.equals(successCode)) {
							errorCode =
							        HipaaFunctionalAckErrorCodes
							                .getTA1ErrorCode(HIPAAErrorCodes.ERROR_CONTROL_NUMBER_MISMATCH);
						}
					}
				}
			}
		}
		logger.logTrace(8002,"ISA");	
	}

	private boolean hasOnlySpaces(String isaField) {
		String emptyField = isaField;
		
		emptyField = emptyField.trim();
		return emptyField.isEmpty();
	}
	
	public HipaaError validateIDQualifier(String idQualifier, String data, HIPAAXSDValidationInfo validationInfo, String position) {
		String errMsg = null;
		HipaaError hipaaError = null;
		switch (idQualifier) {
		
		 case "01" : hipaaError = validateDUNS(data, validationInfo, 9, HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_DUNS, position);
			 break;
		 case "14" : hipaaError = validateDUNS(data, validationInfo, 13, HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_DUNS4, position);
		 	break;
		 case "20" : validationInfo.setRuleInfo(createRuleInfo(new String[] {"121"}));
		 	errMsg = LoggerFactory.getValidationLogger().getMessage(3002, validationInfo.getRuleInfo().getCodeList().toString(), data);
		 	hipaaError = new HIPAACodeSourceValidator().validate(data.trim(), validationInfo);
		 	hipaaError = hipaaError != null ? HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_HIN, "2", errMsg, data, null, null, position, null) : null;
			 break;
		 case "30" : hipaaError = validateFederalTaxPayerId(data, validationInfo, 9, HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_FTI, position);
		 	break;
		 case "33" :  validationInfo.setRuleInfo(createRuleInfo(new String[] {"245"}));
		 	errMsg = LoggerFactory.getValidationLogger().getMessage(3004, validationInfo.getRuleInfo().getCodeList().toString(), data);
		 	hipaaError = new HIPAACodeSourceValidator().validate(data.trim(), validationInfo);
		 	hipaaError = hipaaError != null ? HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_NAIC, "5", errMsg, data, null, null, position, null) : null;
			break;
		}
		return hipaaError;
	}
		
	private HipaaError validateFederalTaxPayerId(String data, HIPAAXSDValidationInfo validationInfo, int numOfDigit, String errCode, String position) {
		String errMsg = LoggerFactory.getValidationLogger().getMessage(3003, data);
		if (HipaaStringUtils.isBlank(data)) {
			return HIPAAErrorUtils.createError(errCode, "2", errMsg, data, null, null, position, null);
		}
		Pattern pattern = Pattern.compile(TAX_PAYOR_IDENTIFICATION_REGEX);
		Matcher matcher = pattern.matcher(data.trim());
		return matcher.matches() ? null : HIPAAErrorUtils.createError(errCode, "2", errMsg, data, null, null, position, null);
	}

	private HipaaError validateDUNS(String data, HIPAAXSDValidationInfo validationInfo, int numOfDigit, String errCode, String position) {
		String errMsg = LoggerFactory.getValidationLogger().getMessage(3000, numOfDigit, data);//"Expected format for IdQualifier DUNS Number is '" + numOfDigit+ " digits'";
		if (HipaaStringUtils.isBlank(data) || data.trim().length() != numOfDigit || !data.trim().matches("\\d+")) {
			if (numOfDigit == 13) {
				errMsg = LoggerFactory.getValidationLogger().getMessage(3001, numOfDigit, data);
			}
			return  HIPAAErrorUtils.createError(errCode, "2", errMsg, data, null, null, position, null);
		}
		return null;
	}

	private HIPAARuleInfo createRuleInfo(String[] codesource) {
		// TODO Auto-generated method stub
		
		HIPAARuleInfo hipaaRuleInfo = new HIPAARuleInfo();
		hipaaRuleInfo.setSNIPLevel("5");
		hipaaRuleInfo.setCategory("SegmentCodeSource");
		hipaaRuleInfo.setCodeList(new ArrayList<String>(Arrays.asList(codesource)));
		return hipaaRuleInfo;
	}


	// Validates all the IEA fields based on position
	private void validateIEAFields(
			HIPAAInterchangeValidationInfo interchangeValidationInfo) {
		for (int i = 1; i <= 2; i++) {
			logger.logTrace(8001, "IEA");
			String ieaField = null;
			String position = "0" + i;
			logger.logTrace(8007, position, "IEA");
			switch (position) {
			case "01":
				ieaField = ieaSegment.getIEA01();

				break;

			case "02":
				ieaField = ieaSegment.getIEA02ControlNumber();
				break;

			default:
				break;
			}
			HIPAAXSDValidationInfo validationinfo = ieaSegment
					.getValidationInfo(position);

			if (ieaField == null || ieaField.length() == 0) {
				String errorMsg = LoggerFactory.getParsingLogger().getMessage(
						3000, VAR_DATAELEMENT, "IEA" + position);
				logger.logError(8008, errorMsg);
				createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, errorMsg,
						ieaField, ieaSegment.constructSegment(), "IEA", position,
						validationinfo, interchangeValidationInfo, true);
				return;

			}
			HipaaError error = dataTypeValidator.validate(ieaField,
					validationinfo);
			if (error != null) {
				logger.logError(8008, error.getErrorMsg());
				createError(error.getErrorCode(), error.getErrorMsg(),
						ieaField, ieaSegment.constructSegment(), "IEA", position,
						validationinfo, interchangeValidationInfo, true);
			}
			error = lengthValidator.validate(ieaField, validationinfo);
			if (error != null) {
				logger.logError(8008, error.getErrorMsg());
				createError(error.getErrorCode(), error.getErrorMsg(),
						ieaField, ieaSegment.constructSegment(), "IEA", position,
						validationinfo, interchangeValidationInfo, true);
			}
			logger.logTrace(8002, "IEA");
		}
	}

	//Check for Group level validation
	private void checkForValidGroup(HIPAAInterchangeValidationInfo interchangeValidationInfo)
	{
		List<HIPAAGroupWrapper> groupwrappers = interchangeValidationInfo.getEnvelopeWrapper().getGroupWrappers();
		if(groupwrappers!= null)
		{
			Iterator<HIPAAGroupWrapper> groupIterator = groupwrappers.iterator();
			while (groupIterator.hasNext()) {
				HIPAAGroupWrapper grpWrapper = groupIterator.next();
				if(grpWrapper.getGs_Segment() == null)
				{
					logger.logError(8006);
					createError(HIPAAErrorCodes.ERROR_INVALID_GS_CONTENT, "Invalid GS Content", null, null, "GS",null, null, interchangeValidationInfo, false);
					if(errorCode.equals(successCode))
					{
						errorCode = HipaaFunctionalAckErrorCodes.getTA1ErrorCode(HIPAAErrorCodes.ERROR_INVALID_GS_CONTENT);
					}
				}
			}
			if(ieaSegment != null && !String.valueOf(groupwrappers.size()).equals(ieaSegment.getIEA01()))
			{
				    logger.logError(8008,LoggerFactory.getValidationLogger().getMessage(9014));
					createError(HIPAAErrorCodes.ERROR_NUMBER_INCLUDED_GROUPS, LoggerFactory.getValidationLogger().getMessage(9014), ieaSegment.getIEA01(),
							ieaSegment.constructSegment(), "IEA","01",ieaSegment.getValidationInfo("01"),interchangeValidationInfo,false);
					if(errorCode.equals(successCode))
					{
						errorCode = HipaaFunctionalAckErrorCodes.getTA1ErrorCode(HIPAAErrorCodes.ERROR_NUMBER_INCLUDED_GROUPS);
					}
			}
		}
	}
	
	//Create an error object and add it to the interchangevalidationinfo object
	private void createError(String hipaaerrorCode, String errormsg, String errorFieldData, String segmentData,
	        String segmentName, String position, HIPAAXSDValidationInfo xsdValidationInfo,
	        HIPAAInterchangeValidationInfo interchangeValidationInfo, boolean setTA1ErrorCode) {
		HipaaError error =
		        HIPAAErrorUtils.createError(hipaaerrorCode, null, errormsg, errorFieldData, segmentData, segmentName,
		                position, xsdValidationInfo);
		interchangeValidationInfo.getErrors().add(error);
		if(setTA1ErrorCode && errorCode.equals(successCode))
		{
			errorCode = HipaaFunctionalAckErrorCodes.getTA1ErrorCodeForPosition(position);
		}
	}

	public String getErrorCode() {
		return errorCode;
	}
}
