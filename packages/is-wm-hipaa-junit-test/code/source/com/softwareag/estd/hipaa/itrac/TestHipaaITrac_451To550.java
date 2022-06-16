package com.softwareag.estd.hipaa.itrac;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.mocks.HipaaConfigMock;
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

public class TestHipaaITrac_451To550 extends HIPAABaseTest {

	String itracWMH452 = "./com/softwareag/estd/hipaa/itrac/itracWMH452.dat";
	String itracWMH452_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_1.dat";
	String itracWMH452_2 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_2.dat";
	String itracWMH452_3 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_3.dat";
	String itracWMH452_4 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_4.dat";
	String itracWMH452_5 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_5.dat";
	String itracWMH452_6 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_6.dat";
	String itracWMH452_7 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_7.dat";
	String itracWMH452_8 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_8.dat";
	String itracWMH452_9 = "./com/softwareag/estd/hipaa/itrac/itracWMH452_9.dat";
	String itracWMH454 = "./com/softwareag/estd/hipaa/itrac/itracWMH454.dat";
	String _itracWMH467_1 = "./com/softwareag/estd/hipaa/itrac/5010_277x212-SVC04_2220D_NotRequiredError_1.dat";	
	String _itracWMH467_2 = "./com/softwareag/estd/hipaa/itrac/5010_277x212-SVC04_2220E_NotRequiredError_1.dat";

	String itracWMH481 = "./com/softwareag/estd/hipaa/itrac/itracWMH481.dat";
	String itracWMH481_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH481_1.dat";
	String itracWMH482 = "./com/softwareag/estd/hipaa/itrac/itracWMH482.dat";
	String itracWMH483 = "./com/softwareag/estd/hipaa/itrac/itracWMH483.dat";
	String itracWMH496 = "./com/softwareag/estd/hipaa/itrac/itracWMH496.dat";
	String itracWMH496_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH496_1.dat";
	
	String roundOffSnip3Error_2 = "./com/softwareag/estd/hipaa/itrac/roundOffSnip3Error_2.dat";
	String roundOffSnip3Error_3 = "./com/softwareag/estd/hipaa/itrac/roundOffSnip3Error_3.dat";
	String roundOffSnip3Error_1 = "./com/softwareag/estd/hipaa/itrac/msg1.dat";
	String roundOffSnip3Error_4 = "./com/softwareag/estd/hipaa/itrac/msg6.dat";
	
	
	String itracWMH542Issue_requiredSegmentMissingInLoop = "./com/softwareag/estd/hipaa/itrac/itracWMH542_issue6_4.dat";
	public void test_itracWMH542Issue_requiredSegmentMissingInLoop() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH542Issue_requiredSegmentMissingInLoop),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*DTP*22*2300*3~CTX*CLM01:756048Q~IK3*HI*23*2300*3~CTX*CLM01:756048Q~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}
	
	String itracWMH542Issue6_3 = "./com/softwareag/estd/hipaa/itrac/itracWMH542_issue6_3.dat";
	public void test_itracWMH542Issue6_3() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH542Issue6_3),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*HI*24*2300*8~CTX*CLM01:756048Q~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	String itracWMH542Issue6_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH542_issue6_2.dat";
	public void test_itracWMH542Issue6_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH542Issue6_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*8*0001~", iaSegments);
	}
	
	
	String itracWMH542Issue6 = "./com/softwareag/estd/hipaa/itrac/itracWMH542_issue6_1.dat";
	public void test_itracWMH542Issue6() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH542Issue6),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		// N403 validation added in fix18
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*HI*23*2300*8~CTX*CLM01:756048Q~IK4*3**I13~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	String itracWMH541Issue11 = "./com/softwareag/estd/hipaa/itrac/itracWMH541_issue11.dat";
	public void test_itracWMH541Issue11() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH541Issue11),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(66, validationInfo.getTotalNumberOfErrors());
	}
	
	String itracWMH541Issue8 = "./com/softwareag/estd/hipaa/itrac/20200804_101918608_837_111111155.DEID.X12";
	public void test_itracWMH541Issue8() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH541Issue8),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(16, validationInfo.getTotalNumberOfErrors());
	}
	

	String itracWMH541Issue8_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH541Issue8_1.dat";
	public void test_itracWMH541Issue8_1() throws Exception {
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH541Issue8_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionValidationInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionValidationInfoItr.next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		segmentValidationInfoItr.next();
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_INVALID_LX_LINE_COUNTER", error.getErrorCode());
		assertEquals("Incorrect Transaction Set Line Number. LX segment AssignedNumber must be unique or begin with 1 and incremented by one for each additional line.", error.getErrorMsg());
		assertEquals("LX*3", error.getHipaaData());
		assertEquals("3", error.getErrorFieldData());
		assertEquals("LX_ServiceLineNumber_2400", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("01", error.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*22057*005010X222A1~AK2*837*000022057*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99203~IK3*CLM*21*2300*8~IK4*2*782*I12*96.29~IK3*LX*31*2400*8~IK4*1*554*I12*3~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
	}
	
	String itracWMH519Issue1_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH519Issue1_1.dat";
	public void test_itracWMH519Issue1_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH519Issue1_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done as part of issue WMH-542 issue 7
		// N403 validation added in fix18
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
	}
	
	
/*	String itracWMH519Issue1_2 = "./com/softwareag/estd/hipaa/itrac/itracWMH519Issue1_2.dat";

	public void test_itracWMH519Issue1_2() throws Exception {

		// TODO need to fix this test case when the validation for this case starts
		// working.
		// Currently no error is getting thrown for rule "CLM02 = the claim level prior
		// payer paid amount
		// + all claim adjustment amounts (CAS) at both the claim and service line (2320
		// and 2430)".
		// This case is not working when AMT segment is missing.
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH519Issue1_2), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}*/

	String itracWMH519Issue2_1 = "./com/softwareag/estd/hipaa/itrac/itracWMH519Issue2_1.dat";
	public void test_itracWMH519Issue2_1() throws Exception {
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH519Issue2_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		
		// Updated test case assertion from 4 to 16 for fix related to CAS AdjustmentReasonCode uniqueness check
		assertEquals(93, validationInfo.getTotalNumberOfErrors());
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
	}

	public void test_roundOffSnip3Error_4() throws Exception {
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_4),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		IData validateOutput1 = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_4),null,validateOutput1);
		xmlReport = ValuesEmulator.getString(validateOutput1, "XML_Report");
		System.out.println(xmlReport);
		validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionValidationInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionValidationInfoItr.next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		// N403 validation added in fix18
		segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_MISMATCH", error.getErrorCode());
		assertEquals("Data Element CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmounts value 11592 does not match calculated value 11,592.36 from the data elements SV2_InstitutionalServiceLine_2400%%SV203__LineItemChargeAmount of the Claim Submit Identifier 756048Q", error.getErrorMsg());
		assertEquals("CLM*756048Q*11592***11:A:1**A*Y*Y~", error.getHipaaData());
		assertEquals("11592", error.getErrorFieldData());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", error.getSegmentName());
		assertEquals("3", error.getSnipLevel());
		assertEquals("02", error.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*8*0001~", iaSegments);
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
	}

	public void test_roundOffSnip3Error_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		//Commenting as part of check added as part of WMH-519
/*		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionValidationInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionValidationInfoItr.next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_MISMATCH", error.getErrorCode());
		assertEquals("Data Element AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmounts value 16235.81 does not match the value 0 calculated from [sum of line payment]minus[claim adjustment] for the payer Id GPSD1 of the Claim Submit Identifier A37YH556.", error.getErrorMsg());
		assertEquals("AMT*D*16235.81~", error.getHipaaData());
		assertEquals("16235.81", error.getErrorFieldData());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", error.getSegmentName());
		assertEquals("3", error.getSnipLevel());
		assertEquals("02", error.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*6426*005010X223A2~AK2*837*000000097*005010X223A2~IK3*AMT*42*2320*8~CTX*CLM01:A37YH556~IK4*2*782*I12*16235.81~IK5*R*I5~AK9*R*1*1*0~SE*9*0001~", iaSegments);
	*/}
	
	public void test_roundOffSnip3Error_2() throws Exception {
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_2),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(8, validationInfo.getTotalNumberOfErrors());
		
		/*HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.");
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_2),null,validateOutput);
		xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
		
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.#");
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_2),null,validateOutput);
		xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());*/
		
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_2),null,validateOutput);
		xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(7, validationInfo.getTotalNumberOfErrors());
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
	}
	public void test_roundOffSnip3Error_3() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(roundOffSnip3Error_3),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(7, validationInfo.getTotalNumberOfErrors());
	}
	public void testWMH496() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH496),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH496_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH496_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// N403 validation added in fix18
		assertEquals(4, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH481() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH481),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated test case for the from 0 to 5 errors generated for CAS AdjustmentReasonCode field non-unique value
		// N403 validation added in fix18
		assertEquals(11, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testWMH481_1() throws Exception {
		// WMH-519 extras errors due to new validation for SNIP 3
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH481_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		
		// Updated test case for the from 6 to 11 errors generated for CAS AdjustmentReasonCode field non-unique value
		// N403 validation added in fix18
		assertEquals(17, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> transactionValidationInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
		transactionValidationInfoItr.next();
		HIPAATransactionValidationInfo transactionValidationInfo = transactionValidationInfoItr.next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		segmentValidationInfoItr.next();segmentValidationInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentValidationInfoItr.next();
		HIPAADataElementValidationInfo dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_MISMATCH", error.getErrorCode());
		assertEquals("Data Element AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmounts value 122.99 does not match the value 123.99 calculated from [sum of line payment]minus[claim adjustment] for the payer Id 2490 of the Claim Submit Identifier A37YH556.", error.getErrorMsg());
		assertEquals("AMT:D:122.99~", error.getHipaaData());
		assertEquals("122.99", error.getErrorFieldData());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", error.getSegmentName());
		assertEquals("3", error.getSnipLevel());
		assertEquals("02", error.getPosition());
		
		transactionValidationInfo = transactionValidationInfoItr.next();
		Iterator<HIPAASegmentValidationInfo> segmentInfoitr = transactionValidationInfo.getSegmentInfoList().iterator();
		segmentInfoitr.next();
		segmentValidationInfo = segmentInfoitr.next();
		dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors = dataElementInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_MISMATCH", error.getErrorCode());
		assertEquals("Data Element CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmounts value 547 does not match calculated value 548 from the data elements SV1_ProfessionalService_2400%%SV102__LineItemChargeAmount of the Claim Submit Identifier A37YH556", error.getErrorMsg());
		assertEquals("CLM:A37YH556:547:::11*B*1:Y:A:Y:Y~", error.getHipaaData());
		assertEquals("547", error.getErrorFieldData());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", error.getSegmentName());
		assertEquals("3", error.getSnipLevel());
		assertEquals("02", error.getPosition());
		
		// Updated test case for the from 6 to 11 errors generated for CAS AdjustmentReasonCode field non-unique value
		segmentInfoitr.next();  segmentInfoitr.next();  segmentInfoitr.next();
		
		segmentValidationInfo = segmentInfoitr.next();
		dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors = dataElementInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_MISMATCH", error.getErrorCode());
		assertEquals("Data Element Loop_2400%%SV1_ProfessionalService_2400%%SV102__LineItemChargeAmounts value 56 does not match the value 55 calculated from [sum of line Adjustment]plus[line payment] for the payer Id 61101 of the Line Service Assigned number 5.", error.getErrorMsg());
		assertEquals("SVD:61101:8.46:HC*99203::1", error.getHipaaData());
		assertEquals("56", error.getErrorFieldData());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV102__LineItemChargeAmount", error.getSegmentName());
		assertEquals("3", error.getSnipLevel());
		assertEquals("02", error.getPosition());
		
		transactionValidationInfo = transactionValidationInfoItr.next();
		segmentInfoitr = transactionValidationInfo.getSegmentInfoList().iterator();
		segmentInfoitr.next();
		segmentValidationInfo = segmentInfoitr.next();
		dataElementInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors = dataElementInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_MISMATCH", error.getErrorCode());
		assertEquals("Data Element AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmounts value 248.31 does not match the value 249.31 calculated from [sum of line payment]minus[claim adjustment] for the payer Id 55891 of the Claim Submit Identifier A37YH556.", error.getErrorMsg());
		assertEquals("AMT:D:248.31~", error.getHipaaData());
		assertEquals("248.31", error.getErrorFieldData());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", error.getSegmentName());
		assertEquals("3", error.getSnipLevel());
		assertEquals("02", error.getPosition());	
	}
	
	public void testWMH483() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH483),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
	//	assertEquals("ST*999*0001*005010X231A1~AK1*HC*1*005010X222A1~AK2*837*132917*005010X222A1~IK3*NM1*3*1000*8~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*3*1000*2*1065~IK5*R*I5~AK2*837*132918*005010X222A1~IK5*A~AK2*837*132925*005010X222A1~IK5*A~AK2*837*132927*005010X222A1~IK5*A~AK2*837*132929*005010X222A1~IK5*A~AK2*837*132931*005010X222A1~IK5*A~AK2*837*132932*005010X222A1~IK5*A~AK2*837*132933*005010X222A1~IK5*A~AK2*837*132954*005010X222A1~IK5*A~AK2*837*132957*005010X222A1~IK5*A~AK2*837*132958*005010X222A1~IK5*A~AK2*837*133086*005010X222A1~IK5*A~AK2*837*133087*005010X222A1~IK5*A~AK2*837*133088*005010X222A1~IK5*A~AK2*837*133089*005010X222A1~IK5*A~AK2*837*133091*005010X222A1~IK5*A~AK2*837*133092*005010X222A1~IK5*A~AK2*837*133093*005010X222A1~IK5*A~AK2*837*133095*005010X222A1~IK5*A~AK2*837*133096*005010X222A1~IK5*A~AK2*837*133097*005010X222A1~IK5*A~AK2*837*133098*005010X222A1~IK5*A~AK2*837*133099*005010X222A1~IK5*A~AK2*837*133100*005010X222A1~IK5*A~AK2*837*133101*005010X222A1~IK5*A~AK2*837*133102*005010X222A1~IK5*A~AK2*837*133103*005010X222A1~IK5*A~AK2*837*133104*005010X222A1~IK5*A~AK2*837*133105*005010X222A1~IK5*A~AK2*837*133106*005010X222A1~IK5*A~AK2*837*133107*005010X222A1~IK5*A~AK2*837*133108*005010X222A1~IK5*A~AK2*837*133110*005010X222A1~IK5*A~AK2*837*133111*005010X222A1~IK5*A~AK2*837*133112*005010X222A1~IK5*A~AK2*837*133113*005010X222A1~IK5*A~AK2*837*133114*005010X222A1~IK5*A~AK2*837*133115*005010X222A1~IK5*A~AK2*837*133117*005010X222A1~IK5*A~AK2*837*133119*005010X222A1~IK5*A~AK2*837*133121*005010X222A1~IK5*A~AK2*837*133161*005010X222A1~IK5*A~AK2*837*133162*005010X222A1~IK5*A~AK2*837*133163*005010X222A1~IK5*A~AK2*837*133164*005010X222A1~IK5*A~AK2*837*133165*005010X222A1~IK5*A~AK2*837*133166*005010X222A1~IK5*A~AK2*837*133167*005010X222A1~IK5*A~AK2*837*133168*005010X222A1~IK5*A~AK2*837*133177*005010X222A1~IK5*A~AK2*837*133178*005010X222A1~IK5*A~AK2*837*133179*005010X222A1~IK5*A~AK2*837*133181*005010X222A1~IK5*A~AK2*837*133182*005010X222A1~IK5*A~AK2*837*133183*005010X222A1~IK5*A~AK2*837*133184*005010X222A1~IK5*A~AK2*837*133185*005010X222A1~IK5*A~AK2*837*133186*005010X222A1~IK5*A~AK2*837*133187*005010X222A1~IK5*A~AK2*837*133189*005010X222A1~IK5*A~AK2*837*133190*005010X222A1~IK5*A~AK2*837*133191*005010X222A1~IK5*A~AK2*837*133192*005010X222A1~IK5*A~AK2*837*133193*005010X222A1~IK5*A~AK2*837*133194*005010X222A1~IK5*A~AK2*837*133195*005010X222A1~IK5*A~AK2*837*133196*005010X222A1~IK5*A~AK2*837*133197*005010X222A1~IK5*A~AK2*837*133199*005010X222A1~IK5*A~AK2*837*133202*005010X222A1~IK5*A~AK2*837*133206*005010X222A1~IK5*A~AK2*837*133208*005010X222A1~IK5*A~AK2*837*133209*005010X222A1~IK5*A~AK2*837*133217*005010X222A1~IK5*A~AK2*837*133224*005010X222A1~IK5*A~AK2*837*133228*005010X222A1~IK5*A~AK2*837*133230*005010X222A1~IK5*A~AK2*837*133232*005010X222A1~IK5*A~AK2*837*133248*005010X222A1~IK5*A~AK2*837*133249*005010X222A1~IK5*A~AK2*837*133250*005010X222A1~IK5*A~AK2*837*133251*005010X222A1~IK5*A~AK2*837*133252*005010X222A1~IK5*A~AK2*837*133257*005010X222A1~IK5*A~AK2*837*133258*005010X222A1~IK5*A~AK2*837*133264*005010X222A1~IK3*NM1*17*2010*8~IK4*9*67*1~IK4*9*67*2~IK5*R*5~AK2*837*133265*005010X222A1~IK3*NM1*17*2010*8~IK4*9*67*1~IK4*9*67*2~IK5*R*5~AK2*837*133266*005010X222A1~IK3*NM1*17*2010*8~IK4*9*67*1~IK4*9*67*2~IK5*R*5~AK9*P*88*88*85~SE*192*0001~", iaSegments);
	}
	
	public void testWMH482() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH482),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
	//	assertEquals("ST*999*0001*005010X231A1~AK1*HC*1*005010X222A1~AK2*837*132917*005010X222A1~IK3*NM1*3*1000*8~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*3*1000*2*1065~IK5*R*I5~AK2*837*132918*005010X222A1~IK5*A~AK2*837*132925*005010X222A1~IK5*A~AK2*837*132927*005010X222A1~IK5*A~AK2*837*132929*005010X222A1~IK5*A~AK2*837*132931*005010X222A1~IK5*A~AK2*837*132932*005010X222A1~IK5*A~AK2*837*132933*005010X222A1~IK5*A~AK2*837*132954*005010X222A1~IK5*A~AK2*837*132957*005010X222A1~IK5*A~AK2*837*132958*005010X222A1~IK5*A~AK2*837*133086*005010X222A1~IK5*A~AK2*837*133087*005010X222A1~IK5*A~AK2*837*133088*005010X222A1~IK5*A~AK2*837*133089*005010X222A1~IK5*A~AK2*837*133091*005010X222A1~IK5*A~AK2*837*133092*005010X222A1~IK5*A~AK2*837*133093*005010X222A1~IK5*A~AK2*837*133095*005010X222A1~IK5*A~AK2*837*133096*005010X222A1~IK5*A~AK2*837*133097*005010X222A1~IK5*A~AK2*837*133098*005010X222A1~IK5*A~AK2*837*133099*005010X222A1~IK5*A~AK2*837*133100*005010X222A1~IK5*A~AK2*837*133101*005010X222A1~IK5*A~AK2*837*133102*005010X222A1~IK5*A~AK2*837*133103*005010X222A1~IK5*A~AK2*837*133104*005010X222A1~IK5*A~AK2*837*133105*005010X222A1~IK5*A~AK2*837*133106*005010X222A1~IK5*A~AK2*837*133107*005010X222A1~IK5*A~AK2*837*133108*005010X222A1~IK5*A~AK2*837*133110*005010X222A1~IK5*A~AK2*837*133111*005010X222A1~IK5*A~AK2*837*133112*005010X222A1~IK5*A~AK2*837*133113*005010X222A1~IK5*A~AK2*837*133114*005010X222A1~IK5*A~AK2*837*133115*005010X222A1~IK5*A~AK2*837*133117*005010X222A1~IK5*A~AK2*837*133119*005010X222A1~IK5*A~AK2*837*133121*005010X222A1~IK5*A~AK2*837*133161*005010X222A1~IK5*A~AK2*837*133162*005010X222A1~IK5*A~AK2*837*133163*005010X222A1~IK5*A~AK2*837*133164*005010X222A1~IK5*A~AK2*837*133165*005010X222A1~IK5*A~AK2*837*133166*005010X222A1~IK5*A~AK2*837*133167*005010X222A1~IK5*A~AK2*837*133168*005010X222A1~IK5*A~AK2*837*133177*005010X222A1~IK5*A~AK2*837*133178*005010X222A1~IK5*A~AK2*837*133179*005010X222A1~IK5*A~AK2*837*133181*005010X222A1~IK5*A~AK2*837*133182*005010X222A1~IK5*A~AK2*837*133183*005010X222A1~IK5*A~AK2*837*133184*005010X222A1~IK5*A~AK2*837*133185*005010X222A1~IK5*A~AK2*837*133186*005010X222A1~IK5*A~AK2*837*133187*005010X222A1~IK5*A~AK2*837*133189*005010X222A1~IK5*A~AK2*837*133190*005010X222A1~IK5*A~AK2*837*133191*005010X222A1~IK5*A~AK2*837*133192*005010X222A1~IK5*A~AK2*837*133193*005010X222A1~IK5*A~AK2*837*133194*005010X222A1~IK5*A~AK2*837*133195*005010X222A1~IK5*A~AK2*837*133196*005010X222A1~IK5*A~AK2*837*133197*005010X222A1~IK5*A~AK2*837*133199*005010X222A1~IK5*A~AK2*837*133202*005010X222A1~IK5*A~AK2*837*133206*005010X222A1~IK5*A~AK2*837*133208*005010X222A1~IK5*A~AK2*837*133209*005010X222A1~IK5*A~AK2*837*133217*005010X222A1~IK5*A~AK2*837*133224*005010X222A1~IK5*A~AK2*837*133228*005010X222A1~IK5*A~AK2*837*133230*005010X222A1~IK5*A~AK2*837*133232*005010X222A1~IK5*A~AK2*837*133248*005010X222A1~IK5*A~AK2*837*133249*005010X222A1~IK5*A~AK2*837*133250*005010X222A1~IK5*A~AK2*837*133251*005010X222A1~IK5*A~AK2*837*133252*005010X222A1~IK5*A~AK2*837*133257*005010X222A1~IK5*A~AK2*837*133258*005010X222A1~IK5*A~AK2*837*133264*005010X222A1~IK3*NM1*17*2010*8~IK4*9*67*1~IK4*9*67*2~IK5*R*5~AK2*837*133265*005010X222A1~IK3*NM1*17*2010*8~IK4*9*67*1~IK4*9*67*2~IK5*R*5~AK2*837*133266*005010X222A1~IK3*NM1*17*2010*8~IK4*9*67*1~IK4*9*67*2~IK5*R*5~AK9*P*88*88*85~SE*192*0001~", iaSegments);
	}
	
	// Zero error for message with unordered loops of same position not at hierarchical structural level.
	public void testWMH452() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452);
		// N403 validation added in fix18
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
	}	
	
	// Missing mandatory Loop_2010AA in transaction.
	public void testWMH452_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_1);
		// N403 validation added in fix18
		assertEquals(6, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:Loop_2010AA", error.getErrorMsg());
		assertEquals("Loop_2010AA", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("9", error.getPosition());
		assertEquals("\r\n"
				+ "HL*2*1*22*0", error.getErrorFieldData());
	}
	
	// Missing mandatory Loop_2010AA in one transaction set in multiple transaction set message.
	public void testWMH452_2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_2);
		// N403 validation added in fix18
		assertEquals(11, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:Loop_2010AA", error.getErrorMsg());
		assertEquals("Loop_2010AA", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("9", error.getPosition());
		assertEquals("\r\nHL*2*1*22*0", error.getErrorFieldData());
	}
	
	// Missing mandatory Loop_2010AA in all transaction set in multiple transaction set message.
	public void testWMH452_3() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_3);
		// N403 validation added in fix18
		assertEquals(12, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> txnValInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
		HIPAATransactionValidationInfo transactionValidationInfo = txnValInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:Loop_2010AA", error.getErrorMsg());
		assertEquals("Loop_2010AA", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("9", error.getPosition());
		assertEquals("\r\nHL*2*1*22*0", error.getErrorFieldData());
		
		transactionValidationInfo = txnValInfoItr.next();
		segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:Loop_2010AA", error.getErrorMsg());
		assertEquals("Loop_2010AA", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("9", error.getPosition());
		assertEquals("\r\nHL*2*1*22*0", error.getErrorFieldData());
	}
	
	// Repeating Loop_2310A and unordered loops.
	public void testWMH452_4() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_4);
		// N403 validation added in fix18
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
	}
	
	// Repeating Loop_2310A and unordered loops, with missing mandatory loop at hierarchy level, expecting missing mandatory segment error.
	public void testWMH452_5() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_5);
		// N403 validation added in fix18
		assertEquals(6, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		Iterator<HIPAATransactionValidationInfo> txnValInfoItr = groupValidationInfo.getTransactionInfoList().iterator();
		HIPAATransactionValidationInfo transactionValidationInfo = txnValInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:NM1_ReceiverName_1000B", error.getErrorMsg());
		assertEquals("NM1_ReceiverName_1000B", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("4", error.getPosition());
		assertEquals("\r\nHL*1**20*1", error.getErrorFieldData());
	}
	
	// Repeating Loop_2310A and unordered loops, with interchanged mandatory loop at hierarchy level, expecting no error.
	public void testWMH452_6() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_6);
		// N403 validation added in fix18
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
	}
	
	// message with unordered loops of same position not at hierarchical structural level
	// and not aLlowed NM1_1000A segment qualifier 'AB'.
	public void testWMH452_7() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_7);
		// N403 validation added in fix18
		assertEquals(7, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
		HIPAADataElementValidationInfo elementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = elementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_X12_ENUM", error.getErrorCode());
		assertEquals("Data Element ns:NM101__EntityIdentifierCode does not contain a valid identification code: 'AB' is not allowed.", error.getErrorMsg());
		assertEquals("ns:NM101__EntityIdentifierCode", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("01", error.getPosition());
		assertEquals("AB", error.getErrorFieldData());	
		assertEquals("\r\nNM1*AB*2*GATEWAY EDI*****46*111111205", error.getHipaaData());	
	
		segmentValidationInfo = itr.next();
		errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:NM1_SubmitterName_1000A", error.getErrorMsg());
		assertEquals("NM1_SubmitterName_1000A", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("2", error.getPosition());
		assertEquals("\r\nPER*IC*Jane Doe*TE*9005555555", error.getErrorFieldData());	
	}
	
	// message with unordered loops of same position not at hierarchical structural level
	// N1 (1000C then 1000A) and NM1 (2100B then 2100A)
	public void testWMH452_8() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_8);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:Loop_1000B", error.getErrorMsg());
		assertEquals("Loop_1000B", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("4", error.getPosition());
		assertEquals("\r\nINS*Y*18*021*20*A***FT", error.getErrorFieldData());	
	}
	
	// message with unordered loops of same position not at hierarchical structural level
	// and empty NM1_1000A segment qualifier.
	public void testWMH452_9() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH452_9);
		// N403 validation added in fix18
		assertEquals(7, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
		HIPAADataElementValidationInfo elementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = elementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_X12_ENUM", error.getErrorCode());
		assertEquals("Data Element ns:NM101__EntityIdentifierCode does not contain a valid identification code: '' is not allowed.", error.getErrorMsg());
		assertEquals("ns:NM101__EntityIdentifierCode", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("01", error.getPosition());
		assertEquals("", error.getErrorFieldData());	
		assertEquals("\r\nNM1**2*GATEWAY EDI*****46*111111205", error.getHipaaData());	
		
		segmentValidationInfo = itr.next();
		errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("Missing Mandatory segment/Loop: ns:NM1_SubmitterName_1000A", error.getErrorMsg());
		assertEquals("NM1_SubmitterName_1000A", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("2", error.getPosition());
		assertEquals("\r\nPER*IC*Jane Doe*TE*9005555555", error.getErrorFieldData());	
	}
	
	public void testWMH454() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH454),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done as part of issue WMH-542 issue 7
		// N403 validation added in fix18
		assertEquals(24, validationInfo.getTotalNumberOfErrors());
		
		// Verifying 997
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		String faSegments = fa[0].substring(fa[0].indexOf("ST*"),fa[0].indexOf("GE*"));
		//assertEquals("ST*997*0001~AK1*HC*11007447*005010X222A1~AK2*837*0001*005010X222A1~AK3*NM1*32*2310A*8~AK4*03*1035*1*~AK3*NM1*56*2310B*8~AK4*04*1036*I9*~AK3*DTP*79*2400*8~AK4*03*1251*1*~AK3*PRV*99*2310B*8~AK4*03*127*1*~AK4*03*127*2*~AK3*REF*118*2300*8~AK4*02*127*1*~AK5*R*5~AK2*837*0002*005010X222A1~AK3*NM1*24*2310A*8~AK4*03*1035*1*~AK3*NM1*44*2310B*8~AK4*04*1036*I9*~AK3*DTP*70*2400*8~AK4*03*1251*1*~AK3*PRV*86*2310B*8~AK4*01*1221*1*~AK3*NM1*103*2310A*8~AK4*09*67*2*~AK5*R*5~AK2*837*0003*005010X222A1~AK3*NM1*28*2310A*8~AK4*03*1035*1*~AK3*NM1*54*2310B*8~AK4*04*1036*I9*~AK3*DTP*81*2400*8~AK4*02*1250*1*~AK3*DTP*93*2300*8~AK4*03*1251*1*~AK5*R*5~AK9*R*3*3*0~SE*39*0001~", faSegments);
		//assertEquals("ST*997*0001~AK1*HC*11007447*005010X222A1~AK2*837*0001*005010X222A1~AK3*NM1*32*2310A*8~AK4*03*1035*1*~AK3*DTP*79*2400*8~AK4*03*1251*1*~AK3*PRV*99*2310B*8~AK4*03*127*1*~AK4*03*127*2*~AK3*REF*118*2300*8~AK4*02*127*1*~AK5*R*5~AK2*837*0002*005010X222A1~AK3*NM1*24*2310A*8~AK4*03*1035*1*~AK3*DTP*70*2400*8~AK4*03*1251*1*~AK3*PRV*86*2310B*8~AK4*01*1221*1*~AK3*NM1*103*2310A*8~AK4*09*67*2*~AK5*R*5~AK2*837*0003*005010X222A1~AK3*NM1*28*2310A*8~AK4*03*1035*1*~AK3*DTP*81*2400*8~AK4*02*1250*1*~AK3*DTP*93*2300*8~AK4*03*1251*1*~AK5*R*5~AK9*R*3*3*0~SE*33*0001~", faSegments);
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals("ST*997*0001~AK1*HC*11007447*005010X222A1~AK2*837*0001*005010X222A1~AK3*NM1*32*2310A*8~AK4*03*1035*1*~AK3*NM1*56*2310B*8~AK4*04*1036*I9*~AK3*DTP*79*2400*8~AK4*03*1251*1*~AK3*PRV*99*2310B*8~AK4*03*127*1*~AK4*03*127*2*~AK3*REF*118*2300*8~AK4*02*127*1*~AK3*N4*144*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*0002*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99203~AK3*NM1*24*2310A*8~AK4*03*1035*1*~AK3*NM1*44*2310B*8~AK4*04*1036*I9*~AK3*N4*48*2310C*8~AK4*03*116*I12*99203~AK3*DTP*70*2400*8~AK4*03*1251*1*~AK3*PRV*86*2310B*8~AK4*01*1221*1*~AK3*NM1*103*2310A*8~AK4*09*67*2*~AK4*09*67*I12*~AK3*N4*236*2310C*8~AK4*03*116*I12*99203~AK3*N4*258*2310C*8~AK4*03*116*I12*99203~AK3*N4*318*2310C*8~AK4*03*116*I12*99203~AK3*N4*340*2310C*8~AK4*03*116*I12*99203~AK5*R*5~AK2*837*0003*005010X222A1~AK3*N4*10*2010AA*8~AK4*03*116*I12*99203~AK3*NM1*28*2310A*8~AK4*03*1035*1*~AK3*NM1*54*2310B*8~AK4*04*1036*I9*~AK3*DTP*81*2400*8~AK4*02*1250*1*~AK3*DTP*93*2300*8~AK4*03*1251*1*~AK5*R*5~AK9*R*3*3*0~SE*56*0001~", faSegments);
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		//assertEquals("ST*999*0001*005010X231A1~AK1*HC*11007447*005010X222A1~AK2*837*0001*005010X222A1~IK3*NM1*32*2310*8~CTX*CLM01>ABC01~IK4*3*1035*1~IK3*NM1*56*2310*8~CTX*CLM01>ABC02~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*56*2310*2*1065~IK3*DTP*79*2400*8~CTX*CLM01>ABC03~IK4*3*1251*1~IK3*PRV*99*2310*8~CTX*CLM01>ABC04~IK4*3*127*1~IK4*3*127*2~IK3*REF*118*2300*8~CTX*CLM01>ABC05~IK4*2*127*1~IK5*R*I5~AK2*837*0002*005010X222A1~IK3*NM1*24*2310*8~CTX*CLM01>ABC11~IK4*3*1035*1~IK3*NM1*44*2310*8~CTX*CLM01>ABC12~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*44*2310*2*1065~IK3*DTP*70*2400*8~CTX*CLM01>ABC13~IK4*3*1251*1~IK3*PRV*86*2310*8~CTX*CLM01>ABC14~IK4*1*1221*1~IK3*NM1*103*2310*8~CTX*CLM01>ABC15~IK4*9*67*2~IK5*R*I5~AK2*837*0003*005010X222A1~IK3*NM1*28*2310*8~CTX*CLM01>ABC27~IK4*3*1035*1~IK3*NM1*54*2310*8~CTX*CLM01>ABC28~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*54*2310*2*1065~IK3*DTP*81*2400*8~CTX*CLM01>ABC29~IK4*2*1250*1~IK3*DTP*93*2300*8~CTX*CLM01>ABC30~IK4*3*1251*1~IK5*R*I5~AK9*R*3*3*0~SE*56*0001~", iaSegments);
		//assertEquals("ST*999*0001*005010X231A1~AK1*HC*11007447*005010X222A1~AK2*837*0001*005010X222A1~IK3*NM1*32*2310*8~CTX*CLM01>ABC01~IK4*3*1035*1~IK3*DTP*79*2400*8~CTX*CLM01>ABC03~IK4*3*1251*1~IK3*PRV*99*2310*8~CTX*CLM01>ABC04~IK4*3*127*1~IK4*3*127*2~IK3*REF*118*2300*8~CTX*CLM01>ABC05~IK4*2*127*1~IK5*R*I5~AK2*837*0002*005010X222A1~IK3*NM1*24*2310*8~CTX*CLM01>ABC11~IK4*3*1035*1~IK3*DTP*70*2400*8~CTX*CLM01>ABC13~IK4*3*1251*1~IK3*PRV*86*2310*8~CTX*CLM01>ABC14~IK4*1*1221*1~IK3*NM1*103*2310*8~CTX*CLM01>ABC15~IK4*9*67*2~IK5*R*I5~AK2*837*0003*005010X222A1~IK3*NM1*28*2310*8~CTX*CLM01>ABC27~IK4*3*1035*1~IK3*DTP*81*2400*8~CTX*CLM01>ABC29~IK4*2*1250*1~IK3*DTP*93*2300*8~CTX*CLM01>ABC30~IK4*3*1251*1~IK5*R*I5~AK9*R*3*3*0~SE*44*0001~", iaSegments);
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*11007447*005010X222A1~AK2*837*0001*005010X222A1~IK3*NM1*32*2310*8~CTX*CLM01>ABC01~IK4*3*1035*1~IK3*NM1*56*2310*8~CTX*CLM01>ABC02~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*56*2310*2*1065~IK3*DTP*79*2400*8~CTX*CLM01>ABC03~IK4*3*1251*1~IK3*PRV*99*2310*8~CTX*CLM01>ABC04~IK4*3*127*1~IK4*3*127*2~IK3*REF*118*2300*8~CTX*CLM01>ABC05~IK4*2*127*1~IK3*N4*144*2310*8~CTX*CLM01>ABC06~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*0002*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99203~IK3*NM1*24*2310*8~CTX*CLM01>ABC11~IK4*3*1035*1~IK3*NM1*44*2310*8~CTX*CLM01>ABC12~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*44*2310*2*1065~IK3*N4*48*2310*8~CTX*CLM01>ABC12~IK4*3*116*I12*99203~IK3*DTP*70*2400*8~CTX*CLM01>ABC13~IK4*3*1251*1~IK3*PRV*86*2310*8~CTX*CLM01>ABC14~IK4*1*1221*1~IK3*NM1*103*2310*8~CTX*CLM01>ABC15~IK4*9*67*2~IK4*9*67*I12~IK3*N4*236*2310*8~CTX*CLM01>ABC21~IK4*3*116*I12*99203~IK3*N4*258*2310*8~CTX*CLM01>ABC22~IK4*3*116*I12*99203~IK3*N4*318*2310*8~CTX*CLM01>ABC25~IK4*3*116*I12*99203~IK3*N4*340*2310*8~CTX*CLM01>ABC26~IK4*3*116*I12*99203~IK5*R*I5~AK2*837*0003*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*99203~IK3*NM1*28*2310*8~CTX*CLM01>ABC27~IK4*3*1035*1~IK3*NM1*54*2310*8~CTX*CLM01>ABC28~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*54*2310*2*1065~IK3*DTP*81*2400*8~CTX*CLM01>ABC29~IK4*2*1250*1~IK3*DTP*93*2300*8~CTX*CLM01>ABC30~IK4*3*1251*1~IK5*R*I5~AK9*R*3*3*0~SE*79*0001~", iaSegments);
	}	
	
	@Test
	public void testValidateSVC04_2220D_NotRequired_Error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_itracWMH467_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("SVC_ServiceLineInformation_2220D%%SVC04__RevenueCode", hipaaError.getSegmentName());
		assertEquals("If field SVC01_01_ProductOrServiceIDQualifier is NU, then field SVC04__RevenueCode should not be present.",hipaaError.getErrorMsg());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("abc123", hipaaError.getErrorFieldData());
		assertEquals("SVC*NU:abc123*150*0*abc123***1~", hipaaError.getHipaaData());
	}
	
	
	@Test
	public void testValidateSVC04_2220E_NotRequired_Error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_itracWMH467_2),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("SVC_ServiceLineInformation_2220E%%SVC04__RevenueCode", hipaaError.getSegmentName());
		assertEquals("If field SVC01_01_ProductOrServiceIDQualifier is NU, then field SVC04__RevenueCode should not be present.", hipaaError.getErrorMsg());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("abc123", hipaaError.getErrorFieldData());
		assertEquals("SVC*NU:abc123*150*0*abc123***1~", hipaaError.getHipaaData());
	}
}
