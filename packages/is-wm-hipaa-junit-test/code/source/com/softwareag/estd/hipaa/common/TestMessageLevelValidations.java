package com.softwareag.estd.hipaa.common;

import java.util.List;
import java.util.Set;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;



public class TestMessageLevelValidations extends HIPAABaseTest{

	@Test
	public void testValidate_997_MissingSE() throws Exception {
		String hipaaFile = Parser_TestData + "5010_276_212-ex1_SE_Missing_Error.dat";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String expectedMessage = "ST*997*0001~AK1*HR*123456*005010X212~AK2*276*0001*005010X212~AK3*SE*36**3~AK5*R*5*2~AK9*R*1*1*0~SE*7*0001~";
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals(expectedMessage, faSegments);
	}
	
	
	@Test
	public void testValidate_SegmentCountMismatch_validmessage() throws Exception {
		String hipaaFile = MessageLevelValidations + "SegmentCountMismatch_valid.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String expectedMessage = "ST*997*0001~"
				+ "AK1*HR*123456*005010X212~"
				+ "AK2*276*0001*005010X212~"
				+ "AK5*A~"
				+ "AK9*A*1*1*1~"
				+ "SE*6*0001~";
		String actualMessage = message997[0].substring(message997[0].indexOf("ST"),message997[0].indexOf("GE"));
		assertEquals(expectedMessage,actualMessage);
		
	}
	
	@Test
	public void testSegmentErrorLevel() throws Exception {
		String hipaaFile = MessageLevelValidations + "SegmentMandatoryErrorAddedToTxnErrors.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String ak5SegmentStart = message997[0].substring(message997[0].indexOf("AK5"));
		String ak5Segment =ak5SegmentStart.substring(0,ak5SegmentStart.indexOf('~')); 
				
		assertFalse(ak5Segment.contains("*4"));
		String expectedMessage = "ST*997*0001~AK1*HR*123456*005010X212~AK2*276*0001*005010X212~AK3*HL*3*2000A*8~AK4*4**7*1~AK3*HL*5*2000B*3~AK5*R*5~AK9*R*1*1*0~SE*9*0001~";
		
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals(expectedMessage, faSegments);
	}
	
	@Test
	public void testValidate_SegmentCountMismatch_invalidmessage() throws Exception {
		String hipaaFile = MessageLevelValidations + "SegmentCountMismatch_invalid.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String expectedmsg = "ST*997*0001~AK1*HR*123456*005010X212~AK2*276*0001*005010X212~AK5*R*4~AK9*R*1*1*0~SE*6*0001~";
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals(expectedmsg, faSegments);
	}
	
	@Test
	public void testValidate_CtrlNumberMismatch_invalidmessage() throws Exception {
		String hipaaFile = MessageLevelValidations + "ControlNumberMismatch_invalid.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String expected = "ST*997*0001~AK1*HR*123456*005010X212~AK2*276*0001*005010X212~AK5*R*3~AK9*R*1*1*0~SE*6*0001~";
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals(expected, faSegments);
	}
	
	@Test
	//TODO To add ack assertion
	public void testInvalidGS01() throws Exception{
		String hipaaFile = MessageLevelValidations + "TestIncorrectGS01.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult()); 
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
	
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*ER*123456*005010X212~AK9*R*1*1*0*1~SE*4*0001~", faSegments);
	}
	
	@Test
	public void testInvalidGS01_otherValidators() throws Exception{
		String hipaaFile = MessageLevelValidations + "TestIncorrectGS01_othervalidations.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] faMsg = ValuesEmulator.getStringArray(validateOutput,"997"); 
		// System.out.println(faMsg[0]);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult()); 
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(message997[0]);
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*2*123456*005010X212~AK9*R*1*1*0*1*1~SE*4*0001~", faSegments);
	}
	
	@Test
	public void testInvalidGS02_GS03() throws Exception{
		String hipaaFile = MessageLevelValidations + "TestIncorrectGS02_03.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456*005010X212~AK9*R*1*1*0*1*1~SE*4*0001~", faSegments);
	}
	
	@Test
	public void testInvalidGS04_GS05() throws Exception{
		String hipaaFile = MessageLevelValidations + "TestIncorrectGS04_05.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456*005010X212~AK9*R*1*1*0*1*1~SE*4*0001~", faSegments);
	}
	
	@Test
	public void testInvalidGS06_07() throws Exception{
		String hipaaFile = MessageLevelValidations + "TestIncorrectGS06_07.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456678905*005010X212~AK9*R*1*1*0*6*1*4~SE*4*0001~", faSegments);
	}
	
	
	
	@Test
	public void testGrpTxnCombination() throws Exception{
		String hipaaFile = MessageLevelValidations+"TestMismatchGrpTxn.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String expectedxml =
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"1\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"1\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"1\" Version=\"005010X212\" ControlNumber=\"0001\"><Error><ErrorCode>ERROR_TXN_SET_NOT_SUPPORTED</ErrorCode><ErrorMessage>The Group Identifier Code does not correspond to the Transaction Set Identifier Code</ErrorMessage><FieldData>276</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>ST</SegmentName><Position>1</Position><Severity>Error</Severity></Error><ValidationResult>Failed</ValidationResult></Transaction></Group></Interchange></HIPAAMessageValidationInfo>";
		assertEquals(expectedxml, xmlReport);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String expectedmsg = "ST*997*0001~AK1*HB*123456*005010X212~AK2*276*0001*005010X212~AK5*R*1~AK9*R*1*1*0~SE*6*0001~";
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals(expectedmsg, faSegments);
	}
	
	
	@Test
	//NO 997 
	public void testMissing_GS() throws Exception{
		String hipaaFile = MessageLevelValidations+"Missing-GS.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String expectedxml =
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"1\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><Error><ErrorCode>ERROR_NUMBER_INCLUDED_GROUPS</ErrorCode><ErrorMessage>The number of groups does not match with the number of included groups in IEA segment</ErrorMessage><Data>IEA*1*000031033~</Data><FieldData>1</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>IEA</SegmentName><Position>01</Position><Severity>Error</Severity></Error><ValidationResult>Failed</ValidationResult></Interchange></HIPAAMessageValidationInfo>";
		assertEquals(expectedxml, xmlReport);
	}
	
	
	@Test
	public void testMissing_GE() throws Exception{
		String hipaaFile = MessageLevelValidations+"Missing_GE.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(message997[0]);
		String faSegments = message997[0].substring(message997[0].indexOf("ST*"),message997[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456*005010X212~AK9*R*0*1*0*3~SE*4*0001~", faSegments);
	}
	
	@Test
	//AK5 Errorcode matching with Xengine
	public void testTxnSetNotSupported() throws Exception{
		String hipaaFile = MessageLevelValidations+"TxnSetNotSupported.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*BE*123456*005010X218~AK2*834*0001*005010X218~AK5*R*1~AK9*R*1*1*0~SE*6*0001~", faSegments);
		
	}
	
	@Test
	//Check AK5
	//Group ID does not match to the corresponding Txn
	public void testGrpNotSupported() throws Exception{
		String hipaaFile = MessageLevelValidations+"GroupNotSupported.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456*005010X220A1~AK2*834*0001*005010X220A1~AK5*R*1~AK9*R*1*1*0~SE*6*0001~", faSegments);
	}
	
	
	
	@Test
	public void testTxnSetIdentifierMissing() throws Exception{
		String hipaaFile = MessageLevelValidations+"MissingTxnSetIdentifier.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*RA*123456*005010X218~AK2**0001*005010X218~AK5*R*6~AK9*R*1*1*0~SE*6*0001~", faSegments);
	}
		
	@Test

	public void testDataElementError_NonLoopSegment() throws Exception
	{
		String hipaaFile = MessageLevelValidations+"DataElementError.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456*005010X212~AK2*276*0001*005010X212~AK3*BHT*2**8~AK4*04*373*4*asdfgh~AK4*04*373*8*asdfgh~AK5*R*5~AK9*R*1*1*0~SE*9*0001~", faSegments);
	}
	
	
	@Test

	public void testDataElementError_LoopSegment() throws Exception
	{
		//TODO check with xengine (Nm101 as ER)
		String hipaaFile = MessageLevelValidations+"DataElementErrorInSegmentWithLoop.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Passed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456*005010X212~AK2*276*0001*005010X212~AK3*NM1*4*2100A*8~AK4*02*1065*7*3~AK5*R*5~AK9*A*1*1*1~SE*8*0001~", faSegments);
	}
	
	
	
	@Test
	public void testGrpCtrlNumberMisMatch() throws Exception
	{
		String hipaaFile = MessageLevelValidations+"GroupControlNumberMisMatch.txt";		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456*005010X212~AK9*R*1*1*0*4~SE*4*0001~", faSegments);
	}
	
	@Test
	//Behavior different from xengine, no 997 in xengine
	public void testGrpCtrlNumberInvalid() throws Exception
	{
		String hipaaFile = MessageLevelValidations+"GroupControlNumberinvalid.txt";		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HR*123456asdfgh*005010X212~AK9*R*1*1*0*6*6*1*1*1~SE*4*0001~", faSegments);
	}
	
	@Test
	public void testGrp_txnsetincluded_mismatch() throws Exception
	{
		String hipaaFile = MessageLevelValidations+"Group_TxnSetIncludedMismatch";		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HS*123456*005010X279A1~AK9*R*5*1*0*5~SE*4*0001~", faSegments);
		
	}
	
	@Test
	//TODO add ack assertion
	public void testMissingMandatorySegment() throws Exception
	{
		String hipaaFile = MessageLevelValidations+"MissingMandatorySegment";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo hipaaGroupValidationInfo = hipaaInterchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo hipaaTransactionValidationInfo = hipaaGroupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentvalidationinfo = hipaaTransactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentvalidationinfo.size());
		Set<HipaaError> errors = segmentvalidationinfo.iterator().next().getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A", hipaaError.getSegmentName());
	}
	
	@Test
	public void testComponenetError_LoopSegment() throws Exception
	{
		//TODO xsdinfo is null, data element identifier is null
		String hipaaFile = MessageLevelValidations+"ComponentElementerror";		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		 System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		List<HIPAASegmentValidationInfo> segmentvalidationinfo = validationInfo.getInterchangeInfoList().iterator().next().getGroupInfoList().iterator().next().getTransactionInfoList().iterator().next().getSegmentInfoList();
		for (HIPAASegmentValidationInfo hipaaSegmentValidationInfo : segmentvalidationinfo) {
			if(hipaaSegmentValidationInfo.getIdentifier().equals("16"))
			{
				HIPAADataElementValidationInfo deValidationInfo1 = hipaaSegmentValidationInfo.getDataElementInfoList().iterator().next();
				assertEquals("02",deValidationInfo1.getIdentifier());
			}
			if(hipaaSegmentValidationInfo.getIdentifier().equals("6"))
			{
				HIPAADataElementValidationInfo deValidationInfo2 = hipaaSegmentValidationInfo.getDataElementInfoList().iterator().next();
				// Modified, earlier "if" field Idata use to report instead of "then" Idata.
				assertEquals("",deValidationInfo2.getErrors().iterator().next().getErrorFieldData());
			}
		}		
	}
	
	@Test
	public void testloopMaxOccurs() throws Exception{
		String hipaaFile = MessageLevelValidations+"LoopMaxOccurs.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String expectedXmlReport =
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"2\" NumberOfNormalErrors=\"2\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"2\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"2\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"2\" Version=\"005010X212\" ControlNumber=\"0001\"><Error><ErrorCode>ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH</ErrorCode><ErrorMessage>Number of segments specified in SE01 38 does not match actual count 39</ErrorMessage><FieldData>38</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>SE</SegmentName><Position>1</Position><Severity>Error</Severity></Error><ValidationResult>Failed</ValidationResult><Segment SegmentErrors=\"1\" Identifer=\"25\"><Error><ErrorCode>ERROR_HIPAA_MAX_COUNT_EXCEEDED</ErrorCode><ErrorMessage>This segment has a maximum use of limit 2</ErrorMessage><SNIPLevel>2</SNIPLevel><SegmentName>Loop_2100C%%NM1_ProviderName_2100C</SegmentName><Position>26</Position><Severity>Error</Severity></Error></Segment></Transaction></Group></Interchange></HIPAAMessageValidationInfo>";
		assertEquals(expectedXmlReport, xmlReport);
		//Commenting the below assertion for now
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo hipaaGroupValidationInfo = hipaaInterchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo hipaaTransactionValidationInfo = hipaaGroupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentvalidationinfo = hipaaTransactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentvalidationinfo.size());
		Set<HipaaError> errors = segmentvalidationinfo.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals("26", hipaaError.getPosition());
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED, hipaaError.getErrorCode());
		assertEquals("Loop_2100C%%NM1_ProviderName_2100C", hipaaError.getSegmentName());
	}
	
	@Test
	public void testSTControlNumberMismatch() throws Exception{
		String hipaaFile = MessageLevelValidations+"STControlNumberMistmatch";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String expectedXmlReport =
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"1\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"1\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"1\" Version=\"005010X212\" ControlNumber=\"0000\"><Error><ErrorCode>ERROR_TXN_SET_CONTROLNUMBER_MISMATCH</ErrorCode><ErrorMessage>Transaction Set Control Number in the header [0000] and trailer [9999] do not match for the Transaction 277.</ErrorMessage><FieldData>0000</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>ST</SegmentName><Position>2</Position><Severity>Error</Severity></Error><ValidationResult>Failed</ValidationResult></Transaction></Group></Interchange></HIPAAMessageValidationInfo>";
		assertEquals(expectedXmlReport, xmlReport);
	}
	@Test
	public void testHL_invalidParent() throws Exception
	{
		String hipaaFile = MessageLevelValidations+"WrongHL02.txt";		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo =
		        validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo hipaaGroupValidationInfo =
		        hipaaInterchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo hipaaTransactionValidationInfo =
		        hipaaGroupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentvalidationinfo = hipaaTransactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentvalidationinfo.size());
		Set<HipaaError> errors = segmentvalidationinfo.get(0).getDataElementInfoList().get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_HL_PARENT, error.getErrorCode());
		assertEquals("HL segment with Hierarchical ID Number 3 does not have a valid Hierarchical Parent ID Number.",
		        error.getErrorMsg());
	}
	
	@Test
	public void testHL_invalidParentHierarchicalChildCode() throws Exception {
		String hipaaFile = MessageLevelValidations + "WrongHL03.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo =
		        validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo hipaaGroupValidationInfo =
		        hipaaInterchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo hipaaTransactionValidationInfo =
		        hipaaGroupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentvalidationinfo = hipaaTransactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentvalidationinfo.size());
		Set<HipaaError> errors = segmentvalidationinfo.get(1).getDataElementInfoList().get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_HL_PARENT_CHILD_CODE, error.getErrorCode());
		assertEquals(
		        "A child segment cannot be added to the parent HL segment with Hierarchical ID Number 2 and Hierarchical Child Code 0.",
		        error.getErrorMsg());
	}

	@Test
	public void testSENumberOfSegmentsMismatch() throws Exception{
		String hipaaFile = MessageLevelValidations+" SENumberOfSegmentsMismatch";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String expectedXmlReport =
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"1\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"1\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"1\" Version=\"005010X212\" ControlNumber=\"0000\"><Error><ErrorCode>ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH</ErrorCode><ErrorMessage>Number of segments specified in SE01 4 does not match actual count 39</ErrorMessage><FieldData>4</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>SE</SegmentName><Position>1</Position><Severity>Error</Severity></Error><ValidationResult>Failed</ValidationResult></Transaction></Group></Interchange></HIPAAMessageValidationInfo>";
		assertEquals(expectedXmlReport, xmlReport);
	}
	

	@Test
	public void testSTWrongST01() throws Exception{
		String hipaaFile = MessageLevelValidations+"STWrongST01";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String expectedXmlReport =
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"1\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"1\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"1\" Version=\"005010X212\" ControlNumber=\"0000\"><Error><ErrorCode>ERROR_TXN_SET_NOT_SUPPORTED</ErrorCode><ErrorMessage>The module does not support theTransaction [abc] belonging to the Group [HN].</ErrorMessage><FieldData>abc</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>ST</SegmentName><Position>1</Position><Severity>Error</Severity></Error><ValidationResult>Failed</ValidationResult></Transaction></Group></Interchange></HIPAAMessageValidationInfo>";
		assertEquals(expectedXmlReport, xmlReport);
	}

	@Test
	public void testSTEmptyST01() throws Exception{
		String hipaaFile = MessageLevelValidations+"STEmptyST01";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		String expectedXmlReport =
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"1\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"1\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"1\" Version=\"005010X212\" ControlNumber=\"0000\"><Error><ErrorCode>ERROR_TXN_SET_IDENTIFIER_NOTFOUND</ErrorCode><ErrorMessage>Transaction Set Identifier ST01 is mandatory.</ErrorMessage><FieldData></FieldData><SNIPLevel>1</SNIPLevel><SegmentName>ST</SegmentName><Position>1</Position><Severity>Error</Severity></Error><ValidationResult>Failed</ValidationResult></Transaction></Group></Interchange></HIPAAMessageValidationInfo>";
		assertEquals(expectedXmlReport, xmlReport);
	}

	public void testSampleMessage() throws Exception
	{
		String hipaaFile =	MessageLevelValidations+"LoopMaxOccurs.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);	
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out
		        .println("\n----------------------------Printing Sample message------------------------------------------\n");
		System.out.println(xmlReport);
		String[] fa = (String[])ValuesEmulator.get(validateOutput, "997");
		System.out.println("\n---------TestMessageLevelValidations.testSampleMessage()-----------\n");
		System.out.println(fa[0]);
		String[] ta1 = (String[])ValuesEmulator.get(validateOutput, "TA1");
		System.out.println(ta1[0]);
	}
	
	
}
