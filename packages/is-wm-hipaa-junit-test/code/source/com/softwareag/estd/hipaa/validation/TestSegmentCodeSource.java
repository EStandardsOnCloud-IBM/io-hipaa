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

public class TestSegmentCodeSource extends HIPAABaseTest {

	public void testValidCodeSource() {
		IData hipaaChildData = IDataFactory.create();
		IData hipaaParentData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "AD");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc135");
		ValuesEmulator.put(hipaaChildData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		ValuesEmulator.put(hipaaParentData, "SVC_ServiceLineInformation_2210D", hipaaChildData);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaParentData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testInvalidCodeSource1() {
		IData hipaaChildData = IDataFactory.create();
		IData hipaaParentData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "AD");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "wrongabc135");
		ValuesEmulator.put(hipaaChildData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		ValuesEmulator.put(hipaaParentData, "SVC_ServiceLineInformation_2210D", hipaaChildData);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaParentData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("SVC01_CompositeMedicalProcedureIdentifier_2210D%%SVC01_02_ProcedureCode", hipaaError.getSegmentName());
		assertEquals("SVC01*AD*wrongabc135~", hipaaError.getHipaaData());
		assertEquals("5", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());
	}
	
	public void testInvalidCodeSource2() {
		IData hipaaChildData = IDataFactory.create();
		IData hipaaParentData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "wrongabc843");
		ValuesEmulator.put(hipaaChildData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		ValuesEmulator.put(hipaaParentData, "SVC_ServiceLineInformation_2210D", hipaaChildData);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaParentData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("SVC01_CompositeMedicalProcedureIdentifier_2210D%%SVC01_02_ProcedureCode", hipaaError.getSegmentName());
		assertEquals("SVC01*WK*wrongabc843~", hipaaError.getHipaaData());
		assertEquals("5", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());
	}
	
	public void testValidCodeSource2() {
		IData hipaaChildData = IDataFactory.create();
		IData hipaaParentData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc843");
		ValuesEmulator.put(hipaaChildData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		ValuesEmulator.put(hipaaParentData, "SVC_ServiceLineInformation_2210D", hipaaChildData);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaParentData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
		
	}
	
	public void testValidCodeSource3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XV");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "abc540");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
		
	}
	
	public void testInValidCodeSource3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XV");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "wrongabc540");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("NM1_PayerName_2100A%%NM109__PayerIdentifier", hipaaError.getSegmentName());
		assertEquals("NM1********XV*wrongabc540~", hipaaError.getHipaaData());
		assertEquals("5", hipaaError.getSnipLevel());
		assertEquals("09", hipaaError.getPosition());
	}
	
	public void testValidCodeSource4() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "PI");
		ValuesEmulator.put(NM1_Segment, "NM109__PayerIdentifier", "wrongabc540");
		ValuesEmulator.put(hipaaData, "NM1_PayerName_2100A", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testValidCodeSource5() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XX");
		ValuesEmulator.put(NM1_Segment, "NM109__ProviderIdentifier", "abc537");
		ValuesEmulator.put(hipaaData, "NM1_ProviderName_2100C", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testInValidCodeSource4() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "XX");
		ValuesEmulator.put(NM1_Segment, "NM109__ProviderIdentifier", "wrongabc537");
		ValuesEmulator.put(hipaaData, "NM1_ProviderName_2100C", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("NM1_ProviderName_2100C%%NM109__ProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("NM1********XX*wrongabc537~", hipaaError.getHipaaData());
		assertEquals("5", hipaaError.getSnipLevel());
		assertEquals("09", hipaaError.getPosition());
	}

	public void testValidCodeSource6() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "NM108__IdentificationCodeQualifier", "FI");
		ValuesEmulator.put(NM1_Segment, "NM109__ProviderIdentifier", "somevalue");
		ValuesEmulator.put(hipaaData, "NM1_ProviderName_2100C", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testValidCodeSource7() {
		IData hipaaChildData = IDataFactory.create();
		IData hipaaParentData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "AD");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc135");
		ValuesEmulator.put(hipaaChildData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		ValuesEmulator.put(hipaaParentData, "SVC_ServiceLineInformation_2210D", hipaaChildData);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaParentData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testValidCodeSource8() {
		IData hipaaChildData = IDataFactory.create();
		IData hipaaParentData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc843");
		ValuesEmulator.put(hipaaChildData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		ValuesEmulator.put(hipaaParentData, "SVC_ServiceLineInformation_2210D", hipaaChildData);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaParentData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	public void testInValidCodeSource5() {
		IData hipaaChildData = IDataFactory.create();
		IData hipaaParentData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "SVC01_01_ProductOrServiceIDQualifier", "WK");
		ValuesEmulator.put(NM1_Segment, "SVC01_02_ProcedureCode", "abc135");
		ValuesEmulator.put(hipaaChildData, "SVC01_CompositeMedicalProcedureIdentifier_2210D", NM1_Segment);
		ValuesEmulator.put(hipaaParentData, "SVC_ServiceLineInformation_2210D", hipaaChildData);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaParentData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("SVC01_CompositeMedicalProcedureIdentifier_2210D%%SVC01_02_ProcedureCode", hipaaError.getSegmentName());
		assertEquals("SVC01*WK*abc135~", hipaaError.getHipaaData());
		assertEquals("5", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());
	}

	private HipaaValidationProcessor getProcessor(IData hipaaData) {
		HIPAATransactionValidationInfo info = new HIPAATransactionValidationInfo();
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation276, info);
		return processor;
	}

}
