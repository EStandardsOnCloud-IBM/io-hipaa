package com.softwareag.estd.hipaa.validation.validate278A3;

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

public class TestValidate278A3Cases extends HIPAABaseTest {

	private String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278A3x217-valid-example-error-0.txt";
	private String hipaaFileSV2InvalidCodesourceFail = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278A3x217-SV2-invalid-codesource-error.txt";
	private String hipaaFileTxnNotSupportedFail = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278A3x217-Txn_Not-Supported-error.txt";
	private String hipaaFileWrong278ResponseFail = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278A3x217-Wrong-278-Response-error.txt";
	private String hipaaFileHIDateFormatFail = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278A3x217-HI-invalid-dateformat-HI01_04-error.txt";
	private String hipaaFileHSDPairedMissingFail = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278A3x217-HSD-invalid-paired-error.txt";
	private String hipaaFileUMCodeSourceWrongFail = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278A3x217-UM-invalid-codesource-error.txt";
	
	public void testParseValidateCorrectData() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCorrectData);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testParseValidateInvalidHIDateFOrmatError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileHIDateFormatFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, hipaaError.getErrorCode());
		assertEquals("The data [00000000] is either not in the date format CCYYMMDD as suggested by HI01_03_DateTimePeriodFormatQualifier = D8 or end date is earlier than the start date.", hipaaError.getErrorMsg());
		assertEquals("HI01_HealthCareCodeInformation_2000E%%HI01_04_DiagnosisDate", hipaaError.getSegmentName());
	}
	
	public void testParseValidateInvalidHSDPairedMissing() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileHSDPairedMissingFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P0102 failed.", hipaaError.getErrorMsg());
		assertEquals("HSD_HealthCareServicesDelivery_2000E%%HSD02__ServiceUnitCount", hipaaError.getSegmentName());
	}
	
	public void testParseValidateUMInvalidCodesource() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileUMCodeSourceWrongFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("The value [00] is not present in the code source 237", hipaaError.getErrorMsg());
		assertEquals("UM04_HealthCareServiceLocationInformation_2000E%%UM04_01_FacilityTypeCode", hipaaError.getSegmentName());		
		assertEquals("01", hipaaError.getPosition());
	}
	
	public void testParseValidateInvalidTxnNotSupported() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileTxnNotSupportedFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Set<HipaaError> hipaaErrorList = transactionValidationInfo.getErrors();
		HipaaError hipaaError = hipaaErrorList.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_TXN_SET_NOT_SUPPORTED, hipaaError.getErrorCode());
		assertEquals("The module does not support theTransaction [000] belonging to the Group [HI].", hipaaError.getErrorMsg());
		assertEquals("ST", hipaaError.getSegmentName());
	}
	
	public void testParseValidateUnIdentifiedData() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileWrong278ResponseFail);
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
		Set<HipaaError> hipaaErrorList = segmentInfoList.get(0).getErrors();
		HipaaError hipaaError = hipaaErrorList.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA, hipaaError.getErrorCode());
	}
	
	public void testParseValidateSV2InvalidCodeSource() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileSV2InvalidCodesourceFail);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = segmentInfoList.get(0).getDataElementInfoList().iterator().next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();	
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("The value [00000] is not present in the code source 130", hipaaError.getErrorMsg());
		assertEquals("SV202_CompositeMedicalProcedureIdentifier_2000F%%SV202_02_ProcedureCode", hipaaError.getSegmentName());
		assertEquals("02", hipaaError.getPosition());
	}
	
	String missingCR516 = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278x217A3-invalid-CR516-required-error-1.dat";
	public void testMissingCR516() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(missingCR516);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("CR5_HomeOxygenTherapyInformation_2000E%%CR516__PortableOxygenSystemFlowRate", error1.getSegmentName());
		assertEquals("CR5***D***1***********A~", error1.getHipaaData());
	}
	
	String missingHCR02 = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278x217A3-invalid-HCR02-required-error-1.dat";
	public void testMissingHCR02() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(missingHCR02);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("HCR_HealthCareServicesReview_2000E%%HCR02__ReviewIdentificationNumber", error1.getSegmentName());
		assertEquals("HCR*A6~", error1.getHipaaData());
	}
	
	String requiredPER03_04IfPER02NotPresent = "./com/softwareag/estd/hipaa/validation/validate278A3/5010_278x217A3-invalid-PER03-and-PER04-required-error-2.dat";
	public void testRequiredPER03_04IfPER02NotPresent() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(requiredPER03_04IfPER02NotPresent);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataElementItr =  segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementItr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("PER_ProviderContactInformation_2010EA%%PER03__CommunicationNumberQualifier", error1.getSegmentName());
		assertEquals("PER*IC~", error1.getHipaaData());
		
		dataElementValidationInfo = dataElementItr.next();
		errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("PER_ProviderContactInformation_2010EA%%PER04__PatientEventProviderContactCommunicationsNumber", error1.getSegmentName());
		assertEquals("PER*IC~", error1.getHipaaData());
	}
}
