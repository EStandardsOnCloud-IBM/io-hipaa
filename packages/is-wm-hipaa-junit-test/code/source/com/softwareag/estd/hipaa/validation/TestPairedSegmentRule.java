package com.softwareag.estd.hipaa.validation;

import java.util.List;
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

public class TestPairedSegmentRule extends HIPAABaseTest {

	
	public void testRequiredRuleNoError1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "PI");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "Test");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testRequiredRuleNoError2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testRequiredRuleError1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "PI");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("NM1_PayerName_2100A%%NM109__PayerIdentifier", hipaaError.getSegmentName());
		assertEquals("NM1*PR*******PI~", hipaaError.getHipaaData());
		assertEquals("1", hipaaError.getSnipLevel());
	}
	
	public void testRequiredRuleError2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "Test");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("NM1_PayerName_2100A%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
		assertEquals("NM1*PR********Test~", hipaaError.getHipaaData());
		assertEquals("1", hipaaError.getSnipLevel());
	}
	
}
