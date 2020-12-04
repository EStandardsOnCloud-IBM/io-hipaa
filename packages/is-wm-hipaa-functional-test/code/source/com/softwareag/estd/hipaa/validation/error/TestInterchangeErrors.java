package com.softwareag.estd.hipaa.validation.error;

import junit.framework.TestCase;

import org.junit.Test;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;

public class TestInterchangeErrors extends TestCase {

	HIPAAInterchangeValidationInfo interchangeInfo = new HIPAAInterchangeValidationInfo("000031033");
	@Test
	public void testInterchangeErrors() {
		//Create a Interchage error obj based on the control number
		assertEquals("000031033", interchangeInfo.getControlNumber());
	}

	@Test
	public void testSetGroupErrors() {
		HIPAAGroupValidationInfo grpInfo = new HIPAAGroupValidationInfo("123456");
		interchangeInfo.addGroupInfo(grpInfo);
		HipaaError hipaaError = new HipaaError();
		hipaaError.setErrorCode("testing");
		interchangeInfo.getErrors().add(hipaaError);
		assertEquals(1,interchangeInfo.getGroupInfoList().size());
		assertEquals(1, interchangeInfo.getErrors().size());
		HipaaError error = interchangeInfo.getErrors().iterator().next();
		assertEquals("testing", error.getErrorCode());
		
		
	}
	
}
