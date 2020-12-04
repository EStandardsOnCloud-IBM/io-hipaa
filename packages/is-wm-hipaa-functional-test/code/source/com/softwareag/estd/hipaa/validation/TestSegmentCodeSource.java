package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;

import junit.framework.TestCase;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.CodeSourceHandler;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestSegmentCodeSource extends TestCase {

	String schemaLocation = "276-A1.xsd";
	
	static {
		CodeSourceHandler handler = CodeSourceHandler.getInstance();		
		handler.importCodeSource("135", null, null, ".\\code_source\\135.txt");
		handler.importCodeSource("235", null, null, ".\\code_source\\235.txt");
		handler.importCodeSource("236", null, null, ".\\code_source\\236.txt");
		handler.importCodeSource("843", null, null, ".\\code_source\\843.txt");
		handler.importCodeSource("537", null, null, ".\\code_source\\537.txt");
		handler.importCodeSource("540", null, null, ".\\code_source\\540.txt");
	}
	
	public void testValidCodeSource() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "AD");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc135");
		ValuesEmulator.put(hipaaData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}
	
	public void testInvalidCodeSource1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "AD");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "wrongabc135");
		ValuesEmulator.put(hipaaData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		
	}
	
	public void testInvalidCodeSource2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "wrongabc843");
		ValuesEmulator.put(hipaaData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		
	}
	
	public void testValidCodeSource2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc843");
		ValuesEmulator.put(hipaaData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}
	
	public void testValidCodeSource3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XV");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "abc540");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}
	
	public void testInValidCodeSource3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XV");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "wrongabc540");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		
	}
	
	public void testValidCodeSource4() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "PI");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "wrongabc540");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}
	
	public void testValidCodeSource5() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XX");
		ValuesEmulator.put(NM1_Segment, "NM109__ProviderIdentifier", "abc537");
		ValuesEmulator.put(hipaaData, "NM1_ProviderName_2100C", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}

	public void testInValidCodeSource4() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XX");
		ValuesEmulator.put(NM1_Segment, "NM109__ProviderIdentifier", "wrongabc537");
		ValuesEmulator.put(hipaaData, "NM1_ProviderName_2100C", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		
	}

	public void testValidCodeSource6() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "FI");
		ValuesEmulator.put(NM1_Segment, "NM109__ProviderIdentifier", "somevalue");
		ValuesEmulator.put(hipaaData, "NM1_ProviderName_2100C", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}

	public void testValidCodeSource7() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "AD");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc135");
		ValuesEmulator.put(hipaaData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}

	public void testValidCodeSource8() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc843");
		ValuesEmulator.put(hipaaData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}
	public void testInValidCodeSource5() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc135");
		ValuesEmulator.put(hipaaData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		
	}

}
