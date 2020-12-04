package com.softwareag.estd.hipaa.validation.validate270;

import java.util.HashSet;


import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.parser.HipaaMessageReader;
import com.softwareag.estd.hipaa.parser.HipaaNode;
import com.softwareag.estd.hipaa.parser.InboundParser;
import com.softwareag.estd.hipaa.parser.TestInboundParser;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class TestValidate270Cases extends HIPAABaseTest {

	String schemaLocation = "270-B1A1.xsd";
	String hipaaFileCorrectData = ".\\com\\softwareag\\estd\\hipaa\\validation\\validate270\\5010_270x279-ex1.txt";
	String hipaaFileRequiredFail = ".\\com\\softwareag\\estd\\hipaa\\validation\\validate270\\5010_270x279-RequiredFail.txt";
	String hipaaFileCondityionalFail = ".\\com\\softwareag\\estd\\hipaa\\validation\\validate270\\5010_270x279-ex1-ConditionalFail.txt";
	String hipaaFileStRequiredFail = ".\\com\\softwareag\\estd\\hipaa\\validation\\validate270\\5010_270x279-ex1-SituationalRequiredFail.txt";
	String hipaaFileStFixedValue = ".\\com\\softwareag\\estd\\hipaa\\validation\\validate270\\5010_270x279-ex1-SituationalFixedValue.txt";
	String hipaaFileStFixedRequiredValue = ".\\com\\softwareag\\estd\\hipaa\\validation\\validate270\\5010_270x279-ex1-STFixedRequiredValue.txt";
	
	String nodeDef = ".\\com\\softwareag\\estd\\hipaa\\validation\\validate270\\node_270DT.ndf";
	private String rootNode = "HIPAASchema.X12.V5010.HR.Eligibility:T270DT";

	public void testParseValidateCorrectData() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFileCorrectData);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);

		HipaaNode hipaaNode = init();
		InboundParser parser = new InboundParser(messageReader, hipaaNode);

		IData messageData = parser.deserialize(true);
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		assertEquals(0, errors.size());
		
	}
	
	public void testParseValidatePaired() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFileRequiredFail);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);

		HipaaNode hipaaNode = init();
		InboundParser parser = new InboundParser(messageReader, hipaaNode);

		IData messageData = parser.deserialize(true);
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, error.getErrorCode());
		
	}
	
	public void testParseValidateconditional() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFileCondityionalFail);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);

		HipaaNode hipaaNode = init();
		InboundParser parser = new InboundParser(messageReader, hipaaNode);

		IData messageData = parser.deserialize(true);
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL, error.getErrorCode());
		
	}
	
	public void testParseValidateSituationalRequired() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFileStRequiredFail);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);

		HipaaNode hipaaNode = init();
		InboundParser parser = new InboundParser(messageReader, hipaaNode);

		IData messageData = parser.deserialize(true);
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		
	}
	
	public void testParseValidateSituationalFixedValue() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFileStFixedValue);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);

		HipaaNode hipaaNode = init();

		InboundParser parser = new InboundParser(messageReader, hipaaNode);

		IData messageData = parser.deserialize(true);
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error.getErrorCode());
		
	}

	private HipaaNode init() throws Exception {
		TestInboundParser.createRecord(nodeDef);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode);
		return hipaaNode;
	}
	
	public void testParseValidateSituationalFixedValueAndRequired() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaFileStFixedRequiredValue);
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);

		HipaaNode hipaaNode = init();
		InboundParser parser = new InboundParser(messageReader, hipaaNode);

		IData messageData = parser.deserialize(true);
		HipaaValidationProcessor proc = new HipaaValidationProcessor(messageData, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		assertEquals(2, errors.size());
		
	}

}
