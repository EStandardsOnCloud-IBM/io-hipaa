package com.softwareag.estd.hipaa.itrac;

import java.io.File;
import java.util.Iterator;
import java.util.Set;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.mocks.HipaaConfigMock;
import com.softwareag.estd.hipaa.report.GenerateHTML;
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

public class TestHipaaITrac_300To350 extends HIPAABaseTest {

	String itracWMH305 = "./com/softwareag/estd/hipaa/itrac/5010_837I_valid_2010BA_NM102_Person_No_MiddleName.dat";
	String itracWMH305_1 = "./com/softwareag/estd/hipaa/itrac/5010_837I_valid_2010BA_NM102_Non_Person_With_FirstName_Error_1.dat";
	String itracWMH306 = "./com/softwareag/estd/hipaa/itrac/5010_837I_valid_2010BA_NM102_Non_Person_With_NameSuffix_Error_1.dat";
	String itracWMH309 = "./com/softwareag/estd/hipaa/itrac/5010_837I_valid_With_999_No_lineBreak.dat";

	String itracWMH303 = "./com/softwareag/estd/hipaa/itrac/itracWMH303.txt";
	String xslFile = "/com/softwareag/estd/hipaa/report/generate/Report.xsl";
	String htmlReportWithErrors = "./com/softwareag/estd/hipaa/itrac/htmlReportsWithError";
	String htmlReportWithoutErrors = "./com/softwareag/estd/hipaa/itrac/htmlReportsWithoutError";	
	String invalidAuthorize = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA02_Authorize_Invalid_Error_1.txt";
	String invalidSecurity = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA04_Security_Invalid_Error_1.txt";
	String validAuthorize = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA02_Authorize_valid_Error_0.txt";
	String validSecurity = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA04_Security_valid_Error_0.txt";

	String itracWMH318 = "./com/softwareag/estd/hipaa/itrac/itracWMH318.txt";
	
	String itracWMH307 = "./com/softwareag/estd/hipaa/itrac/itracWMH307.txt";
	String itracWMH307_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH307_1.txt";
	String itracWMH307_2 = "./com/softwareag/estd/hipaa/itrac/5010_834x220A1-WMH307-missing-N1-1000B.txt";
	String itracWMH307_3 = "./com/softwareag/estd/hipaa/itrac/5010_834x220A1-WMH307-valid-missing-NM1-2100B.txt"; 
	String itracWMH307_4 = "./com/softwareag/estd/hipaa/itrac/5010_837x222-WMH307-missing-NM1-2010AB.txt";
	String itracWMH307_5 = "./com/softwareag/estd/hipaa/itrac/5010_837x223A2-WMH307-missing-NM1-2010AB.txt";
	String itracWMH307_6 = "./com/softwareag/estd/hipaa/itrac/5010_837x224A2-WMH307-missing-NM1-2010AB.txt";
	String itracWMH307_7 = "./com/softwareag/estd/hipaa/itrac/5010_837x224A2-WMH307-missing-NM1-2310B.txt";
	String itracWMH307_8 = "./com/softwareag/estd/hipaa/itrac/5010_278x217A1-WMH307-missing-NM1-2010EA.txt";
	String itracWMH307_9 = "./com/softwareag/estd/hipaa/itrac/5010_278x217A3-WMH307-missing-NM1-2010EA.txt";
	
	String itracWMH304 = "./com/softwareag/estd/hipaa/itrac/itracWMH304.txt";
	String itracWMH304_SameCtrlNumGroup270 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumGroup270.txt";
	String itracWMH304_SameCtrlNumInterchange270 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumInterchange270.txt";
	String itracWMH304_IncrementalCtrlNum270 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_IncrementalCtrlNum270.txt";
	String itracWMH304_NonIncrementalCtrlNum270 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_NonIncrementalCtrlNum270.txt";	
	String itracWMH304_SameCtrlNumGroup271 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumGroup271.txt";
	String itracWMH304_NonIncrementalCtrlNum271 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_NonIncrementalCtrlNum271.txt";	
	
	String itracWMH304_SameCtrlNumGroup278_Req = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumGroup278_Req.txt";
	String itracWMH304_NonIncrementalCtrlNum278_Req = "./com/softwareag/estd/hipaa/itrac/itracWMH304_NonIncrementalCtrlNum278_Req.txt";	
	
	String itracWMH304_SameCtrlNumGroup276 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumGroup276.txt";
	String itracWMH304_NonIncrementalCtrlNum276 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_NonIncrementalCtrlNum276.txt";	
	
	String itracWMH304_SameCtrlNumGroup820 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumGroup820.txt";
	String itracWMH304_NonIncrementalCtrlNum820 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_NonIncrementalCtrlNum820.txt";	
	
	String itracWMH304_SameCtrlNumGroup834 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumGroup834.txt";
	String itracWMH304_SameCtrlNumInterchange834 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_SameCtrlNumInterchange834.txt";
	String itracWMH304_UniqueCtrlNumInterchange834 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_UniqueCtrlNumInterchange834.txt";
	String itracWMH304_NonIncrementalCtrlNum834 = "./com/softwareag/estd/hipaa/itrac/itracWMH304_NonIncrementalCtrlNum834.txt";	
	
	public void testItracWMH304() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304);
		assertEquals(8, validationInfo.getTotalNumberOfErrors());
	}
	
	// Multiple transaction with same transaction control number within same Interchange but different group, no error expected.
	public void testItracWMH304_SameCtrlNumInterchange270() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumInterchange270);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	// Multiple transaction with same transaction control number within same, 1 error expected.
	public void testItracWMH304_SameCtrlNumGroup270() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumGroup270);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 1234 for Transaction Set 123456 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}

	
	// Multiple transaction with incremental transaction control number within same group, no error expected.
	public void testItracWMH304_IncrementalCtrlNum270() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_IncrementalCtrlNum270);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	// Multiple transaction with incremental transaction control number within same group, 1 error expected.
	public void testItracWMH304_NonIncrementalCtrlNum270() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_NonIncrementalCtrlNum270);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 1233 for Transaction Set 123456 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}

	// Multiple transaction with same transaction control number within same, 1 error expected.
	public void testItracWMH304_SameCtrlNumGroup271() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumGroup271);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 4321 for Transaction Set 123456 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}

	// Multiple transaction with incremental transaction control number within same group, 1 error expected.
	public void testItracWMH304_NonIncrementalCtrlNum271() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_NonIncrementalCtrlNum271);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 4320 for Transaction Set 123456 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}
	
	// Multiple transaction with same transaction control number within same, 1 error expected.
	public void testItracWMH304_SameCtrlNumGroup278_Req() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumGroup278_Req);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 0001 for Transaction Set 20213 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}

	// Multiple transaction with non incremental transaction control number within same group, no error expected.
	public void testItracWMH304_NonIncrementalCtrlNum278_Req() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_NonIncrementalCtrlNum278_Req);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	// Multiple transaction with same transaction control number within same, 1 error expected.
	public void testItracWMH304_SameCtrlNumGroup276() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumGroup276);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 0001 for Transaction Set 123456 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}

	// Multiple transaction with non incremental transaction control number within same group, no error expected.
	public void testItracWMH304_NonIncrementalCtrlNum276() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_NonIncrementalCtrlNum276);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	// Multiple transaction with same transaction control number within same, 1 error expected.
	public void testItracWMH304_SameCtrlNumGroup820() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumGroup820);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 0001 for Transaction Set 20213 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}

	// Multiple transaction with non incremental transaction control number within same group, no error expected.
	public void testItracWMH304_NonIncrementalCtrlNum820() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_NonIncrementalCtrlNum820);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	// Multiple transaction with same transaction control number within same group, 1 error expected.
	public void testItracWMH304_SameCtrlNumGroup834() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumGroup834);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 12345 for Transaction Set 20213 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}
	
	// Multiple transaction with same transaction control number within same Interchange but different group, 1 error expected.
	public void testItracWMH304_SameCtrlNumInterchange834() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_SameCtrlNumInterchange834);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		Iterator<HIPAAGroupValidationInfo> groupItr = interchangeValidationInfo.getGroupInfoList().iterator();
		groupItr.next();
		HIPAAGroupValidationInfo groupValidationInfo = groupItr.next();
		Iterator<HIPAATransactionValidationInfo> transactionItr = groupValidationInfo.getTransactionInfoList()
		.iterator();
		//transactionItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionItr.next();
		Set<HipaaError> errors  = transactionValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_CONTROL_NUMBER, error.getErrorCode());
		assertEquals("Control Number 12345 for Transaction Set 20214 is not unique or incremental.", error.getErrorMsg());
		assertEquals("1", error.getSnipLevel());
		assertEquals("ST", error.getSegmentName());	
	}

	// Multiple transaction with non incremental transaction control number within same group, no error expected.
	public void testItracWMH304_NonIncrementalCtrlNum834() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_NonIncrementalCtrlNum834);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	// Multiple transaction with unique transaction control number within same Interchange but different group, no error expected.
	public void testItracWMH304_UniqueCtrlNumInterchange834() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH304_UniqueCtrlNumInterchange834);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testItracWMH307() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307);
		assertEquals(1, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
	
		validationInfo = validateMessageAndGetValidationInfo(itracWMH307_1);
		assertEquals(555, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
	}
	
	public void testItracWMH307_2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_2);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
/*		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors  = dataElementValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, error.getErrorCode());
		assertEquals("N1*BO*ABC*FI*654456654", error.getHipaaData().trim());
		assertEquals("2", error.getSnipLevel());
		assertEquals("ns:N101__EntityIdentifierCode", error.getSegmentName());
		
		segmentValidationInfo = itr.next();*/
		Set<HipaaError> errors  = segmentValidationInfo.getErrors();
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:Loop_1000B", error.getErrorMsg());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Loop_1000B", error.getSegmentName());
	}
	
	public void testItracWMH307_3() throws Exception {
		// Message type - 834
		// NM1_2100B of Loop_2100B is not present but NM1_2100C of Loop_2100C is present and validation doesn't fail 
		// and validates message further for errors.
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_3);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());

	}
	
	public void testItracWMH307_4() throws Exception { 
		
		// Message type - 837 Professional
		// NM1_2010AB of Loop_2010AB is not present but NM1_2010AC of Loop_2010AC is present and validation doesn't fail 
		// and validates message further for errors.
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_4);
		// Updated error count for N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testItracWMH307_5() throws Exception { 
		
		// Message type - 837 Institutional
		// NM1_2010AB of Loop_2010AB is not present but NM1_2010AC of Loop_2010AC is present and validation doesn't fail 
		// and validates message further for errors.
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_5);
		// Updated error count for N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testItracWMH307_6() throws Exception { 
		
		// Message type - 837 Dental
		// NM1_2010AB of Loop_2010AB is not present but NM1_2010AC of Loop_2010AC is present and validation doesn't fail 
		// and validates message further for errors.
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_6);
		// Updated error count for N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
	}
	
	public void testItracWMH307_7() throws Exception { 
		
		// Message type - 837 Dental
		// NM1_2310A of Loop_2310A is not present but NM1_2310B of Loop_2310B is present and validation doesn't fail 
		// and validates message further for errors.
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_7);
		// Updated error count for N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testItracWMH307_8() throws Exception { 
		
		// Message type - 278 - Req
		// NM1_2010EA of Loop_2010EA is not present but Loop_2010EB of Loop_2010EB is present and validation doesn't fail 
		// and validates message further for errors.
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_8);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
		
	}
	
	public void testItracWMH307_9() throws Exception { 
		
		// Message type - 278- Res
		// NM1_2010EA of Loop_2010EA is not present but Loop_2010EB of Loop_2010EB is present and validation doesn't fail 
		// and validates message further for errors.
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH307_9);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
		
	public void testitracWMH318() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH318);
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		// Updated for the changes done as part of issue WMH-542 issue 7
		itr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(0, errors.size());
		
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		assertEquals("NM1*85*2*DENTAL ASSOCIATES*****XX*1543209012~", error.getHipaaData());
		assertEquals("5", error.getSnipLevel());
		assertEquals("NM1_BillingProviderName_2010AA%%NM109__BillingProviderIdentifier", error.getSegmentName());
		assertEquals("09", error.getPosition());
		
	}
	

	public void testitracWMH303() throws Exception {
		String env= System.getProperty("os.env");
		if (env != null) {
			return;
		}
		HipaaConfigMock.setValue("wm.hipaa.htmlreport.show.error", "yes");
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(HIPAAUtils.getMessage(itracWMH303), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		GenerateHTML htmlGenerator = new GenerateHTML();
		String current = System.getProperty("hipaa.junit.ISHomeDir");
		if (current == null) {
			current = System.getProperty("user.dir");
		}
		String reportString = "Report Generated Time:-</text>";
		String timestampString = "2020-06-10 21:03:06.039+0530";
		htmlGenerator.generateHTML(validateOutput, xmlReport, current + File.separator + xslFile);
		String htmlReportGenerated = ValuesEmulator.getString(validateOutput, "HTML_Report");
		String htmlreportWithErrors = HIPAAUtils.getMessage(htmlReportWithErrors);
		htmlreportWithErrors = htmlreportWithErrors.replace(
				htmlreportWithErrors.substring(htmlreportWithErrors.indexOf(reportString),
						htmlreportWithErrors.indexOf(reportString) + reportString.length() + timestampString.length()),
				"");
		htmlReportGenerated = htmlReportGenerated.replace(
				htmlReportGenerated.substring(htmlReportGenerated.indexOf(reportString),
						htmlReportGenerated.indexOf(reportString) + reportString.length() + timestampString.length()+16+System.lineSeparator().length()*2),
				"");
		assertEquals(htmlreportWithErrors.trim(), htmlReportGenerated.trim());

		HipaaConfigMock.setValue("wm.hipaa.htmlreport.show.warning", "no");
		validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(HIPAAUtils.getMessage(itracWMH303), null, validateOutput);
		xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		htmlGenerator = new GenerateHTML();

		htmlGenerator.generateHTML(validateOutput, xmlReport, current + File.separator + xslFile);
		htmlReportGenerated = ValuesEmulator.getString(validateOutput, "HTML_Report");
		String htmlreportWithoutErrors = HIPAAUtils.getMessage(htmlReportWithoutErrors);
		htmlreportWithoutErrors = htmlreportWithoutErrors.replace(
				htmlreportWithoutErrors.substring(htmlreportWithoutErrors.indexOf(reportString),
						htmlreportWithoutErrors.indexOf(reportString) + reportString.length() + timestampString.length()),
				"");
		htmlReportGenerated = htmlReportGenerated.replace(
				htmlReportGenerated.substring(htmlReportGenerated.indexOf(reportString),
						htmlReportGenerated.indexOf(reportString) + reportString.length() + timestampString.length()+16+System.lineSeparator().length()*2),
				"");
		assertEquals(htmlreportWithoutErrors.trim(), htmlReportGenerated.trim());
	}

	public void testitracWMH305() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH305);
		// Updated for the changes done as part of issue WMH-542 issue 7
		// N403 validation added in fix18
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		Set<HipaaError> errors = transactionValidationInfo.getErrors();
		assertEquals(0, errors.size());
	}

	public void testitracWMH305_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH305_1);
		// Updated for the changes done as part of issue WMH-542 issue 7
		// Updated error count for N403 validation added in fix18
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		// Updated for N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().get(1);
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("NM1*IL*2*SMITH*JANE~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM104__SubscriberFirstName", error1.getSegmentName());
	}

	public void testitracWMH306() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH306);
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		// N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().get(1);
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("NM1*IL*2*SMITH****SUFFIX~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM107__SubscriberNameSuffix", error1.getSegmentName());
	}

	public void testitracWMH309() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH309), null, validateOutput);
		String[] message_999 = (String[]) ValuesEmulator.get(validateOutput, "999");
		String faSegments = message_999[0].substring(message_999[0].indexOf("ST*"), message_999[0].indexOf("GE*"));
		// Updated for the changes done as part of issue WMH-542 issue 7
		// N403 validation added in fix18
		String expected999 = "ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK3*NM1*17*2010*8~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*17*2010*2*1065~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~";
		assertEquals(expected999, faSegments);
	}

	public void testitracWMH309_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH309), null, validateOutput);
		String[] message_TA1 = (String[]) ValuesEmulator.get(validateOutput, "TA1");
		assertEquals(
				"ISA*00*          *00*          *ZZ*Interchange Rec*ZZ*Interchange Sen*171004*0903*^*00501*000031033*0*T*:~TA1*000031033*061123*1037*A*000~IEA*0*000031033~"
						.substring(0, 69),
				message_TA1[0].substring(0, 69));
	}
		
	public void testWMH300_validateISASegmentInvalidAuthorize() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidAuthorize);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(2, errors.size());
		HipaaError error = null;
		for(HipaaError e : errors)error = e;
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, error.getErrorCode());
		assertEquals("ISA", error.getSegmentName());
		assertEquals("ISA*01*          *00*Security I*01*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:*01*          *00*Security I*01*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~", error.getHipaaData());
		assertEquals("          ", error.getErrorFieldData());
	}

	public void testWMH300_validateISASegmentInvalidSecurity() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidSecurity);
		int totalErrors = validationInfo.getTotalNumberOfErrors();
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = null;
		for(HipaaError e : errors)error = e;
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_ALPHANUMERIC, error.getErrorCode());
		assertEquals("ISA", error.getSegmentName());
		assertEquals("ISA*00*          *01*          *01*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:*00*          *01*          *01*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~", error.getHipaaData());
		assertEquals("          ", error.getErrorFieldData());
	}
	
	public void testWMH300_validateISASegmentValidAuthorize() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validAuthorize);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH300_validateISASegmentValidSecurity() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validSecurity);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
}
