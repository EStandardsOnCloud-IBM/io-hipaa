package com.softwareag.estd.hipaa.validation.validate837Professional;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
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

public class TestValidate837ProfessionalCases extends HIPAABaseTest {

	private String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-valid-example.txt";
	private String hipaaFileRequiredAndPairedFail = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-1000A-Required-and-Paired-Fail.txt";
	private String hipaaFileConditionalRequiredAndNotUsedFail = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-1000A-Conditional-Required-And-Not-Used-Fail.txt";
	private String hipaaFileStRequiredFail = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-2010BA-Situational-Required-Fail.txt";
	private String hipaaFileREFRequiredMissingFail = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-2010AA-REF-invalid-required-missing-fail.txt";
	private String hipaaFileDMGPairedMissingFail = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-2010BA-DMG-invalid-paired-missing-fail.txt";
	private String hipaaFileSV1MissingFail = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-2400-SV1-invalid-field-missing-fail.txt";
	private String hipaaFileCLMSV1SNIPLevel3Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-2300-CLM-SV1-SNIPLevel3-fail.txt";
	private String hipaaFileCLMAMT02SNIPLevel3Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-CLM02-AMT01-SNIPLEVEL-3-error-1.txt";
	private String hipaaFileCLMPay_AMT02_MisMatch_SnipLevel3_Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222_Claim_Payment_Amt_Mismatch_SNIPLEVEL-3-error-1.dat";
	private String hipaaFile_Multiple_Claim_BalnceValidation_SnipLevel3_No_Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222_Multiple_Claim_Payment_Amt_SNIPLEVEL-3-error-0.dat";
	private String hipaaFile_Line_Charge_Amt_MisMatch_SnipLevel3_Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222_Line_Charge_Amt_MisMatch_SNIPLEVEL-3-error-1.dat";

	private String _2300_CLM02_NonNegative_Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-CLM02_NonNegativeValue_error.dat";
	private String _REF01_EI_REF02_Invalid_Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2010AA_REF01_EI_REF02_Invalid_error.dat";
	private String _REF01_1G_REF02_Invalid_Error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2010AA_REF01_1G_REF02_Invalid_error.dat";
	private String _2010BA_NM102_1_NM108_NM109_missing_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2010BA_NM102_1_NM108_NM109_missing_error.dat";
	private String _2300_CLM01_MaxLenExceed_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM01_MaxLenExceed_error.dat";
	private String _2300_CLM02_MaxLenExceed_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error.dat";
	private String _2300_DTP01_360_DTP02_RD8_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_DTP01_360_DTP02_RD8_invalid_error.dat";
	private String _2300_PWK02_BM_PWK05_PWK06_missing_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_PWK02_BM_PWK05_PWK06_missing_error.dat";
	private String _2400_PWK02_BM_PWK05_PWK06_missing_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2400_PWK02_BM_PWK05_PWK06_missing_error.dat";
	private String _2300_REF02_InvalidCode_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_REF02_invalidcode_error.dat";
	private String _2300_CR106_NegativeValue_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CR106_NegativeValue_error.dat";
	private String _2400_CR106_NegativeValue_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2400_CR106_NegativeValue_error.dat";
	private String _1000A_PER03_TE_PER04_NonNumeric_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-1000A_PER03_TE_PER04_NonNumeric_error.dat";
	private String _1000A_PER05_EX_PER06_NonNumeric_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-1000A_PER05_EX_PER06_NonNumeric_error.dat";
	private String _2320_AMT02_NegativeValue_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2320_AMT02_NegativeValue_error.dat";
	private String _2330_REF02_InvalidCode_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2330_REF02_InvalidCode_error.dat";
	private String _2400_SV102_NegativeValue_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2400_SV102_NegativeValue_error.dat";
	private String _2400_SV104_MaxDecimalLenExceeded_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2400_SV104_MaxDecimalLenExceeded_error.dat";
	private String _2400_HCP12_MaxIntegralPartLenExceeded_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2400_HCP12_MaxIntegralPartLenExceeded_error.dat";
	private String _2400_HCP12_MaxDecimalLenExceeded_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2400_HCP12_MaxDecimalLenExceeded_error.dat";
	private String _2420_REF02_0B_REF04_NotRequired_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2420_REF02_0B_REF04_NotRequired_error.dat";
	private String _2430_SVD02_NegativeValue_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2430_SVD02_NegativeValue_error.dat";
	private String _2430_SVD05_MaxDecimalLenExceeded_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2430_SVD05_MaxDecimalLenExceeded_error.dat";
	private String _2300_REF02_InvalidCode_error1 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_REF02_invalidcode_error1.dat";
	private String _2330_ = "./com/softwareag/estd/hipaa/validation/validate837Professional/C1203.dat";

	private String _2300_CLM02_MaxLenExceed_error2 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error2.dat";
	private String _2300_CLM02_MaxLenExceed_error3 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error3.dat";
	private String _2300_CLM02_MaxLenExceed_error4 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error4.dat";
	private String _2300_CLM02_MaxLenExceed_error5 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error5.dat";
	private String _2300_CLM02_MaxLenExceed_error6 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error6.dat";
	private String _2300_CLM02_MaxLenExceed_error7 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error7.dat";
	private String _2300_CLM02_MaxLenExceed_error8 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error8.dat";
	private String _2300_CLM02_MaxLenExceed_error9 = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-2300_CLM02_MaxLenExceed_error9.dat";
	private String _REF02_predefined_UPIN_format_used_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222A1-REF02_predefined_UPIN_format_used_error.dat";
	private String _5010_837_1000A_PER05_invalid = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-1000A-PER05-invalid.dat";
	private String _5010_837_2000A_PRV02_invalid__PRV02_P0203_error = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837x222-2000A-PRV02-invalid-missing-PRV02-and-P0203-error-2.dat";
	private String _5010_837_2010AA_N407_invalid_N407_present = "./com/softwareag/estd/hipaa/validation/validate837Professional/5010_837_2010AA-N407-invalid-N407-present.dat";

	public void test_REF02_predefined_UPIN_format_used_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_REF02_predefined_UPIN_format_used_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals(12, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*8~IK4*2*127*I12*12322222~IK3*CLM*28*2300*8~CTX*CLM01:26463774~IK4*2*782*I12*100~IK3*NM1*51*2420*8~CTX*CLM01:26463774~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*51*2420*2*1065~IK3*REF*52*2420*8~CTX*CLM01:26463774~IK4*2*127*I12*A4C2E8~IK3*REF*54*2420*8~CTX*CLM01:26463774~IK4*2*127*I12*14525U~IK3*NM1*55*2420*8~CTX*CLM01:26463774~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*55*2420*2*1065~IK3*REF*56*2420*8~CTX*CLM01:26463774~IK4*2*127*I12*000SLF~IK3*NM1*57*2420*8~CTX*CLM01:26463774~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*57*2420*2*1065~IK3*REF*58*2420*8~CTX*CLM01:26463774~IK4*2*127*I12*SEF000~IK3*NM1*59*2420*8~CTX*CLM01:26463774~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*59*2420*2*1065~IK3*REF*60*2420*8~CTX*CLM01:26463774~IK4*2*127*I12*ACD000~IK5*R*I5~AK9*R*1*1*0~SE*44*0001~",
				iaSegments);
	}
	
	public void test_2300_CLM02_MaxLenExceed_error9() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error9), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, 9999999.999 is incorrect. Maximum number of digits allowed to the right of decimal is 2.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*9999999.999***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("9999999.999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*I12*9999999.999~IK4*2*782*I12*9999999.999~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~",
				iaSegments);
	}
	
	public void test_2300_CLM02_MaxLenExceed_error8() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error8), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(5, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size());// N403 validation added in fix18

		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		Iterator<HipaaError> hipaaErrorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaErrorItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, -999999999.99 is incorrect. Maximum expected length for this field is 10 digits, including reported or implied places for cents, excluding the decimal.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*-999999999.99***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-999999999.99", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		hipaaError = hipaaErrorItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, -999999999.99 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*-999999999.99***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-999999999.99", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*5*-999999999.99~IK4*2*782*I12*-999999999.99~IK4*2*782*I12*-999999999.99~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}
	
	public void test_2300_CLM02_MaxLenExceed_error7() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error7), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, 999999999 is incorrect. Maximum expected length for this field is 10 digits, including reported or implied places for cents, excluding the decimal.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*999999999***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("999999999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*5*999999999~IK4*2*782*I12*999999999~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~",
				iaSegments);
	}
	
	public void test_2300_CLM02_MaxLenExceed_error6() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error6), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(5, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		Iterator<HipaaError> hipaaErrorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaErrorItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, -999999999 is incorrect. Maximum expected length for this field is 10 digits, including reported or implied places for cents, excluding the decimal.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*-999999999***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-999999999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		hipaaError = hipaaErrorItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, -999999999 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*-999999999***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-999999999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*5*-999999999~IK4*2*782*I12*-999999999~IK4*2*782*I12*-999999999~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}
	
	public void test_2300_CLM02_MaxLenExceed_error5() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error5), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, -99999999 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*-99999999***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-99999999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*I12*-99999999~IK4*2*782*I12*-99999999~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~",
				iaSegments);
	}
	
	public void test_2300_CLM02_MaxLenExceed_error4() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error4), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18
		
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, -9999999.99 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*-9999999.99***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-9999999.99", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*I12*-9999999.99~IK4*2*782*I12*-9999999.99~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~",
				iaSegments);
	}
	
	public void test_2300_CLM02_MaxLenExceed_error3() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error3), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
	}
	
	public void test_2300_CLM02_MaxLenExceed_error2() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error2), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, 100000000000 is incorrect. Maximum expected length for this field is 10 digits, including reported or implied places for cents, excluding the decimal.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*100000000000***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("100000000000", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*5*100000000000~IK4*2*782*I12*100000000000~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~",
				iaSegments);
	}

	/*
	 * public void test_2330_() throws Exception { IData validateOutput =
	 * IDataFactory.create();
	 * HipaaService.getInstance().validate(getMessage(_2330_),null,validateOutput);
	 * String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
	 * System.out.println(xmlReport); String[] _999 =
	 * ValuesEmulator.getStringArray(validateOutput, "999");
	 * HIPAAMessageValidationInfo validationInfo =
	 * HIPAAReportProcessor.getValidationInfo(xmlReport); assertEquals(1,
	 * validationInfo.getTotalNumberOfErrors());
	 * 
	 * HIPAAInterchangeValidationInfo interchangeValidationInfo =
	 * validationInfo.getInterchangeInfoList().iterator().next();
	 * HIPAAGroupValidationInfo groupValidationInfo =
	 * interchangeValidationInfo.getGroupInfoList().iterator().next();
	 * HIPAATransactionValidationInfo transactionValidationInfo =
	 * groupValidationInfo.getTransactionInfoList().iterator().next();
	 * List<HIPAASegmentValidationInfo> segmentInfoList =
	 * transactionValidationInfo.getSegmentInfoList(); assertEquals(1,
	 * segmentInfoList.size());
	 * 
	 * HIPAADataElementValidationInfo hipaaDataElementValidationInfo =
	 * segmentInfoList.get(0).getDataElementInfoList().iterator().next(); HipaaError
	 * hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
	 * assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE,
	 * hipaaError.getErrorCode());
	 * assertEquals("Value of element REF02__ServiceAuthorizationExceptionCode, INVALID is incorrect. Valid value are [1, 2, 3, 4, 5, 6, 7]."
	 * , hipaaError.getErrorMsg()); assertEquals("REF*4N*INVALID~",
	 * hipaaError.getHipaaData()); assertEquals("INVALID",
	 * hipaaError.getErrorFieldData()); assertEquals("2",
	 * hipaaError.getSnipLevel()); assertEquals(
	 * "REF_ServiceAuthorizationExceptionCode_2300%%REF02__ServiceAuthorizationExceptionCode",
	 * hipaaError.getSegmentName()); assertEquals("02", hipaaError.getPosition());
	 * 
	 * // Verifying 999 String[] ia = (String[])ValuesEmulator.get(validateOutput,
	 * "999"); String iaSegments =
	 * ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*")); assertEquals(
	 * "ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*REF*29*2300*8~CTX*CLM01:26463774~IK4*2*127*I12*INVALID~IK5*R*I5~AK9*R*1*1*0~SE*9*0001~",
	 * iaSegments); }
	 */

	public void test_2300_REF02_InvalidCode_error1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_REF02_InvalidCode_error1), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, hipaaError.getErrorCode());
		assertEquals(
				"Value of element REF02__ServiceAuthorizationExceptionCode, INVALID is incorrect. Valid values are [1, 2, 3, 4, 5, 6, 7].",
				hipaaError.getErrorMsg());
		assertEquals("REF*4N*INVALID~", hipaaError.getHipaaData());
		assertEquals("INVALID", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_ServiceAuthorizationExceptionCode_2300%%REF02__ServiceAuthorizationExceptionCode",
				hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*29*2300*8~CTX*CLM01:26463774~IK4*2*127*7*INVALID~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~",
				iaSegments);
	}

	public void test_2430_SVD05_MaxDecimalLenExceeded_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2430_SVD05_MaxDecimalLenExceeded_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element SVD05__PaidServiceUnitCount, 3.9997 is incorrect. Maximum number of digits allowed to the right of decimal is 3.",
				hipaaError.getErrorMsg());
		assertEquals("SVD*43*40*HC:99204**3.9997~", hipaaError.getHipaaData());
		assertEquals("3.9997", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SVD_LineAdjudicationInformation_2430%%SVD05__PaidServiceUnitCount", hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*31*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*0~IK3*SVD*42*2430*8~CTX*CLM01:26463774~IK4*5*380*I12*3.9997~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}

	public void test_2430_SVD02_NegativeValue_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2430_SVD02_NegativeValue_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
/*
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element SVD02__ServiceLinePaidAmount, -40 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("SVD*43*-40*HC:99204**3~", hipaaError.getHipaaData());
		assertEquals("-40", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SVD_LineAdjudicationInformation_2430%%SVD02__ServiceLinePaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*SVD*42*2430*8~CTX*CLM01:26463774~IK4*2*782*I12*-40~IK5*R*I5~AK9*R*1*1*0~SE*9*0001~",
				iaSegments);
	*/}

	public void test_2420_REF02_0B_REF04_NotRequired_error() throws Exception {
		// WMH-519 Updated for new validation error
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2420_REF02_0B_REF04_NotRequired_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals(
				"If field REF01__ReferenceIdentificationQualifier is 0B/1G, then field REF04_ReferenceIdentifier_2420A should not be present.",
				hipaaError.getErrorMsg());
		assertEquals("REF*0B*Y**2U:1543210904~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_RenderingProviderSecondaryIdentification_2420A%%REF04_ReferenceIdentifier_2420A",
				hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*31*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*0~IK3*REF*41*2420*8~CTX*CLM01:26463774~IK4*4**I13~CTX*SITUATIONAL TRIGGER*REF*41*2420*1*128~IK5*R*I5~AK9*R*1*1*0~SE*15*0001~",
				iaSegments);
	}

	public void test_2400_HCP12_MaxDecimalLenExceeded_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_HCP12_MaxDecimalLenExceeded_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element HCP12__RepricedApprovedServiceUnitCount, 12.3456 is incorrect. Maximum number of digits allowed to the right of decimal is 3.",
				hipaaError.getErrorMsg());
		assertEquals("HCP*03*100*10********UN*12.3456~", hipaaError.getHipaaData());
		assertEquals("12.3456", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HCP_LinePricingRepricingInformation_2400%%HCP12__RepricedApprovedServiceUnitCount",
				hipaaError.getSegmentName());
		assertEquals("12", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*30*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*0~IK3*HCP*39*2400*8~CTX*CLM01:26463774~IK4*12*380*I12*12.3456~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}
	
	public void test_2400_HCP12_MaxIntegralPartLenExceeded_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_HCP12_MaxIntegralPartLenExceeded_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element HCP12__RepricedApprovedServiceUnitCount, 1223456789 is incorrect. Maximum expected length for this field is 8 digits excluding the decimal.",
				hipaaError.getErrorMsg());
		assertEquals("HCP*03*100*10********UN*1223456789~", hipaaError.getHipaaData());
		assertEquals("1223456789", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HCP_LinePricingRepricingInformation_2400%%HCP12__RepricedApprovedServiceUnitCount",
				hipaaError.getSegmentName());
		assertEquals("12", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*30*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*0~IK3*HCP*39*2400*8~CTX*CLM01:26463774~IK4*12*380*I12*1223456789~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}

	public void test_2400_SV104_MaxDecimalLenExceeded_error() throws Exception {
		// WMH-519 Updated for new validation error
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_SV104_MaxDecimalLenExceeded_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element SV104__ServiceUnitCount, 1.1297 is incorrect. Maximum number of digits allowed to the right of decimal is 3.",
				hipaaError.getErrorMsg());
		assertEquals("SV1*HC:99203*35*UN*1.1297***2~", hipaaError.getHipaaData());
		assertEquals("1.1297", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SV1_ProfessionalService_2400%%SV104__ServiceUnitCount", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*31*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*0~IK3*SV1*44*2400*8~CTX*CLM01:26463774~IK4*4*380*I12*1.1297~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}

	public void test_2400_SV102_NegativeValue_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_SV102_NegativeValue_error), null, validateOutput);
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
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element SV102__LineItemChargeAmount, -40 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("SV1*HC:99202*-40*UN*1***1~", hipaaError.getHipaaData());
		assertEquals("-40", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SV1_ProfessionalService_2400%%SV102__LineItemChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*31*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*0~IK3*SV1*38*2400*8~CTX*CLM01:26463774~IK4*2*782*I12*-40~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}

	public void test_2330_REF02_InvalidCode_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2330_REF02_InvalidCode_error), null, validateOutput);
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
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, hipaaError.getErrorCode());
		assertEquals(
				"Value of element REF02__OtherPayerClaimAdjustmentIndicator, KA6663 is incorrect. Valid values are [Y].",
				hipaaError.getErrorMsg());
		assertEquals("REF*T4*KA6663~", hipaaError.getHipaaData());
		assertEquals("KA6663", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_OtherPayerClaimAdjustmentIndicator_2330B%%REF02__OtherPayerClaimAdjustmentIndicator",
				hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*32*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*0~IK3*REF*37*2330*8~CTX*CLM01:26463774~IK4*2*127*7*KA6663~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}

	public void test_2320_AMT02_NegativeValue_error() throws Exception {
		// Updated for issue WMH-519 AND REMOVED NEGATIVE CHECK FOR THE FIELD	
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2320_AMT02_NegativeValue_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, hipaaError.getErrorCode());
		assertEquals(
				"Data Element CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmounts value 100 does not match the value -1 calculated from [sum of paid amount AMT02 in loop 2320]plus[claim adjustment CAS in 2320 and 2430] for the payer Id JS00111223333 of the Claim Submit Identifier 26463774.",
				hipaaError.getErrorMsg());
		assertEquals("AMT*D*-1~", hipaaError.getHipaaData());
		assertEquals("-1", hipaaError.getErrorFieldData());
		assertEquals("3", hipaaError.getSnipLevel());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount",
				hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*AMT*31*2320*8~CTX*CLM01:26463774~IK4*2*782*I12*-1~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~",
				iaSegments);
	}

	public void test_1000A_PER05_EX_PER06_NonNumeric_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER05_EX_PER06_NonNumeric_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"If field PER05__CommunicationNumberQualifier is EX then field PER06__CommunicationNumber is expected to have numeric value.",
				hipaaError.getErrorMsg());
		assertEquals("PER*IC*JERRY*TE*9876543210*EX*ext-231~", hipaaError.getHipaaData());
		assertEquals("ext-231", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER06__CommunicationNumber",
				hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*PER*4*1000*8~IK4*6*364*I12*ext-231~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~",
				iaSegments);
	}

	public void test_1000A_PER03_TE_PER04_NonNumeric_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER03_TE_PER04_NonNumeric_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		 System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"If field PER03__CommunicationNumberQualifier is TE then field PER04__CommunicationNumber is expected to have 10 digits.",
				hipaaError.getErrorMsg());
		assertEquals("PER*IC*JERRY*TE*AAABBBCCCCD*EX*231~", hipaaError.getHipaaData());
		assertEquals("AAABBBCCCCD", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER04__CommunicationNumber",
				hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*PER*4*1000*8~IK4*4*364*I12*AAABBBCCCCD~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~",
				iaSegments);
	}

	public void test_2400_CR106_NegativeValue_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_CR106_NegativeValue_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CR106__TransportDistance, -10 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("CR1*LB*140**A*DH*-10~", hipaaError.getHipaaData());
		assertEquals("-10", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CR1_AmbulanceTransportInformation_2400%%CR106__TransportDistance", hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*CR1*33*2400*8~CTX*CLM01:26463774~IK4*6*380*I12*-10~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~",
				iaSegments);
	}

	public void test_2300_CR106_NegativeValue_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CR106_NegativeValue_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CR106__TransportDistance, -10 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("CR1*LB*140**A*DH*-10~", hipaaError.getHipaaData());
		assertEquals("-10", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CR1_AmbulanceTransportInformation_2300%%CR106__TransportDistance", hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*CR1*29*2300*8~CTX*CLM01:26463774~IK4*6*380*I12*-10~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~",
				iaSegments);
	}

	public void test_2300_REF02_InvalidCode_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_REF02_InvalidCode_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, hipaaError.getErrorCode());
		assertEquals(
				"Value of element REF02__MedicareSection4081Indicator, INVALID is incorrect. Valid values are [Y, N].",
				hipaaError.getErrorMsg());
		assertEquals("REF*F5*INVALID~", hipaaError.getHipaaData());
		assertEquals("INVALID", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_MandatoryMedicareSection4081CrossoverIndicator_2300%%REF02__MedicareSection4081Indicator",
				hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*29*2300*8~CTX*CLM01:26463774~IK4*2*127*7*INVALID~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~",
				iaSegments);
	}

	public void test_2400_PWK02_BM_PWK05_PWK06_missing_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_PWK02_BM_PWK05_PWK06_missing_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1)
				.getDataElementInfoList().iterator();
		// Iterator<HipaaError> errorItr =
		// hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals(
				"If field PWK02__AttachmentTransmissionCode is BM/EL/EM/FX/FT, then field PWK05__IdentificationCodeQualifier is required.",
				hipaaError.getErrorMsg());
		assertEquals("PWK*OZ*BM~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PWK_LineSupplementalInformation_2400%%PWK05__IdentificationCodeQualifier",
				hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());

		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals(
				"If field PWK02__AttachmentTransmissionCode is BM/EL/EM/FX/FT, then field PWK06__AttachmentControlNumber is required.",
				hipaaError.getErrorMsg());
		assertEquals("PWK*OZ*BM~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PWK_LineSupplementalInformation_2400%%PWK06__AttachmentControlNumber",
				hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*PWK*32*2400*8~CTX*CLM01:26463774~IK4*5*66*I9~CTX*SITUATIONAL TRIGGER*PWK*32*2400*2*756~IK4*6*67*I9~CTX*SITUATIONAL TRIGGER*PWK*32*2400*2*756~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}

	public void test_2300_PWK02_BM_PWK05_PWK06_missing_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_PWK02_BM_PWK05_PWK06_missing_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());

		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1)
				.getDataElementInfoList().iterator();
		// Iterator<HipaaError> errorItr =
		// hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals(
				"If field PWK02__AttachmentTransmissionCode is BM/EL/EM/FX/FT, then field PWK05__IdentificationCodeQualifier is required.",
				hipaaError.getErrorMsg());
		assertEquals("PWK*OZ*BM~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PWK_ClaimSupplementalInformation_2300%%PWK05__IdentificationCodeQualifier",
				hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());

		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals(
				"If field PWK02__AttachmentTransmissionCode is BM/EL/EM/FX/FT, then field PWK06__AttachmentControlNumber is required.",
				hipaaError.getErrorMsg());
		assertEquals("PWK*OZ*BM~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PWK_ClaimSupplementalInformation_2300%%PWK06__AttachmentControlNumber",
				hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*PWK*29*2300*8~CTX*CLM01:26463774~IK4*5*66*I9~CTX*SITUATIONAL TRIGGER*PWK*29*2300*2*756~IK4*6*67*I9~CTX*SITUATIONAL TRIGGER*PWK*29*2300*2*756~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~",
				iaSegments);
	}

	public void test_2300_DTP01_360_DTP02_RD8_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_DTP01_360_DTP02_RD8_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		/*
		 * HIPAAInterchangeValidationInfo interchangeValidationInfo =
		 * validationInfo.getInterchangeInfoList().iterator().next();
		 * HIPAAGroupValidationInfo groupValidationInfo =
		 * interchangeValidationInfo.getGroupInfoList().iterator().next();
		 * HIPAATransactionValidationInfo transactionValidationInfo =
		 * groupValidationInfo.getTransactionInfoList().iterator().next();
		 * List<HIPAASegmentValidationInfo> segmentInfoList =
		 * transactionValidationInfo.getSegmentInfoList(); assertEquals(1,
		 * segmentInfoList.size());
		 * 
		 * HIPAADataElementValidationInfo hipaaDataElementValidationInfo =
		 * segmentInfoList.get(0).getDataElementInfoList().iterator().next(); HipaaError
		 * hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		 * assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH,
		 * hipaaError.getErrorCode());
		 * assertEquals("The length of the decimal data [10000000.999] excluding the sign, decimal point, and extra zeros is 11. The maximum length allowed is 10."
		 * , hipaaError.getErrorMsg());
		 * assertEquals("CLM*26463774*10000000.999***11:B:1*Y*A*Y*I~",
		 * hipaaError.getHipaaData()); assertEquals("10000000999",
		 * hipaaError.getErrorFieldData()); assertEquals("2",
		 * hipaaError.getSnipLevel());
		 * assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount",
		 * hipaaError.getSegmentName()); assertEquals("02", hipaaError.getPosition());
		 * 
		 * // Verifying 999 String[] ia = (String[])ValuesEmulator.get(validateOutput,
		 * "999"); String iaSegments =
		 * ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*")); assertEquals(
		 * "ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*I12*10000000999~IK4*2*782*I12*10000000.999~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~",
		 * iaSegments);
		 */}

	public void test_2300_CLM02_MaxLenExceed_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_MaxLenExceed_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size());  // N403 validation added in fix18

		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, 10000000.999 is incorrect. Maximum number of digits allowed to the right of decimal is 2.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*10000000.999***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("10000000.999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*I12*10000000.999~IK4*2*782*I12*10000000.999~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~",
				iaSegments);
	}

	public void test_2300_CLM01_MaxLenExceed_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM01_MaxLenExceed_error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("The length of the field CLM01__PatientControlNumber is 21, expected maximum length is 20.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*264637741234567890123*100***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("264637741234567890123", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM01__PatientControlNumber", hipaaError.getSegmentName());
		assertEquals("01", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*3~IK3*CLM*27*2300*8~CTX*CLM01:264637741234567890123~IK4*1*1028*5*264637741234567890123~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~",
				iaSegments);
	}

	public void test_2010BA_NM102_1_NM108_NM109_missing_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010BA_NM102_1_NM108_NM109_missing_error), null,
				validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18

		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1)
				.getDataElementInfoList().iterator();
		// Iterator<HipaaError> errorItr =
		// hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals(
				"If field NM102__EntityTypeQualifier is 1, then field NM108__IdentificationCodeQualifier is required.",
				hipaaError.getErrorMsg());
		assertEquals("NM1*IL*1*SMITH*JANE*X**Y~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
		assertEquals("08", hipaaError.getPosition());

		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals(
				"If field NM102__EntityTypeQualifier is 1, then field NM109__SubscriberPrimaryIdentifier is required.",
				hipaaError.getErrorMsg());
		assertEquals("NM1*IL*1*SMITH*JANE*X**Y~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM109__SubscriberPrimaryIdentifier", hipaaError.getSegmentName());
		assertEquals("09", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*NM1*17*2010*8~IK4*8*66*I9~CTX*SITUATIONAL TRIGGER*NM1*17*2010*2*1065~IK4*9*67*I9~CTX*SITUATIONAL TRIGGER*NM1*17*2010*2*1065~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~",
				iaSegments);
	}

	public void test_REF01_1G_REF02_Invalid_Error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_REF01_1G_REF02_Invalid_Error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals(
				"The data 587-65-4321 is not in valid format. Expected format for UPIN number consists of '1 alpha and 5 digit or one of the values RES000, VAD000, PHS000, RET000, INT000, SLF000, OTH000'.",
				hipaaError.getErrorMsg());
		assertEquals("REF*1G*587-65-4321~", hipaaError.getHipaaData());
		assertEquals("587-65-4321", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals(
				"REF_BillingProviderUPINLicenseInformation_2010AA%%REF02__BillingProviderLicenseAndorUPINInformation",
				hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*8~IK4*2*127*I12*587-65-4321~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~",
				iaSegments);
	}

	public void test_REF01_EI_REF02_Invalid_Error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_REF01_EI_REF02_Invalid_Error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals(
				"The data 587-65-4321 is not in valid format. Expected format for Employer's Identification Number consists of 9 digits with no separators.",
				hipaaError.getErrorMsg());
		assertEquals("REF*EI*587-65-4321~", hipaaError.getHipaaData());
		assertEquals("587-65-4321", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_BillingProviderTaxIdentification_2010AA%%REF02__BillingProviderTaxIdentificationNumber",
				hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*REF*11*2010*8~IK4*2*127*I12*587-65-4321~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~",
				iaSegments);
	}

	public void test_CLM02_NonNegativeNumber_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_NonNegative_Error), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals(
				"Value of element CLM02__TotalClaimChargeAmount, -100 is incorrect. The expected value is 0 or a positive value.",
				hipaaError.getErrorMsg());
		assertEquals("CLM*26463774*-100***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-100", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());

		// Verifying 999
		String[] ia = (String[]) ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"), ia[0].indexOf("GE*"));
		assertEquals(
				"ST*999*0001*005010X231A1~AK1*HC*20213*005010X222A1~AK2*837*0021*005010X222A1~IK3*N4*10*2010*8~IK4*3*116*I12*33111~IK3*CLM*27*2300*8~CTX*CLM01:26463774~IK4*2*782*I12*-100~IK4*2*782*I12*-100~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~",
				iaSegments);

	}

	public void testParseValidateCorrectData() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCorrectData);
		assertEquals(1, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
	}

	public void testParseValidateInvalidREFRequiredMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				hipaaFileREFRequiredMissingFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList()
				.iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("REF_BillingProviderTaxIdentification_2010AA", hipaaError.getSegmentName());
	}

	public void testParseValidateInvalidDMGPairedMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileDMGPairedMissingFail);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentItr = transactionValidationInfo.getSegmentInfoList().iterator();
		segmentItr.next(); // N403 validation added in fix18
		//HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentInfo = segmentItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors()); // N403 validation added in fix18
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();

		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory DataElement: ns:DMG02__PatientBirthDate", hipaaError.getErrorMsg());
		assertEquals("DMG_PatientDemographicInformation_2010CA", hipaaError.getSegmentName());

		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P0102 failed.", hipaaError.getErrorMsg());
		assertEquals("DMG_PatientDemographicInformation_2010CA%%DMG02__PatientBirthDate", hipaaError.getSegmentName());
	}

	public void testParseValidateInvalidSV2Missing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileSV1MissingFail);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentItr = transactionValidationInfo.getSegmentInfoList().iterator();
		segmentItr.next(); // N403 validation added in fix18
		//HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentInfo = segmentItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory DataElement: ns:SV103__UnitOrBasisForMeasurementCode",
				hipaaError.getErrorMsg());
		assertEquals("SV1_ProfessionalService_2400", hipaaError.getSegmentName());

		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("SV1*HC:99202*40**1***1~", hipaaError.getHipaaData());
		assertEquals("The rule validation for P0304 failed.", hipaaError.getErrorMsg());
		assertEquals("SV1_ProfessionalService_2400%%SV103__UnitOrBasisForMeasurementCode", hipaaError.getSegmentName());
	}

	public void testParseValidatePairedAndRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileRequiredAndPairedFail);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(3, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(3, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		assertEquals(3, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A", hipaaError.getSegmentName());
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("NM1*41*2*PREMIER BILLING SERVICE******TGJ23~", hipaaError.getHipaaData());
		assertEquals("NM1_SubmitterName_1000A%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
	}

	public void testParseValidateConditionalRequiredAndNotUsed() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				hipaaFileConditionalRequiredAndNotUsedFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		Iterator<HIPAADataElementValidationInfo> dataElementInfoItr = segmentValidationInfo.getDataElementInfoList()
				.iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementInfoItr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A", error.getSegmentName());

		/*
		 * segmentValidationInfo = segmentIterator.next();
		 * List<HIPAADataElementValidationInfo> dataElementInfoList =
		 * segmentValidationInfo.getDataElementInfoList(); assertEquals(2,
		 * dataElementInfoList.size()); errors = dataElementInfoList.get(0).getErrors();
		 */
		dataElementValidationInfo = dataElementInfoItr.next();
		errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A%%NM112", error.getSegmentName());
		assertEquals("NM1*41*2******46*TGJ23***BILLING~", error.getHipaaData());
	}

	public void testParseValidateSituationalRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileStRequiredFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("NM1_SubscriberName_2010BA%%NM104__SubscriberFirstName", error.getSegmentName());
		assertEquals("NM1*IL*2*SMITH*JANE***Y*MI*JS00111223333~", error.getHipaaData());

	}

	public void testParseValidateSnipLevel3ClaimChargeError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCLMSV1SNIPLevel3Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", error.getSegmentName());
		assertEquals("CLM*26463774*110***11:B:1*Y*A*Y*I~", error.getHipaaData());

	}

	public void testParseValidate2SnipLevel3ClaimChargeError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				hipaaFileCLMAMT02SNIPLevel3Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", error.getSegmentName());
		assertEquals("CLM*26463774*100***11:B:1*Y*A*Y*I~", error.getHipaaData());

	}

	public void testParseValidateSnipLevel3ClaimPaymentAmtMisMatchError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				hipaaFileCLMPay_AMT02_MisMatch_SnipLevel3_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount",
				error.getSegmentName());
		assertEquals("AMT*D*110~", error.getHipaaData());
		assertEquals("110", error.getErrorFieldData());
	}

	public void testParseValidateSnipLevel3MultipleClaimValidation() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				hipaaFile_Multiple_Claim_BalnceValidation_SnipLevel3_No_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		boolean hasSegment = segmentIterator.hasNext();
		assertEquals(true, hasSegment);
	}

	public void testParseValidateSnipLevel3ServiceLineChargeClaimValidationError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				hipaaFile_Line_Charge_Amt_MisMatch_SnipLevel3_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		// WMH-519 extra errors due to new validation checks
		segmentIterator.next();
		segmentIterator.next();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("Loop_2400%%SV1_ProfessionalService_2400%%SV102__LineItemChargeAmount", error.getSegmentName());
		assertEquals("SVD*SB865*55*HC:99205**3", error.getHipaaData());
		assertEquals("125", error.getErrorFieldData());
	}
	
	public void test_Validate5010_837_1000A_PER05_invalid() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				_5010_837_1000A_PER05_invalid);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList()
				.iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error.getErrorCode());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER05__CommunicationNumberQualifier", error.getSegmentName());
		assertEquals("PER*IC*JERRY*FX*3055552222*EX*231~", error.getHipaaData());
		assertEquals("EX", error.getErrorFieldData());
		assertEquals("05", error.getPosition());
		assertEquals("2", error.getSnipLevel());
	}
	
	public void test_5010_837_2000A_PRV02_invalid__PRV02_P0203_error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				_5010_837_2000A_PRV02_invalid__PRV02_P0203_error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().get(1);
			
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, error.getErrorCode());
		assertEquals("PRV_BillingProviderSpecialtyInformation_2000A%%PRV02__ReferenceIdentificationQualifier", error.getSegmentName());
		assertEquals("PRV*BI**282NR1301X~", error.getHipaaData());
		assertEquals("1", error.getSnipLevel());		
	}
	
	public void test_5010_837_2010AA_N407_invalid_N407_present() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				_5010_837_2010AA_N407_invalid_N407_present);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().get(2);
			
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("N4_PayToAddressCityStateZIPCode_2010AB%%N407__CountrySubdivisionCode", error.getSegmentName());
		assertEquals("N4*MAIMI*MO*33111****DZ~", error.getHipaaData());
		assertEquals("2", error.getSnipLevel());
		assertEquals("07", error.getPosition());
	}

}
