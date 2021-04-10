package com.softwareag.estd.hipaa.validation.validate837Institutional;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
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

public class TestValidate837InstitutionalCases extends HIPAABaseTest {

	private String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-valid-example.txt";
	private String hipaaFileRequiredAndPairedFail = "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-1000A-Required-and-Paired-Fail.txt";
	private String hipaaFileConditionalRequiredAndNotUsedFail = "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-1000A-Conditional-Required-And-Not-Used-Fail.txt";
	private String hipaaFileStRequiredFail = "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2010BA-Situational-Required-Fail.txt";
	private String hipaaFileCLMSourceCodeFail = "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300-CLM-invalid-codesource237-Fail.txt";
	private String hipaaFileDTPDateformatFail = "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2400-DTP-invalid-dateformat-Fail.txt";
	private String hipaaFileSV2MissingFail = "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2400-SV2-invalid-required-missing-fail.txt";
	private String hipaaFile_Line_Charge_Amt_MisMatch_SnipLevel3_Error =
	        "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2400-Multiple_SV203-2430-CAS-SVD02-Service_Line.txt";
	private String hipaaFileCLMPay_SV203_MisMatch_SnipLevel3_Error =
	        "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300-CLM02-SV203-Claim_Payment_Amt_Mismatch.txt";
	
	private String _1000A_PER03_TE_PER04_invalidData_error =
	        "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-1000A_PER03_TE_PER04_invalidData_error.dat";
	private String _1000A_PER05_EX_PER06_InvalidData_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-1000A_PER05_EX_PER06_InvalidData_error.dat";
	private String _2010AA_REF01_EI_REF02_invalid_data_error =
	        "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2010AA_REF01_EI_REF02_invalid_data_error.dat";
	private String _2010BA_NM102_1_NM108_09_required_error =
	        "./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2010BA_NM102_1_NM108_09_required_error.dat";
	private String _2300_CLM01_MaxLenExceed_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_CLM01_MaxLenExceed_error.dat";
	private String _2300_CLM02_Negative_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_CLM02_Negative_error.dat";
	private String _2300_PWK02_BM_PWK05_06_Required_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_PWK02_BM_PWK05_06_Required_error.dat";
	private String _2300_SAEC_REF02_Invalid_Code_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_SAEC_REF02_Invalid_Code_error.dat";
	private String _2300_HCP12_MaxLen_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_HCP12_MaxLen_error.dat";
	private String _2300_HCP12_Present_HCP11_Required_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_HCP12_Present_HCP11_Required_error.dat";
	private String _2310A_REF01_1G_REF02_InvalidData_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2310A_REF01_1G_REF02_InvalidData_error.dat";
	private String _2330B_REF02_InvalidCode_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2330B_REF02_InvalidCode_error.dat";
	private String _2400_SV203_Negative_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2400_SV203_Negative_error.dat";
	private String _2400_SV205_MaxLen_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2400_SV205_MaxLen_error.dat";
	private String _2420A_REF01_0B_REF04_Present_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2420A_REF01_0B_REF04_Present_error.dat";
	private String _2430_SVD02_Negative_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2430_SVD02_Negative_error.dat";
	private String _2430_SVD05_MaxLen_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2430_SVD05_MaxLen_error.dat";
	
	private String _2010AA_Extra_Data_Element_Trailler_Separator_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2010AA_Extra_Data_Element_Trailler_Separator_error.dat";
	private String _2010AA_Extra_Component_Trailler_Separator_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_Extra_Component_Trailler_Separator_error.dat";
	private String _2300_HI01_04_OccurrenceCodeDate_Invalid_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_HI01_04_OccurrenceCodeDate_Invalid_error.dat";
	
	
	
	private String _2300_HI01_4_InvalidDate_error_1 = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2300_HI01_4_InvalidDate_error_1.dat";
	public void test_2300_HI01_4_InvalidDate_error_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_HI01_4_InvalidDate_error_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(5, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(5, segmentInfoList.size());
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		Iterator<HipaaError> dataElementItr = hipaaDataElementValidationInfoItr.next().getComponentInfoList().iterator().next().getErrors().iterator();
		HipaaError hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("The data [1926111l]  is not in DT format. The Date format required is CCYYMMDD", hipaaError.getErrorMsg());
		assertEquals("HI*BH:Al:D8:19261110*BH:A2:D8:1926111l*BH:B1:D8:19261111*BH:B2:D8:19870101~", hipaaError.getHipaaData());
		assertEquals("1926111l", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HI_OccurrenceInformation_2300%%HI02_HealthCareCodeInformation_2300%%HI02_04_OccurrenceCodeDate", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		hipaaDataElementValidationInfoItr = segmentInfoList.get(2).getDataElementInfoList().iterator();
		dataElementItr = hipaaDataElementValidationInfoItr.next().getComponentInfoList().iterator().next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("The data [1926111l]  is not in DT format. The Date format required is CCYYMMDD", hipaaError.getErrorMsg());
		assertEquals("HI*BQ:A2:D8:1926111l~", hipaaError.getHipaaData());
		assertEquals("1926111l", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HI_OtherProcedureInformation_2300%%HI01_HealthCareCodeInformation_2300%%HI01_04_ProcedureDate", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		hipaaDataElementValidationInfoItr = segmentInfoList.get(3).getDataElementInfoList().iterator();
		dataElementItr = hipaaDataElementValidationInfoItr.next().getComponentInfoList().iterator().next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("The data [1926111l]  is not in DT format. The Date format required is CCYYMMDD", hipaaError.getErrorMsg());
		assertEquals("HI*BR:09:D8:1926111l~", hipaaError.getHipaaData());
		assertEquals("1926111l", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HI_PrincipalProcedureInformation_2300%%HI01_HealthCareCodeInformation_2300%%HI01_04_PrincipalProcedureDate", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		hipaaDataElementValidationInfoItr = segmentInfoList.get(3).getDataElementInfoList().iterator();
		dataElementItr = hipaaDataElementValidationInfoItr.next().getComponentInfoList().iterator().next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("The data [1926111l]  is not in DT format. The Date format required is CCYYMMDD", hipaaError.getErrorMsg());
		assertEquals("HI*BR:09:D8:1926111l~", hipaaError.getHipaaData());
		assertEquals("1926111l", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HI_PrincipalProcedureInformation_2300%%HI01_HealthCareCodeInformation_2300%%HI01_04_PrincipalProcedureDate", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*HI*25*2300*8~CTX*CLM01:756048Q~IK4*2:4*1251*8*1926111l~IK3*HI*26*2300*8~CTX*CLM01:756048Q~IK4*1:4*1251*8*1926111l~IK3*HI*27*2300*8~CTX*CLM01:756048Q~IK4*1:4*1251*8*1926111l~IK3*HI*28*2300*8~CTX*CLM01:756048Q~IK4*1:4*1251*8*1926111l-19261110~IK5*R*I5~AK9*R*1*1*0~SE*20*0001~", iaSegments);
	}
	
	
	private String _2000A_Paired_PRV0203_error_1 = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2000A_Paired_PRV0203_error_1.dat";
	public void test_2000A_Paired_PRV0203_error_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2000A_Paired_PRV0203_error_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(0).getDataElementInfoList().iterator();
		Iterator<HipaaError> dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		HipaaError hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory DataElement: ns:PRV02__ReferenceIdentificationQualifier", hipaaError.getErrorMsg());
		assertEquals("PRV*BI**282NR1301X", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PRV_BillingProviderSpecialtyInformation_2000A", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
			
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P0203 failed.", hipaaError.getErrorMsg());
		assertEquals("PRV*BI**282NR1301X~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("PRV_BillingProviderSpecialtyInformation_2000A%%PRV02__ReferenceIdentificationQualifier", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*PRV*7*2000*8~IK4*2*128*1~IK4*2*128*2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}	
	
	
	private String _2320_Multiple_AMT02_2430_CAS_SVD02_SNIPLEVEL_3_Mismatch_error_1 = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2320-Multiple_AMT02-2430-CAS-SVD02-SNIPLEVEL-3-Mismatch-error-1.dat";
	public void test_2320_Multiple_AMT02_2430_CAS_SVD02_SNIPLEVEL_3_Mismatch_error_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2320_Multiple_AMT02_2430_CAS_SVD02_SNIPLEVEL_3_Mismatch_error_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		Iterator<HipaaError> dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		HipaaError hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, hipaaError.getErrorCode());
		assertEquals("Data Element AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmounts value 10 does not match the value 5 calculated from [sum of line payment]minus[claim adjustment] for the payer Id 2235 of the Claim Submit Identifier 756048Q.", hipaaError.getErrorMsg());
		assertEquals("AMT*D*10~", hipaaError.getHipaaData());
		assertEquals("10", hipaaError.getErrorFieldData());
		assertEquals("3", hipaaError.getSnipLevel());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, hipaaError.getErrorCode());
		assertEquals("Data Element CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmounts value 210 does not match the value 85 calculated from [sum of paid amount AMT02 in loop 2320]plus[claim adjustment CAS in 2320 and 2430] for the payer Id 2235 of the Claim Submit Identifier 756048Q.", hipaaError.getErrorMsg());
		assertEquals("AMT*D*10~", hipaaError.getHipaaData());
		assertEquals("10", hipaaError.getErrorFieldData());
		assertEquals("3", hipaaError.getSnipLevel());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
			
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field SBR03__InsuredGroupOrPolicyNumber is present, then field SBR04__OtherInsuredGroupName should not be present.", hipaaError.getErrorMsg());
		assertEquals("SBR*S*01*351630*STATE TEACHERS*****CI~", hipaaError.getHipaaData());
		assertEquals("STATE TEACHERS", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SBR_OtherSubscriberInformation_2320%%SBR04__OtherInsuredGroupName", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*SBR*39*2320*8~CTX*CLM01:756048Q~IK4*2*782*I12*10~IK4*2*782*I12*10~IK4*4*93*I12*STATE TEACHERS~CTX*SITUATIONAL TRIGGER*SBR*39*2320*3*127~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~", iaSegments);
	
	}
	
	
	private String _2320_Multiple_AMT02_2430_CAS_SVD02_SNIPLEVEL_3_NotPresent_error_1 = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2320-Multiple_AMT02-2430-CAS-SVD02-SNIPLEVEL-3-NotPresent-error-1.dat";
	public void test_2320_Multiple_AMT02_2430_CAS_SVD02_SNIPLEVEL_3_NotPresent_error_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2320_Multiple_AMT02_2430_CAS_SVD02_SNIPLEVEL_3_NotPresent_error_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		// WMH-519 Updated as part of this issue
		Iterator<HipaaError> dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		HipaaError hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, hipaaError.getErrorCode());
		assertEquals("Data Element CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmounts value 210 does not match the value 160 calculated from [sum of paid amount AMT02 in loop 2320]plus[claim adjustment CAS in 2320 and 2430] for the payer Id 2235 of the Claim Submit Identifier 756048Q.", hipaaError.getErrorMsg());
		assertEquals("AMT*D*110~", hipaaError.getHipaaData());
		assertEquals("110", hipaaError.getErrorFieldData());
		assertEquals("3", hipaaError.getSnipLevel());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
			
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field SBR03__InsuredGroupOrPolicyNumber is present, then field SBR04__OtherInsuredGroupName should not be present.", hipaaError.getErrorMsg());
		assertEquals("SBR*S*01*351630*STATE TEACHERS*****CI~", hipaaError.getHipaaData());
		assertEquals("STATE TEACHERS", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SBR_OtherSubscriberInformation_2320%%SBR04__OtherInsuredGroupName", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*SBR*39*2320*8~CTX*CLM01:756048Q~IK4*2*782*I12*110~IK4*4*93*I12*STATE TEACHERS~CTX*SITUATIONAL TRIGGER*SBR*39*2320*3*127~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~", iaSegments);
	}
	
	
	private String _2320_AMT02_2430_SUM_SVD02_SNIPLEVEL_3_Mismatch_error_1 = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2320-AMT02-2430-SUM_SVD02_SNIPLEVEL-3-Mismatch-error-1.dat";
	public void test_2320_AMT02_2430_SUM_SVD02_SNIPLEVEL_3_Mismatch_error_1() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2320_AMT02_2430_SUM_SVD02_SNIPLEVEL_3_Mismatch_error_1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		Iterator<HipaaError> dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		HipaaError hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, hipaaError.getErrorCode());
		assertEquals("Data Element AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmounts value 100 does not match the value 110 calculated from [sum of line payment]minus[claim adjustment] for the payer Id 1135 of the Claim Submit Identifier 756048Q.", hipaaError.getErrorMsg());
		assertEquals("AMT*D*100~", hipaaError.getHipaaData());
		assertEquals("100", hipaaError.getErrorFieldData());
		assertEquals("3", hipaaError.getSnipLevel());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, hipaaError.getErrorCode());
		assertEquals("Data Element CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmounts value 210 does not match the value 200 calculated from [sum of paid amount AMT02 in loop 2320]plus[claim adjustment CAS in 2320 and 2430] for the payer Id 1135 of the Claim Submit Identifier 756048Q.", hipaaError.getErrorMsg());
		assertEquals("AMT*D*100~", hipaaError.getHipaaData());
		assertEquals("100", hipaaError.getErrorFieldData());
		assertEquals("3", hipaaError.getSnipLevel());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
			
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field SBR03__InsuredGroupOrPolicyNumber is present, then field SBR04__OtherInsuredGroupName should not be present.", hipaaError.getErrorMsg());
		assertEquals("SBR*S*01*351630*STATE TEACHERS*****CI~", hipaaError.getHipaaData());
		assertEquals("STATE TEACHERS", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SBR_OtherSubscriberInformation_2320%%SBR04__OtherInsuredGroupName", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*SBR*30*2320*8~CTX*CLM01:756048Q~IK4*2*782*I12*100~IK4*2*782*I12*100~IK4*4*93*I12*STATE TEACHERS~CTX*SITUATIONAL TRIGGER*SBR*30*2320*3*127~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~", iaSegments);
	}
	
	
	private String _2010AA_NM1108_NM109_missing_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2010AA-NM1108-NM109-missing-error-1.dat";
	public void test_2010AA_NM1108_NM109_missing_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010AA_NM1108_NM109_missing_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(0).getDataElementInfoList().iterator();
		Iterator<HipaaError> dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		HipaaError hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P0809 failed.", hipaaError.getErrorMsg());
		assertEquals("NM1*85*2*JONES HOSPITAL*****XX~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("NM1_BillingProviderName_2010AA%%NM109__BillingProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("09", hipaaError.getPosition());
			
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data [] is not in valid format. Expected format is 10 digits with optional 80840 prefix and last check digit when field NM108__IdentificationCodeQualifier is XX.", hipaaError.getErrorMsg());
		assertEquals("NM1*85*2*JONES HOSPITAL*****XX~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_BillingProviderName_2010AA%%NM109__BillingProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("09", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*NM1*8*2010*8~IK4*9*67*2~IK4*9*67*I12~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	private String _NM109_NPI_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Institutional/5010_837x223A2-2010AA-NM1108-invalid-sourcecode-NM108-error-1.dat";
	public void test_NM109_NPI_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_NM109_NPI_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(0).getDataElementInfoList().iterator();
		Iterator<HipaaError> dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		HipaaError hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data [1543210900] is not in valid format. Expected format is 10 digits with optional 80840 prefix and last check digit when field NM108__IdentificationCodeQualifier is XX.", hipaaError.getErrorMsg());
		assertEquals("NM1*85*2*JONES HOSPITAL*****XX*1543210900~", hipaaError.getHipaaData());
		assertEquals("1543210900", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_BillingProviderName_2010AA%%NM109__BillingProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("09", hipaaError.getPosition());
		
		dataElementItr = hipaaDataElementValidationInfoItr.next().getErrors().iterator();
		hipaaError = dataElementItr.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("The value [1543210900] is not present in the code source 537", hipaaError.getErrorMsg());
		assertEquals("NM1*85*2*JONES HOSPITAL*****XX*1543210900~", hipaaError.getHipaaData());
		assertEquals("1543210900", hipaaError.getErrorFieldData());
		assertEquals("5", hipaaError.getSnipLevel());
		assertEquals("NM1_BillingProviderName_2010AA%%NM109__BillingProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("09", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*NM1*8*2010*8~IK4*9*67*I12*1543210900~IK4*9*67*I12*1543210900~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void test_2300_HI01_04_OccurrenceCodeDate_Invalid_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_HI01_04_OccurrenceCodeDate_Invalid_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo compValInfo = hipaaDataElementValidationInfo.getComponentInfoList().get(0);
		HipaaError hipaaError = compValInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("The data [1926111l]  is not in DT format. The Date format required is CCYYMMDD", hipaaError.getErrorMsg());
		assertEquals("HI*BH:Al:D8:1926111l*BH:A2:D8:19911101*BH:B1:D8:19261111*BH:B2:D8:19870101~", hipaaError.getHipaaData());
		assertEquals("1926111l", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HI_OccurrenceInformation_2300%%HI01_HealthCareCodeInformation_2300%%HI01_04_OccurrenceCodeDate", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*HI*25*2300*8~CTX*CLM01:756048Q~IK4*1:4*1251*8*1926111l~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void test_2010AA_Extra_Component_Trailler_Separator_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010AA_Extra_Component_Trailler_Separator_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getComponentInfoList().get(0).getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.EXTRA_COMPONENT_DELIMETER, hipaaError.getErrorCode());
		assertEquals("The data elment HI01_HealthCareCodeInformation_2300 contains extra trailing component delimiter.", hipaaError.getErrorMsg());
		assertEquals("BH:Al:D8:19261119:", hipaaError.getHipaaData());
		assertEquals(":", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("HI01_HealthCareCodeInformation_2300", hipaaError.getSegmentName());
		assertEquals("4", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*HI*25*2300*8~CTX*CLM01:756048Q~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	public void test_2010AA_Extra_Data_Element_Trailler_Separator_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010AA_Extra_Data_Element_Trailler_Separator_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.EXTRA_DATA_ELEMENT_DELIMETER, hipaaError.getErrorCode());
		assertEquals("The segment NM1_BillingProviderName_2010AA contains extra trailing data element delimiter.", hipaaError.getErrorMsg());
		assertEquals("NM1*85*2*JONES HOSPITAL*****XX*1543210904*", hipaaError.getHipaaData());
		assertEquals("*", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("NM1_BillingProviderName_2010AA", hipaaError.getSegmentName());
		assertEquals("10", hipaaError.getPosition());
		
		hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().get(1);
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.EXTRA_DATA_ELEMENT_DELIMETER, hipaaError.getErrorCode());
		assertEquals("The segment N4_BillingProviderCityStateZIPCode_2010AA contains extra trailing data element delimiter.", hipaaError.getErrorMsg());
		assertEquals("N4*MIAMI*MO*17111*", hipaaError.getHipaaData());
		assertEquals("*", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("N4_BillingProviderCityStateZIPCode_2010AA", hipaaError.getSegmentName());
		assertEquals("4", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*NM1*8*2010*8~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*9*0001~", iaSegments);
	}
	
	public void test_2430_SVD05_MaxLen_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2430_SVD05_MaxLen_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element SVD05__PaidServiceUnitCount, 1.12534 is incorrect. Maximum number of digits allowed to the right of decimal is 3.", hipaaError.getErrorMsg());
		assertEquals("SVD*abc123*13.39*HC:99204*UN*1.12534~", hipaaError.getHipaaData());
		assertEquals("1.12534", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SVD_LineAdjudicationInformation_2430%%SVD05__PaidServiceUnitCount", hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*SVD*40*2430*8~CTX*CLM01:756048Q~IK4*5*380*I12*1.12534~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	// Reverted the change as spec doesn't specifically says values should be positive only also there is no error in hipaalink.
/*	public void test_2430_SVD02_Negative_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2430_SVD02_Negative_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element SVD02__ServiceLinePaidAmount, -13.39 is incorrect. The expected value is 0 or a positive value.", hipaaError.getErrorMsg());
		assertEquals("SVD*abc123*-13.39*HC:99204*UN*1~", hipaaError.getHipaaData());
		assertEquals("-13.39", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SVD_LineAdjudicationInformation_2430%%SVD02__ServiceLinePaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*SV2*37*2400*8~CTX*CLM01:756048Q~IK4*3*782*I12*13.39~IK3*SVD*40*2430*8~CTX*CLM01:756048Q~IK4*2*782*I12*-13.39~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}*/
	
	public void test_2420A_REF01_0B_REF04_Present_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2420A_REF01_0B_REF04_Present_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field REF01__ReferenceIdentificationQualifier is 0B/1G, then field REF04_ReferenceIdentifier_2420A should not be present.", hipaaError.getErrorMsg());
		assertEquals("REF*0B*Y**2U:123487562~", hipaaError.getHipaaData());
		//TODO need to correct and provide component data.
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_OperatingPhysicianSecondaryIdentification_2420A%%REF04_ReferenceIdentifier_2420A", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		// Updated for the changes done as part of issue WMH-542 issue 7
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*NM1*40*2420*8~CTX*CLM01:756048Q~IK4*4*1036*I9~CTX*SITUATIONAL TRIGGER*NM1*40*2420*2*1065~IK3*REF*41*2420*8~CTX*CLM01:756048Q~IK4*4**I13~CTX*SITUATIONAL TRIGGER*REF*41*2420*1*128~IK5*R*I5~AK9*R*1*1*0~SE*16*0001~", iaSegments);
	}
	
	public void test_2400_SV205_MaxLen_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_SV205_MaxLen_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element SV205__ServiceUnitCount, 1.2345 is incorrect. Maximum number of digits allowed to the right of decimal is 3.", hipaaError.getErrorMsg());
		assertEquals("SV2*abc123*HC:99204*13.39*UN*1.2345~", hipaaError.getHipaaData());
		assertEquals("1.2345", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SV2_InstitutionalServiceLine_2400%%SV205__ServiceUnitCount", hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*SV2*38*2400*8~CTX*CLM01:756048Q~IK4*5*380*I12*1.2345~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	
	public void test_2400_SV203_Negative_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_SV203_Negative_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element SV203__LineItemChargeAmount, -13.39 is incorrect. The expected value is 0 or a positive value.", hipaaError.getErrorMsg());
		assertEquals("SV2*abc123*HC:99204*-13.39*UN*1~", hipaaError.getHipaaData());
		assertEquals("-13.39", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SV2_InstitutionalServiceLine_2400%%SV203__LineItemChargeAmount", hipaaError.getSegmentName());
		assertEquals("03", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*CLM*20*2300*8~CTX*CLM01:756048Q~IK4*2*782*I12*89.93~IK3*SV2*38*2400*8~CTX*CLM01:756048Q~IK4*3*782*I12*-13.39~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~", iaSegments);
	}
	
	public void test_2330B_REF02_InvalidCode_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2330B_REF02_InvalidCode_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, hipaaError.getErrorCode());
		assertEquals("Value of element REF02__OtherPayerClaimAdjustmentIndicator, B is incorrect. Valid values are [Y].", hipaaError.getErrorMsg());
		assertEquals("REF*T4*B~", hipaaError.getHipaaData());
		assertEquals("B", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_OtherPayerClaimAdjustmentIndicator_2330B%%REF02__OtherPayerClaimAdjustmentIndicator", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*REF*36*2330*8~CTX*CLM01:756048Q~IK4*2*127*7*B~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void test_2310A_REF01_1G_REF02_InvalidData_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2310A_REF01_1G_REF02_InvalidData_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data 999937 is not in valid format. Expected format for UPIN number consists of '1 alpha and 5 digit or one of the values RES000, VAD000, PHS000, RET000, INT000, SLF000, OTH000'.", hipaaError.getErrorMsg());
		assertEquals("REF*1G*999937~", hipaaError.getHipaaData());
		assertEquals("999937", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_AttendingProviderSecondaryIdentification_2310A%%REF02__AttendingProviderSecondaryIdentifier", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*REF*29*2310*8~CTX*CLM01:756048Q~IK4*2*127*I12*999937~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void test_2300_HCP12_Present_HCP11_Required_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_HCP12_Present_HCP11_Required_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		//Iterator<HipaaError> errorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P1112 failed.", hipaaError.getErrorMsg());
		assertEquals("HCP*03*100*10*RP103********1234.89~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("HCP_ClaimPricingRepricingInformation_2300%%HCP11__UnitOrBasisForMeasurementCode", hipaaError.getSegmentName());
		assertEquals("11", hipaaError.getPosition());
		
		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field HCP12__RepricedApprovedServiceUnitCount is present, then field HCP11__UnitOrBasisForMeasurementCode is required.", hipaaError.getErrorMsg());
		assertEquals("HCP*03*100*10*RP103********1234.89~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HCP_ClaimPricingRepricingInformation_2300%%HCP11__UnitOrBasisForMeasurementCode", hipaaError.getSegmentName());
		assertEquals("11", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*HCP*28*2300*8~CTX*CLM01:756048Q~IK4*11*355*2~IK4*11*355*I12~CTX*SITUATIONAL TRIGGER*HCP*28*2300*12*380~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~", iaSegments);
	}
	
	public void test_2300_HCP12_MaxLen_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_HCP12_MaxLen_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element HCP12__RepricedApprovedServiceUnitCount, 1234.8999 is incorrect. Maximum number of digits allowed to the right of decimal is 3.", hipaaError.getErrorMsg());
		assertEquals("HCP*03*100*10*RP103*******UN*1234.8999~", hipaaError.getHipaaData());
		assertEquals("1234.8999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("HCP_ClaimPricingRepricingInformation_2300%%HCP12__RepricedApprovedServiceUnitCount", hipaaError.getSegmentName());
		assertEquals("12", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*HCP*28*2300*8~CTX*CLM01:756048Q~IK4*12*380*I12*1234.8999~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void test_2300_SAEC_REF02_Invalid_Code_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_SAEC_REF02_Invalid_Code_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, hipaaError.getErrorCode());
		assertEquals("Value of element REF02__ServiceAuthorizationExceptionCode, 111222333444 is incorrect. Valid values are [1, 2, 3, 4, 5, 6, 7].", hipaaError.getErrorMsg());
		assertEquals("REF*4N*111222333444~", hipaaError.getHipaaData());
		assertEquals("111222333444", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_ServiceAuthorizationExceptionCode_2300%%REF02__ServiceAuthorizationExceptionCode", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*REF*23*2300*8~CTX*CLM01:756048Q~IK4*2*127*7*111222333444~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	
	public void test_2300_PWK02_BM_PWK05_06_Required_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_PWK02_BM_PWK05_06_Required_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		//Iterator<HipaaError> errorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field PWK02__AttachmentTransmissionCode is BM/EL/EM/FX/FT, then field PWK05__IdentificationCodeQualifier is required.", hipaaError.getErrorMsg());
		assertEquals("PWK*OZ*BM~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PWK_ClaimSupplementalInformation_2300%%PWK05__IdentificationCodeQualifier", hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());
		
		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field PWK02__AttachmentTransmissionCode is BM/EL/EM/FX/FT, then field PWK06__AttachmentControlNumber is required.", hipaaError.getErrorMsg());
		assertEquals("PWK*OZ*BM~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PWK_ClaimSupplementalInformation_2300%%PWK06__AttachmentControlNumber", hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*PWK*23*2300*8~CTX*CLM01:756048Q~IK4*5*66*I9~CTX*SITUATIONAL TRIGGER*PWK*23*2300*2*756~IK4*6*67*I9~CTX*SITUATIONAL TRIGGER*PWK*23*2300*2*756~IK5*R*I5~AK9*R*1*1*0~SE*14*0001~", iaSegments);
	}
	
	public void test_2300_CLM02_Negative_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_Negative_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element CLM02__TotalClaimChargeAmount, -89.93 is incorrect. The expected value is 0 or a positive value.", hipaaError.getErrorMsg());
		assertEquals("CLM*756048Q*-89.93***11:A:1**A*Y*Y~", hipaaError.getHipaaData());
		assertEquals("-89.93", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*CLM*20*2300*8~CTX*CLM01:756048Q~IK4*2*782*I12*-89.93~IK4*2*782*I12*-89.93~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}
	
	public void test_2300_CLM01_MaxLenExceed_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM01_MaxLenExceed_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("The length of the field CLM01__PatientControlNumber is 23, expected maximum length is 20.", hipaaError.getErrorMsg());
		assertEquals("CLM*756048Q1234567890123456*89.93***11:A:1**A*Y*Y~", hipaaError.getHipaaData());
		assertEquals("756048Q1234567890123456", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM01__PatientControlNumber", hipaaError.getSegmentName());
		assertEquals("01", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*CLM*20*2300*8~CTX*CLM01:756048Q1234567890123456~IK4*1*1028*5*756048Q1234567890123456~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	public void test_2010BA_NM102_1_NM108_09_required_error() throws Exception {

		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010BA_NM102_1_NM108_09_required_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		//Iterator<HipaaError> errorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM108__IdentificationCodeQualifier is required.", hipaaError.getErrorMsg());
		assertEquals("NM1*IL*1*DOE*JOHN*T**Z~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
		assertEquals("08", hipaaError.getPosition());
		
		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM109__SubscriberPrimaryIdentifier is required.", hipaaError.getErrorMsg());
		assertEquals("NM1*IL*1*DOE*JOHN*T**Z~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM109__SubscriberPrimaryIdentifier", hipaaError.getSegmentName());
		assertEquals("09", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*NM1*14*2010*8~IK4*8*66*I9~CTX*SITUATIONAL TRIGGER*NM1*14*2010*2*1065~IK4*9*67*I9~CTX*SITUATIONAL TRIGGER*NM1*14*2010*2*1065~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~", iaSegments);
	}
	
	public void test_2010AA_REF01_EI_REF02_invalid_data_error() throws Exception {

		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010AA_REF01_EI_REF02_invalid_data_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data 56-7891234 is not in valid format. Expected format for Employer's Identification Number consists of 9 digits with no separators.", hipaaError.getErrorMsg());
		assertEquals("REF*EI*56-7891234~", hipaaError.getHipaaData());
		assertEquals("56-7891234", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_BillingProviderTaxIdentification_2010AA%%REF02__BillingProviderTaxIdentificationNumber", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK3*REF*11*2010*8~IK4*2*127*I12*56-7891234~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	public void test_1000A_PER05_EX_PER06_InvalidData_error() throws Exception {

		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER05_EX_PER06_InvalidData_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("If field PER05__CommunicationNumberQualifier is EX then field PER06__CommunicationNumber is expected to have numeric value.", hipaaError.getErrorMsg());
		assertEquals("PER*IC*JANE DOE*TE*6545555555*EX*ext123~", hipaaError.getHipaaData());
		assertEquals("ext123", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER06__CommunicationNumber", hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*PER*4*1000*8~IK4*6*364*I12*ext123~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}	
	
	public void test_1000A_PER03_TE_PER04_invalidData_error() throws Exception {

		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER03_TE_PER04_invalidData_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("If field PER03__CommunicationNumberQualifier is TE then field PER04__CommunicationNumber is expected to have 10 digits.", hipaaError.getErrorMsg());
		assertEquals("PER*IC*JANE DOE*TE*ABC5555555~", hipaaError.getHipaaData());
		assertEquals("ABC5555555", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER04__CommunicationNumber", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X223A2~AK2*837*987654*005010X223A2~IK3*PER*4*1000*8~IK4*4*364*I12*ABC5555555~IK3*N4*10*2010*8~IK4*3*116*I12*17111~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}

	public void testParseValidateCorrectData() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCorrectData);
		assertEquals(1, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
	}
	
	public void testParseValidateCLMSourceCode() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCLMSourceCodeFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		//assertEquals(10, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		//assertEquals(10, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("CLM*756048Q*89.93***14:A:1**A*Y*Y~", hipaaError.getHipaaData());
		assertEquals("CLM_ClaimInformation_2300%%CLM05_HealthCareServiceLocationInformation_2300%%CLM05_01_FacilityTypeCode", hipaaError.getSegmentName());
	}
	
	public void testParseValidateInvalidDTPFormat() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileDTPDateformatFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		//assertEquals(10, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		//assertEquals(10, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		//HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(9).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, hipaaError.getErrorCode());
		assertEquals("DTP*472*D8*1996RSTU~", hipaaError.getHipaaData());
		assertEquals("DTP_DateServiceDate_2400%%DTP03__ServiceDate", hipaaError.getSegmentName());
	}
	
	public void testParseValidateInvalidSV2Missing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileSV2MissingFail);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		//assertEquals(12, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		// N403 validation added in fix18
		//HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		//assertEquals(3, segmentInfo.getNoOfSegmentErrors()); 
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		//assertEquals(12, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory DataElement: ns:SV201__ServiceLineRevenueCode", hipaaError.getErrorMsg());
		assertEquals("SV2**:99205*76.54*UN*3", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("SV2_InstitutionalServiceLine_2400", hipaaError.getSegmentName());
		assertEquals("2", hipaaError.getSnipLevel());

		//dataElementItr.next();
		hipaaDataElementValidationInfo = dataElementItr.next();
		HIPAAComponentValidationInfo hipaaComponentValidationInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		hipaaError = hipaaComponentValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory Component: ns:SV202_01_ProductOrServiceIDQualifier", hipaaError.getErrorMsg());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("SV2_InstitutionalServiceLine_2400", hipaaError.getSegmentName());
		assertEquals("1", hipaaError.getSnipLevel());
	}

	
	public void testParseValidatePairedAndRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileRequiredAndPairedFail);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(3, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(3, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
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
		assertEquals("NM1*41*2*JONES HOSPITAL*****46~", hipaaError.getHipaaData());
		assertEquals("NM1_SubmitterName_1000A%%NM109__SubmitterIdentifier", hipaaError.getSegmentName());
	}
	
	public void testParseValidateConditionalRequiredAndNotUsed() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileConditionalRequiredAndNotUsedFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		
		Iterator<HIPAADataElementValidationInfo> dataElementIterator = segmentInfo.getDataElementInfoList().iterator();
		//HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementIterator.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A", error.getSegmentName());
		
		/*segmentValidationInfo = segmentIterator.next();
		List<HIPAADataElementValidationInfo> dataElementInfoList = segmentValidationInfo.getDataElementInfoList();
		assertEquals(2, dataElementInfoList.size());*/
/*		errors = dataElementIterator.next().getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL, error.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A%%NM112", error.getSegmentName());
		assertEquals("NM1*41*2******46*12345***xyz~", error.getHipaaData());
	*/	
		errors = dataElementIterator.next().getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A%%NM112", error.getSegmentName());
		assertEquals("NM1*41*2******46*12345***xyz~", error.getHipaaData());
	}
	
	public void testParseValidateSituationalRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileStRequiredFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("NM1_SubscriberName_2010BA%%NM104__SubscriberFirstName", error.getSegmentName());
		assertEquals("NM1*IL*2*DOE*JOHN***Z*MI*030005074A~", error.getHipaaData());
		
	}

	public void testParseValidateSnipLevel3ServiceLineChargeClaimValidationError() throws Exception {
		HIPAAMessageValidationInfo validationInfo =
		        validateMessageAndGetValidationInfo(hipaaFile_Line_Charge_Amt_MisMatch_SnipLevel3_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		// WMH-519 extra erros due to new validations
		segmentIterator.next();segmentIterator.next();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("Loop_2400%%SV2_InstitutionalServiceLine_2400%%SV203__LineItemChargeAmount", error.getSegmentName());
		assertEquals("SVD*1135*55*HC:99205*123*3", error.getHipaaData());
		assertEquals("80", error.getErrorFieldData());
	}

	public void testParseValidateSnipLevel3ClaimPaymentSV203MisMatchError() throws Exception {
		//TODO
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCLMPay_SV203_MisMatch_SnipLevel3_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", error.getSegmentName());
		assertEquals("CLM*756048Q*89.93***11:A:1**A*Y*Y~", error.getHipaaData());
		assertEquals("89.93", error.getErrorFieldData());
	}
}
