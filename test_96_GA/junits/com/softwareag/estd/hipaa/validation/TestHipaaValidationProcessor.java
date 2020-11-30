package com.softwareag.estd.hipaa.validation;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.w3c.dom.Document;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestHipaaValidationProcessor extends HIPAABaseTest {



	public  void testDocumentCreation() throws Exception {
		HipaaValidationProcessor proc = getProcessor(null);
		Document document = proc.getDocument();
		String nodeName = document.getFirstChild().getNodeName();
		assertEquals("xs:schema", nodeName);
	}

	public void testX12MinLengthValidation1() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(2, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MIN_LENGTH, hipaaError.getErrorCode());
		assertEquals("BHT**1~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT02__TransactionSetPurposeCode", hipaaError.getSegmentName());
		
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, hipaaError.getErrorCode());
		assertEquals("BHT**1~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT02__TransactionSetPurposeCode", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeANValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT03__ReferenceIdentification", "1.A");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataTypeWrongDateFormatValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		//04 field is of type DT. Should be a date field but have provided a wrong value
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "1.A34567");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("BHT****1.A34567~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT04__TransactionSetCreationDate", hipaaError.getSegmentName());

	}

	public void testHIPAADataTypeCorrectDateFormatValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();
		//04 field is of type DT. Provided a correct date format
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "20141220");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataTypeWrongMonthValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "20141320");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("BHT****20141320~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT04__TransactionSetCreationDate", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongDayValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "20141132");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("BHT****20141132~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT04__TransactionSetCreationDate", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongTimeValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "abcd");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME, hipaaError.getErrorCode());
		assertEquals("BHT*****abcd~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT05__TransactionSetCreationTime", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongHourValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "3012");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME, hipaaError.getErrorCode());
		assertEquals("BHT*****3012~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT05__TransactionSetCreationTime", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongMinuteValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "1276");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME, hipaaError.getErrorCode());
		assertEquals("BHT*****1276~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT05__TransactionSetCreationTime", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongSecondsValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "121272");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME, hipaaError.getErrorCode());
		assertEquals("BHT*****121272~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT05__TransactionSetCreationTime", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongDecimalSecondsValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "121250100");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(2, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("BHT*****121250100~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT05__TransactionSetCreationTime", hipaaError.getSegmentName());
		
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME, hipaaError.getErrorCode());
		assertEquals("BHT*****121250100~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT05__TransactionSetCreationTime", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeCorrectTimeValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "1234");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataTypeCorrectTimeValue2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "123432");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataTypeCorrectTimeValue3Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "12343234");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataTypeDecimalValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "12343234");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataTypeDecimal2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "12343.234");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataTypeDecimal3Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "1250E-4");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals("AMT**1250E-4~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongDecimalValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "abc");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals("AMT**abc~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongDecimalValue2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "1231234567E205678909");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(3, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("AMT**1231234567E205678909~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("AMT**1231234567E205678909~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals("AMT**1231234567E205678909~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongDecimalLengthValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "1234567891234567892345");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(3, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("AMT**1234567891234567892345~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("AMT**1234567891234567892345~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals("AMT**1234567891234567892345~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongDecimalLength2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "12345667890765435.78");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(3, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("AMT**12345667890765435.78~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("AMT**12345667890765435.78~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals("AMT**12345667890765435.78~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}
	
	public void test782DecimalElementMaxValue() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "999999990");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals(
		        "Decimal value [999999990] for Monetory amount is not in the range of -99999999.99 to 99999999.99.",
		        hipaaError.getErrorMsg());
		assertEquals("AMT**999999990~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}
	
	public void test782DecimalElementMinValue() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "-999999990");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals(
		        "Decimal value [-999999990] for Monetory amount is not in the range of -99999999.99 to 99999999.99.",
		        hipaaError.getErrorMsg());
		assertEquals("AMT**-999999990~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}
	
	public void test782DecimalElementValidMaxValue() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "99999999.99");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
	}
	
	public void test782DecimalElementValidMinValue() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "-99999999.99");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
	}
	
	public void test782DecimalElementMaxLengthValidData1() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "0099999999.9900");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
	}
	
	public void test782DecimalElementMaxLengthInValidDataShouldNotThrowMaxlengthError() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "00aaaaaaaaaa");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals("The data [00aaaaaaaaaa] is not in decimal format.", hipaaError.getErrorMsg());
		assertEquals("AMT**00aaaaaaaaaa~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}
	
	public void test782DecimalElementMaxLengthInValidDataShouldThrowMaxlengthError() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "-0aaa.aaa.aaa.aaa0");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(2, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals(
		        "The length of the decimal data [-0aaa.aaa.aaa.aaa0] excluding the sign, decimal point, and extra zeros is 14. The maximum length allowed is 10.",
		        hipaaError.getErrorMsg());
		assertEquals("AMT**-0aaa.aaa.aaa.aaa0~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DECIMAL, hipaaError.getErrorCode());
		assertEquals("The data [-0aaa.aaa.aaa.aaa0] is not in decimal format.", hipaaError.getErrorMsg());
		assertEquals("AMT**-0aaa.aaa.aaa.aaa0~", hipaaError.getHipaaData());
		assertEquals("AMT_ClaimSubmittedCharges_2200D%%AMT02__TotalClaimChargeAmount", hipaaError.getSegmentName());
	}

	public void testHIPAADataTypeWrongNumericValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "SE01__TransactionSegmentCount", "abc");
		ValuesEmulator.put(hipaa212, "SE_TransactionSetTrailer", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_NUMERIC, hipaaError.getErrorCode());
		assertEquals("SE*abc~", hipaaError.getHipaaData());
		assertEquals("SE_TransactionSetTrailer%%SE01__TransactionSegmentCount", hipaaError.getSegmentName());
	}

	public void testHIPAADataCorrectNumericValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "SE01__TransactionSegmentCount", "123");
		ValuesEmulator.put(hipaa212, "SE_TransactionSetTrailer", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testHIPAADataWrongNumeric1Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "SE01__TransactionSegmentCount", "abc");
		ValuesEmulator.put(hipaa212, "SE_TransactionSetTrailer", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_NUMERIC, hipaaError.getErrorCode());
		assertEquals("SE*abc~", hipaaError.getHipaaData());
		assertEquals("SE_TransactionSetTrailer%%SE01__TransactionSegmentCount", hipaaError.getSegmentName());

	}

	public void testX12MaxLengthValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "189");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(2, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("BHT**189~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT02__TransactionSetPurposeCode", hipaaError.getSegmentName());
		
		hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, hipaaError.getErrorCode());
		assertEquals("BHT**189~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT02__TransactionSetPurposeCode", hipaaError.getSegmentName());
	}

	public void testEnumValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "15");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaa212, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		HipaaError hipaaError = iterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, hipaaError.getErrorCode());
		assertEquals("BHT**15~", hipaaError.getHipaaData());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT02__TransactionSetPurposeCode", hipaaError.getSegmentName());
	}


	private HipaaValidationProcessor getProcessor(IData hipaaData) {
		HIPAATransactionValidationInfo info = new HIPAATransactionValidationInfo();
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation276, info);
		return processor;
	}


}
