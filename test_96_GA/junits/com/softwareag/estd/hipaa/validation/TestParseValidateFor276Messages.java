package com.softwareag.estd.hipaa.validation;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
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

public class TestParseValidateFor276Messages extends HIPAABaseTest{
	
	String hipaaFile = "5010_276x212-ex1.txt";
	String hipaaFile2 = "5010_276_212-ex1_MaxLoopError.dat";
	
	public void testParseValidateIncorrectDTP() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo inter = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo group = inter.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo tran = group.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segment = tran.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segment.getDataElementInfoList().iterator().next();
		int dataElemetErrors = dataElementValidationInfo.getDataElemetErrors();
		assertEquals(1, dataElemetErrors);
		HipaaError error = dataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, error.getErrorCode());
		assertEquals("475", error.getErrorFieldData());
		assertEquals("DTP_ClaimServiceDate_2200D%%DTP01__DateTimeQualifier", error.getSegmentName());
		assertEquals("DTP*475*RD8*20050731-20050809~", error.getHipaaData());
	}
	
	public void testParseValidateMAxLoopError() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile2),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo inter = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo group = inter.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo tran = group.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segment = tran.getSegmentInfoList().iterator().next();
		HipaaError error = segment.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED, error.getErrorCode());
		assertEquals("Loop_2100C%%NM1_ProviderName_2100C", error.getSegmentName());
	}

}
