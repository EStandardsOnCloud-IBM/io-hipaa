package com.softwareag.estd.hipaa.validation;

import java.util.LinkedHashSet;
import java.util.LinkedList;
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

public class TestConditionalSegmentRule extends HIPAABaseTest {

	
	public void testNotUsedRuleNoError1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM110", "PI");
		ValuesEmulator.put(NM1_Segment, "NM111", "P2");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(2, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("NM1*PR*********PI*P2~", hipaaError.getHipaaData());
		assertEquals("NM1_PayerName_2100A%%NM110", hipaaError.getSegmentName());
		errors = dataElementInfoList.get(1).getErrors();
		assertEquals(1, errors.size());
		hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("NM1*PR*********PI*P2~", hipaaError.getHipaaData());
		assertEquals("NM1_PayerName_2100A%%NM111", hipaaError.getSegmentName());
		
	}
	
	public void testNotUsedRuleNoError2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testNotUsedRuleNoError3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM101__EntityIdentifierCode", "PR");
		ValuesEmulator.put(NM1_Segment, "NM110", "PI");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("NM1*PR*********PI~", hipaaError.getHipaaData());
		assertEquals("NM1_PayerName_2100A%%NM110", hipaaError.getSegmentName());
	}

}
