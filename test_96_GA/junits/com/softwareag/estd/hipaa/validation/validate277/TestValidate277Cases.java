package com.softwareag.estd.hipaa.validation.validate277;

import java.util.Iterator;
import java.util.List;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class TestValidate277Cases extends HIPAABaseTest {
	
	String _NM104_2100B_RequiredError = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-MissingNM104_2100B_Error_1.dat";	
	String _NM104_2100C_RequiredError = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-MissingNM104_2100C_Error_1.dat";	
	String _NM104_2100D_RequiredError = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-MissingNM104_2100D_Error_1.dat";	
	String _SVC04_2220D_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-SVC04_2220D_NotRequiredError_1.dat";	
	String _SVC04_2220E_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-SVC04_2220E_NotRequiredError_1.dat";
	String _BH04_Validate = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-ex1_BHT04_WrongDateFormat2_Error_1.dat";
	String _STC1011_Validate = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-ex1_2200D_2220D_STC_STC11-1InvalidCode_Error_1.dat";
	String _SVC0103_Validate = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-ex1_2200D_2220D_SVC_SVC01-4MaxLength_Error_1.dat";
	String _SVC0104_Validate = "./com/softwareag/estd/hipaa/validation/validate277/5010_277x212-ex1_2200D_2220D_SVC_SVC01-5MinLength_Error_1.dat";
	
	@Test
	public void testValidateMissingNM104_2100B_S0204_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_NM104_2100B_RequiredError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
/*		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1*41*1*XYZ SERVICE*****46*X67E~", hipaaError.getHipaaData());
		assertEquals("NM1_InformationReceiverName_2100B%%NM104__InformationReceiverFirstName", hipaaError.getSegmentName());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("", hipaaError.getErrorFieldData());*/
	}
	
	@Test
	public void testValidateMissingNM104_2100C_S0204_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_NM104_2100C_RequiredError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
/*		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1*1P*1*HOME HOSPITAL*****XX*1666666668~", hipaaError.getHipaaData());
		assertEquals("NM1_ProviderName_2100C%%NM104__ProviderFirstName", hipaaError.getSegmentName());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("", hipaaError.getErrorFieldData());*/
	}
	
	@Test
	public void testValidateMissingNM104_2100D_S0204_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_NM104_2100D_RequiredError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
/*		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1*IL*1*SMITH*****MI*123456789A~", hipaaError.getHipaaData());
		assertEquals("NM1_SubscriberName_2100D%%NM104__SubscriberFirstName", hipaaError.getSegmentName());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("", hipaaError.getErrorFieldData());*/
	}
	
	@Test
	public void testValidateSVC04_2220D_NotRequired_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_SVC04_2220D_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("SVC_ServiceLineInformation_2220D%%SVC04__RevenueCode", hipaaError.getSegmentName());
		assertEquals("If field SVC01_01_ProductOrServiceIDQualifier is NU, then field SVC04__RevenueCode should not be present.",hipaaError.getErrorMsg());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("abc123", hipaaError.getErrorFieldData());
		assertEquals("SVC*NU:abc123*150*0*abc123***1~", hipaaError.getHipaaData());
	}
	
	
	@Test
	public void testValidateSVC04_2220E_NotRequired_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_SVC04_2220E_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("SVC_ServiceLineInformation_2220E%%SVC04__RevenueCode", hipaaError.getSegmentName());
		assertEquals("If field SVC01_01_ProductOrServiceIDQualifier is NU, then field SVC04__RevenueCode should not be present.", hipaaError.getErrorMsg());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("abc123", hipaaError.getErrorFieldData());
		assertEquals("SVC*NU:abc123*150*0*abc123***1~", hipaaError.getHipaaData());
	}
	
	@Test
	public void testValidate_BHT04() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_BH04_Validate);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE, hipaaError.getErrorCode());
		assertEquals("BHT_BeginningOfHierarchicalTransaction%%BHT04__TransactionSetCreationDate", hipaaError.getSegmentName());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("20053216", hipaaError.getErrorFieldData());
		assertEquals("BHT*0010*08*277X212*20053216*0810*DG~", hipaaError.getHipaaData());
	}
	
	@Test
	public void testValidate_STC_10_11() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_STC1011_Validate);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(3, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(3, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(3, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("STC_ServiceLineStatusInformation_2220D%%STC11_HealthCareClaimStatus_2220D", hipaaError.getSegmentName());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("11", hipaaError.getPosition());		
		assertEquals("STC*F2:317*20140312*********AA:317~", hipaaError.getHipaaData());
	}
	
	@Test
	public void testValidate_SVC_0103_0104() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_SVC0103_Validate);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(3, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(3, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(3, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getComponentInfoList().get(0).getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("SVC_ServiceLineInformation_2220D%%SVC01_CompositeMedicalProcedureIdentifier_2220D%%SVC01_04_ProcedureModifier", hipaaError.getSegmentName());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());		
		assertEquals("SVC*HC:99203::AA*50*0****1~", hipaaError.getHipaaData());
	}
	
	@Test
	public void testValidate_SVC_0104_0105() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_SVC0104_Validate);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(3, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(3, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(3, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getComponentInfoList().get(0).getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("SVC_ServiceLineInformation_2220D%%SVC01_CompositeMedicalProcedureIdentifier_2220D%%SVC01_05_ProcedureModifier", hipaaError.getSegmentName());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("05", hipaaError.getPosition());		
		assertEquals("SVC*HC:99203:::AA*50*0****1~", hipaaError.getHipaaData());
	}
}
