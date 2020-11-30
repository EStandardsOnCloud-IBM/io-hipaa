package com.softwareag.estd.hipaa.validation.error;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;

public class TestMessageValidationInfo extends HIPAABaseTest {

	public void testMessageValidationInfo() {
		HIPAAMessageValidationInfo hipaaMessageValidationInfo = new HIPAAMessageValidationInfo();
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = new HIPAAInterchangeValidationInfo("test");
		hipaaMessageValidationInfo.getInterchangeInfoList().add(hipaaInterchangeValidationInfo);
		hipaaInterchangeValidationInfo.getErrors().add(new HipaaError(HIPAAErrorCodes.ERROR_CONTROL_NUMBER_MISMATCH));
		assertEquals(1, hipaaMessageValidationInfo.getInterchangeInfoList().size());
		hipaaMessageValidationInfo.prepareReport();
		assertEquals(1, hipaaMessageValidationInfo.getTotalNumberOfErrors());
	}
	
}
