package com.softwareag.estd.hipaa.validation.validators;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAACodeSourceValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAADataTypeValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAEnumValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAImplFieldFormatValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAALengthValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAMaxUseFieldValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAANonZeroFieldValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAANotUsedValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAASegmentCountValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAStartWithValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAConditionalValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAExclusionValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAFieldContentValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAIDNumberFormatValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAISAGroupSegmentValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAListConditionalValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAPairedValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAARequiredValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAANonSpecificProcedureCodeValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASegmentCodeSourceValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASegmentDateValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASegmentIncrementalValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASegmentUniqueValueValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASerialOccurenceValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASituationalFixedValueValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASituationalRequiredValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAATransactionValidator;
import com.softwareag.estd.hipaa.validation.validators.X12.X12LengthValidator;

public class ValidatorFactory {
	
	private ValidatorFactory() {
		super();
	}

	private static Map<String, RuleValidator> fieldValidatorInstanceMap = new LinkedHashMap<String, RuleValidator>(); 
	private static Map<String, RuleValidator> segmentValidatorInstanceMap = new LinkedHashMap<String, RuleValidator>();
	private static HIPAASegmentCountValidator hipaaSegmentCountValidator = new HIPAASegmentCountValidator();
	private static HIPAAFieldContentValidator hipaaFieldContentValidator = new HIPAAFieldContentValidator();
	private static List<String> newInstanceValidatorList = new ArrayList<String>(); // Added for issue WMH-558 
	
	public static HIPAAISAGroupSegmentValidator getHipaaISAGroupSegmentValidator() {
		return  new HIPAAISAGroupSegmentValidator() ;
	}
	
	public static HIPAAMaxUseFieldValidator getHIPAAMaxUseFieldValidator() {
		return  new HIPAAMaxUseFieldValidator() ;
	}

	public static Map<String, RuleValidator> getFieldValidatorInstanceMap() {
		return fieldValidatorInstanceMap;
	}

	static {
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_NOT_USED, new HIPAANotUsedValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_X12_LENGTH, new X12LengthValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_LENGTH, new HIPAALengthValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_STARTSWITH, new HIPAAStartWithValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_X12_ENUM, new HIPAAEnumValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_DATATYPE, new HIPAADataTypeValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_CODESOURCE, new HIPAACodeSourceValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_IDENTIFICATION_NUMBER, new HIPAAIDNumberFormatValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_NONZERO_FIELD, new HIPAANonZeroFieldValidator());
		fieldValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_IMPL_GUIDE_FIELD_FORMAT, new HIPAAImplFieldFormatValidator());
		
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_CATAGORY_CONDITIONAL, new HIPAAConditionalValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_CATAGORY_EXCLUSION, new HIPAAExclusionValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_CATAGORY_PAIRED, new HIPAAPairedValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_CATAGORY_REQUIRED, new HIPAARequiredValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_CATAGORY_DATEFORMAT, new HIPAASegmentDateValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_CATAGORY_CODESOURCE , new HIPAASegmentCodeSourceValidator());
		//segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_FIELD_CONTENT , new HIPAAFieldContentValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_CATAGORY_LISTCONDITIONAL, new HIPAAListConditionalValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_SITUATIONAL_REQUIRED, new HIPAASituationalRequiredValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_SITUATIONAL_FIXED_VALUE, new HIPAASituationalFixedValueValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_INCREMENTAL, new HIPAASegmentIncrementalValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_HIPAA_IDENTIFICATION_NUMBER, new HIPAAIDNumberFormatValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_NONSPECIFIC_SEGMENT_DESC , new HIPAANonSpecificProcedureCodeValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_SITUATIONAL_UNIQUEVALUE , new HIPAASegmentUniqueValueValidator());
		segmentValidatorInstanceMap.put(HIPAAConstants.VALIDATOR_RULE_SERIAL_OCCURENCE , new HIPAASerialOccurenceValidator());
		
		newInstanceValidatorList.add(HIPAAConstants.VALIDATOR_RULE_FIELD_CONTENT);
	
		
	}
	
	public static RuleValidator getValidator(String validatorIdentifier) {
		//RuleValidator validatorInstance = fieldValidatorInstanceMap.get(validatorIdentifier);
		RuleValidator validatorInstance = newInstanceValidatorList.contains(validatorIdentifier) ? createNewValidatorInstance(validatorIdentifier) : fieldValidatorInstanceMap.get(validatorIdentifier);
		if(validatorInstance == null) {
			validatorInstance = segmentValidatorInstanceMap.get(validatorIdentifier);			
			if(validatorInstance == null) {
			throw new HipaaException("No validator could be found for the identifier " + validatorIdentifier);
			}
		}		
		return validatorInstance;
	}

	public static HIPAASegmentCountValidator getCountValidator() {
		return hipaaSegmentCountValidator;
	}
	
	
	public static HIPAATransactionValidator getTransactionValidator() {
		return new HIPAATransactionValidator();
	}

	// WMH-558 
	// This method creates new instance of the validator which requires unique instance in multi threaded environment
	// as they are setting the validation data from caller method and can cause issues.
	private static RuleValidator createNewValidatorInstance(String validatorIdentifier) {
		switch (validatorIdentifier) {
		case HIPAAConstants.VALIDATOR_RULE_FIELD_CONTENT:
			return  new HIPAAFieldContentValidator();
		default:
			return null;
		}
	}
}
