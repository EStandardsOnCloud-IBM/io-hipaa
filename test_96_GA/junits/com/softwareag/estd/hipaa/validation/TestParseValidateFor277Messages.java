package com.softwareag.estd.hipaa.validation;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestParseValidateFor277Messages extends HIPAABaseTest{
	
	String hipaaFile = TestMessages277 + "Valid.txt";
	String missingCodeSource = TestMessages277 + "missingCodeSource.txt";
	
	public void testParseValidateValidMessage() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testParseValidateMissingCodeSourceMessage() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(missingCodeSource),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		 System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo ISA = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo group = ISA.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transaction = group.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentInfo = transaction.getSegmentInfoList().iterator().next();
		HipaaError hipaaError = segmentInfo.getDataElementInfoList().iterator().next().getComponentInfoList().iterator().next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		
	}

}
