package com.softwareag.estd.hipaa.validation;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.DecimalValidator;

public class TestDecimalValidator extends HIPAABaseTest {
	public void testValidValue1() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		info.setStdInfo(stdInfo);
		DecimalValidator validator = new DecimalValidator();
		HipaaError error = validator.validate("150000000000000000", "18", info);
		assertEquals(null, error);

	}
	

	public void testValidValue2() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		info.setStdInfo(stdInfo);
		DecimalValidator validator = new DecimalValidator();
		HipaaError error = validator.validate("150000.000", "18", info);
		assertEquals(null, error);

	}
	
	public void testValidValue3() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		info.setStdInfo(stdInfo);
		DecimalValidator validator = new DecimalValidator();
		HipaaError error = validator.validate("15000000000000.0001", "18", info);
		assertEquals(null, error);

	}
	
	public void testValidValue4() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		info.setStdInfo(stdInfo);
		DecimalValidator validator = new DecimalValidator();
		HipaaError error = validator.validate("-123.45", "5", info);
		assertEquals(null, error);

	}
	
	public void testValidValue5() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		info.setStdInfo(stdInfo);
		DecimalValidator validator = new DecimalValidator();
		HipaaError error = validator.validate("12345", "5", info);
		assertEquals(null, error);

	}
	
	public void testExponentialValueShouldThrowError() {
		HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		info.setStdInfo(stdInfo);
		DecimalValidator validator = new DecimalValidator();
		HipaaError error = validator.validate("1250E-4", null, info);
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, error.getErrorCode());
		assertEquals("Data [1250E-4] is not in valid decimal format. HIPAA prohibits usage of exponential notation.",
		        error.getErrorMsg());
	}
	
    public void testDecimalValueWithPlusSignShouldThrowError() throws Exception {
    	HIPAAXSDValidationInfo info = new HIPAAXSDValidationInfo();
		info.setElementName("XYZ");
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		info.setStdInfo(stdInfo);
		DecimalValidator validator = new DecimalValidator();
		HipaaError error = validator.validate("+12504", null, info);
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, error.getErrorCode());
		assertEquals("The data [+12504] is not in valid decimal format. Plus sign [+] cannot be processed.",
		        error.getErrorMsg());
    }
	
}
