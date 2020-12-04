package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

import junit.framework.TestCase;

public class TestPairedSegmentRule extends TestCase {

	String schemaLocation = "276-A1.xsd";
	
	public void testRequiredRuleNoError1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "PI");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "Test");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected", 0, errors.size());
	}
	
	public void testRequiredRuleNoError2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected", 0, errors.size());
	}
	
	public void testRequiredRuleError1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "PI");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, error.getErrorCode());
		assertEquals("2", error.getSnipLevel());
	}
	
	public void testRequiredRuleError2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "Test");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, error.getErrorCode());
	}
	
}
