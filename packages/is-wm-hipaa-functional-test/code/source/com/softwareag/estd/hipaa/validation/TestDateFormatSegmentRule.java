package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;

import junit.framework.TestCase;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestDateFormatSegmentRule  extends TestCase {
	
	String schemaLocation = "276-A1.xsd";
	
	public void testCorrectDateFormat1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}

	public void testCorrectDateFormat2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "RD8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209-20050209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}
	
	public void testWrongDateFormat1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "RD8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		
	}
	public void testWrongDateFormat2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209-20050209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		
	}
	
	public void testWrongDateFormatWrongMonth() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20041309");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		
	}

	public void testWrongDateFormat3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "abc");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		
	}

}
