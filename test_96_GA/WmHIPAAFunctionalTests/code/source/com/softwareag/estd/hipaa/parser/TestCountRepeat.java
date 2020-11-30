package com.softwareag.estd.hipaa.parser;

import java.util.HashSet;

import junit.framework.TestCase;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class TestCountRepeat extends TestCase {
	
	private String rootNode = "services:X12_276_A1";
	String schemaLocation = "276-A1.xsd";
	
	public void testValidMaxOccurs() throws Exception {
			TestInboundParser.createRecord("node_276_ISDef.ndf");
			String message = HIPAAXMLUtils.readFromFile("ValidHB5010-276.TXT");
//			String message = HIPAAXMLUtils.readFromFile("hipaaMessage.txt");
			
			HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
			HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode);
			
			InboundParser parser = new InboundParser(messageReader, hipaaNode);
			IData messageData = parser.deserialize(true);
			
			HipaaValidationProcessor processor = new HipaaValidationProcessor(messageData, schemaLocation);
			processor.validate();
			HashSet<HipaaError> errors = processor.getErrors();
			System.out.println(errors);
	}

}
