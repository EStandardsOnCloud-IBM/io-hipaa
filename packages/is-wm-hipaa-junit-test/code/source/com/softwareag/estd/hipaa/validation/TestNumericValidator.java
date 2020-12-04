package com.softwareag.estd.hipaa.validation;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.NumericValidator;

public class TestNumericValidator extends HIPAABaseTest{
	
	public void testInvalid1() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		NumericValidator validator = new NumericValidator();
		HipaaError error = validator.validate("+123", null, info);
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_NUMERIC, error.getErrorCode());

	}

	public void testInvalid2() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		NumericValidator validator = new NumericValidator();
		HipaaError error = validator.validate("12.3", null, info);
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_NUMERIC, error.getErrorCode());

	}
	
	public void testvalid1() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		NumericValidator validator = new NumericValidator();
		HipaaError error = validator.validate("-123", null, info);
		assertEquals(null, error);

	}

}
