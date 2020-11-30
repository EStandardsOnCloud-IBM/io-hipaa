package com.softwareag.estd.hipaa.validation.error;

import junit.framework.TestCase;

import org.junit.Test;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class TestGroupError extends TestCase {
	
	HIPAAGroupValidationInfo grpInfo = new HIPAAGroupValidationInfo("123456");

	@Test
	public void testGetTransactionErrors() {
		HIPAATransactionValidationInfo validationInfo = new HIPAATransactionValidationInfo("001");
		grpInfo.addTransactionValidationInfo(validationInfo);
		HipaaError hipaaError = new HipaaError();
		hipaaError.setErrorCode("testing");
		validationInfo.getErrors().add(hipaaError);
		assertEquals(1,grpInfo.getTransactionInfoList().size());
		assertEquals(1, validationInfo.getErrors().size());
		HipaaError error = validationInfo.getErrors().iterator().next();
		assertEquals("testing", error.getErrorCode());
	}

	@Test
	public void testGroupError() {
		assertEquals("123456",grpInfo.getControlNumber());
	}

}
