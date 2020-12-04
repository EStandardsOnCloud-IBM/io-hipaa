package com.softwareag.estd.hipaa.validation.error;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class TestTransactionError extends HIPAABaseTest {
	
	HIPAATransactionValidationInfo transactionValidationInfo = new HIPAATransactionValidationInfo("001");

	@Test
	public void testTransactionError() {
		assertEquals("001",transactionValidationInfo.getIdentifier());
	}

	@Test
	public void testGetSegmentErrors() {
		HipaaError hipaaError = new HipaaError(HIPAAErrorCodes.ERROR_CONTROL_NUMBER_MISMATCH);

		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo("test");
		hipaaSegmentValidationInfo.getErrors().add(hipaaError);
		
		transactionValidationInfo.addSegmentInfo(hipaaSegmentValidationInfo);
		assertEquals(1, transactionValidationInfo.getSegmentInfoList().size());
	}

	@Test
	public void testTransactionSeverityError() {
		HipaaError hipaaError =
		        new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_MAX_USE_EXCEEDED, "2",
		                transactionValidationInfo.getTpaTransactionInfo());
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo("test");
		hipaaSegmentValidationInfo.getErrors().add(hipaaError);
		transactionValidationInfo.addSegmentInfo(hipaaSegmentValidationInfo);
		assertEquals(1, transactionValidationInfo.getSegmentInfoList().size());
		HipaaError error = transactionValidationInfo.getSegmentInfoList().get(0).getErrors().iterator().next();
		assertEquals("Error", error.getSeverity());
	}

}
