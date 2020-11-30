package com.softwareag.estd.hipaa.validation.error;

import junit.framework.Assert;
import junit.framework.TestCase;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;

public class TestMessageValidationInfo extends HIPAABaseTest {

	public void testMessageValidationInfo() {
		HIPAAMessageValidationInfo hipaaMessageValidationInfo = new HIPAAMessageValidationInfo();
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = new HIPAAInterchangeValidationInfo("test");
		hipaaMessageValidationInfo.getInterchangeInfoList().add(hipaaInterchangeValidationInfo);
		Assert.assertEquals(1, hipaaMessageValidationInfo.getInterchangeInfoList().size());
	}
	
}
