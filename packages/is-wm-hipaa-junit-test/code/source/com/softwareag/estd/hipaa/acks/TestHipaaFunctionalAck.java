package com.softwareag.estd.hipaa.acks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAGroupWrapper;
import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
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

public class TestHipaaFunctionalAck extends HIPAABaseTest{

	public String WrapperMsgDir = "./wrappermessage/";
	String nodeFile276 = "node_276_ISDef.ndf";
	String fieldNotUsed = "./com/softwareag/estd/hipaa/acks/5010_820x218A1_Invalid_REF04_Present_NotReqd_Error_1.dat";
	
	@Test
	public void testGenerate997_SingleEnv_Loop() throws Exception {
		
		String message;
 		message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnv");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers().iterator().next();
		List<HIPAAGroupWrapper> groupWrappers = envelope.getGroupWrappers();
			
		HipaaError error = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED);
		error.setErrorMsg("Mandatory element is missing");
		error.setXsdInfo(getValidationInfo("SVC01_CompositeMedicalProcedureIdentifier_2210D_SVC01_01_ProductOrServiceIDQualifier"));
		
		HIPAADataElementValidationInfo dataElementValidationInfo = new HIPAADataElementValidationInfo();
		dataElementValidationInfo.getErrors().add(error);
		//dataElementValidationInfo.addComponentInfo(componentValidationInfo);
		HipaaError error1 = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED);
		error1.setErrorMsg("Segment has a data element Error");
		
		
		HIPAASegmentValidationInfo segmentValidationInfo = new HIPAASegmentValidationInfo("3");
		
		segmentValidationInfo.addDataElementInfo(dataElementValidationInfo);
		segmentValidationInfo.getErrors().add(error1);
		segmentValidationInfo.setSegmentName("Loop_2000A");
		
		HIPAATransactionValidationInfo txnValidationInfo = new HIPAATransactionValidationInfo("001");
		txnValidationInfo.addSegmentInfo(segmentValidationInfo);
		
		txnValidationInfo.setTransactionWrapper(groupWrappers.get(0).getHipaaTransactionWrappers().get(0));
		
		HipaaError error2 = new HipaaError(HIPAAErrorCodes.ERROR_TXN_SET_CONTROLNUMBER_MISMATCH);
		error1.setErrorMsg("Control number mismatch");
		txnValidationInfo.getErrors().add(error2);
		
		HIPAAGroupValidationInfo grpValidationInfo = new HIPAAGroupValidationInfo("0001");
		grpValidationInfo.getErrors().add(error);
		grpValidationInfo.addTransactionValidationInfo(txnValidationInfo);
		
		grpValidationInfo.setGroupWrapper(groupWrappers.get(0));
		
		HIPAAMessageValidationInfo hipaaMessageValidationInfo = new HIPAAMessageValidationInfo();
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = new HIPAAInterchangeValidationInfo("test");
		hipaaInterchangeValidationInfo.addGroupInfo(grpValidationInfo);
		hipaaInterchangeValidationInfo.setEnvelopeWrapper(envelope);
		hipaaMessageValidationInfo.getInterchangeInfoList().add(hipaaInterchangeValidationInfo);
		
		HipaaFunctionalAck generate997 = new HipaaFunctionalAck(hipaaInterchangeValidationInfo,grpValidationInfo);
		String generated997Mes= generate997.get997Message();
		generated997Mes = generated997Mes.substring(generated997Mes.indexOf("ST"));
		
		String expectedMessage = "ST*997*0001~"
				+ "AK1*HR*123456*005010X212~" + "AK9*R*1*1*0*1~"
				+ "SE*4*0001~" + "GE*1*1~" + "IEA*1*000000000~";
		assertEquals(expectedMessage, generated997Mes);
	}
	
	
	
	
	@Test
	public void testGenerate997_SingleEnv_Segment() throws Exception {
		
		String message;
		message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnv");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers().iterator().next();
		List<HIPAAGroupWrapper> groupWrappers = envelope.getGroupWrappers();
			
		HipaaError error = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED);
		error.setErrorMsg("Mandatory element is missing");
		error.setXsdInfo(getValidationInfo("SVC01_CompositeMedicalProcedureIdentifier_2210D_SVC01_01_ProductOrServiceIDQualifier"));
		
		HIPAADataElementValidationInfo dataElementValidationInfo = new HIPAADataElementValidationInfo();
		dataElementValidationInfo.getErrors().add(error);
		//dataElementValidationInfo.addComponentInfo(componentValidationInfo);
		HipaaError error1 = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED);
		error1.setErrorMsg("Segment has a data element Error");
		
		
		HIPAASegmentValidationInfo segmentValidationInfo = new HIPAASegmentValidationInfo("3");
		
		segmentValidationInfo.addDataElementInfo(dataElementValidationInfo);
		segmentValidationInfo.getErrors().add(error1);
		segmentValidationInfo.setSegmentName("ns:HL_InformationSourceLevel_2000A");
		
		HIPAATransactionValidationInfo txnValidationInfo = new HIPAATransactionValidationInfo("001");
		txnValidationInfo.addSegmentInfo(segmentValidationInfo);
		
		txnValidationInfo.setTransactionWrapper(groupWrappers.get(0).getHipaaTransactionWrappers().get(0));
		
		HipaaError error2 = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE);
		error1.setErrorMsg("Txn has a segment Error");
		txnValidationInfo.getErrors().add(error2);
		
		HIPAAGroupValidationInfo grpValidationInfo = new HIPAAGroupValidationInfo("0001");
		grpValidationInfo.getErrors().add(error);
		grpValidationInfo.addTransactionValidationInfo(txnValidationInfo);
		
		grpValidationInfo.setGroupWrapper(groupWrappers.get(0));
		
		HIPAAMessageValidationInfo hipaaMessageValidationInfo = new HIPAAMessageValidationInfo();
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = new HIPAAInterchangeValidationInfo("test");
		hipaaInterchangeValidationInfo.addGroupInfo(grpValidationInfo);
		hipaaInterchangeValidationInfo.setEnvelopeWrapper(envelope);
		hipaaMessageValidationInfo.getInterchangeInfoList().add(hipaaInterchangeValidationInfo);
		
		HipaaFunctionalAck generate997 = new HipaaFunctionalAck(hipaaInterchangeValidationInfo,grpValidationInfo);
		String generated997Mes= generate997.get997Message();
		generated997Mes = generated997Mes.substring(generated997Mes.indexOf("ST"));
		
		String expectedMessage = "ST*997*0001~"
				+ "AK1*HR*123456*005010X212~" + "AK9*R*1*1*0*1~"
				+ "SE*4*0001~" + "GE*1*1~" + "IEA*1*000000000~";
		assertEquals(expectedMessage, generated997Mes);
	}
	
	
	public void testAK402ForNotUsedField() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(HIPAAUtils.getMessage(fieldNotUsed), null, validateOutput);
		String[] _997Array = ValuesEmulator.getStringArray(validateOutput, "997");
		String generetedMessage = _997Array[0].substring(_997Array[0].indexOf("ST"));
		String expectedMessage = "ST*997*0001~AK1*RA*123456*005010X218~AK2*820*0001*005010X218~AK3*REF*4**8~AK4*04**I10*abc~AK5*R*5~AK9*R*1*1*0~SE*8*0001~GE*1*1~IEA*1*000000000~";
		assertEquals(expectedMessage, generetedMessage);
	}
	
	private HIPAAXSDValidationInfo getValidationInfo(String element) {
		Map<String, HashMap<String, HIPAAXSDValidationInfo>> xsdValidationInfoMap = HIPAAXSDCacheManager.getXsdValidationInfoMap();
		HashMap<String, HIPAAXSDValidationInfo> validationMap = xsdValidationInfoMap.get(schemaLocation276);
		HIPAAXSDValidationInfo hipaaValidationInfo = validationMap.get(element);
		return hipaaValidationInfo;
	}

}
