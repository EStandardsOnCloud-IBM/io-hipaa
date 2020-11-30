package com.softwareag.estd.hipaa.validation.error;

import junit.framework.TestCase;

import org.junit.Test;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class TestTransactionError extends TestCase {
	
	HIPAATransactionValidationInfo transactionValidationInfo = new HIPAATransactionValidationInfo("001");

	@Test
	public void testTransactionError() {
		assertEquals("001",transactionValidationInfo.getControlNumber());
	}

	@Test
	public void testGetSegmentErrors() {
		HipaaError hipaaError = new HipaaError();
		hipaaError.setErrorCode("testing");

		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo("test");
		hipaaSegmentValidationInfo.getErrors().add(hipaaError);
		
		transactionValidationInfo.addSegmentInfo(hipaaSegmentValidationInfo);
		assertEquals(1, transactionValidationInfo.getSegmentInfoList().size());
	}


}
