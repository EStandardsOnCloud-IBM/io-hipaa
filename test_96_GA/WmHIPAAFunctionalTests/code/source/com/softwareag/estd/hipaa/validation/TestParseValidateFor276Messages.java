package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;


import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.parser.HipaaMessageReader;
import com.softwareag.estd.hipaa.parser.HipaaNode;
import com.softwareag.estd.hipaa.parser.InboundParser;
import com.softwareag.estd.hipaa.parser.TestInboundParser;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class TestParseValidateFor276Messages extends HIPAABaseTest{
	
	String schemaLocation = "276-A1.xsd";
	String hipaaFile = "5010_276x212-ex1.txt";
	String nodeDef = "node_276_ISDef.ndf";
	private String rootNode = "services:X12_276_A1";
	
	public void testParseValidateIncorrectDTP() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFile);
		
		TestInboundParser.createRecord(nodeDef);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		
		IData messageData = parser.deserialize(true);
		
	
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		System.out.println(errors);
		assertEquals(1, errors.size());
		proc.validate();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("475", error.getErrorFieldData());
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, error.getErrorCode());
		
	}

}
