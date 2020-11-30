package com.softwareag.estd.hipaa.validation;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.AlphaNumericValidator;

public class TestAlphaNumericValidator extends HIPAABaseTest{
	
	public void testInvalidData1() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		AlphaNumericValidator validator = new AlphaNumericValidator();
		HipaaError error = validator.validate("    ", null, info);
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, error.getErrorCode());
	}
	
	public void testValidData1() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		AlphaNumericValidator validator = new AlphaNumericValidator();
		HipaaError error = validator.validate("    123$abc*    ", null, info);
		assertEquals(null, error);
	}
}
