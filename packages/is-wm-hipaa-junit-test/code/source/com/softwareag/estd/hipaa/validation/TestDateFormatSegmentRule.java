package com.softwareag.estd.hipaa.validation;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import javax.xml.bind.JAXBException;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestDateFormatSegmentRule  extends HIPAABaseTest {
	
	
	public void testCorrectDateFormat1() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}

	public void testCorrectDateFormat2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "RD8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209-20050209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		assertEquals(0, validationInfo.getSegmentInfoList().size());
		assertEquals("No erorr expected", 0, validationInfo.getNoOfTransactionErrors());
	}
	
	public void testWrongDateFormat1() throws JAXBException {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "RD8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, hipaaError.getErrorCode());
		assertEquals("DTP**RD8*20040209~", hipaaError.getHipaaData());
		assertEquals("DTP_ClaimServiceDate_2200E%%DTP03__ClaimServicePeriod", hipaaError.getSegmentName());
		
	}
	public void testWrongDateFormat2() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209-20050209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, hipaaError.getErrorCode());
		assertEquals("DTP**D8*20040209-20050209~", hipaaError.getHipaaData());
		assertEquals("DTP_ClaimServiceDate_2200E%%DTP03__ClaimServicePeriod", hipaaError.getSegmentName());
		
	}
	
	public void testWrongDateFormatWrongMonth() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20041309");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, hipaaError.getErrorCode());
		assertEquals("DTP**D8*20041309~", hipaaError.getHipaaData());
		assertEquals("DTP_ClaimServiceDate_2200E%%DTP03__ClaimServicePeriod", hipaaError.getSegmentName());
		
	}

	public void testWrongDateFormat3() {
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "D8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "abc");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HIPAATransactionValidationInfo validationInfo = validateHipaaIDataAndGetValidationInfo(hipaaData, schemaLocation276);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = validationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, hipaaError.getErrorCode());
		assertEquals("DTP**D8*abc~", hipaaError.getHipaaData());
		assertEquals("DTP_ClaimServiceDate_2200E%%DTP03__ClaimServicePeriod", hipaaError.getSegmentName());
		
	}
	
	private HipaaValidationProcessor getProcessor(IData hipaaData) {
		HIPAATransactionValidationInfo info = new HIPAATransactionValidationInfo();
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation276, info);
		return processor;
	}


}
