package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.CodeSourceHandler;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

import junit.framework.TestCase;

public class TestRequiredSegmentRule extends TestCase {

	String schemaLocation = "276-A1.xsd";
	
	public void testRequiredRuleNoError() {
		
		CodeSourceHandler handler = CodeSourceHandler.getInstance();

		handler.importCodeSource("135", null, null, ".\\code_source\\135.txt");
		handler.importCodeSource("235", null, null, ".\\code_source\\235.txt");
		handler.importCodeSource("236", null, null, ".\\code_source\\236.txt");
		handler.importCodeSource("843", null, null, ".\\code_source\\843.txt");
		handler.importCodeSource("537", null, null, ".\\code_source\\537.txt");
		handler.importCodeSource("540", null, null, ".\\code_source\\540.txt");
		
		
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc235");
		ValuesEmulator.put(REF_Segment, "REF03", "678");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected", 0, errors.size());
	}
	
	public void testRequiredRuleNoError2() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc235");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected", 0, errors.size());
	}
	
	
	public void testRequiredRuleNoError3() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF03", "678");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected", 0, errors.size());
	}
	
	
	public void testRequiredError() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("Expected 1 segment error for required rule", 1, errors.size());
		HipaaError next = errors.iterator().next();
		assertEquals(next.getErrorCode(), HIPAAErrorCodes.ERROR_HIPAA_REQUIRED);
	}
	
	
}
