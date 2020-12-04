package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;

import junit.framework.TestCase;

import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestConditionalSegmentRule extends TestCase {

	String schemaLocation = "276-A1.xsd";
	
	public void testRequiredRuleNoError1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM110", "PI");
		ValuesEmulator.put(NM1_Segment, "NM111", "P2");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected for errors" +errors, 0, errors.size());
		
	}
	
	public void testRequiredRuleNoError2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}
	
	public void testRequiredRuleNoError3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM110", "PI");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals("No errors are expected" + errors, 0, errors.size());
	}

	
	

}
