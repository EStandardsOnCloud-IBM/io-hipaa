package com.softwareag.estd.hipaa.validation;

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
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestRequiredSegmentRule extends HIPAABaseTest {

	String missingREF02_HIPAA_REQUIRED_ERROR = "./com/softwareag/estd/hipaa/validation/5010_276_212-ex1_2200D_REF02_Missing_Required_Error_1.dat";
	
	
	public void testRequiredRuleNoErrorButNotUsedError() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc235");
		ValuesEmulator.put(REF_Segment, "REF03", "678");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("REF_PayerClaimControlNumber_2200D%%REF03", hipaaError.getSegmentName());
		assertEquals("REF*1K*abc235*678~", hipaaError.getHipaaData());
		assertEquals("2", hipaaError.getSnipLevel());
	}
	
	public void testRequiredRuleNoError2() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc235");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	
	public void testRequiredRuleNoErrorButNotUsedError2() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "1K");
		ValuesEmulator.put(REF_Segment, "REF03", "678");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("REF_PayerClaimControlNumber_2200D%%REF03", hipaaError.getSegmentName());
		assertEquals("REF*1K**678~", hipaaError.getHipaaData());
		assertEquals("2", hipaaError.getSnipLevel());
	}
	
	
	public void testRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(missingREF02_HIPAA_REQUIRED_ERROR);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator()
				.next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors  = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("REF_PayerClaimControlNumber_2200D", hipaaError.getSegmentName());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("Missing Mandatory DataElement: ns:REF02__PayerClaimControlNumber",hipaaError.getErrorMsg());
		assertEquals("2", hipaaError.getSnipLevel());
	}
}
