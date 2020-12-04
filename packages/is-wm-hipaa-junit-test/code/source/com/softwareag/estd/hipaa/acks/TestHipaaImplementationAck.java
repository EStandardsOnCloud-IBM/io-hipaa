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

public class TestHipaaImplementationAck extends HIPAABaseTest {

	public String WrapperMsgDir = "./wrappermessage/";
	String nodeFile276 = "node_276_ISDef.ndf";
	String fieldNotUsed = "./com/softwareag/estd/hipaa/acks/5010_820x218A1_Invalid_REF04_Present_NotReqd_Error_1.dat";
	

	@Test
	public void testGenerate999_SingleEnv_Loop() throws Exception {

		String message;
		message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnv");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers()
				.iterator().next();
		List<HIPAAGroupWrapper> groupWrappers = envelope.getGroupWrappers();

		HipaaError error = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED);
		error.setErrorMsg("Mandatory element is missing");
		error.setXsdInfo(getValidationInfo("SVC01_CompositeMedicalProcedureIdentifier_2210D_SVC01_01_ProductOrServiceIDQualifier"));

		HIPAADataElementValidationInfo dataElementValidationInfo = new HIPAADataElementValidationInfo();
		dataElementValidationInfo.getErrors().add(error);
		// dataElementValidationInfo.addComponentInfo(componentValidationInfo);
		HipaaError error1 = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED);
		error1.setErrorMsg("Segment has a data element Error");

		HIPAASegmentValidationInfo segmentValidationInfo = new HIPAASegmentValidationInfo(
				"3");

		segmentValidationInfo.addDataElementInfo(dataElementValidationInfo);
		segmentValidationInfo.getErrors().add(error1);
		segmentValidationInfo.setSegmentName("Loop_2000A");

		HIPAATransactionValidationInfo txnValidationInfo = new HIPAATransactionValidationInfo(
				"001");
		txnValidationInfo.addSegmentInfo(segmentValidationInfo);

		txnValidationInfo.setTransactionWrapper(groupWrappers.get(0)
				.getHipaaTransactionWrappers().get(0));

		HipaaError error2 = new HipaaError(HIPAAErrorCodes.ERROR_TXN_SET_CONTROLNUMBER_MISMATCH);
		error1.setErrorMsg("Control number mismatch");
		txnValidationInfo.getErrors().add(error2);

		HIPAAGroupValidationInfo grpValidationInfo = new HIPAAGroupValidationInfo(
				"0001");
		//grpValidationInfo.getErrors().add(error);
		grpValidationInfo.addTransactionValidationInfo(txnValidationInfo);

		grpValidationInfo.setGroupWrapper(groupWrappers.get(0));

		HIPAAMessageValidationInfo hipaaMessageValidationInfo = new HIPAAMessageValidationInfo();
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = new HIPAAInterchangeValidationInfo(
				"test");
		hipaaInterchangeValidationInfo.addGroupInfo(grpValidationInfo);
		hipaaInterchangeValidationInfo.setEnvelopeWrapper(envelope);
		hipaaMessageValidationInfo.getInterchangeInfoList().add(
				hipaaInterchangeValidationInfo);

		grpValidationInfo.prepareReport();
		HipaaImplementationAck generate999 = new HipaaImplementationAck(
				hipaaInterchangeValidationInfo, grpValidationInfo);
		String generated999Mes = generate999.get999Message();
		generated999Mes = generated999Mes.substring(generated999Mes
				.indexOf("ST"));

		String expectedMessage = "ST*999*0001*005010X231A1~"
				+ "AK1*HR*123456*005010X212~"
				+ "AK2*276*0001*005010X212~"
				+ "IK3*Loop_2000A*3**8~"
				+ "IK4***1~"
				+ "IK5*R*5*3~"
				+ "AK9*R*1*1*0~"
				+ "SE*8*0001~" + "GE*1*1~" + "IEA*1*000031033~";
		assertEquals(expectedMessage, generated999Mes);
	}

	@Test
	public void testGenerate999_SingleEnv_Segment() throws Exception {

		String message;
		message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnv");
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(message);
		HIPAAEnvelopeWrapper envelope = wrapper.getEnvelopeWrappers()
				.iterator().next();
		List<HIPAAGroupWrapper> groupWrappers = envelope.getGroupWrappers();

		HipaaError error = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED);
		error.setErrorMsg("Mandatory element is missing");
		error.setXsdInfo(getValidationInfo("SVC01_CompositeMedicalProcedureIdentifier_2210D_SVC01_01_ProductOrServiceIDQualifier"));

		HIPAADataElementValidationInfo dataElementValidationInfo = new HIPAADataElementValidationInfo();
		dataElementValidationInfo.getErrors().add(error);
		// dataElementValidationInfo.addComponentInfo(componentValidationInfo);
		HipaaError error1 = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED);
		error1.setErrorMsg("Segment has a data element Error");

		HIPAASegmentValidationInfo segmentValidationInfo = new HIPAASegmentValidationInfo(
				"3");

		segmentValidationInfo.addDataElementInfo(dataElementValidationInfo);
		segmentValidationInfo.getErrors().add(error1);
		segmentValidationInfo
				.setSegmentName("ns:HL_InformationSourceLevel_2000A");

		HIPAATransactionValidationInfo txnValidationInfo = new HIPAATransactionValidationInfo(
				"001");
		txnValidationInfo.addSegmentInfo(segmentValidationInfo);

		txnValidationInfo.setTransactionWrapper(groupWrappers.get(0)
				.getHipaaTransactionWrappers().get(0));

		HipaaError error2 = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE);
		error1.setErrorMsg("Txn has a segment Error");
		txnValidationInfo.getErrors().add(error2);

		HIPAAGroupValidationInfo grpValidationInfo = new HIPAAGroupValidationInfo(
				"0001");
		//grpValidationInfo.getErrors().add(error);
		grpValidationInfo.addTransactionValidationInfo(txnValidationInfo);

		grpValidationInfo.setGroupWrapper(groupWrappers.get(0));

		HIPAAMessageValidationInfo hipaaMessageValidationInfo = new HIPAAMessageValidationInfo();
		HIPAAInterchangeValidationInfo hipaaInterchangeValidationInfo = new HIPAAInterchangeValidationInfo(
				"test");
		hipaaInterchangeValidationInfo.addGroupInfo(grpValidationInfo);
		hipaaInterchangeValidationInfo.setEnvelopeWrapper(envelope);
		hipaaMessageValidationInfo.getInterchangeInfoList().add(
				hipaaInterchangeValidationInfo);

		grpValidationInfo.prepareReport();
		HipaaImplementationAck generate999 = new HipaaImplementationAck(hipaaInterchangeValidationInfo, grpValidationInfo);
		String generated999Mes = generate999.get999Message();
		generated999Mes = generated999Mes.substring(generated999Mes
				.indexOf("ST"));

		String expectedMessage = "ST*999*0001*005010X231A1~"
				+ "AK1*HR*123456*005010X212~"
				+ "AK2*276*0001*005010X212~"
				+ "IK3*ns:HL_InformationSourceLevel_2000A*3**8~"
				+ "IK4***1~"
				+ "IK5*R*5~"
				+ "AK9*R*1*1*0~"
				+ "SE*8*0001~" + "GE*1*1~" + "IEA*1*000031033~";
		assertEquals(expectedMessage, generated999Mes);
	}
	
	public void testIK402ForNotUsedField() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(HIPAAUtils.getMessage(fieldNotUsed), null, validateOutput);
		String[] _999Array = ValuesEmulator.getStringArray(validateOutput, "999");
		String generetedMessage = _999Array[0].substring(_999Array[0].indexOf("ST"));
		String expectedMessage = "ST*999*0001*005010X231A1~"
								+ "AK1*RA*123456*005010X218~"
								+ "AK2*820*0001*005010X218~"
								+ "IK3*REF*4**8~"
								+ "IK4*4**I10*abc~"
								+ "IK5*R*I5~"
								+ "AK9*R*1*1*0~"
								+ "SE*8*0001~"
								+ "GE*1*1~"
								+ "IEA*1*000031033~";
		assertEquals(expectedMessage, generetedMessage);
	}

	private HIPAAXSDValidationInfo getValidationInfo(String element) {
		Map<String, HashMap<String, HIPAAXSDValidationInfo>> xsdValidationInfoMap = HIPAAXSDCacheManager
				.getXsdValidationInfoMap();
		HashMap<String, HIPAAXSDValidationInfo> validationMap = xsdValidationInfoMap
				.get(schemaLocation276);
		HIPAAXSDValidationInfo hipaaValidationInfo = validationMap.get(element);
		return hipaaValidationInfo;
	}

}
