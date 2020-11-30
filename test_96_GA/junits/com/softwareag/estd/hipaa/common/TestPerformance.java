package com.softwareag.estd.hipaa.common;



import java.util.List;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;



public class TestPerformance extends HIPAABaseTest{

	
	
	@Test
	public void testComponenetError_LoopSegment() throws Exception
	{
		String hipaaFile = MessageLevelValidations+"ComponentElementerror";		
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		// System.out.println(xmlReport);
		String[]  fa = (String[])ValuesEmulator.get(validateOutput, "997");
		// System.out.println(fa[0]);
		List<HIPAASegmentValidationInfo> segmentvalidationinfo = validationInfo.getInterchangeInfoList().iterator().next().getGroupInfoList().iterator().next().getTransactionInfoList().iterator().next().getSegmentInfoList();
		for (HIPAASegmentValidationInfo hipaaSegmentValidationInfo : segmentvalidationinfo) {
			if(hipaaSegmentValidationInfo.getIdentifier().equals("16"))
			{
				HIPAADataElementValidationInfo deValidationInfo1 = hipaaSegmentValidationInfo.getDataElementInfoList().iterator().next();
				assertEquals("02",deValidationInfo1.getIdentifier());
			}
			if(hipaaSegmentValidationInfo.getIdentifier().equals("6"))
			{
				HIPAADataElementValidationInfo deValidationInfo2 = hipaaSegmentValidationInfo.getDataElementInfoList().iterator().next();
				assertEquals("1",deValidationInfo2.getErrors().iterator().next().getErrorFieldData());
			}
		}		
	}
	
	
	
}
