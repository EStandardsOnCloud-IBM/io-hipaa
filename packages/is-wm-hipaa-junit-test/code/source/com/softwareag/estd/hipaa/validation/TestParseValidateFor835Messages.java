package com.softwareag.estd.hipaa.validation;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestParseValidateFor835Messages extends HIPAABaseTest{
	
	String hipaaFile = TestMessages835 + "valid.txt";
	
	public void testParseValidateValidMessage() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		// System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
}
