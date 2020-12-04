package com.softwareag.estd.hipaa.parser;

import java.util.HashSet;

import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.app.b2b.server.ns.Namespace;
import com.wm.data.IData;
import com.wm.data.IDataUtil;
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSRecord;
import com.wm.util.Values;
import com.wm.util.coder.IDataXMLCoder;
import com.wm.util.coder.XMLCoder;

public class TestInboundParser extends TestCase{
	
	private String nodeFile276 = "node_276_ISDef.ndf";
	private String rootNode276 = "services:X12_276_A1";
	
	private String nodeFileT837Q3A2DT = "T837Q3A2DT.ndf";
	private String rootT837Q3A2DT = "services:T837Q3A2DT";
	
	private String nodeFiledocType_ns_Loop_2300 = "docType_ns_Loop_2300.ndf";
		
	private String nodeFile270 = "node_270_ISDef.ndf";
	private String rootNode270 = "services:X12_270";
	
	private String Parser_TestData = ".\\Parser_TestData\\";
	
    
    @Before
    public void setUp() throws Exception {
    	createRecord(nodeFile276);
    }

	@After
	public void tearDown() throws Exception {
	}


	@Test
	public final void testDeserialize_Basic() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
	
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		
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
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "InboundParserGoldData.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));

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
//		InboundParser parser = new InboundParser(messageReader, hipaaNode);
//		IData messageData = parser.deserialize(true);
//		
//		IDataXMLCoder coder = new IDataXMLCoder();
//		
//		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "WrongNM1Qualifier_Loop2100A_Gold.txt"));
//		assertTrue(IDataUtil.equals(messageData, expectedIData));
//
//	}
	
	@Test
	public final void testDeserialize_MissingMandatorySegment_BHT() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingMandatorySegment_BHT.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingMandatorySegment_BHT_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(errors.size(), 1);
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
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingTopLevelMandatoryLoop_2000A_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		boolean errorFound = false;
		for (HipaaError hipaaError : errors) {
			if (hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED)){
				if (hipaaError.getErrorMsg().equals("Missing Mandatory segment/Loop: ns:Loop_2000A")){
					errorFound = true;
					break;
				}
			}
		}
		assertTrue(errorFound);
	}
	
	@Test
	public final void testDeserialize_MissingMandatorySegment_MandatoryLoop_NM1_2100C() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingMandatorySegment_MandatoryLoop_NM1_2100C.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingMandatorySegment_MandatoryLoop_NM1_2100C_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		boolean errorFound = false;
		for (HipaaError hipaaError : errors) {
			if (hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED)){
				if (hipaaError.getErrorMsg().equals("Missing Mandatory segment/Loop: ns:NM1_ProviderName_2100C")){
					errorFound = true;
					break;
				}
			}
		}
		assertTrue(errorFound);
		assertEquals(1, errors.size());
	}
	
	@Test
	public final void testDeserialize_UnBoundedRepeat_Loop() throws Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "UnBoundedRepeat_Loop.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "UnBoundedRepeat_Loop_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
//		OutputStream os = new FileOutputStream(new File("c:\\UnBoundedRepeat_Loop_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment() throws Exception {
		
		createRecord(nodeFileT837Q3A2DT);
		createRecord(nodeFiledocType_ns_Loop_2300);
		
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootT837Q3A2DT);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
//		OutputStream os = new FileOutputStream(new File("c:\\HappyInstitutionalClaim_SubFieldQualifier_MissingLastOptionalSegment_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_MissingSESegment() throws Exception {
		
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingSESegment.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "MissingSESegment_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\MissingSESegment_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(1, errors.size());
	}
	
	@Test
	public final void testDeserialize_UnidentifiedData() throws Exception {
		
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "UnidentifiedData.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode276);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "UnidentifiedData_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\UnidentifiedData_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(3, errors.size());
	}
	
	@Test
	public final void testDeserialize_HappyCase270() throws Exception {
		
		createRecord(nodeFile270);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "HappyCase270.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "HappyCase270_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\HappyCase270_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	@Test
	public final void testDeserialize_HappyCase270_SegmentLoop() throws Exception {
		
		createRecord(nodeFile270);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "HappyCase270_SegmentLoop.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "HappyCase270_SegmentLoop_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\HappyCase270_SegmentLoop_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(0, errors.size());
	}
	
	
	@Test
	public final void testDeserialize_ParserErrorWithSegmentLineNumber() throws Exception {
		
		createRecord(nodeFile270);
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "ParserErrorWithSegmentLineNumber.txt");
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(message);
		HipaaNode hipaaNode = HipaaNode.getRootRecord(rootNode270);
		
		InboundParser parser = new InboundParser(messageReader, hipaaNode);
		IData messageData = parser.deserialize(true);
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "ParserErrorWithSegmentLineNumber_Gold.txt"));
		assertTrue(IDataUtil.equals(messageData, expectedIData));
		
//		OutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\ParserErrorWithSegmentLineNumber_Gold.txt"));
//		coder.encode(os, messageData);
		
		// get parser error
		HashSet<HipaaError> errors = parser.getErrors();
		assertEquals(4, errors.size());
		
		assertEquals(3, parser.getSegmentNumber("ns:HL_InformationSourceLevel_2000A"));
		
		int errorSegmentNumber = 0;
		for (HipaaError hipaaError : errors) {
			if (hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT)){
				errorSegmentNumber = hipaaError.getSegmentNumber();
			}
		}
		
		assertEquals(5, errorSegmentNumber);
	}

	public static void createRecord(String nodeFile) throws Exception {
		XMLCoder xmlCoder = new XMLCoder();
        Values values = xmlCoder.decodeFromBytes(HIPAAXMLUtils.readFromFile(nodeFile).getBytes());
        Values recVal = values.getValues("record");

		NSRecord rec = NSRecord.createRecord(Namespace.current(), recVal);
		Namespace.current().putNode(rec);
	}
	
	
}
