package com.softwareag.estd.hipaa.validation;

import java.io.File;
import java.util.HashSet;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.CodeSourceHandler;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

import junit.framework.TestCase;

public class TestCodeSource extends TestCase {
	String schemaLocation = "276-A1.xsd";
	
	static {
	
		System.out.println(new File(".").getAbsolutePath());
		CodeSourceHandler handler =  CodeSourceHandler.getInstance();		
		handler.importCodeSource( "135", null, null, ".\\code_source\\135.txt");
		handler.importCodeSource("235", null, null,".\\code_source\\235.txt");
		handler.importCodeSource("236", null, null, ".\\code_source\\236.txt");
		handler.importCodeSource("843", null, null, ".\\code_source\\843.txt");
	}
	
	public void testCodeSourceError() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc2351");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("Expected 1 segment error for required rule", 1, errors.size());
		HipaaError next = errors.iterator().next();
		assertEquals(next.getErrorCode(), HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE);
	}
	
	public void testCodeSourceSuccess1() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc235");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}
	
	
	public void testCodeSourceSuccess2() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc236");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}
	

	public void testCodeSourceSuccess3() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "BLT");
		ValuesEmulator.put(REF_Segment, "REF02__BillTypeIdentifier", "abc236");
		ValuesEmulator.put(hipaaData, "REF_InstitutionalBillTypeIdentification_2200E", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}
	
	public void testCodeSourceSuccess4() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "BLT");
		ValuesEmulator.put(REF_Segment, "REF02__BillTypeIdentifier", "def235");
		ValuesEmulator.put(hipaaData, "REF_InstitutionalBillTypeIdentification_2200E", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}
	
	public void testCodeSourceError2() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "BLT");
		ValuesEmulator.put(REF_Segment, "REF02__BillTypeIdentifier", "wrongabc236");
		ValuesEmulator.put(hipaaData, "REF_InstitutionalBillTypeIdentification_2200E", REF_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("Expected 1 segment error for required rule", 1, errors.size());
		HipaaError next = errors.iterator().next();
		assertEquals(next.getErrorCode(), HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE);
	}

}
