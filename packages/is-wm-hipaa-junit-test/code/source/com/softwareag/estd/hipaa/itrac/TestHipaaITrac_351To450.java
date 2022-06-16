package com.softwareag.estd.hipaa.itrac;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.mocks.HipaaConfigMock;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestHipaaITrac_351To450 extends HIPAABaseTest {

	String itracWMH372 = "./com/softwareag/estd/hipaa/itrac/itracWMH372.txt";
	String itracWMH372_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH372_1.txt";
	String itracWMH385 = "./com/softwareag/estd/hipaa/itrac/itracWMH385.txt";
	String itracWMH385_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_1.txt";
	String itracWMH385_2 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_2.txt";
	String itracWMH385_3 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_3.txt";
	String itracWMH385_4 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_4_MultipleGroup_Mixed_CRLF.txt";
	String itracWMH385_5 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_5_MultipleGroup_MultipleISA_Mixed_CRLF.txt";
	String itracWMH385_6 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_6_MultipleISA_Mixed_CRLF.txt";
	String itracWMH385_7 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_7_MultipleGroup_MultipleISA_Mixed_CRLF_WithErrors.txt";
	String itracWMH385_8 = "./com/softwareag/estd/hipaa/itrac/itracWMH385_8_ISA_ST_GS_In_DataField.txt";
	String itracWMH394_270 = "./com/softwareag/estd/hipaa/itrac/itracWMH394_270.txt";
	String itracWMH394_837 = "./com/softwareag/estd/hipaa/itrac/itracWMH394_837.txt";
	String itracWMH397_valid_ST0203 = "./com/softwareag/estd/hipaa/itrac/itracWMH397_CustomerData1_20190820_150441449_837_111111149.DEID.txt";
	String itracWMH397_AK904_AllAccepted = "./com/softwareag/estd/hipaa/itrac/itracWMH397_AK904_AllAccepted.txt";
	String itracWMH397_AK904_partiallyAccepted = "./com/softwareag/estd/hipaa/itrac/itracWMH397_AK904_partiallyAccepted.txt";
	String itracWMH397_AK904_allRejected = "./com/softwareag/estd/hipaa/itrac/itracWMH397_AK904_allRejected.txt";
	String itracWMH397_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH397_1.txt";
	String itracWMH397_2 = "./com/softwareag/estd/hipaa/itrac/itracWMH397_2.txt";
	String itracWMH397_3 = "./com/softwareag/estd/hipaa/itrac/itracWMH397_3.txt";
	String itracWMH397_4 = "./com/softwareag/estd/hipaa/itrac/itracWMH397_4.txt";
	String itracWMH397_5 = "./com/softwareag/estd/hipaa/itrac/itracWMH397_5.txt";
	String itracWMH397_6 = "./com/softwareag/estd/hipaa/itrac/itracWMH397_6.txt";
	
	
	String itracWMH428 = "./com/softwareag/estd/hipaa/itrac/itracWMH428.txt";
	String itracWMH429_2 = "./com/softwareag/estd/hipaa/itrac/itracWMH429_2.txt";
	String itracWMH429_3 = "./com/softwareag/estd/hipaa/itrac/itracWMH429_3.txt";
	String itracWMH429_6 = "./com/softwareag/estd/hipaa/itrac/itracWMH429_6.txt";	
	String itracWMH429_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH429_1.txt";	
	String itracWMH429_5 = "./com/softwareag/estd/hipaa/itrac/itracWMH429_5.txt";	
	String itracWMH430 = "./com/softwareag/estd/hipaa/itrac/itracWMH430.txt";	
	
	String itracWMH443_item1 = "./com/softwareag/estd/hipaa/itrac/20191211_160309555_837_111111308.DEID.X12";
	String itracWMH443_item2 = "./com/softwareag/estd/hipaa/itrac/20190930_073238553_837_111111347.DEID.X12";
	String itracWMH443_item3 = "./com/softwareag/estd/hipaa/itrac/20191114_075542873_837_111111308.DEID.X12";
	String itracWMH443_item5 = "./com/softwareag/estd/hipaa/itrac/20191204_121002876_837_111111308.DEID.X12";
	String itracWMH443_item6 = "./com/softwareag/estd/hipaa/itrac/20191209_123827173_837_111111490.DEID.X12";
	String itracWMH443_item7 = "./com/softwareag/estd/hipaa/itrac/20191209_142142465_837_111111308.DEID.X12";
	String itracWMH443_item11 = "./com/softwareag/estd/hipaa/itrac/20191211_140249997_837_111111308.DEID.X12";
	String itracWMH443_item6_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH443_6.dat";

	String itracWMH443_item7_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH443_7_1.dat";
	String itracWMH443_item7_2 = "./com/softwareag/estd/hipaa/itrac/itracWMH443_7_2.dat";
	String itracWMH443_item7_3 = "./com/softwareag/estd/hipaa/itrac/itracWMH443_7_3.dat";
	String itracWMH443_item7_4 = "./com/softwareag/estd/hipaa/itrac/itracWMH443_7_4.dat";

	String itracWMH445 = "./com/softwareag/estd/hipaa/itrac/20200203_103227909_837_111111120.DEID.X12";
	
	
	// Segment Identifier NULL.
	public void testWMH372() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH372);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		
		assertNotNull(segmentValidationInfo.getIdentifier());
	}

	// NPE related test case
	public void testWMH372_1_NoNPE() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH372_1);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
	}
	
	// GS parser error - Accepted message
	public void testWMH385() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385);
		// N403 validation added in fix18
		assertEquals(125, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}
	
	// GS parser error - Rejected message 1
	public void testWMH385_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_1);
		// N403 validation added in fix18
		assertEquals(125, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}
	
	// GS parser error - Rejected message 2
	public void testWMH385_2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_2);
		// N403 validation added in fix18
		assertEquals(16, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}
	
	// GS parser error - Rejected message 3
	public void testWMH385_3() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_3);
		// N403 validation added in fix18
		assertEquals(13, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}
	
	// GS parser error - Multiple Groups Mixed CRLF
	public void testWMH385_4() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_4);
		// N403 validation added in fix18
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}
	
	// GS parser error - Multiple Groups Multiple ISA mixed CRLF
	public void testWMH385_5() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_5);
		// N403 validation added in fix18
		assertEquals(4, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}
	
	// GS parser error - Multiple ISAs with Mixed CRLF
	public void testWMH385_6() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_6);
		// N403 validation added in fix18
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}
	
	// GS parser error - Multiple Groups Multiple ISA mixed CRLF Error in Each Group
	public void testWMH385_7() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_7);
		// Updated error count for N403 validation added in fix18
		assertEquals(9, validationInfo.getTotalNumberOfErrors());
		Iterator<HIPAAInterchangeValidationInfo> interchangeValidationInfoItrtr =  validationInfo.getInterchangeInfoList().iterator();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeValidationInfoItrtr.next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(0, errors.size());
		// N403 validation added in fix18
		assertEquals(5, interchangeValidationInfo.getNoOfInterchangeErrors());
	}
	
	// ISA, GS and ST parser error - ISA, GS and ST present in data field
	public void testWMH385_8() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH385_8);
		// N403 validation added in fix18
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); 
	}
	
	// Validating 999 and 997 for data element delimeter with CX data file for 270
	public void testWMH394_270() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH394_270),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST|"),fa[0].indexOf("GE|"));
		assertEquals("ST|997|0001~AK1|HS|141185765|005010X279A1~AK2|270|141185765|005010X279A1~AK3|NM1|6|2100B|8~AK4|09|67|I12|1821017880~AK5|R|5~AK9|R|1|1|0~SE|8|0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST|"),ia[0].indexOf("GE|"));
		assertEquals("ST|999|0001|005010X231A1~AK1|HS|141185765|005010X279A1~AK2|270|141185765|005010X279A1~IK3|NM1|6|2100|8~CTX|TRN02>12345~IK4|9|67|I12|1821017880~IK5|R|I5~AK9|R|1|1|0~SE|9|0001~", iaSegments);
	
	
	}
	
	// Validating 999 and 997 for data element delimeter  with CX data file for 837
	public void testWMH394_837() throws Exception {
		//HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH394_837);
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH394_837),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST|"),fa[0].indexOf("GE|"));
		// Updated for N403 validation added in fix18
		assertEquals("ST|997|0001~AK1|HC|201908141|005010X222A1~AK2|837|0001|005010X222A1~AK3|PRV|7|2000A|8~AK4|03|127|I12|193200000X~AK3|NM1|8|2010AA|8~AK4|09|67|I12|1558337899~AK3|N4|10|2010AA|8~AK4|02|156|I12|PA~AK4|03|116|I12|17111~AK3|N4|16|2010BA|8~AK4|02|156|I12|PA~AK3|N4|20|2010BB|8~AK4|02|156|I12|PA~AK3|NM1|24|2310A|8~AK4|09|67|I12|1689936189~AK3|NM1|25|2310B|8~AK4|09|67|I12|1689644965~AK3|PRV|26|2310B|8~AK4|03|127|I12|2086S0120X~AK3|SV1|28|2400|8~AK4|02||I12|99212~AK5|R|5~AK9|R|1|1|0~SE|25|0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST|"),ia[0].indexOf("GE|"));
		// Updated for N403 validation added in fix18
		assertEquals("ST|999|0001|005010X231A1~AK1|HC|201908141|005010X222A1~AK2|837|0001|005010X222A1~IK3|PRV|7|2000|8~IK4|3|127|I12|193200000X~IK3|NM1|8|2010|8~IK4|9|67|I12|1558337899~IK3|N4|10|2010|8~IK4|2|156|I12|PA~IK4|3|116|I12|17111~IK3|N4|16|2010|8~IK4|2|156|I12|PA~IK3|N4|20|2010|8~IK4|2|156|I12|PA~IK3|NM1|24|2310|8~CTX|CLM01:A37YH556~IK4|9|67|I12|1689936189~IK3|NM1|25|2310|8~CTX|CLM01:A37YH556~IK4|9|67|I12|1689644965~IK3|PRV|26|2310|8~CTX|CLM01:A37YH556~IK4|3|127|I12|2086S0120X~IK3|SV1|28|2400|8~CTX|CLM01:A37YH556~IK4|2|234|I12|99212~IK5|R|I5~AK9|R|1|1|0~SE|29|0001~", iaSegments);
	
	}
	
	
	// Validating 999 and 997 for data element delimeter  with CX data file for 837
	public void testWMH394_ValidateSESegmentTotalCount() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH394_270),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String seSegment = fa[0].substring(fa[0].indexOf("SE|"),fa[0].indexOf("~GE"));
		String faSESegmentCount = seSegment.substring(seSegment.indexOf("SE|") + 3, seSegment.indexOf("|0001"));
		assertEquals("8", faSESegmentCount);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String ieSegment = ia[0].substring(ia[0].indexOf("SE|"),ia[0].indexOf("~GE"));
		String iaSESegmentCount = ieSegment.substring(ieSegment.indexOf("SE|") + 3, ieSegment.indexOf("|0001"));
		assertEquals("9", iaSESegmentCount);
	
	}
	
	
	// Validating 999 and 997 for AK904, all rejected.
	public void testWMH397_AK904_AllAccepted() throws Exception {
		IData validateOutput = IDataFactory.create();
		//HipaaService.getInstance().
		HipaaService.getInstance().validate(getMessage(itracWMH397_AK904_AllAccepted),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Passed", validationInfo.getValidationResult());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faAK9Segment = fa[0].substring(fa[0].indexOf("AK9+"),fa[0].indexOf("!SE"));
		assertEquals("AK9+A+2+2+2", faAK9Segment);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String ieAK9Segment = ia[0].substring(ia[0].indexOf("AK9+"),ia[0].indexOf("!SE"));
		assertEquals("AK9+A+2+2+2", ieAK9Segment);
	
	}
	
	// Validating 999 and 997 for for AK904, partially transactions accepted.
	public void testWMH397_AK904_partiallyAccepted() throws Exception {
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, HIPAAConstants.ROUNDOFF_PATTERN_DEFAULT);
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_AK904_partiallyAccepted),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faAK9Segment = fa[0].substring(fa[0].indexOf("AK9+"),fa[0].indexOf("!SE"));
		assertEquals("AK9+P+2+2+1", faAK9Segment);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String ieAK9Segment = ia[0].substring(ia[0].indexOf("AK9+"),ia[0].indexOf("!SE"));
		assertEquals("AK9+P+2+2+1", ieAK9Segment);
	
	}
	
	// Validating 999 and 997 for for AK904, partially transactions accepted.
	public void testWMH397_AK904_allRejected() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_AK904_allRejected),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faAK9Segment = fa[0].substring(fa[0].indexOf("AK9|"),fa[0].indexOf("~SE"));
		assertEquals("AK9|R|2|2|0", faAK9Segment);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String ieAK9Segment = ia[0].substring(ia[0].indexOf("AK9|"),ia[0].indexOf("~SE"));
		assertEquals("AK9|R|2|2|0", ieAK9Segment);
	
	}
	
	// Validating ST02 and ST03 for 999 and 997.
	public void testWMH397_validST0203() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_AK904_allRejected),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String seSegment = fa[0].substring(fa[0].indexOf("ST|"),fa[0].indexOf("~AK1"));
		assertEquals("ST|997|0001", seSegment);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String ieSegment = ia[0].substring(ia[0].indexOf("ST|"),ia[0].indexOf("~AK1"));
		assertEquals("ST|999|0001|005010X231A1", ieSegment);
	
	}
	
	public void testWMH397_validGS040508() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
		// Verifying 999
		String[]  impAck = (String[])ValuesEmulator.get(validateOutput, "999");
		String gsSegment = impAck[0].split("~")[1];
		String[] gsFields= gsSegment.split("\\*");
		String versionSegment= gsFields[8];
		String dateSegment=gsFields[4];
		String timeSegment=gsFields[5];
		SimpleDateFormat format = new SimpleDateFormat("YYYYMMdd");
		String date=format.format(new Date());
		format = new SimpleDateFormat("HHmm");
		format.setTimeZone(TimeZone.getTimeZone("GMT"));
		String time=format.format(new Date());
		assertEquals(date, dateSegment);
		assertEquals(time, timeSegment);
		assertEquals("005010X231A1", versionSegment);
	
	}
	public void testWMH397_2_NoNPE() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_2),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
	}
	public void testWMH397_3_NoNPE() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_3),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
	}
	public void testWMH397_4_NoNPE() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_4),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
	}
	public void testWMH397_5_NoNPE() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_5),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
	}
	public void testWMH397_6_NoNPE() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH397_6),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		
	}
	
	
	
	public void testWMH428() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH428);
		// N403 validation added in fix18
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
	}
	
	
	public void testWMH429_2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH429_2);
		assertEquals(21, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH429_3() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH429_3);
		assertEquals(15, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH429_6() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH429_6);
		// Updated error count for N403 validation added in fix18
		assertEquals(4, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH429_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH429_1);
		// WMH-519 Extra errors due new validations for SNIP 3
		// N403 validation added in fix18
		assertEquals(7, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH429_5() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH429_5);
		// Updated error count for N403 validation added in fix18
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
	}
	
	
	public void testWMH430() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH430);
		assertEquals(20, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH443_item1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String _999 = ValuesEmulator.getString(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated error count for N403 validation added in fix18
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		segmentValidationInfoItr.next();
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();

		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors  = dataElementValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NONZERO_FIELD, error.getErrorCode());
		assertEquals("Value of data element CAS03__AdjustmentAmount is incorrect. A non-zero value should be used.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("CAS_LineAdjustment_2430%%CAS03__AdjustmentAmount", error.getSegmentName());	
		assertEquals("00.00", error.getErrorFieldData());	
		assertEquals("CAS*CO*45*00.00~", error.getHipaaData());	
		assertEquals("03", error.getPosition());	

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*201912091*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99950~AK3*SV1*32*2400*8~AK4*02**I12*206~AK3*CAS*37*2430*8~AK4*03*782*I12*00.00~AK5*R*5~AK9*R*1*1*0~SE*12*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*201912091*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99950~IK3*SV1*32*2400*8~CTX*CLM01:A37YH556~IK4*2*782*I12*206~IK3*CAS*37*2430*8~CTX*CLM01:A37YH556~IK4*3*782*I12*00.00~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~", iaSegments);
	}
	
	public void testWMH443_item2() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item2),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated error count for N403 validation added in fix18
		assertEquals(6, validationInfo.getTotalNumberOfErrors()); 
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// Added for N403 validation added in fix18
		segmentValidationInfoItr.next();segmentValidationInfoItr.next();
		
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors  = dataElementValidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, error.getErrorCode());
		assertEquals("The data [PLEASE SEE PDF FOR TRIP DETAILS\r\n] is not in AN format", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("NTE_LineNote_2400%%NTE02__LineNoteText", error.getSegmentName());	
		assertEquals("PLEASE SEE PDF FOR TRIP DETAILS\r\n", error.getErrorFieldData());	
		assertEquals("NTE*ADD*PLEASE SEE PDF FOR TRIP DETAILS\r\n" + 
				"~", error.getHipaaData());	
		assertEquals("02", error.getPosition());
		
		segmentValidationInfo = segmentValidationInfoItr.next();
		dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors  = dataElementValidationInfo.getErrors();	
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, error.getErrorCode());
		assertEquals("The data [PLEASE SEE PDF FOR TRIP DETAILS\r\n" + 
				"] is not in AN format", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("NTE_LineNote_2400%%NTE02__LineNoteText", error.getSegmentName());	
		assertEquals("PLEASE SEE PDF FOR TRIP DETAILS\r\n", error.getErrorFieldData());	
		assertEquals("NTE*ADD*PLEASE SEE PDF FOR TRIP DETAILS\r\n" + 
				"~", error.getHipaaData());	
		assertEquals("02", error.getPosition());
		
		segmentValidationInfo = segmentValidationInfoItr.next();
		dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors  = dataElementValidationInfo.getErrors();	
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, error.getErrorCode());
		assertEquals("The data [PLEASE SEE PDF FOR TRIP DETAILS\r\n" + 
				"] is not in AN format", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("NTE_LineNote_2400%%NTE02__LineNoteText", error.getSegmentName());	
		assertEquals("PLEASE SEE PDF FOR TRIP DETAILS\r\n", error.getErrorFieldData());	
		assertEquals("NTE*ADD*PLEASE SEE PDF FOR TRIP DETAILS\r\n" + 
				"~", error.getHipaaData());	
		assertEquals("02", error.getPosition());
		
		segmentValidationInfo = segmentValidationInfoItr.next();
		dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors  = dataElementValidationInfo.getErrors();	
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, error.getErrorCode());
		assertEquals("The data [PLEASE SEE PDF FOR TRIP DETAILS\r\n" + 
				"] is not in AN format", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("NTE_LineNote_2400%%NTE02__LineNoteText", error.getSegmentName());	
		assertEquals("PLEASE SEE PDF FOR TRIP DETAILS\r\n", error.getErrorFieldData());	
		assertEquals("NTE*ADD*PLEASE SEE PDF FOR TRIP DETAILS\r\n" + 
				"~", error.getHipaaData());	
		assertEquals("02", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		// N403 validation added in fix18
		assertEquals("ST*997*0001~AK1*HC*000002103*005010X222A1~AK2*837*000002103*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99950~AK3*N4*28*2310C*8~AK4*03*116*I12*99950~AK3*NTE*32*2400*8~AK4*02*352*6*PLEASE SEE PDF FOR TRIP DETAILS\r\n"
				+ "~AK3*NTE*36*2400*8~AK4*02*352*6*PLEASE SEE PDF FOR TRIP DETAILS\r\n"
				+ "~AK3*NTE*40*2400*8~AK4*02*352*6*PLEASE SEE PDF FOR TRIP DETAILS\r\n"
				+ "~AK3*NTE*44*2400*8~AK4*02*352*6*PLEASE SEE PDF FOR TRIP DETAILS\r\n"
				+ "~AK5*R*5~AK9*R*1*1*0~SE*18*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*000002103*005010X222A1~AK2*837*000002103*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99950~IK3*N4*28*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99950~IK3*NTE*32*2400*8~CTX*CLM01:A37YH556~IK4*2*352*6~IK3*NTE*36*2400*8~CTX*CLM01:A37YH556~IK4*2*352*6~IK3*NTE*40*2400*8~CTX*CLM01:A37YH556~IK4*2*352*6~IK3*NTE*44*2400*8~CTX*CLM01:A37YH556~IK4*2*352*6~IK5*R*I5~AK9*R*1*1*0~SE*23*0001~", iaSegments);
	}
	
	public void testWMH443_item3() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item3),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors  = dataElementValidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error.getErrorCode());
		assertEquals("If field CRC02__CertificationConditionCodeAppliesIndicator is N, then field CRC03__ConditionIndicator should be NU.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("CRC_EPSDTReferral_2300%%CRC03__ConditionIndicator", error.getSegmentName());	
		assertEquals("S2", error.getErrorFieldData());	
		assertEquals("CRC*ZZ*N*S2~", error.getHipaaData());	
		assertEquals("03", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*201911121*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99950~AK3*CRC*22*2300*8~AK4*03*1321*7*S2~AK5*R*5~AK9*R*1*1*0~SE*10*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*201911121*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99950~IK3*CRC*22*2300*8~CTX*CLM01:A37YH556~IK4*3*1321*7*S2~CTX*SITUATIONAL TRIGGER*CRC*22*2300*2*1073~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}
	
	public void testWMH443_item5() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item5),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors  = dataElementValidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("The data [20191109-20191101] is either not in the date format CCYYMMDD-CCYYMMDD as suggested by DTP02__DateTimePeriodFormatQualifier = RD8 or end date is earlier than the start date.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("DTP_DateServiceDate_2400%%DTP03__ServiceDate", error.getSegmentName());	
		assertEquals("20191109-20191101", error.getErrorFieldData());	
		assertEquals("DTP*472*RD8*20191109-20191101~", error.getHipaaData());	
		assertEquals("03", error.getPosition());
		
		segmentValidationInfo = segmentValidationInfoItr.next();
		dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors  = dataElementValidationInfo.getErrors();	
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("The data [20191114-20191105] is either not in the date format CCYYMMDD-CCYYMMDD as suggested by DTP02__DateTimePeriodFormatQualifier = RD8 or end date is earlier than the start date.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("DTP_DateServiceDate_2400%%DTP03__ServiceDate", error.getSegmentName());	
		assertEquals("20191114-20191105", error.getErrorFieldData());	
		assertEquals("DTP*472*RD8*20191114-20191105~", error.getHipaaData());	
		assertEquals("03", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*201912041*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99950~AK3*DTP*37*2400*8~AK4*03*1251*8*20191109-20191101~AK3*DTP*43*2400*8~AK4*03*1251*8*20191114-20191105~AK5*R*5~AK9*R*1*1*0~SE*12*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*201912041*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99950~IK3*DTP*37*2400*8~CTX*CLM01:A37YH556~IK4*3*1251*8*20191109-20191101~CTX*SITUATIONAL TRIGGER*DTP*37*2400*2*1250~IK3*DTP*43*2400*8~CTX*CLM01:A37YH556~IK4*3*1251*8*20191114-20191105~CTX*SITUATIONAL TRIGGER*DTP*43*2400*2*1250~IK5*R*I5~AK9*R*1*1*0~SE*16*0001~", iaSegments);
	}
	
	public void testWMH443_item6() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item6),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added for fix18
		assertEquals(101, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();	
		List<HIPAATransactionValidationInfo> transactionValidationInfoList = groupValidationInfo.getTransactionInfoList();
		for (HIPAATransactionValidationInfo transactionValidationInfo : transactionValidationInfoList) {
			List<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList();
			if ("125254".equals(transactionValidationInfo.getIdentifier())) {
				for (HIPAASegmentValidationInfo segmentValidationInfo :segmentValidationInfoItr ) {
					Iterator<HIPAADataElementValidationInfo> dataElementValidationInfoItr = segmentValidationInfo.getDataElementInfoList().iterator();
					HIPAADataElementValidationInfo dataElementValidationInfo = dataElementValidationInfoItr.next();
					Set<HipaaError> errors  = dataElementValidationInfo.getErrors();	
					HipaaError error = errors.iterator().next();
					if (HIPAAErrorCodes.ERROR_INVALID_US_ZIPPLUS4_CODE.equals(error.getErrorCode())) {
						continue;
					}
					assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS, error.getErrorCode());
					assertEquals("The data element ns:N301__SubscriberAddressLine contains additional sub-elements.", error.getErrorMsg());
					assertEquals("1", error.getSnipLevel());
					assertEquals("N3_SubscriberAddress_2010BA", error.getSegmentName());	
					assertEquals("ATTN", error.getErrorFieldData());	
					assertEquals("\r\nN3*ATTN: 225 Main Street", error.getHipaaData());	
					assertEquals("01", error.getPosition());

					
					dataElementValidationInfo = dataElementValidationInfoItr.next();
					errors  = dataElementValidationInfo.getErrors();	
					error = errors.iterator().next();
					assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS, error.getErrorCode());
					assertEquals("The data element ns:N301__SubscriberAddressLine contains additional sub-elements.", error.getErrorMsg());
					assertEquals("1", error.getSnipLevel());
					assertEquals("N3_SubscriberAddress_2010BA", error.getSegmentName());	
					assertEquals(" 225 Main Street", error.getErrorFieldData());	
					assertEquals("\r\nN3*ATTN: 225 Main Street", error.getHipaaData());	
					assertEquals("01", error.getPosition());
				}
			} else if ("125955".equals(transactionValidationInfo.getIdentifier())) {
				for (HIPAASegmentValidationInfo segmentValidationInfo :segmentValidationInfoItr ) {
					HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
					Set<HipaaError> errors  = dataElementValidationInfo.getErrors();	
					HipaaError error = errors.iterator().next();
					if (HIPAAErrorCodes.ERROR_INVALID_US_ZIPPLUS4_CODE.equals(error.getErrorCode())) {
						continue;
					}
					assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_ELEMENTS, error.getErrorCode());
					assertEquals("The segment ns:N3_SubscriberAddress_2010BA contains additional elements.", error.getErrorMsg());
					assertEquals("1", error.getSnipLevel());
					assertEquals("N3_SubscriberAddress_2010BA", error.getSegmentName());	
					assertEquals("PENNINGTON", error.getErrorFieldData());	
					assertEquals("\r\nN3*225 Main Street*Barkley Building*PENNINGTON", error.getHipaaData());	
					assertEquals("3", error.getPosition());
				}
			}
		}

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*1*005010X222A1~AK2*837*116593*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*116988*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*117828*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*117887*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*27*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118264*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118661*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118662*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*27*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118708*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118827*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118946*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118986*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118990*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*118994*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*119006*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*119732*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*119841*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*119981*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*120250*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*120724*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*120808*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*120997*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*121752*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*121763*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*121764*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*121769*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*121917*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*122215*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*122428*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*122640*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*122697*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*122757*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*27*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*122886*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123138*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123179*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123180*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123200*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123246*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123480*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123500*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123504*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*123814*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*124834*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*125109*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*125254*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N3*14*2010BA*8~AK4*01*166*13*ATTN~AK4*01*166*13* 225 Main Street~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*125611*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*125696*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*125882*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*125898*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*125955*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*N3*14*2010BA*8~AK4*3**3*PENNINGTON~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK9*R*49*49*0~SE*303*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*1*005010X222A1~AK2*837*116593*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*116988*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*117828*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*117887*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*27*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118264*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118661*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118662*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*27*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118708*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118827*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118946*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118986*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118990*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*118994*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*119006*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*119732*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*119841*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*119981*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*120250*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*120724*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*120808*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*120997*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*121752*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*121763*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*121764*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*121769*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*121917*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*122215*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*122428*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*122640*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*122697*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*122757*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*27*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*122886*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123138*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123179*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123180*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123200*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123246*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123480*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123500*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123504*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*123814*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*124834*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*125109*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*125254*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N3*14*2010*8~IK4*1*166*13*ATTN~IK4*1*166*13* 225 Main Street~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*125611*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*125696*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*125882*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*125898*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*125955*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*N3*14*2010*8~IK4*3**3*PENNINGTON~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK9*R*49*49*0~SE*352*0001~", iaSegments);
	}
	
	public void testWMH443_item6_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item6_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(8, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();	
		List<HIPAATransactionValidationInfo> transactionValidationInfoList = groupValidationInfo.getTransactionInfoList();
		for (HIPAATransactionValidationInfo transactionValidationInfo : transactionValidationInfoList) {
			Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
			if ("116593".equals(transactionValidationInfo.getIdentifier())) {
				//for (HIPAASegmentValidationInfo segmentValidationInfo : segmentValidationInfoItr) {

				// N403 validation added in fix18
				segmentValidationInfoItr.next();
				HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
				Iterator<HIPAADataElementValidationInfo> dataElementValidationInfoItr = segmentValidationInfo.getDataElementInfoList().iterator();
				HIPAADataElementValidationInfo dataElementValidationInfo = dataElementValidationInfoItr.next();
				Set<HipaaError> errors  = dataElementValidationInfo.getErrors();	
				HipaaError error = errors.iterator().next();
				assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_ELEMENTS, error.getErrorCode());
				assertEquals("The segment ns:REF_BillingProviderTaxIdentification_2010AA contains additional elements.", error.getErrorMsg());
				assertEquals("1", error.getSnipLevel());
				assertEquals("REF_BillingProviderTaxIdentification_2010AA", error.getSegmentName());	
				assertEquals("EXTRA ELEMENT REF05", error.getErrorFieldData());	
				assertEquals("\r\nREF*EI*460323281***EXTRA ELEMENT REF05", error.getHipaaData());	
				assertEquals("5", error.getPosition());
				
				segmentValidationInfo = segmentValidationInfoItr.next();
				dataElementValidationInfoItr = segmentValidationInfo.getDataElementInfoList().iterator();
				HIPAAComponentValidationInfo compElementValidationInfo = dataElementValidationInfoItr.next().getComponentInfoList().iterator().next();
				errors  = compElementValidationInfo.getErrors();	
				error = errors.iterator().next();
				assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS, error.getErrorCode());
				assertEquals("The segment ns:CLM05_HealthCareServiceLocationInformation_2300 contains additional sub-elements.", error.getErrorMsg());
				assertEquals("1", error.getSnipLevel());
				assertEquals("CLM05_HealthCareServiceLocationInformation_2300", error.getSegmentName());	
				assertEquals("EXTRA SUBELEMENT CLM05-4", error.getErrorFieldData());	
				assertEquals("\r\nCLM*A37YH556*70.79***11:B:1:EXTRA SUBELEMENT CLM05-4*Y*A*Y*Y*P", error.getHipaaData());	
				assertEquals("4", error.getPosition());
				
				segmentValidationInfo = segmentValidationInfoItr.next();
				dataElementValidationInfoItr = segmentValidationInfo.getDataElementInfoList().iterator();
				dataElementValidationInfo = dataElementValidationInfoItr.next();
				errors  = dataElementValidationInfo.getErrors();	
				error = errors.iterator().next();
				assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS, error.getErrorCode());
				assertEquals("The data element ns:NM108__IdentificationCodeQualifier contains additional sub-elements.", error.getErrorMsg());
				assertEquals("1", error.getSnipLevel());
				assertEquals("NM1_ServiceFacilityLocationName_2310C", error.getSegmentName());	
				assertEquals("XX", error.getErrorFieldData());	
				assertEquals("\r\nNM1*77*2*ADDICTION RECOVEY CENTERS OF BH*****XX:EXTRA SUBELEMENT NM108-2*1666666668", error.getHipaaData());	
				assertEquals("08", error.getPosition());
				
				dataElementValidationInfo = dataElementValidationInfoItr.next();
				errors  = dataElementValidationInfo.getErrors();	
				error = errors.iterator().next();
				assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS, error.getErrorCode());
				assertEquals("The data element ns:NM108__IdentificationCodeQualifier contains additional sub-elements.", error.getErrorMsg());
				assertEquals("1", error.getSnipLevel());
				assertEquals("NM1_ServiceFacilityLocationName_2310C", error.getSegmentName());	
				assertEquals("EXTRA SUBELEMENT NM108-2", error.getErrorFieldData());	
				assertEquals("\r\nNM1*77*2*ADDICTION RECOVEY CENTERS OF BH*****XX:EXTRA SUBELEMENT NM108-2*1666666668", error.getHipaaData());	
				assertEquals("08", error.getPosition());
				//}
			}
		}

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*1*005010X222A1~AK2*837*116593*005010X222A1~AK3*N4*9*2010AA*8~AK4*03*116*I12*99203~AK3*REF*10*2010AA*8~AK4*5**3*EXTRA ELEMENT REF05~AK3*CLM*20*2300*8~AK4*05:4**13*EXTRA SUBELEMENT CLM05-4~AK3*NM1*24*2310C*8~AK4*08*66*13*XX~AK4*08*66*13*EXTRA SUBELEMENT NM108-2~AK4*08*66*5*XX:EXTRA SUBELEMENT NM108-2~AK4*08*66*7*XX:EXTRA SUBELEMENT NM108-2~AK3*N4*26*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK9*R*1*1*0~SE*19*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*1*005010X222A1~AK2*837*116593*005010X222A1~IK3*N4*9*2010*8~IK4*3*116*I12*99203~IK3*REF*10*2010*8~IK4*5**3*EXTRA ELEMENT REF05~IK3*CLM*20*2300*8~CTX*CLM01:A37YH556~IK4*5:4**13*EXTRA SUBELEMENT CLM05-4~IK3*NM1*24*2310*8~CTX*CLM01:A37YH556~IK4*8*66*13*XX~IK4*8*66*13*EXTRA SUBELEMENT NM108-2~IK4*8*66*5*XX:EXTRA SUBELEMENT NM108-2~IK4*8*66*7*XX:EXTRA SUBELEMENT NM108-2~IK3*N4*26*2310*8~CTX*CLM01:A37YH556~IK4*3*116*I12*99203~IK5*R*I5~AK9*R*1*1*0~SE*22*0001~", iaSegments);
	}
	
	public void testWMH443_item7() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item7),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo componentvalidationInfo = dataElementValidationInfo.getComponentInfoList().iterator().next();
		Set<HipaaError> errors  = componentvalidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, error.getErrorCode());
		assertEquals("Value of sub-element SV107_CompositeDiagnosisCodePointer_2400 is incorrect. Expected value is 1 through 3, inclusive.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV107_CompositeDiagnosisCodePointer_2400", error.getSegmentName());	
		assertEquals("4", error.getErrorFieldData());	
		assertEquals("SV1*HC:99203:::::NOC*40*UN*1***1:4~", error.getHipaaData());	
		assertEquals("07", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*201912061*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99950~AK3*SV1*29*2400*8~AK4*07:2**I12*4~AK5*R*5~AK9*R*1*1*0~SE*10*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*201912061*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99950~IK3*SV1*29*2400*8~CTX*CLM01:A37YH556~IK4*7:2*1328*I12*4~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void testWMH443_item7_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item7_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo componentvalidationInfo = dataElementValidationInfo.getComponentInfoList().iterator().next();
		Set<HipaaError> errors  = componentvalidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, error.getErrorCode());
		assertEquals("Value of sub-element SV107_CompositeDiagnosisCodePointer_2400 is incorrect. Expected value is 1 through 1, inclusive.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV107_CompositeDiagnosisCodePointer_2400", error.getSegmentName());	
		assertEquals("2", error.getErrorFieldData());	
		assertEquals("SV1*HC:99203:::::NOC*50*UN*2***2~", error.getHipaaData());	
		assertEquals("07", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*202003051*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99203~AK3*SV1*27*2400*8~AK4*07:1**I12*2~AK5*R*5~AK9*R*1*1*0~SE*10*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*202003051*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99203~IK3*SV1*27*2400*8~CTX*CLM01:A37YH556~IK4*7:1*1328*I12*2~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void testWMH443_item7_2() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item7_2),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());// N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo componentvalidationInfo = dataElementValidationInfo.getComponentInfoList().iterator().next();
		Set<HipaaError> errors  = componentvalidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, error.getErrorCode());
		assertEquals("Value of sub-element SV107_CompositeDiagnosisCodePointer_2400 is incorrect. Expected value is 1 through 4, inclusive.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV107_CompositeDiagnosisCodePointer_2400", error.getSegmentName());	
		assertEquals("5", error.getErrorFieldData());	
		assertEquals("SV1*HC:99203:::::NOC*165*UN*3***1:5:3:4~", error.getHipaaData());	
		assertEquals("07", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*202003241*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99203~AK3*SV1*28*2400*8~AK4*07:2**I12*5~AK5*R*5~AK9*R*1*1*0~SE*10*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*202003241*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99203~IK3*SV1*28*2400*8~CTX*CLM01:A37YH556~IK4*7:2*1328*I12*5~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void testWMH443_item7_3() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item7_3),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo componentvalidationInfo = dataElementValidationInfo.getComponentInfoList().iterator().next();
		Set<HipaaError> errors  = componentvalidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, error.getErrorCode());
		assertEquals("Value of sub-element SV107_CompositeDiagnosisCodePointer_2400 is incorrect. Expected value is 1 through 2, inclusive.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV107_CompositeDiagnosisCodePointer_2400", error.getSegmentName());	
		assertEquals("3", error.getErrorFieldData());	
		assertEquals("SV1*HC:99203:::::NOC*49.95*UN*1***3:2~", error.getHipaaData());	
		assertEquals("07", error.getPosition());
		
		segmentValidationInfo = segmentValidationInfoItr.next();
		dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		componentvalidationInfo = dataElementValidationInfo.getComponentInfoList().iterator().next();
		errors  = componentvalidationInfo.getErrors();	
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, error.getErrorCode());
		assertEquals("Value of sub-element SV107_CompositeDiagnosisCodePointer_2400 is incorrect. Expected value is 1 through 2, inclusive.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV107_CompositeDiagnosisCodePointer_2400", error.getSegmentName());	
		assertEquals("4", error.getErrorFieldData());	
		assertEquals("SV1*HC:99203:RT:LT:::NOC*49.95*UN*2***1:4~", error.getHipaaData());	
		assertEquals("07", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*202003241*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99203~AK3*SV1*28*2400*8~AK4*07:1**I12*3~AK3*SV1*31*2400*8~AK4*07:2**I12*4~AK5*R*5~AK9*R*1*1*0~SE*12*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*202003241*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99203~IK3*SV1*28*2400*8~CTX*CLM01:A37YH556~IK4*7:1*1328*I12*3~IK3*SV1*31*2400*8~CTX*CLM01:A37YH556~IK4*7:2*1328*I12*4~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~", iaSegments);
	}
	
	public void testWMH443_item7_4() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item7_4),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		// N403 validation added in fix18
		 segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo componentvalidationInfo = dataElementValidationInfo.getComponentInfoList().iterator().next();
		Set<HipaaError> errors  = componentvalidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, error.getErrorCode());
		assertEquals("Value of sub-element SV107_CompositeDiagnosisCodePointer_2400 is incorrect. Expected value is 1 through 4, inclusive.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV107_CompositeDiagnosisCodePointer_2400", error.getSegmentName());	
		assertEquals("5", error.getErrorFieldData());	
		assertEquals("SV1*HC:99203:::::NOC*220*UN*4***1:2:3:5~", error.getHipaaData());	
		assertEquals("07", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*202003241*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99203~AK3*SV1*28*2400*8~AK4*07:4**I12*5~AK5*R*5~AK9*R*1*1*0~SE*10*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*202003241*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99203~IK3*SV1*28*2400*8~CTX*CLM01:A37YH556~IK4*7:4*1328*I12*5~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void testWMH443_item11() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH443_item11),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
		.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		
		segmentValidationInfoItr.next();
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors  = dataElementValidationInfo.getErrors();	
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL_EXTRA_TRAILING_ZEROS, error.getErrorCode());
		assertEquals("The data [.000] does not have a valid decimal format. Trailing zeros should not be more than two.", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("SVD_LineAdjudicationInformation_2430%%SVD02__ServiceLinePaidAmount", error.getSegmentName());	
		assertEquals(".000", error.getErrorFieldData());	
		assertEquals("SVD*ABC123*.000*HC:99203:26:LT**1~", error.getHipaaData());	
		assertEquals("02", error.getPosition());

		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		assertEquals("ST*997*0001~AK1*HC*201912091*005010X222A1~AK2*837*0001*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99950~AK3*SV1*33*2400*8~AK4*02**I12*20~AK3*SVD*37*2430*8~AK4*02*782*I12*.000~AK3*SV1*40*2400*8~AK4*02**I12*20~AK5*R*5~AK9*R*1*1*0~SE*14*0001~", faSegments);
	
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*201912091*005010X222A1~AK2*837*0001*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99950~IK3*SV1*33*2400*8~CTX*CLM01:A37YH556~IK4*2*782*I12*20~IK3*SVD*37*2430*8~CTX*CLM01:A37YH556~IK4*2*782*I12*.000~IK3*SV1*40*2400*8~CTX*CLM01:A37YH556~IK4*2*782*I12*20~IK5*R*I5~AK9*R*1*1*0~SE*17*0001~", iaSegments);
	}
	
	
/*		public void testWMH445() throws Exception {
			IData validateOutput = IDataFactory.create();
			System.out.println(new Date() + " -: validation started");
			long start = System.currentTimeMillis();
			HipaaService.getInstance().validate(getMessage(itracWMH445),null,validateOutput);
			long end = System.currentTimeMillis();
			double diff = (end-start)/ (1000*60);
			System.out.println(new Date() + " -: validation completed diff : " + diff);
			assertEquals("Verifying validation service processing time, time taken : " + diff + " expected " + 2.5D , true, diff < 2.5D);
			
		}*/
	
}
