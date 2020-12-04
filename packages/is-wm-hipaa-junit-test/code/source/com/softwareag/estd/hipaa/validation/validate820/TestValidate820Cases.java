package com.softwareag.estd.hipaa.validation.validate820;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class TestValidate820Cases extends HIPAABaseTest {

	private String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-valid-example-error.txt";
	private String hipaaFileRequiredAndPairedFail = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-N1-invalid-paired-and-required-error.txt";
	private String hipaaFileConditionalRequiredAndNotUsedFail = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-BPR-invalid-conditional-error.txt";
	private String hipaaFileENTRequiredFail = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-ENT-invalid-required-error.txt";
	private String hipaaFileREFRequiredMissingFail = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-REF-invalid-missing-error.txt";
	private String hipaaFileBPRPairedMissingFail = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-BPR-invalid-paired-error.txt";
	private String hipaaFileBPRCodeSourceWrongFail = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-BPR-invalid-codesource-error-1.txt";
	private String hipaaFileBPR02CodeSource327WrongFail = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-BPR02-invalid-codesource327-error-1.txt";
	private String hipaaFileN101SnipLevel = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-N1-1000A-SNIPLEVEL.txt";
	private String hipaaFileSubField = "./com/softwareag/estd/hipaa/validation/validate820/5010_820x218A1-SLN05-02-invalid-subfield-error.txt";
	public void testParseValidateCorrectData() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCorrectData);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testParseValidateInvalidREFRequiredMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileREFRequiredMissingFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("REF_PremiumReceiversIdentificationKey", hipaaError.getSegmentName());
	}
	
	public void testParseValidateInvalidBPRPairedMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileBPRPairedMissingFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElemIterator = segmentInfoList.get(0).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElemIterator.next();
		Set<HipaaError> errors = hipaaDataElementValidationInfo.getErrors();
		hipaaDataElementValidationInfo = dataElemIterator.next();
		errors.addAll(hipaaDataElementValidationInfo.getErrors());
		assertEquals(2, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			HipaaError error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED)) {
				assertEquals("The rule validation for P0607 failed.", error1.getErrorMsg());
				assertEquals("BPR_FinancialInformation%%BPR06__DepositoryFinancialInstitutionDFIIdentificationNumberQualifier", error1.getSegmentName());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED)) {
				assertEquals("BPR*U*20000*C*ACH*CCP**000000204*DA*1234587*1231555555**01*000000204*DA*99887766*20070620~", error1.getHipaaData());
				assertEquals("2", error1.getSnipLevel());
				assertEquals("BPR_FinancialInformation%%BPR06__DepositoryFinancialInstitutionDFIIdentificationNumberQualifier", error1.getSegmentName());
			} else {
				fail("Unknown Error");
			}
		}

	}
	//WMH-176 
	public void testParseValidateInvalidCodesource327() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileBPR02CodeSource327WrongFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());		
	}
	//WMH-185
	public void testParseValidateInvalidSnipLevel() throws Exception {
			HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileN101SnipLevel);
			
			HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
			HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
			HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
			List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
			HIPAASegmentValidationInfo hipaaSegmentValidationInfo = segmentInfoList.iterator().next();
			HIPAADataElementValidationInfo hipaaDataElementValidationInfo = hipaaSegmentValidationInfo.getDataElementInfoList().iterator().next();
			HipaaError hipaaError2 = hipaaDataElementValidationInfo.getErrors().iterator().next();
			int snipLevelOne = Integer.valueOf(hipaaError2.getSnipLevel());
			assertEquals(1, snipLevelOne);
			
			HipaaError hipaaError = segmentInfoList.get(1).getErrors().iterator().next();
			int snipLevelTwo = Integer.valueOf(hipaaError.getSnipLevel());
			assertEquals(2, snipLevelTwo);	
			
				
		}
	
	public void testParseValidateInvalidCodesource() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileBPRCodeSourceWrongFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("The value [00000011204] is not present in the code source 4", hipaaError.getErrorMsg());
		assertEquals("BPR_FinancialInformation%%BPR07__OriginatingDepositoryFinancialInstitutionDFIIdentifier", hipaaError.getSegmentName());		
	}
	
	public void testParseValidatePairedAndRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileRequiredAndPairedFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(2, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(2, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(2, transactionValidationInfo.getNoOfTransactionErrors());
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		List<HIPAADataElementValidationInfo> hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList();
		HipaaError hipaaError = hipaaDataElementValidationInfo.get(0).getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("N1_PremiumReceiversName_1000A%%N102__PremiumReceiversLastOrOrganizationName", hipaaError.getSegmentName());
		//hipaaDataElementValidationInfo = segmentInfoList.get(1).getDataElementInfoList().iterator().next();
		hipaaError = hipaaDataElementValidationInfo.get(1).getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("N1*PE***998216353~", hipaaError.getHipaaData());
		assertEquals("N1_PremiumReceiversName_1000A%%N103__IdentificationCodeQualifier", hipaaError.getSegmentName());
	}
	
	public void testParseValidateConditionalRequiredAndNotUsed() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileConditionalRequiredAndNotUsedFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		Iterator<HIPAADataElementValidationInfo> dataElemIterator = segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElemIterator.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		dataElementValidationInfo = dataElemIterator.next();
		errors.addAll(dataElementValidationInfo.getErrors());
		assertEquals(2, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			HipaaError error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL)) {
				assertEquals("The rule validation for C0809 failed.", error1.getErrorMsg());
				assertEquals("BPR_FinancialInformation%%BPR09__SenderBankAccountNumber", error1.getSegmentName());
				assertEquals("BPR*U*20000*C*ACH*CCP*01*000000204*DA**1231555555**01*000000204*DA*99887766*20070620~", error1.getHipaaData());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED)) {
				assertEquals("BPR*U*20000*C*ACH*CCP*01*000000204*DA**1231555555**01*000000204*DA*99887766*20070620~", error1.getHipaaData());
				assertEquals("2", error1.getSnipLevel());
				assertEquals("BPR_FinancialInformation%%BPR09__SenderBankAccountNumber", error1.getSegmentName());
				assertEquals("U", error1.getErrorFieldData());
			} else {
				fail("Unknown Error");
			}
		}
	}
	//WMH-208 :: VHEGDE :: added for subfield error, segment was not constructing properly
	public void testParseValidateSubFields() throws Exception {
		
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileSubField);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
	
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getComponentInfoList().iterator().next().getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("SLN_MemberCount_2315A%%SLN05_CompositeUnitOfMeasure_2315A%%SLN05_02", error.getSegmentName());
		assertEquals("SLN*1**O*5*PR:1~", error.getHipaaData());
		assertEquals("05", error.getPosition());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", error.getErrorMsg());
	}
	
	public void testParseValidateENTRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileENTRequiredFail);
		assertEquals(4, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		segmentIterator.next(); segmentIterator.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("ENT_OrganizationSummaryRemittance_2000A", error.getSegmentName());
	}
}
