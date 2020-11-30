package com.softwareag.estd.hipaa.validation.error;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class TestGroupError extends HIPAABaseTest {
	
	HIPAAGroupValidationInfo grpInfo = new HIPAAGroupValidationInfo("123456");

	@Test
	public void testGetTransactionErrors() {
		HIPAATransactionValidationInfo validationInfo = new HIPAATransactionValidationInfo("001");
		grpInfo.addTransactionValidationInfo(validationInfo);
		HipaaError hipaaError = new HipaaError(HIPAAErrorCodes.ERROR_CONTROL_NUMBER);
		validationInfo.getErrors().add(hipaaError);
		assertEquals(1,grpInfo.getTransactionInfoList().size());
		assertEquals(1, validationInfo.getErrors().size());
		HipaaError error = validationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
	}

	@Test
	public void testGroupError() {
		assertEquals("123456",grpInfo.getIdentifier());
	}

}
