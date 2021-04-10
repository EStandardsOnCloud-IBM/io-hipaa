package com.softwareag.estd.hipaa.validation.validate837Dental;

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

public class TestValidate837DentalCases extends HIPAABaseTest {

	private String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-valid-example.txt";
	private String hipaaFileRequiredAndPairedFail = "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A-Required-and-Paired-Fail.txt";
	private String hipaaFileConditionalRequiredAndNotUsedFail = "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A-Conditional-Required-And-Not-Used-Fail.txt";
	private String hipaaFileStRequiredFail = "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2010BA-Situational-Required-Fail.txt";
	private String hipaaFilePERPairedMissing = "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A-PER-invalid-paired-missing-fail.txt";
	private String hipaaFile_Line_Charge_Amt_MisMatch_SnipLevel3_Error =
	        "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-Multiple-2400-SV302-2430-CAS-SVD02-Service_Line_SNIPLEVEL-3.dat";
	private String hipaaFileCLMPay_SV203_MisMatch_SnipLevel3_Error =
	        "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-Multiple-2320-AMT02-2430-SUM_SVD02_SNIPLEVEL-3.dat";

	
	private String _2010BA_NM102_1_NM108_09_required_error =
	        "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2010BA_NM102_1_NM108_09_required_error.dat";
	private String _2010AA_REF01_EI_REF02_invalid_data_error =
	        "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2010AA_REF01_EI_REF02_invalid_data_error.dat";
	private String _2010AA_REF01_SY_REF02_invalid_data_error =
	        "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2010AA_REF01_SY_REF02_invalid_data_error.dat";
	private String _2010AA_REF01_1G_REF02_invalid_data_error =
	        "./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2010AA_REF01_1G_REF02_invalid_data_error.dat";
	private String _2300_CLM01_MaxLenExceed_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2300_CLM01_MaxLenExceed_error.dat";
	private String _2300_CLM02_Negative_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2300_CLM02_Negative_error.dat";
	private String _2300_PWK02_BM_PWK05_06_Required_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2300_PWK02_BM_PWK05_06_Required_error.dat";
	private String _1000A_PER03_TE_PER04_Invalid_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A_PER03_TE_PER04_Invalid_error.dat";
	private String _1000A_PER05_EX_PER06_Invalid_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A_PER05_EX_PER06_Invalid_error.dat";
	private String _2300_DN104_Invalid_Code_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2300_DN104_Invalid_Code_error.dat";
	private String _2300_SAEC_REF02_Invalid_Code_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2300_SAEC_REF02_Invalid_Code_error.dat";
	private String _2330B_OPCAI_REF02_Invalid_Code_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2330B_OPCAI_REF02_Invalid_Code_error.dat";
	private String _2400_SV302_Negative_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2400_SV302_Negative_error.dat";
	private String _2430_SVD02_Negative_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2430-SVD02_Negative_error.dat";
	private String _2430_SVD05_MaxLen_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2430_SVD05_MaxLen_error.dat";
	
	private String _2300_PWK06_MaxLen_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2300_PWK06_MaxLen_Error.dat";
	
	private String _1000A_PER03_EM_PER05_Invalid_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A_PER03_EM_PER05_Invalid_error.dat";
	public void test_1000A_PER03_EM_PER05_Invalid_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER03_EM_PER05_Invalid_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, hipaaError.getErrorCode());
		assertEquals("Value of data element PER05__CommunicationNumberQualifier is incorrect. If field PER03__CommunicationNumberQualifier is not TE, then field PER05__CommunicationNumberQualifier should not be EX.", hipaaError.getErrorMsg());
		assertEquals("PER*IC*JERRY*EM*ABC@ABC.COM*EX*123~", hipaaError.getHipaaData());
		assertEquals("EX", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER05__CommunicationNumberQualifier", hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*PER*4*1000*8~IK4*5*365*7*EX~CTX*SITUATIONAL TRIGGER*PER*4*1000*3*365~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	
	private String _1000A_PER05_EM_PER07_Invalid_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A_PER05_EM_PER07_Invalid_error.dat";
	public void test_1000A_PER05_EM_PER07_Invalid_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER05_EM_PER07_Invalid_error),null,validateOutput);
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
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, hipaaError.getErrorCode());
		assertEquals("Value of data element PER07__CommunicationNumberQualifier is incorrect. If field PER05__CommunicationNumberQualifier is not TE, then field PER07__CommunicationNumberQualifier should not be EX.", hipaaError.getErrorMsg());
		assertEquals("PER*IC*JERRY*TE*1234567890*EM*ABC@ABC.COM*EX*123~", hipaaError.getHipaaData());
		assertEquals("EX", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER07__CommunicationNumberQualifier", hipaaError.getSegmentName());
		assertEquals("07", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*PER*4*1000*8~IK4*7*365*7*EX~CTX*SITUATIONAL TRIGGER*PER*4*1000*5*365~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}
	
	
	private String _1000A_PER05_EM_PER06_Invalid_error = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A_PER05_EM_PER06_Invalid_error.dat";
	public void test_1000A_PER05_EM_PER06_Invalid_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER05_EM_PER06_Invalid_error),null,validateOutput);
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
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element PER06__CommunicationNumber, EXT123 is incorrect. Expected value is valid email address when field PER05__CommunicationNumberQualifier is EM.", hipaaError.getErrorMsg());
		assertEquals("PER*IC*JERRY*TE*6783149999*EM*EXT123~", hipaaError.getHipaaData());
		assertEquals("EXT123", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER06__CommunicationNumber", hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*PER*4*1000*8~IK4*6*364*I12*EXT123~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	private String _1000A_PER05_EM_PER06_valid_NoError = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-1000A_PER05_EM_PER06_valid_noError.dat";
	public void test_1000A_PER05_EM_PER06_valid_NoError() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER05_EM_PER06_valid_NoError),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(1, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*8*0001~", iaSegments);
	}
	
	
	private String _2010AA_N407_present_E0207_C0407_error_2 = 
			"./com/softwareag/estd/hipaa/validation/validate837Dental/5010_837x224A2-2010AA-N407-invalid-N407-present-E0207-C0407-error-2.dat";
	public void test_2010AA_N407_present_E0207_C0407_error_2() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010AA_N407_present_E0207_C0407_error_2),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(0).getDataElementInfoList().iterator();
		//Iterator<HipaaError> errorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		//hipaaDataElementValidationInfoItr.next();// N403 validation added in fix18
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, hipaaError.getErrorCode());
		assertEquals("The rule validation for E0207 failed.", hipaaError.getErrorMsg());
		assertEquals("N4*MIAMI*MO*33111****DZ~", hipaaError.getHipaaData());
		//assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("N4_BillingProviderCityStateZIPCode_2010AA%%N402__BillingProviderStateOrProvinceCode", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		hipaaDataElementValidationInfoItr.next();// N403 validation added in fix18
		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL, hipaaError.getErrorCode());
		assertEquals("The rule validation for C0704 failed.", hipaaError.getErrorMsg());
		assertEquals("N4*MIAMI*MO*33111****DZ~", hipaaError.getHipaaData());
		//assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("N4_BillingProviderCityStateZIPCode_2010AA%%N404__CountryCode", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field N404__CountryCode is not present then N407__CountrySubdivisionCode should not be used.", hipaaError.getErrorMsg());
		assertEquals("N4*MIAMI*MO*33111****DZ~", hipaaError.getHipaaData());
		assertEquals("DZ", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("N4_BillingProviderCityStateZIPCode_2010AA%%N407__CountrySubdivisionCode", hipaaError.getSegmentName());
		assertEquals("07", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*2*156*10~IK4*3*116*I12*33111~IK4*4*26*2~IK4*7*1715*I13*DZ~CTX*SITUATIONAL TRIGGER*N4*9*2010*4*26~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);

	}
	
	public void test_2300_PWK06_MaxLen_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_PWK06_MaxLen_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(12, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
	}
	
	public void test_2430_SVD05_MaxLen_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2430_SVD05_MaxLen_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(6, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(5, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(3).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element SVD05__PaidServiceUnitCount, 3.1234 is incorrect. Maximum number of digits allowed to the right of decimal is 3.", hipaaError.getErrorMsg());
		assertEquals("SVD*1135*90*AD:abc135**3.1234~", hipaaError.getHipaaData());
		assertEquals("3.1234", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SVD_LineAdjudicationInformation_2430%%SVD05__PaidServiceUnitCount", hipaaError.getSegmentName());
		assertEquals("05", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK3*SBR*28*2320*8~CTX*CLM01:26403774~IK4*4*93*I12*STATE TEACHERS~CTX*SITUATIONAL TRIGGER*SBR*28*2320*3*127~IK3*SBR*37*2320*8~CTX*CLM01:26403774~IK4*2*782*I12*140~IK4*4*93*I12*STATE TEACHERS~CTX*SITUATIONAL TRIGGER*SBR*37*2320*3*127~IK3*SVD*50*2430*8~CTX*CLM01:26403774~IK4*5*380*I12*3.1234~IK3*SV3*58*2400*8~CTX*CLM01:26403774~IK4*2*782*I12*200~IK5*R*I5~AK9*R*1*1*0~SE*23*0001~", iaSegments);
	}
	
	public void test_2430_CLM02_Mismatch_error() throws Exception {
		// WMH-519 Updated issue as removed SVD02 value negative check and checking for the new rule added for CLM02
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2430_SVD02_Negative_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(7, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(5, segmentInfoList.size());  // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, hipaaError.getErrorCode());
		assertEquals("Data Element CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmounts value 400 does not match the value 395 calculated from [sum of paid amount AMT02 in loop 2320]plus[claim adjustment CAS in 2320 and 2430] for the payer Id 9900 of the Claim Submit Identifier 26403774.", hipaaError.getErrorMsg());
		assertEquals("AMT*D*140~", hipaaError.getHipaaData());
		assertEquals("140", hipaaError.getErrorFieldData());
		assertEquals("3", hipaaError.getSnipLevel());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK3*SBR*28*2320*8~CTX*CLM01:26403774~IK4*2*782*I12*140~IK4*4*93*I12*STATE TEACHERS~CTX*SITUATIONAL TRIGGER*SBR*28*2320*3*127~IK3*SBR*37*2320*8~CTX*CLM01:26403774~IK4*2*782*I12*140~IK4*4*93*I12*STATE TEACHERS~CTX*SITUATIONAL TRIGGER*SBR*37*2320*3*127~IK3*SV3*46*2400*8~CTX*CLM01:26403774~IK4*2*782*I12*200~IK3*SV3*58*2400*8~CTX*CLM01:26403774~IK4*2*782*I12*200~IK5*R*I5~AK9*R*1*1*0~SE*24*0001~", iaSegments);
	}
	
	public void test_2400_SV302_Negative_error() throws Exception {
		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2400_SV302_Negative_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, segmentInfoList.size()); // N403 validation added in fix18
		
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(3).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element SV302__LineItemChargeAmount, -200 is incorrect. The expected value is 0 or a positive value.", hipaaError.getErrorMsg());
		assertEquals("SV3*AD:ABC*-200****2~", hipaaError.getHipaaData());
		assertEquals("-200", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("SV3_DentalService_2400%%SV302__LineItemChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*3~IK3*CLM*21*2300*8~CTX*CLM01:26403774~IK4*2*782*I12*200~IK3*SV3*30*2400*8~CTX*CLM01:26403774~IK4*2*782*I12*-200~IK5*R*I5~AK9*R*1*1*0~SE*15*0001~", iaSegments);
	}
	
	public void test_2330B_OPCAI_REF02_Invalid_Code_error() throws Exception {

		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2330B_OPCAI_REF02_Invalid_Code_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment		
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment		
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, hipaaError.getErrorCode());
		assertEquals("Value of element REF02__OtherPayerClaimAdjustmentIndicator, K is incorrect. Valid values are [Y].", hipaaError.getErrorMsg());
		assertEquals("REF*T4*K~", hipaaError.getHipaaData());
		assertEquals("K", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_OtherPayerClaimAdjustmentIndicator_2330B%%REF02__OtherPayerClaimAdjustmentIndicator", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment		
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*3~IK3*REF*29*2330*8~CTX*CLM01:26403774~IK4*2*127*7*K~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}
	
	public void test_2300_SAEC_REF02_Invalid_Code_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_SAEC_REF02_Invalid_Code_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18
		
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList().iterator().next();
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
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*3~IK3*REF*23*2300*8~CTX*CLM01:26403774~IK4*2*127*7*111222333444~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}
	
	public void test_2300_DN104_Invalid_Code_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_DN104_Invalid_Code_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		 
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18
		
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_CODE, hipaaError.getErrorCode());
		assertEquals("Value of element DN104__OrthodonticTreatmentIndicator, U is incorrect. Valid values are [Y].", hipaaError.getErrorMsg());
		assertEquals("DN1****U~", hipaaError.getHipaaData());
		assertEquals("U", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("DN1_OrthodonticTotalMonthsOfTreatment_2300%%DN104__OrthodonticTreatmentIndicator", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*3~IK3*DN1*23*2300*8~CTX*CLM01:26403774~IK4*4*352*7*U~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}
	
	public void test_1000A_PER05_EX_PER06_Invalid_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER05_EX_PER06_Invalid_error),null,validateOutput);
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
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("If field PER05__CommunicationNumberQualifier is EX then field PER06__CommunicationNumber is expected to have numeric value.", hipaaError.getErrorMsg());
		assertEquals("PER*IC*JERRY*TE*6783149999*EX*EXT123~", hipaaError.getHipaaData());
		assertEquals("EXT123", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER06__CommunicationNumber", hipaaError.getSegmentName());
		assertEquals("06", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*PER*4*1000*8~IK4*6*364*I12*EXT123~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	public void test_1000A_PER03_TE_PER04_Invalid_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_1000A_PER03_TE_PER04_Invalid_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(2, validationInfo.getTotalNumberOfErrors()); // N403 validation Error added in fix 18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("If field PER03__CommunicationNumberQualifier is TE then field PER04__CommunicationNumber is expected to have 10 digits.", hipaaError.getErrorMsg());
		assertEquals("PER*IC*JERRY*TE*ABC149999~", hipaaError.getHipaaData());
		assertEquals("ABC149999", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER04__CommunicationNumber", hipaaError.getSegmentName());
		assertEquals("04", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*PER*4*1000*8~IK4*4*364*I12*ABC149999~IK3*N4*9*2010*8~IK4*3*116*I12*33111~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	public void test_2300_PWK02_BM_PWK05_06_Required_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_PWK02_BM_PWK05_06_Required_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment		
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment		
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(2).getDataElementInfoList().iterator();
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
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment		
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*3~IK3*PWK*23*2300*8~CTX*CLM01:26403774~IK4*5*66*I9~CTX*SITUATIONAL TRIGGER*PWK*23*2300*2*756~IK4*6*67*I9~CTX*SITUATIONAL TRIGGER*PWK*23*2300*2*756~IK5*R*I5~AK9*R*1*1*0~SE*15*0001~", iaSegments);
	}
	
	public void test_2300_CLM02_Negative_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM02_Negative_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(4, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, segmentInfoList.size()); // N403 validation added in fix18
		
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(2).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_INVALID_DATA, hipaaError.getErrorCode());
		assertEquals("Value of element CLM02__TotalClaimChargeAmount, -200 is incorrect. The expected value is 0 or a positive value.", hipaaError.getErrorMsg());
		assertEquals("CLM*26403774*-200***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("-200", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*3~IK3*CLM*21*2300*8~CTX*CLM01:26403774~IK4*2*782*I12*-200~IK4*2*782*I12*-200~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~", iaSegments);
	}
	
	public void test_2300_CLM01_MaxLenExceed_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2300_CLM01_MaxLenExceed_error),null,validateOutput);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("The length of the field CLM01__PatientControlNumber is 23, expected maximum length is 20.", hipaaError.getErrorMsg());
		assertEquals("CLM*26403774123456789012341*200***11:B:1*Y*A*Y*I~", hipaaError.getHipaaData());
		assertEquals("26403774123456789012341", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("CLM_ClaimInformation_2300%%CLM01__PatientControlNumber", hipaaError.getSegmentName());
		assertEquals("01", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment		
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*CLM*22*2300*8~CTX*CLM01:26403774123456789012341~IK4*1*1028*5*26403774123456789012341~IK5*R*I5~AK9*R*1*1*0~SE*11*0001~", iaSegments);
	}

	public void test_2010AA_REF01_1G_REF02_invalid_data_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010AA_REF01_1G_REF02_invalid_data_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		// Updated for the changes done for the missing error found as part of issue WMH-542, extra error for missing required REF segment
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation added in fix18
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data 58-7654321 is not in valid format. Expected format for UPIN number consists of '1 alpha and 5 digit or one of the values RES000, VAD000, PHS000, RET000, INT000, SLF000, OTH000'.", hipaaError.getErrorMsg());
		assertEquals("REF*1G*58-7654321~", hipaaError.getHipaaData());
		assertEquals("58-7654321", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_BillingProviderUPINLicenseInformation_2010AA%%REF02__BillingProviderLicenseAndorUPINInformation", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*8~IK4*2*127*I12*58-7654321~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	public void test_2010AA_REF01_SY_REF02_invalid_data_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010AA_REF01_SY_REF02_invalid_data_error),null,validateOutput);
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
		assertEquals("The data 587-65-4321 is not in valid format. Expected format for Social Security Number consists of 9 digits with no separators.", hipaaError.getErrorMsg());
		assertEquals("REF*SY*587-65-4321~", hipaaError.getHipaaData());
		assertEquals("587-65-4321", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_BillingProviderTaxIdentification_2010AA%%REF02__BillingProviderTaxIdentificationNumber", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*8~IK4*2*127*I12*587-65-4321~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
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
		assertEquals("The data 58-7654321 is not in valid format. Expected format for Employer's Identification Number consists of 9 digits with no separators.", hipaaError.getErrorMsg());
		assertEquals("REF*EI*58-7654321~", hipaaError.getHipaaData());
		assertEquals("58-7654321", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("REF_BillingProviderTaxIdentification_2010AA%%REF02__BillingProviderTaxIdentificationNumber", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*REF*10*2010*8~IK4*2*127*I12*58-7654321~IK5*R*I5~AK9*R*1*1*0~SE*10*0001~", iaSegments);
	}
	
	public void test_2010BA_NM102_1_NM108_09_required_error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2010BA_NM102_1_NM108_09_required_error),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println(xmlReport);
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());  // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());  // N403 validation added in fix18
		
		Iterator<HIPAADataElementValidationInfo> hipaaDataElementValidationInfoItr = segmentInfoList.get(1).getDataElementInfoList().iterator();
		//Iterator<HipaaError> errorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		HipaaError hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM108__IdentificationCodeQualifier is required.", hipaaError.getErrorMsg());
		assertEquals("NM1*IL*1*SMITH*JANE*X**Z~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
		assertEquals("08", hipaaError.getPosition());
		
		hipaaError = hipaaDataElementValidationInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM109__SubscriberPrimaryIdentifier is required.", hipaaError.getErrorMsg());
		assertEquals("NM1*IL*1*SMITH*JANE*X**Z~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("NM1_SubscriberName_2010BA%%NM109__SubscriberPrimaryIdentifier", hipaaError.getSegmentName());
		assertEquals("09", hipaaError.getPosition());
		
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HC*20213*005010X224A2~AK2*837*0002*005010X224A2~IK3*N4*9*2010*8~IK4*3*116*I12*00911~IK3*NM1*13*2010*8~IK4*8*66*I9~CTX*SITUATIONAL TRIGGER*NM1*13*2010*2*1065~IK4*9*67*I9~CTX*SITUATIONAL TRIGGER*NM1*13*2010*2*1065~IK5*R*I5~AK9*R*1*1*0~SE*13*0001~", iaSegments);
	}
	
	public void testParseValidateCorrectData() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCorrectData);
		assertEquals(1, validationInfo.getTotalNumberOfErrors()); // N403 validation Error added in fix 18
	}
	
	public void testParseValidateInvalidPERPairedMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFilePERPairedMissing);
		assertEquals(3, validationInfo.getTotalNumberOfErrors()); // N403 validation added in fix18
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfoList.get(0).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory DataElement: ns:PER03__CommunicationNumberQualifier", hipaaError.getErrorMsg());
		assertEquals("PER_SubmitterEDIContactInformation_1000A", hipaaError.getSegmentName());
		
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("PER*IC*JERRY**7176149999~", hipaaError.getHipaaData());
		assertEquals("The rule validation for P0304 failed.", hipaaError.getErrorMsg());
		assertEquals("PER_SubmitterEDIContactInformation_1000A%%PER03__CommunicationNumberQualifier", hipaaError.getSegmentName());
	}
	
	public void testParseValidatePairedAndRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileRequiredAndPairedFail);
		// N403 validation Error added in fix 18
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(3, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(3, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(3, transactionValidationInfo.getNoOfTransactionErrors());
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfoList.get(0).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A", hipaaError.getSegmentName());
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("NM1*41*2*PREMIER BILLING SERVICE******567890~", hipaaError.getHipaaData());
		assertEquals("NM1_SubmitterName_1000A%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
	}
	
	public void testParseValidateConditionalRequiredAndNotUsed() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileConditionalRequiredAndNotUsedFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size()); // N403 validation Error added in fix 18
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		Iterator<HIPAADataElementValidationInfo> dataElementInfoItr = segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementInfoItr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A", error.getSegmentName());
		
		/*segmentValidationInfo = segmentIterator.next();
		List<HIPAADataElementValidationInfo> dataElementInfoList = segmentValidationInfo.getDataElementInfoList();
		assertEquals(2, dataElementInfoList.size());
		errors = dataElementInfoList.get(0).getErrors();*/
		dataElementValidationInfo = dataElementInfoItr.next();
		errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_SubmitterName_1000A%%NM112", error.getSegmentName());
		assertEquals("NM1*41*2******46*567890***Billing~", error.getHipaaData());
	}
	
	public void testParseValidateSituationalRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileStRequiredFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); // N403 validation Error added in fix 18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("NM1_SubscriberName_2010BA%%NM104__SubscriberFirstName", error.getSegmentName());
		assertEquals("NM1*IL*2*SMITH*JANE***Z*MI*JS00111223333~", error.getHipaaData());
		
	}

	public void testParseValidateSnipLevel3ServiceLineChargeClaimValidationError() throws Exception {
		HIPAAMessageValidationInfo validationInfo =
		        validateMessageAndGetValidationInfo(hipaaFile_Line_Charge_Amt_MisMatch_SnipLevel3_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		//WMH-519
		segmentIterator.next();segmentIterator.next();
		segmentIterator.next();  // N403 validation Error added in fix 18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("Loop_2400%%SV3_DentalService_2400%%SV302__LineItemChargeAmount", error.getSegmentName());
		assertEquals("SVD*9900*90*AD:abc135**3", error.getHipaaData());
		assertEquals("200", error.getErrorFieldData());
	}

	public void testParseValidateSnipLevel3ClaimPaymentAMT02MisMatchError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCLMPay_SV203_MisMatch_SnipLevel3_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();

		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		// WMH-519
		segmentIterator.next();
		segmentIterator.next(); // N403 validation Error added in fix 18
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, error.getErrorCode());
		assertEquals("AMT_CoordinationOfBenefitsCOBPayerPaidAmount_2320%%AMT02__PayerPaidAmount", error.getSegmentName());
		assertEquals("AMT*D*140~", error.getHipaaData());
		assertEquals("140", error.getErrorFieldData());
	}

}
