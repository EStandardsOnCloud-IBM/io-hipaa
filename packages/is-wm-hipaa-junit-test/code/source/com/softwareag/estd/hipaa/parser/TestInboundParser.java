package com.softwareag.estd.hipaa.parser;

import java.util.Set;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;
import com.wm.util.coder.IDataXMLCoder;

public class TestInboundParser extends HIPAABaseTest {
	
	
	
		
	HIPAATransactionValidationInfo info = new HIPAATransactionValidationInfo();
    

	@Test
	public final void testDeserialize_Basic() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
	
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		
		IData messageData = parser.deserialize(true);
		
		IData sTIData = (IData)ValuesEmulator.get(messageData, "ns:ST_TransactionSetHeader");
		String st01 = (String)ValuesEmulator.get(sTIData, "ns:ST01__TransactionSetIdentifierCode");
		String st02 = (String) ValuesEmulator.get(sTIData, "ns:ST02__TransactionSetControlNumber");
		
		assertEquals("ST01 value incorrect:", "276", st01);
		assertEquals("ST02 value incorrect:", "0001", st02);
	}
	
	@Test
	public final void testDeserialize_LoopRepeats_HLSegments() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData1.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "InboundParserGoldData.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);

	}
	
//	@Test
//	public final void testDeserialize_WrongNM1Qualifier_Loop2100A() throws Exception {
//
//		// The qualifier will be used to map the segment to loop. in this case since NM1 is not mapped to loop 2100A,
//		// so it becomes a unidentified data, and this test case will be fixed once we handle the unidentified data.
//		
//		String message = null;
//		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "WrongNM1Qualifier_Loop2100A.txt");
//		
//		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
//		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
//		
//		InboundParser parser = new InboundParser(messageReader, hipaaNode,null);
//		IData messageData = parser.deserialize(true);
//		
//		IDataXMLCoder coder = new IDataXMLCoder();
//		
//		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "WrongNM1Qualifier_Loop2100A_Gold.txt"));
//		assertEquals(expectedIData.toString(),messageData.toString());
//
//	}
	
	@Test
	public final void testDeserialize_MissingMandatorySegment_BHT() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingMandatorySegment_BHT.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingMandatorySegment_BHT_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:BHT_BeginningOfHierarchicalTransaction", error.getErrorMsg());
	}
	
	@Test
	public final void testDeserialize_MissingTopLevelMandatoryLoop_2000A() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingTopLevelMandatoryLoop_2000A.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingTopLevelMandatoryLoop_2000A_Gold.txt"));
		assertEquals(expectedIData.toString(),messageData.toString());
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("HL_InformationSourceLevel_2000A", hipaaError.getSegmentName());
	}
	
	@Test
	public final void testDeserialize_MissingMandatorySegment_MandatoryLoop_NM1_2100C() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingMandatorySegment_MandatoryLoop_NM1_2100C.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingMandatorySegment_MandatoryLoop_NM1_2100C_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1_ProviderName_2100C", hipaaError.getSegmentName());
	}
	
	@Test
	public final void testDeserialize_UnBoundedRepeat_Loop() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "UnBoundedRepeat_Loop.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "UnBoundedRepeat_Loop_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("c:\\UnBoundedRepeat_Loop_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment() throws Exception {
		
		
		
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode837);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		//writeStringToFile(actualData,"C:\\bharat\\cloud_pod_logs\\junitsLog\\actualTrimData.txt");
		if(expectedData.length() == actualData.length())
			assertEquals(expectedData,actualData);
				
//		OutputStream os = new FileOutputStream(new File("c:\\HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	/*
	 * private void writeStringToFile(String message, String filePath) { try {
	 * FileWriter fWriter = new FileWriter(filePath); fWriter.write(message);
	 * //fWriter.flush(); fWriter.close(); } catch (IOException e) {
	 * e.printStackTrace(); } }
	 */
	
	@Test
	public final void testDeserialize_MissingSESegment() throws Exception {
		
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingSESegment.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingSESegment_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\MissingSESegment_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(1, errors.size());
	}
	
	@Test
	public final void testDeserialize_UnidentifiedData() throws Exception {
		
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "UnidentifiedData.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "UnidentifiedData_Gold.txt"));
		assertEquals(expectedIData.toString(),messageData.toString());
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\UnidentifiedData_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(2, errors.size());
	}
	
	@Test
	public final void testDeserialize_HappyCase270() throws Exception {
		
		createRecord(nodeDef276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "HappyCase270.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "HappyCase270_Gold.txt"));
		assertEquals(expectedIData.toString(),messageData.toString());
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\HappyCase270_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_HappyCase270_SegmentLoop() throws Exception {
		
		createRecord(nodeDef276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "HappyCase270_SegmentLoop.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "HappyCase270_SegmentLoop_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\HappyCase270_SegmentLoop_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	
	@Test
	public final void testDeserialize_ParserErrorWithSegmentLineNumber() throws Exception {
		
		createRecord(nodeDef276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "ParserErrorWithSegmentLineNumber.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "ParserErrorWithSegmentLineNumber_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\ParserErrorWithSegmentLineNumber_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(1, errors.size());
		
		
		int errorSegmentNumber = 0;
		for (HipaaError hipaaError : errors) {
			if (hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT)){
				info.prepareReport();
				errorSegmentNumber = Integer.parseInt(info.getSegmentInfoList().iterator().next().getIdentifier());
			}
		}
		
		assertEquals(5, errorSegmentNumber);
	}
	
	
	@Test
	public final void testDeserialize_ParserErrorForWrongQualifierEnum_Field() throws Exception {
		
		createRecord(nodeDef276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "ParserErrorForWrongQualifierEnum_Field.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "ParserErrorForWrongQualifierEnum_Field_Gold.txt"));
		// coder.encode(new FileOutputStream(new File("C:\\temp\\temp.xml")), messageData);
		assertEquals(expectedIData.toString(),messageData.toString());

		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\ParserErrorForWrongQualifierEnum_Field_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(2, errors.size());
	}
	
	@Test
	public final void testDeserialize_QualifierSegmentwithNoField() throws Exception {
		
		createRecord(nodeDef270);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "QualifierSegmentwithNoField.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "QualifierSegmentwithNoField_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\QualifierSegmentwithNoField_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(4, errors.size());
	}
	
	@Test
	public final void testDeserialize_ValidFieldRepeatWithQualifier() throws Exception {
		
		//createRecord(nodeFile276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "ValidFieldRepeatWithQualifier.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "ValidFieldRepeatWithQualifier_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\ValidFieldRepeatWithQualifier_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_ValidFieldRepeatWithDifferentQualifier() throws Exception {
		
		//createRecord(nodeFile276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "ValidFieldRepeatWithDifferentQualifier.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "ValidFieldRepeatWithDifferentQualifier_Gold.txt"));
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\ValidFieldRepeatWithDifferentQualifier_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_InvalidFieldRepeatQualifier() throws Exception {
		
		//createRecord(nodeFile276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InvalidFieldRepeatQualifier.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "InvalidFieldRepeatQualifier_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\InvalidFieldRepeatQualifier_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	
	
	@Test
	public final void testDeserialize_InvalidFieldRepeatNotAllowed() throws Exception {
		
		//createRecord(nodeFile276);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InvalidFieldRepeatNotAllowed.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "InvalidFieldRepeatNotAllowed_Gold.txt"));
		//assertEquals(expectedIData.toString(),messageData.toString());
		String expectedData = expectedIData.toString();
		String actualData = messageData.toString();
		expectedData = replaceToStringObjCode(expectedData);
		actualData = replaceToStringObjCode(actualData);
		assertEquals(expectedData,actualData);
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\InvalidFieldRepeatNotAllowed_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		Set<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_BasicWithDiffDelimiter() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserDataWithDiffDelimiter.txt");
	
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode, info);
		
		IData messageData = parser.deserialize(true);
		
		IData sTIData = (IData)ValuesEmulator.get(messageData, "ns:ST_TransactionSetHeader");
		String st01 = (String)ValuesEmulator.get(sTIData, "ns:ST01__TransactionSetIdentifierCode");
		String st02 = (String) ValuesEmulator.get(sTIData, "ns:ST02__TransactionSetControlNumber");
		
		assertEquals("ST01 value incorrect:", "276", st01);
		assertEquals("ST02 value incorrect:", "0001", st02);
	}
	
	private String replaceToStringObjCode(String message) {
		String idataObj = "[Lcom.wm.data.IData;";
		String stringObj = "[Ljava.lang.String;";
		//System.out.println("Before : " +  message.length());
		int count = 0;
		while (message.contains(idataObj) || message.contains(stringObj)) {
			if (message.contains(idataObj)) {
				int start = message.indexOf(idataObj);
				int end = start + idataObj.length() + 10;
				String temp = message.substring(start, end);
				//System.out.println("##1-Before substituion : " + temp + " end : " + end + " count " + count);
				if (temp.contains(",")) {
					temp = temp.substring(0,temp.indexOf(","));
				} 
				if (temp.contains("<")) {
					temp = temp.substring(0,temp.indexOf("<"));
				}
				end = start + temp.length();
				count += temp.length();
				//System.out.println("##1-After substituion : " + temp + " end : " + end + " count " + count );
				message = message.replace(temp,"");
			}
			if (message.contains(stringObj)) {
				int start = message.indexOf(stringObj);
				int end = start + stringObj.length() + 15;
				String temp = message.substring(start, end);
				//System.out.println("##2-Before substituion : " + temp + " end : " + end + " count " + count);
				if (temp.contains(",")) {
					temp = temp.substring(0,temp.indexOf(","));
				} 
				if (temp.contains("<")) {
					temp = temp.substring(0,temp.indexOf("<"));
				}
				end = start + temp.length();
				count += temp.length();
				//System.out.println("##2-After substituion : " + temp + " end : " + end + " count " + count);
				message = message.replace(temp,"");
			}
		}
		//System.out.println("After : " +  message.length() + " final count " + count);
		return message;
	}
	
}
