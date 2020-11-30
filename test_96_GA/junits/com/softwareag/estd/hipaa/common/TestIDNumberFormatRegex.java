package com.softwareag.estd.hipaa.common;

import org.junit.Assert;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAIDNumberFormatValidator;

public class TestIDNumberFormatRegex extends HIPAABaseTest {

	private static final String SSNRegex = HIPAAConstants.SSN_REGEX;
	private static final String EINRegex = HIPAAConstants.EIN_REGEX;
	private static final String localRegex = "^(?!000|666|9\\d{2})\\d{3}-(?!00)\\d{2}-(?!0000)\\d{4}$|^(?!000000000|666|9\\d{8})(?!000\\d{6})(?![0-6][0-6][0-6]00\\d{4})(?![0-6][0-6][0-6][0-6][0-6]0000)\\d{9}$";

	public void testSSNIDNumberFormatNegative() {

		String SSNInputList[] = new String[] { "000000000", "000-00-0000", "000100000", "000-10-0000", "666666666",
				"666-66-6666", "900010001", "900-01-0001", "123000000", "123-00-0000", "123010000", "123-01-0000",
				 };
		for (String input : SSNInputList) {
			Assert.assertFalse(HipaaStringUtils.matchStringPattern(input, SSNRegex));
		}
	}
	
	public void testSSNIDNumberFormatPositive() {

		String SSNInputList[] = new String[] {"301301234", "231786574" , "123456789", "123111234", "122-23-4567", "665-65-6555"};
		for (String input : SSNInputList) {
				Assert.assertTrue(HipaaStringUtils.matchStringPattern(input, SSNRegex));
		}
	}

	public void testEINIDNumberFormatNegative() {
		String[] EINInputList = new String[] { "003456789", "00-3456789", "000000000", "00-0000000", "123-45-6789" };
		for (String input : EINInputList) {
			Assert.assertFalse(HipaaStringUtils.matchStringPattern(input, EINRegex));
		}
	}
	
	public void testLocalRegex() {
		String[] EINInputList = new String[] { "301301234" };
		for (String input : EINInputList) {
			Assert.assertTrue(HipaaStringUtils.matchStringPattern(input, localRegex));
		}
	}
	
	public void testNPIPositive() {
		
		String[] NPIInputList = new String[] { "1234567893" , "808401234567893" , "1245319599", "9999966663", "1543210904"};
		for (String input : NPIInputList) {
			Assert.assertTrue(new HIPAAIDNumberFormatValidator().isValidNPIOrHPIFormat(input));
		}
	}
	
	public void testNPINegative() {
		
		String[] NPIInputList = new String[] { "1234567898", "808001234567893", "","null", null, "1234hdt44", "123456789",
				"12345678901", "1234567890180840", "1245319590", "999996666"};
		for (String input : NPIInputList) {
			Assert.assertFalse(new HIPAAIDNumberFormatValidator().isValidNPIOrHPIFormat(input));
		}
	}
}
