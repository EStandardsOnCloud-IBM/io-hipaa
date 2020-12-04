package com.softwareag.estd.hipaa.validation;

import java.io.IOException;
import java.util.HashSet;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.parser.HipaaMessageReader;
import com.softwareag.estd.hipaa.parser.HipaaNode;
import com.softwareag.estd.hipaa.parser.InboundParser;
import com.softwareag.estd.hipaa.parser.TestInboundParser;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

import junit.framework.TestCase;

public class TestParseValidate extends TestCase{
	
	String schemaLocation = "276-A1.xsd";
	String hipaaFile = "HB5010-276.TXT";
	String nodeDef = "node_276_ISDef.ndf";
	private String rootNode = "services:X12_276_A1";
	
	public void testParseValidate() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFile);
		
		TestInboundParser.createRecord(nodeDef);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		
		IData messageData = parser.deserialize(true);
		
		IData sTIData = (IData)ValuesEmulator.get(messageData, "ns:ST_TransactionSetHeader");
		String st01 = (String)ValuesEmulator.get(sTIData, "ns:ST01__TransactionSetIdentifierCode");
		String st02 = (String) ValuesEmulator.get(sTIData, "ns:ST02__TransactionSetControlNumber");
		
		assertEquals("ST01 value incorrect:", "276", st01);
	
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		System.out.println(errors);
	}

}
