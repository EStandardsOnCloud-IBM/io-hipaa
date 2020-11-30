package com.softwareag.estd.hipaa.validation;

import java.util.Set;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestCodeSource extends HIPAABaseTest {

	public void testCodeSourceError() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF02__BillTypeIdentifier", "abc2351");
		ValuesEmulator.put(hipaaData, "REF_InstitutionalBillTypeIdentification_2200D", REF_Segment);
		HIPAATransactionValidationInfo info = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = info.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = hipaaSegmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = hipaaDataElementValidationInfo.getErrors();
		assertEquals("Expected 1 segment error for required rule", 1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals( HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		assertEquals("REF_InstitutionalBillTypeIdentification_2200D%%REF02__BillTypeIdentifier", error.getSegmentName());
		assertEquals("REF**abc2351~", error.getHipaaData());
		
	}

	public void testCodeSourceSuccess1() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc235");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	
	public void testCodeSourceSuccess2() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF02__PayerClaimControlNumber", "abc236");
		ValuesEmulator.put(hipaaData, "REF_PayerClaimControlNumber_2200D", REF_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
		
	}
	

	public void testCodeSourceSuccess3() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "BLT");
		ValuesEmulator.put(REF_Segment, "REF02__BillTypeIdentifier", "abc236");
		ValuesEmulator.put(hipaaData, "REF_InstitutionalBillTypeIdentification_2200E", REF_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testCodeSourceSuccess4() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF01__ReferenceIdentificationQualifier", "BLT");
		ValuesEmulator.put(REF_Segment, "REF02__BillTypeIdentifier", "def235");
		ValuesEmulator.put(hipaaData, "REF_InstitutionalBillTypeIdentification_2200E", REF_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testCodeSourceError2() {
		IData hipaaData = IDataFactory.create();
		IData REF_Segment = IDataFactory.create();
		ValuesEmulator.put(REF_Segment, "REF02__BillTypeIdentifier", "wrongabc236");
		ValuesEmulator.put(hipaaData, "REF_InstitutionalBillTypeIdentification_2200E", REF_Segment);
		HIPAATransactionValidationInfo info = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = info.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = hipaaSegmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = hipaaDataElementValidationInfo.getErrors();
		assertEquals("Expected 1 segment error for required rule", 1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals( HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());
		assertEquals("REF_InstitutionalBillTypeIdentification_2200E%%REF02__BillTypeIdentifier", error.getSegmentName());
		assertEquals("REF**wrongabc236~", error.getHipaaData());
		assertEquals("5", error.getSnipLevel());
		
	}
}
