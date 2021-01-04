package com.softwareag.estd.hipaa.validation.validate834;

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

public class TestValidate834Cases extends HIPAABaseTest {

	private String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-valid-example-error.txt";
	private String hipaaFilePairedFail = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-NM1-invalid-paired-missing-error.txt";
	private String hipaaFileConditionalRequiredAndNotUsedFail = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-BGN-invalid-conditional-present-error.txt";
	private String hipaaFileStRequiredFail = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-NM1-invalid-situational-missing-error.txt";
	private String hipaaFileREFRequiredMissingFail = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-REF-invalid-required-missing.txt";
	private String hipaaFileDMGPairedMissingFail = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-DMG-invalid-paired-missing-error.txt";
	private String hipaaFileINSMissingFail = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-INS-invalid-paired-missing-error.txt";
	private String hipaaFileN1LoopMoreCount = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-N1-1000C-invalid-loop-max-count.txt";
	private String hipaaFileNm1PrefixMissing = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-NM1-2100D-invalid-prefix-missing.txt";
	private String hipaaFileNM1Loop2100E = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-NM1-2100E-not-recognizing.txt";
	private String hipaaLUI04Situational = "./com/softwareag/estd/hipaa/validation/validate834/5010_834x220A1-LUI-04-present-LUI02-or-LUI03-required-error-1.txt";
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
		assertEquals("Missing Mandatory DataElement: ns:REF02__SubscriberIdentifier", hipaaError.getErrorMsg());
		assertEquals("REF_SubscriberIdentifier_2000", hipaaError.getSegmentName());
	}
	
	public void testParseValidateLUI04SituationalRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaLUI04Situational);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("LUI_MemberLanguage_2100A%%LUI03__LanguageDescription", hipaaError.getSegmentName());
	}
	
	public void testParseValidateInvalidDMGPairedMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileDMGPairedMissingFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataelementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataelementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory DataElement: ns:DMG01__DateTimePeriodFormatQualifier", hipaaError.getErrorMsg());
		assertEquals("DMG_MemberDemographics_2100A", hipaaError.getSegmentName());
		
		hipaaDataElementValidationInfo = dataelementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P0102 failed.", hipaaError.getErrorMsg());
		assertEquals("DMG_MemberDemographics_2100A%%DMG01__DateTimePeriodFormatQualifier", hipaaError.getSegmentName());
	}
	
	public void testParseValidateInvalidINSMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileINSMissingFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P1112 failed.", hipaaError.getErrorMsg());
		assertEquals("INS_MemberLevelDetail_2000%%INS11__DateTimePeriodFormatQualifier", hipaaError.getSegmentName());
}
	
	public void testParseValidatePaired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFilePairedFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("NM1*IL*1*DOE*JOHN*P****123456789~", hipaaError.getHipaaData());
		assertEquals("NM1_MemberName_2100A%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
	}
	
	public void testParseValidateConditionalRequiredAndNotUsed() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileConditionalRequiredAndNotUsedFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataelementItr = segmentInfo.getDataElementInfoList().iterator();
		/*terator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();*/
		HIPAADataElementValidationInfo dataElementValidationInfo = dataelementItr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("BGN_BeginningSegment", error.getSegmentName());
		
		/*segmentValidationInfo = segmentIterator.next();
		List<HIPAADataElementValidationInfo> dataElementInfoList = segmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());*/
		errors = dataelementItr.next().getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL, error.getErrorCode());
		assertEquals("BGN_BeginningSegment%%BGN04__TransactionSetCreationTime", error.getSegmentName());
		assertEquals("BGN*00*12456*19980520**AD***2~", error.getHipaaData());
	}
	//for WMH-162 2100E loop was not recognizing due to error in parser
	public void testParseValidateNotRecogniting2100E() throws Exception {
			HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileNM1Loop2100E);	
			HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
			HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
			HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
			List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
			assertEquals(0, segmentInfoList.size());	
		}
	//for WMH-160 null pointer exception for 1000C loop more count
	public void testParseValidateInvalidN1Loop1000cMoreCount() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileN1LoopMoreCount);
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HipaaError hipaaError = segmentInfoList.get(0).getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED, hipaaError.getErrorCode());
		assertEquals("This segment has a maximum use of limit 2", hipaaError.getErrorMsg());
		assertEquals("Loop_1000C%%N1_TPABrokerName_1000C", hipaaError.getSegmentName());
	}
	//for WMH-161 in 2100D loop even if NM105,NM106 and NM107 is missing then error should not come
	public void testParseValidateInvalidNM1Loop2100Dprefix() throws Exception {
			HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileNm1PrefixMissing);
			
			HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
			HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
			HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
			List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
			assertEquals(segmentInfoList. size(), 2);

			/*HipaaError hipaaError = segmentInfoList.get(0).getErrors().iterator().next();
			assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED, hipaaError.getErrorCode());
			assertEquals("This segment has a maximum use of limit 2", hipaaError.getErrorMsg());
			assertEquals("Loop_1000C%%N1_TPABrokerName_1000C", hipaaError.getSegmentName());*/
	}
	public void testParseValidateSituationalRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileStRequiredFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		Set<HipaaError> errors = transactionValidationInfo.getErrors();
		assertEquals(0, errors.size());
		//No need of situation required here
//		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
//		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
//		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
//		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
//		assertEquals(1, errors.size());
//		HipaaError error = errors.iterator().next();
//		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
//		assertEquals("NM1_MemberName_2100A%%Field_02", error.getSegmentName());
//		assertEquals("NM1*IL*2*DOE**P***ZZ*223456789~", error.getHipaaData());
		
	}
}
