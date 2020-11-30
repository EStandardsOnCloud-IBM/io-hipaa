package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.codesource.CodeSetManager;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;

/**
 * This is a validator for SV segment of 837 messages of SV107 of Professional
 * Claim, SV207 of Institutional Claim and SV307 of Dental Claim. This will
 * validate that the description data element of the corresponding segments is
 * not null when the procedure code data element is of non specific procedure
 * codes. Non specific procedure code will have the long description of the code
 * containing the text 'Not Otherwise Classified'; Unlisted; Unspecified;
 * Unclassified; Other; Miscellaneous; Prescription Drug,Generic; Prescription
 * Drug,Brand Name;
 * This Is a generic validator where field01 is CodeSource value, field02 is 
 * CodeId and field03 is the description.
 *
 */
public class HIPAANonSpecificProcedureCodeValidator extends HIPAASegmentValidator {

	private static final BaseLogger VALIDATION_LOGGER = LoggerFactory.getValidationLogger();
	private static List<String> nonProcedureCodes = new ArrayList<String>();

	// List of Non-specific Procedure Codes
	static {
		nonProcedureCodes.add("not otherwise classified");
		nonProcedureCodes.add("unlisted");
		nonProcedureCodes.add("unspecified");
		nonProcedureCodes.add("unclassified");
		nonProcedureCodes.add("nos;");
		nonProcedureCodes.add("not otherwise specified");
		nonProcedureCodes.add("miscellaneous");
		nonProcedureCodes.add("prescription drug, generic");
		nonProcedureCodes.add("prescription drug, brand name");
		nonProcedureCodes.add("prescription drug, oral,"); //For J8999,J8499
		nonProcedureCodes.add("noc for");
		nonProcedureCodes.add("noc drugs,");				
	}

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		Map<String, String> ruleFieldValuesMap = HIPAASegmentValidationUtils.createRuleFieldsDetailsMap(data, ruleInfo);

		return validateNonSpecificProcedureCode(ruleFieldValuesMap, ruleInfo, data, hipaaValidationInfo);
	}

	private HipaaError validateNonSpecificProcedureCode(Map<String, String> ruleFieldValuesMap, HIPAARuleInfo ruleInfo,
			IData data, HIPAAXSDValidationInfo hipaaValidationInfo) {

		HipaaError error = null;
		String errMsg = null;
		Collection<String> values = ruleFieldValuesMap.values();
		Collection<String> keys = ruleFieldValuesMap.keySet();
		if (values.size() != 3) {
			throw new HipaaException("Could not get the expected fields for ruleInfo " + ruleInfo.getXsdNode()
					+ " for pipeline data" + data);
		}

		Iterator<String> iter = keys.iterator();
		String segmentName_CodeSource = iter.next(); // segment Key (CodeSource Segment Name)
		String segmentName_Code = iter.next(); // segment Key (Code Segment Name)
		String segmentName_Description = iter.next();// segment Key (Code Segment Name)

		iter = values.iterator();
		String segmentValue__CodeSource = iter.next(); // segment value (Code Source Name)
		String segmentValue_CodeId = iter.next(); // segment value (Code Id)
		String segmentValue_Description = iter.next(); // segment value (Description)

		if (HipaaStringUtils.isEmpty(segmentValue_CodeId)) {
			return null;
		}

		// Lookup for the corresponding code source
		String codeSource = ruleInfo.getCodeSourceListMap().get(segmentValue__CodeSource);
		if (HipaaStringUtils.isBlank(codeSource)) {
			// Return a null error. No validation required to be done.
			return error;
		}

		CodeSetManager manager = CodeSetManager.getInstance();
		// Get the long description for the code(secondFieldValue) from the code source
		String description = manager.getCodeDescription(segmentValue_CodeId, codeSource);
		// Check if the description segmentValue is empty and the long description of
		// code contains Non procedure Codes
		// If true, report an error
		if (!HipaaStringUtils.isEmpty(description) && checkIfNonProcedureCode(description)) {
			if (HipaaStringUtils.isEmpty(segmentValue_Description)) {
				errMsg = VALIDATION_LOGGER.getMessage(9070, segmentName_Description, segmentName_Code,
						segmentValue_CodeId);
				error = HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, null,
						errMsg, null, segmentName_Description);				
				error.setPosition(HIPAAValidationUtils.getFieldPosition(error.getSegmentName()));
				error.setRequiredElementMissing(true);
				error.setSyntax(ruleInfo.getSyntax());
			}
		}
		return error;
	}

	/*
	 * This will return true if the long description of the code contains the text
	 * 'Not Otherwise Classified'; Unlisted; Unspecified; Unclassified; Other;
	 * Miscellaneous; Prescription Drug,Generic;Prescription Drug,Brand Name;
	 */
	private boolean checkIfNonProcedureCode(String description) {
		for (String code : nonProcedureCodes) {
			if (description.toLowerCase().contains(code)) {
				return true;
			}
		}
		return false;
	}
}
