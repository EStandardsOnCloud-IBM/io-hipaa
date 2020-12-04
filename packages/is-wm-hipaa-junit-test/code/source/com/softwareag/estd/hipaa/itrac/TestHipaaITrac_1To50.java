package com.softwareag.estd.hipaa.itrac;

import java.util.Set;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.validators.ValidatorFactory;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestHipaaITrac_1To50 extends HIPAABaseTest {
	
	String itracWMH34 = "./com/softwareag/estd/hipaa/itrac/itracWMH34.txt";
	String itracWMH15 = "./com/softwareag/estd/hipaa/itrac/itracWMH15.txt";
	
	@Test
	public void testInvalidElementRepeatWMH15() throws Exception
	{
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH15);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError hipaaError = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED, hipaaError.getErrorCode());
		assertEquals("NM1_DependentName_2100D%%NM103__DependentLastName", hipaaError.getSegmentName());
		assertEquals("NM1*03*1*SMITH^SMITH*MARY LAO~", hipaaError.getHipaaData());
		
	}
	
	public void testInvalidISA01_WMH25_1()
	{
	
		String hipaaData ="ISA*0 *Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*Y*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~SE*3*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		ValidatorFactory.getHipaaISAGroupSegmentValidator().validate(interchangeValidateData);
		Set<HipaaError> errors = interchangeValidateData.getErrors();
		HipaaError error = (HipaaError) errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM,error.getErrorCode());
	}
	
	private HIPAAInterchangeValidationInfo getInterchangeValidationInfo(String hipaaData)
	{
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(hipaaData);
		HIPAAEnvelopeWrapper envWrapper = wrapper.getEnvelopeWrappers().get(0);
		HIPAAInterchangeValidationInfo iinterchangeValidationInfo = new HIPAAInterchangeValidationInfo(wrapper.getEnvelopeWrappers().get(0).getIsaSegment().getControlNumberISA13());
		iinterchangeValidationInfo.setEnvelopeWrapper(envWrapper);
		iinterchangeValidationInfo.setVersion(envWrapper.getIsaSegment().getControlVersionNumberISA12());
		return iinterchangeValidationInfo;
	}
	
	public void testITracWMH20_1() throws Exception{
		String hipaaFile = WrapperMsgDir + "messageWMH20";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		//assertEquals(HIPAAErrorCodes.ERROR_HIPAA_UnidentifiedData, validationInfo.getErrors().iterator().next().getErrorCode());
	}
	
	public void testValidateItracWMH_47() throws Exception {
		String hipaaFile = "valid270.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
		assertEquals("Passed", validationInfo.getInterchangeInfoList().iterator().next().getValidationResult());
	}
	
	@Test
	public void testInvalidISA01_WMH25_2() throws Exception{
		
		String hipaaFile = MessageLevelValidations + "TestIncorrectISA01.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM,validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getErrorCode());
		String msg = "Data Element ISA01 does not contain a valid identification code: \"0 \" is not allowed.";
		assertEquals(msg,validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getErrorMsg());
	}

	
	@Test
	public void testInvalidISA14_WMH40_39() throws Exception{
		
		String hipaaFile = MessageLevelValidations + "TestIncorrectISA14.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM,validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getErrorCode());
		String msg = "Data Element ISA14 does not contain a valid identification code: \"5\" is not allowed.";
		assertEquals(msg,validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getErrorMsg());
		assertEquals("14",validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getPosition());
	}
	
	public void testWMH34() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH34);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, error.getErrorCode());
		assertEquals("HL_SubscriberLevel_2000C%%HL04__HierarchicalChildCode", error.getSegmentName());
		assertEquals("HL*3*2*22*2~", error.getHipaaData());
	}
	
	public void testITracWMH20_2() throws Exception{
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "messageWMH20");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		assertEquals(message, wrapper.getHipaaMessage());
		assertEquals(1, wrapper.getEnvelopeWrappers().size());
	}
	
	@Test
	public void test_WMH_49() throws Exception{
		
		String hipaaFile = MessageLevelValidations + "IEA01_InvalidNoOfGroups_Error.dat";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		assertEquals("12345",validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getErrorFieldData());
		
	}
	
	/*	@Test
	public void testInvalidISA0_WMH29() throws Exception{
		
		String hipaaFile = MessageLevelValidations + "TestIncorrectISA02_MaxLengthExceeded.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(hipaaFile,null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM,validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getErrorCode());
		String msg = "Data Element ISA14 does not contain a valid identification code: '5' is not allowed.";
		assertEquals(msg,validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getErrorMsg());
		assertEquals("14",validationInfo.getInterchangeInfoList().get(0).getErrors().iterator().next().getPosition());
	}*/
	

}
