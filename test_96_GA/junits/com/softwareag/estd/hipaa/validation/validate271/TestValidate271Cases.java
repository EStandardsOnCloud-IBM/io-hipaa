package com.softwareag.estd.hipaa.validation.validate271;

import java.util.Iterator;
import java.util.List;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestValidate271Cases extends HIPAABaseTest {

	String _C1203_Loop2100A_NoError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-C1203_Loop2100A_NoError.txt";
	String _C1203_Loop2100B_NoError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-C1203_Loop2100B_NoError.txt";
	String _C1203_Loop2100C_NoError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-C1203_Loop2100C_NoError.txt";
	String _Loop2100A_NM102_1_NM104_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100A_NM102_1_NM104_RequiredError.txt";
	String _Loop2100B_NM102_1_NM104_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100B_NM102_1_NM104_RequiredError.txt";
	String _Loop2100C_NM102_1_NM104_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100C_NM102_1_NM104_RequiredError.txt";
	String _Loop2100B_REF03_CodeSourceError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100B_REF03_CodeSourceError.txt";
	String _Loop2100B_REF01_SY_REF02_SSNError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100B_REF01_SY_REF02_SSNError.txt";	
	String _Loop2100C_REF01_SY_REF02_SSNError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100C_REF01_SY_REF02_SSNError.txt";
	String _Loop2100D_REF01_SY_REF02_SSNError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100D_REF01_SY_REF02_SSNError.txt";
	String _Loop2100B_REF01_0B_REF03_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100B_REF01_0B_REF03_RequiredError.txt";
	String _Loop2100B_REF01_OtherThen_0B_REF03_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100B_REF01_OtherThen_0B_REF03_NotRequiredError.txt";
	String _Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error.txt";
	String _Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error.txt";
	String _Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error.txt";
	String _Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error.txt";
	String _Loop2100C_AAA03_42_AAA04_C_NoError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100C_AAA03_42_AAA04_C_NoError.txt";
	String _Loop2100D_AAA03_42_AAA04_C_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100D_AAA03_42_AAA04_C_Error.txt";
	String _Loop2110C_E0313_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_E0313_Error.txt";
	String _Loop2110C_E0313_Error1 = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_E0313_Error1.txt";
	String _Loop2110D_E0313_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110D_E0313_Error.txt";
	String _Loop2110C_EB01_A_EB07_Present_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_EB01_A_EB07_Present_NotRequiredError.txt";
	String _Loop2110C_EB01_B_C_G_J_Y_EB07_Missing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_EB01_B_C_G_J_Y_EB07_Missing_Error.txt";
	String _Loop2110D_EB01_A_EB08_Missing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110D_EB01_A_EB08_Missing_Error.txt";
	String _Loop2110D_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110D_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError.txt";
	
	String _Loop2110C_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError.txt";
	String _Loop2110C_EB01_A_EB08_Missing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_EB01_A_EB08_Missing_Error.txt";
	String _Loop2110D_EB01_A_EB07_Present_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110D_EB01_A_EB07_Present_NotRequiredError.txt";
	String _Loop2110D_EB01_B_C_G_J_Y_EB07_Missing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110D_EB01_B_C_G_J_Y_EB07_Missing_Error.txt";
	
	String _Loop2110C_EB14_HI_InvalidPointer_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_EB14_HI_InvalidPointer_Error.txt";
	String _Loop2110D_EB14_HI_InvalidPointer_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110D_EB14_HI_InvalidPointer_Error.txt";
	String _Loop2110C_EB14_HI_ValidPointer_NoError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_EB14_HI_ValidPointer_NoError.txt";
	String _Loop2110D_EB14_HI_ValidPointer_NoError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110D_EB14_HI_ValidPointer_NoError.txt";
	String _Loop2110C_EB14_Pointers_HI_NotPresent_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2110C_EB14_Pointers_HI_NotPresent_Error.txt";
	
	
	String _Loop2115C_III01_NotPresent_III03_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2115C_III01_NotPresent_III03_RequiredError.txt";
	String _Loop2115C_III03_44_III4_Missing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2115C_III03_44_III4_Missing_Error.txt";
	String _Loop2115C_III03_NotPresent_III4_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2115C_III03_NotPresent_III4_NotRequiredError.txt";
	String _Loop2115D_III03_44_III4_Missing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2115D_III03_44_III4_Missing_Error.txt";
	String _Loop2115D_III03_NotPresent_III4_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2115D_III03_NotPresent_III4_NotRequiredError.txt";
	
	String _Loop2120C_NM102_1_NM103_Missing_NM104_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120C_NM102_1_NM103_Missing_NM104_RequiredError.txt";
	String _Loop2120D_NM102_1_NM103_Missing_NM104_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120D_NM102_1_NM103_Missing_NM104_RequiredError.txt";
	String _Loop2120C_NM103_Missing_NM104_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120C_NM103_Missing_NM104_NotRequiredError.txt";
	String _Loop2120D_NM103_Missing_NM104_NotRequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120D_NM103_Missing_NM104_NotRequiredError.txt";
	
	String _Loop2120C_PER03_PER02_BothMissing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120C_PER03_PER02_BothMissing_Error.txt";
	String _Loop2120D_PER03_PER02_BothMissing_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120D_PER03_PER02_BothMissing_Error.txt";
	
	String _Loop2100B_N404_NotPresent_N403_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100B_N404_NotPresent_N403_RequiredError.txt";
	String _Loop2100C_N404_NotPresent_N403_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100C_N404_NotPresent_N403_RequiredError.txt";
	String _Loop2120C_N404_NotPresent_N403_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120C_N404_NotPresent_N403_RequiredError.txt";
	String _Loop2100D_N404_NotPresent_N403_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2100D_N404_NotPresent_N403_RequiredError.txt";
	String _Loop2120D_N404_NotPresent_N403_RequiredError = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-Loop2120D_N404_NotPresent_N403_RequiredError.txt";
	String _Loop2100A_PER_PER03_P0304_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-ex1a _2100A_PER_PER03_P0304_Error_1.dat";
	String _Loop2100B_N3_N301_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-ex1a_2100B_N3_N301_WrongValue_Error_1.dat";
	String _Loop2100C_REF03_Error = "./com/softwareag/estd/hipaa/validation/validate271/5010_271x279-ex1a_2100C_REF03_Error_1.dat";

	public void test_C1203_Loop2100A_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_C1203_Loop2100A_NoError);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", hipaaError.getErrorMsg());
		assertEquals("NM1_InformationSourceName_2100A%%NM112", hipaaError.getSegmentName());
		assertEquals("C1203", hipaaError.getErrorFieldData());
		assertEquals("NM1*PR*1*ABC COMPANY*John****PI*842610001***C1203~", hipaaError.getHipaaData());
		assertEquals("12", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("4", segmentInfo.getIdentifier());
	}
	
	public void test_C1203_Loop2100B_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_C1203_Loop2100B_NoError);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", hipaaError.getErrorMsg());
		assertEquals("NM1_InformationReceiverName_2100B%%NM112", hipaaError.getSegmentName());
		assertEquals("C1203", hipaaError.getErrorFieldData());
		assertEquals("NM1*1P*1*BONE AND JOINT CLINIC*com****SV*2000035***C1203~", hipaaError.getHipaaData());
		assertEquals("12", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("7", segmentInfo.getIdentifier());
	}
	
	public void test_C1203_Loop2100C_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_C1203_Loop2100C_NoError);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, hipaaError.getErrorCode());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", hipaaError.getErrorMsg());
		assertEquals("NM1_SubscriberName_2100C%%NM112", hipaaError.getSegmentName());
		assertEquals("C1203", hipaaError.getErrorFieldData());
		assertEquals("NM1*IL*1*SMITH*JOHN****MI*123456789***C1203~", hipaaError.getHipaaData());
		assertEquals("12", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("10", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100A_NM102_1_NM104_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100A_NM102_1_NM104_RequiredError);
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
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM104__InformationSourceFirstName is required.", hipaaError.getErrorMsg());
		assertEquals("NM1_InformationSourceName_2100A%%NM104__InformationSourceFirstName", hipaaError.getSegmentName());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("NM1*PR*1*ABC COMPANY*****PI*842610001~", hipaaError.getHipaaData());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("4", segmentInfo.getIdentifier());*/
	}
	
	public void test_Loop2100B_NM102_1_NM104_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100B_NM102_1_NM104_RequiredError);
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
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM104__InformationReceiverFirstName is required.", hipaaError.getErrorMsg());
		assertEquals("NM1_InformationReceiverName_2100B%%NM104__InformationReceiverFirstName", hipaaError.getSegmentName());
		assertEquals("NM1*1P*1*BONE AND JOINT CLINIC*****SV*2000035~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("7", segmentInfo.getIdentifier());*/
	}
	
	public void test_Loop2100C_NM102_1_NM104_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100C_NM102_1_NM104_RequiredError);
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
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM104__SubscriberFirstName is required.", hipaaError.getErrorMsg());
		assertEquals("NM1_SubscriberName_2100C%%NM104__SubscriberFirstName", hipaaError.getSegmentName());
		assertEquals("NM1*IL*1*SMITH*****MI*123456789~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("10", segmentInfo.getIdentifier());*/
	}
	
	public void test_Loop2100B_REF03_CodeSourceError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100B_REF03_CodeSourceError);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, hipaaError.getErrorCode());
		assertEquals("The value [KO] is not present in the code source [22]", hipaaError.getErrorMsg());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF03__InformationReceiverAdditionalIdentifierState", hipaaError.getSegmentName());
		assertEquals("REF*0B*47756398*KO~", hipaaError.getHipaaData());
		assertEquals("KO", hipaaError.getErrorFieldData());
		assertEquals("5", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("8", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100B_REF01_SY_REF02_SSNError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100B_REF01_SY_REF02_SSNError);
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
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data 47756398 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF02__InformationReceiverAdditionalIdentifier", hipaaError.getSegmentName());
		assertEquals("REF*SY*47756398~", hipaaError.getHipaaData());
		assertEquals("47756398", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());
		assertEquals("8", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100C_REF01_SY_REF02_SSNError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100C_REF01_SY_REF02_SSNError);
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
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data 47756398 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("REF_SubscriberAdditionalIdentification_2100C%%REF02__SubscriberSupplementalIdentifier", hipaaError.getSegmentName());
		assertEquals("REF*SY*47756398~", hipaaError.getHipaaData());
		assertEquals("47756398", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());
		assertEquals("11", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100D_REF01_SY_REF02_SSNError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100D_REF01_SY_REF02_SSNError);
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
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data 47756398 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("REF_DependentAdditionalIdentification_2100D%%REF02__DependentSupplementalIdentifier", hipaaError.getSegmentName());
		assertEquals("REF*SY*47756398~", hipaaError.getHipaaData());
		assertEquals("47756398", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());
		assertEquals("13", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100B_REF01_0B_REF03_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100B_REF01_0B_REF03_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field REF01__ReferenceIdentificationQualifier is 0B, then field REF03__InformationReceiverAdditionalIdentifierState is required.", hipaaError.getErrorMsg());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF03__InformationReceiverAdditionalIdentifierState", hipaaError.getSegmentName());
		assertEquals("REF*0B*47756398~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("8", segmentInfo.getIdentifier());
	}	
	
	public void test_Loop2100B_REF01_OtherThen_0B_REF03_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100B_REF01_OtherThen_0B_REF03_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field REF01__ReferenceIdentificationQualifier is not 0B, then field REF03__InformationReceiverAdditionalIdentifierState should not be present.", hipaaError.getErrorMsg());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF03__InformationReceiverAdditionalIdentifierState", hipaaError.getSegmentName());
		assertEquals("REF*1C*47756398*MO~", hipaaError.getHipaaData());
		assertEquals("MO", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("8", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, hipaaError.getErrorCode());
		assertEquals("Value of data element AAA04__FollowupActionCode is incorrect. If field AAA03__RejectReasonCode is not 42, then field AAA04__FollowupActionCode should not be R.", hipaaError.getErrorMsg());
		assertEquals("AAA_SubscriberRequestValidation_2100C%%AAA04__FollowupActionCode", hipaaError.getSegmentName());
		assertEquals("AAA*N**78*R~", hipaaError.getHipaaData());
		assertEquals("R", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("11", segmentInfo.getIdentifier());
	}
		
	public void test_Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100C_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, hipaaError.getErrorCode());
		assertEquals("Value of data element AAA04__FollowupActionCode is incorrect. If field AAA03__RejectReasonCode is not 42, then field AAA04__FollowupActionCode should not be Y.", hipaaError.getErrorMsg());
		assertEquals("AAA_SubscriberRequestValidation_2100C%%AAA04__FollowupActionCode", hipaaError.getSegmentName());
		assertEquals("AAA*N**78*Y~", hipaaError.getHipaaData());
		assertEquals("Y", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("11", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_R_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, hipaaError.getErrorCode());
		assertEquals("Value of data element AAA04__FollowupActionCode is incorrect. If field AAA03__RejectReasonCode is not 42, then field AAA04__FollowupActionCode should not be R.", hipaaError.getErrorMsg());
		assertEquals("AAA_DependentRequestValidation_2100D%%AAA04__FollowupActionCode", hipaaError.getSegmentName());
		assertEquals("AAA*N**15*R~", hipaaError.getHipaaData());
		assertEquals("R", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("15", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100D_AAA03_OtherThen42_AAA04_ShouldNotBe_Y_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, hipaaError.getErrorCode());
		assertEquals("Value of data element AAA04__FollowupActionCode is incorrect. If field AAA03__RejectReasonCode is not 42, then field AAA04__FollowupActionCode should not be Y.", hipaaError.getErrorMsg());
		assertEquals("AAA_DependentRequestValidation_2100D%%AAA04__FollowupActionCode", hipaaError.getSegmentName());
		assertEquals("AAA*N**15*Y~", hipaaError.getHipaaData());
		assertEquals("Y", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("15", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100D_AAA03_42_AAA04_C_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100D_AAA03_42_AAA04_C_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, hipaaError.getErrorCode());
		assertEquals("Value of data element AAA04__FollowupActionCode is incorrect. If field AAA03__RejectReasonCode is 42, then field AAA04__FollowupActionCode should be one of [R, Y, S].", hipaaError.getErrorMsg());
		assertEquals("AAA_DependentRequestValidation_2100D%%AAA04__FollowupActionCode", hipaaError.getSegmentName());
		assertEquals("AAA*N**42*C~", hipaaError.getHipaaData());
		assertEquals("C", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("15", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2100C_AAA03_42_AAA04_C_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100C_AAA03_42_AAA04_C_NoError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void test_Loop2110C_E0313_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_E0313_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, hipaaError.getErrorCode());
		assertEquals("The rule validation for E0313 failed.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB03__ServiceTypeCode", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*****Y*HC:99202~", hipaaError.getHipaaData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110C_E0313_1_Error() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_Loop2110C_E0313_Error1),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals(4, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(4, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(4, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(4, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, hipaaError.getErrorCode());
		assertEquals("The rule validation for E0313 failed.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB03__ServiceTypeCode", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*****Y*ABC~", hipaaError.getHipaaData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
		
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("Missing Mandatory Component: ns:EB13_02_ProcedureCode", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*****Y*ABC~", hipaaError.getHipaaData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
		
		hipaaDataElementValidationInfo = dataElementItr.next();
		//Iterator<HipaaError> errorItr = hipaaDataElementValidationInfo.getErrors().iterator();
		//hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		Iterator<HIPAAComponentValidationInfo> compInfoItr = hipaaDataElementValidationInfo.getComponentInfoList().iterator();
		//Iterator<HipaaError> errorItr = compInfoItr.next().getErrors().iterator();
		hipaaError = compInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, hipaaError.getErrorCode());
		assertEquals("The length of the field EB13_01_ProductOrServiceIDQualifier is 3, expected maximum length is 2.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB13_CompositeMedicalProcedureIdentifier_2110C%%EB13_01_ProductOrServiceIDQualifier", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*****Y*ABC~", hipaaError.getHipaaData());
		assertEquals("ABC", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("01", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
		hipaaError = compInfoItr.next().getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, hipaaError.getErrorCode());
		assertEquals("The data [ABC]  is not in the allowed list of enumeration values", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB13_CompositeMedicalProcedureIdentifier_2110C%%EB13_01_ProductOrServiceIDQualifier", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*****Y*ABC~", hipaaError.getHipaaData());
		assertEquals("ABC", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("01", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
		
		String[] _999 = ValuesEmulator.getStringArray(validateOutput, "999");
		// Verifying 999
		String[]  ia = (String[])ValuesEmulator.get(validateOutput, "999");
		String iaSegments = ia[0].substring(ia[0].indexOf("ST*"),ia[0].indexOf("GE*"));
		assertEquals("ST*999*0001*005010X231A1~AK1*HB*123456*005010X279A1~AK2*271*4321*005010X279A1~IK3*EB*20*2110*8~CTX*TRN02:93175-012547~IK4*3*1365*I10~IK4*13:2**1~IK4*13:1*235*5*ABC~IK4*13:1*235*7*ABC~IK5*R*I5~AK9*R*1*1*0~SE*12*0001~", iaSegments);
	}
	
	public void test_Loop2110D_E0313_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110D_E0313_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, hipaaError.getErrorCode());
		assertEquals("The rule validation for E0313 failed.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB03__ServiceTypeCode", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*****Y*HC:99202~", hipaaError.getHipaaData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("23", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110C_EB01_A_EB07_Present_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_EB01_A_EB07_Present_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is A, then field EB07__BenefitAmount should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*A**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("10", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110C_EB01_B_C_G_J_Y_EB07_Missing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_EB01_B_C_G_J_Y_EB07_Missing_Error);
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(5, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(5, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(5, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******Y~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*C**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("21", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*G**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("22", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*J**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("23", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*Y**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("24", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110D_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110D_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError);
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(5, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(5, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(5, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("23", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*C**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****N~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("24", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*G**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****N~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("25", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*J**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****N~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("26", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*Y**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****N~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("27", segmentInfo.getIdentifier());
	}
	
	
	public void test_Loop2110D_EB01_A_EB08_Missing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110D_EB01_A_EB08_Missing_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is A, then field EB08__BenefitPercent is required.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*A**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******Y~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("23", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110C_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_EB01_B_C_G_J_Y_EB08_Present_NotRequiredError);
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(5, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(5, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(5, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*C**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("21", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*G**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("22", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*J**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("23", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB08__BenefitPercent should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*Y**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("1.1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("24", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110C_EB01_A_EB08_Missing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_EB01_A_EB08_Missing_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is A, then field EB08__BenefitPercent is required.", hipaaError.getErrorMsg());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB08__BenefitPercent", hipaaError.getSegmentName());
		assertEquals("EB*A**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******Y~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("08", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());
	}
	

	public void test_Loop2110D_EB01_A_EB07_Present_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110D_EB01_A_EB07_Present_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is A, then field EB07__BenefitAmount should not be present.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*A**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27*10*1.1****Y~", hipaaError.getHipaaData());
		assertEquals("10", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("23", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110D_EB01_B_C_G_J_Y_EB07_Missing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110D_EB01_B_C_G_J_Y_EB07_Missing_Error);
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(5, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(5, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(5, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*B**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******Y~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("23", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*C**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("24", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*G**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("25", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*J**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("26", segmentInfo.getIdentifier());
		
		segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field EB01__EligibilityOrBenefitInformation is B/C/G/J/Y, then field EB07__BenefitAmount is required.", hipaaError.getErrorMsg());
		assertEquals("EB_DependentEligibilityOrBenefitInformation_2110D%%EB07__BenefitAmount", hipaaError.getSegmentName());
		assertEquals("EB*Y**1^33^35^47^86^88^98^AL^MH^UC*HM*GOLD 123 PLAN*27******N~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("07", hipaaError.getPosition());
		assertEquals("27", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110C_EB14_HI_InvalidPointer_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_EB14_HI_InvalidPointer_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HIPAAComponentValidationInfo compInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		HipaaError hipaaError = compInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, hipaaError.getErrorCode());
		assertEquals("Value of sub-element EB14_CompositeDiagnosisCodePointer_2110C is incorrect. Expected value is 1 through 3, inclusive.", hipaaError.getErrorMsg());
		assertEquals("Loop_2110C%%EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB14_CompositeDiagnosisCodePointer_2110C", hipaaError.getSegmentName());
		assertEquals("EB*1**30**GOLD 123 PLAN*********1:2:3:4~", hipaaError.getHipaaData());
		assertEquals("4", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("14", hipaaError.getPosition());
		assertEquals("15", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110C_EB14_HI_ValidPointer_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_EB14_HI_ValidPointer_NoError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void test_Loop2110D_EB14_HI_InvalidPointer_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110D_EB14_HI_InvalidPointer_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HIPAAComponentValidationInfo compInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		HipaaError hipaaError = compInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, hipaaError.getErrorCode());
		assertEquals("Value of sub-element EB14_CompositeDiagnosisCodePointer_2110D is incorrect. Expected value is 1 through 3, inclusive.", hipaaError.getErrorMsg());
		assertEquals("Loop_2110D%%EB_DependentEligibilityOrBenefitInformation_2110D%%EB14_CompositeDiagnosisCodePointer_2110D", hipaaError.getSegmentName());
		assertEquals("EB*1**30**GOLD 123 PLAN*********1:2:3:4~", hipaaError.getHipaaData());
		assertEquals("4", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("14", hipaaError.getPosition());
		assertEquals("18", segmentInfo.getIdentifier());
	}
	
	public void test_Loop2110D_Loop2110C_EB14_HI_ValidPointer_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110D_EB14_HI_ValidPointer_NoError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void test_Loop2110C_EB14_Pointers_HI_NotPresent_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2110C_EB14_Pointers_HI_NotPresent_Error);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(2, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(2, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HIPAAComponentValidationInfo compInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		HipaaError hipaaError = compInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, hipaaError.getErrorCode());
		assertEquals("Value of sub-element EB14_CompositeDiagnosisCodePointer_2110C is incorrect. Expected value is 1 through 0, inclusive.", hipaaError.getErrorMsg());
		assertEquals("Loop_2110C%%EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB14_CompositeDiagnosisCodePointer_2110C", hipaaError.getSegmentName());
		assertEquals("EB*1**30**GOLD 123 PLAN*********1:2~", hipaaError.getHipaaData());
		assertEquals("1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("14", hipaaError.getPosition());
		assertEquals("14", segmentInfo.getIdentifier());
		hipaaDataElementValidationInfo = dataElementItr.next();
		compInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		hipaaError = compInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, hipaaError.getErrorCode());
		assertEquals("Value of sub-element EB14_CompositeDiagnosisCodePointer_2110C is incorrect. Expected value is 1 through 0, inclusive.", hipaaError.getErrorMsg());
		assertEquals("Loop_2110C%%EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB14_CompositeDiagnosisCodePointer_2110C", hipaaError.getSegmentName());
		assertEquals("EB*1**30**GOLD 123 PLAN*********1:2~", hipaaError.getHipaaData());
		assertEquals("2", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("14", hipaaError.getPosition());
		assertEquals("14", segmentInfo.getIdentifier());
	}

/*	public void test_Loop2110C_III01_NotPresent_III03_RequiredError() throws Exception {
		//TODO need to rectify this test case and also implementation to add proper validation of this segment
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2115C_III01_NotPresent_III03_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HIPAAComponentValidationInfo compInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		HipaaError hipaaError = compInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, hipaaError.getErrorCode());
		assertEquals("Value of sub-element EB14_CompositeDiagnosisCodePointer_2110D is incorrect. Expected value is 1 through 3, inclusive.", hipaaError.getErrorMsg());
		assertEquals("Loop_2110D%%EB_DependentEligibilityOrBenefitInformation_2110D%%EB14_CompositeDiagnosisCodePointer_2110D", hipaaError.getSegmentName());
		assertEquals("EB*1**30**GOLD 123 PLAN*********1:2:3:4~", hipaaError.getHipaaData());
		assertEquals("4", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("14", hipaaError.getPosition());
		assertEquals("18", segmentInfo.getIdentifier());	
	}
	*/
	public void test_Loop2115C_III03_44_III4_Missing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2115C_III03_44_III4_Missing_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field III03__CodeCategory is 44, then field III04__InjuredBodyPartName is required.", hipaaError.getErrorMsg());
		assertEquals("III_SubscriberEligibilityOrBenefitAdditionalInformation_2115C%%III04__InjuredBodyPartName", hipaaError.getSegmentName());
		assertEquals("III*ZZ*01*44~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("16", segmentInfo.getIdentifier());	
		
	}
	public void test_Loop2115C_III03_NotPresent_III4_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2115C_III03_NotPresent_III4_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field III03__CodeCategory is not 44, then field III04__InjuredBodyPartName should not be present.", hipaaError.getErrorMsg());
		assertEquals("III_SubscriberEligibilityOrBenefitAdditionalInformation_2115C%%III04__InjuredBodyPartName", hipaaError.getSegmentName());
		assertEquals("III*ZZ*01**ABC~", hipaaError.getHipaaData());
		assertEquals("ABC", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("16", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2115D_III03_44_III4_Missing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2115D_III03_44_III4_Missing_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field III03__CodeCategory is 44, then field III04__InjuredBodyPartName is required.", hipaaError.getErrorMsg());
		assertEquals("III_DependentEligibilityOrBenefitAdditionalInformation_2115D%%III04__InjuredBodyPartName", hipaaError.getSegmentName());
		assertEquals("III*ZZ*01*44~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("19", segmentInfo.getIdentifier());	
		
	}
	
	public void test_Loop2115D_III03_NotPresent_III4_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2115D_III03_NotPresent_III4_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field III03__CodeCategory is not 44, then field III04__InjuredBodyPartName should not be present.", hipaaError.getErrorMsg());
		assertEquals("III_DependentEligibilityOrBenefitAdditionalInformation_2115D%%III04__InjuredBodyPartName", hipaaError.getSegmentName());
		assertEquals("III*ZZ*01**ABC~", hipaaError.getHipaaData());
		assertEquals("ABC", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("19", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2120C_NM102_1_NM103_Missing_NM104_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120C_NM102_1_NM103_Missing_NM104_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM102__EntityTypeQualifier is 1 and field NM103__BenefitRelatedEntityLastOrOrganizationName is present then NM104__BenefitRelatedEntityFirstName is required.", hipaaError.getErrorMsg());
		assertEquals("NM1_SubscriberBenefitRelatedEntityName_2120C%%NM104__BenefitRelatedEntityFirstName", hipaaError.getSegmentName());
		assertEquals("NM1*P3*1*JONES*****SV*0202034~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("17", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2120D_NM102_1_NM103_Missing_NM104_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120D_NM102_1_NM103_Missing_NM104_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM102__EntityTypeQualifier is 1 and field NM103__BenefitRelatedEntityLastOrOrganizationName is present then NM104__BenefitRelatedEntityFirstName is required.", hipaaError.getErrorMsg());
		assertEquals("NM1_DependentBenefitRelatedEntityName_2120D%%NM104__BenefitRelatedEntityFirstName", hipaaError.getSegmentName());
		assertEquals("NM1*P3*1*JONES*****SV*0202034~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2120C_NM103_Missing_NM104_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120C_NM103_Missing_NM104_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM103__BenefitRelatedEntityLastOrOrganizationName is not present then NM104__BenefitRelatedEntityFirstName should not be used.", hipaaError.getErrorMsg());
		assertEquals("NM1_SubscriberBenefitRelatedEntityName_2120C%%NM104__BenefitRelatedEntityFirstName", hipaaError.getSegmentName());
		assertEquals("NM1*P3*1**MARCUS****SV*0202034~", hipaaError.getHipaaData());
		assertEquals("MARCUS", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("17", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2120D_NM103_Missing_NM104_NotRequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120D_NM103_Missing_NM104_NotRequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field NM103__BenefitRelatedEntityLastOrOrganizationName is not present then NM104__BenefitRelatedEntityFirstName should not be used.", hipaaError.getErrorMsg());
		assertEquals("NM1_DependentBenefitRelatedEntityName_2120D%%NM104__BenefitRelatedEntityFirstName", hipaaError.getSegmentName());
		assertEquals("NM1*P3*1**MARCUS****SV*0202034~", hipaaError.getHipaaData());
		assertEquals("MARCUS", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("04", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2120C_PER03_PER02_BothMissing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120C_PER03_PER02_BothMissing_Error);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(2, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(2, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(2, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for R0302 failed.", hipaaError.getErrorMsg());
		assertEquals("PER_SubscriberBenefitRelatedEntityContactInformation_2120C%%PER03__CommunicationNumberQualifier", hipaaError.getSegmentName());
		assertEquals("PER*IC***7176149999*TE*7176149999~", hipaaError.getHipaaData());
		//assertEquals("1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("18", segmentInfo.getIdentifier());
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P0304 failed.", hipaaError.getErrorMsg());
		assertEquals("PER_SubscriberBenefitRelatedEntityContactInformation_2120C%%PER03__CommunicationNumberQualifier", hipaaError.getSegmentName());
		assertEquals("PER*IC***7176149999*TE*7176149999~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("18", segmentInfo.getIdentifier());	
	}
	
	public void test_Loop2120D_PER03_PER02_BothMissing_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120D_PER03_PER02_BothMissing_Error);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(2, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(2, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(2, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for R0302 failed.", hipaaError.getErrorMsg());
		assertEquals("PER_DependentBenefitRelatedEntityContactInformation_2120D%%PER03__CommunicationNumberQualifier", hipaaError.getSegmentName());
		assertEquals("PER*IC***7176149999*TE*7176149999~", hipaaError.getHipaaData());
		//assertEquals("1", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("21", segmentInfo.getIdentifier());
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("The rule validation for P0304 failed.", hipaaError.getErrorMsg());
		assertEquals("PER_DependentBenefitRelatedEntityContactInformation_2120D%%PER03__CommunicationNumberQualifier", hipaaError.getSegmentName());
		assertEquals("PER*IC***7176149999*TE*7176149999~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("1", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("21", segmentInfo.getIdentifier());	
	}
	
	public void test_Loop2100B_N404_NotPresent_N403_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100B_N404_NotPresent_N403_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field N404__CountryCode is not present, then field N403__InformationReceiverPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_InformationReceiverCityStateZIPCode_2100B%%N403__InformationReceiverPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("N4*KANSAS CITY*MO~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("7", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2100C_N404_NotPresent_N403_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100C_N404_NotPresent_N403_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field N404__SubscriberCountryCode is not present, then field N403__SubscriberPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_SubscriberCityStateZIPCode_2100C%%N403__SubscriberPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("N4*KANSAS CITY*MO~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("11", segmentInfo.getIdentifier());	
	}
	
	public void test_Loop2120C_N404_NotPresent_N403_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120C_N404_NotPresent_N403_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field N404__BenefitRelatedEntityCountryCode is not present, then field N403__BenefitRelatedEntityPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_SubscriberBenefitRelatedEntityCityStateZIPCode_2120C%%N403__BenefitRelatedEntityPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("N4*KANSAS CITY*MO~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("18", segmentInfo.getIdentifier());	
	}
	
	public void test_Loop2100D_N404_NotPresent_N403_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2100D_N404_NotPresent_N403_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field N404__DependentCountryCode is not present, then field N403__DependentPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_DependentCityStateZIPCode_2100D%%N403__DependentPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("N4*KANSAS CITY*MO~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("14", segmentInfo.getIdentifier());			
	}
	
	public void test_Loop2120D_N404_NotPresent_N403_RequiredError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_Loop2120D_N404_NotPresent_N403_RequiredError);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("If field N404__BenefitRelatedEntityCountryCode is not present, then field N403__BenefitRelatedEntityPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_DependentBenefitRelatedEntityCityStateZIPCode_2120D%%N403__BenefitRelatedEntityPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("N4*KANSAS CITY*MO~", hipaaError.getHipaaData());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("20", segmentInfo.getIdentifier());		
	}
	
	public void test_Loop2100A_PER_PER03_P0304_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				_Loop2100A_PER_PER03_P0304_Error);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());		
	}	
	
	public void test_Loop2100B_N3_N301_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				_Loop2100B_N3_N301_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF02__InformationReceiverAdditionalIdentifier", hipaaError.getSegmentName());
		assertEquals("REF*TJ*ABC~", hipaaError.getHipaaData());
		assertEquals("ABC", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("02", hipaaError.getPosition());		
	}	
	
	public void test_Loop2100C_REF03_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				_Loop2100C_REF03_Error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(1, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(1, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		Iterator<HIPAASegmentValidationInfo> segInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentInfo = segInfoItr.next();
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, hipaaError.getErrorCode());
		assertEquals("REF_SubscriberAdditionalIdentification_2100C%%REF03__PlanGroupOrPlanNetworkName", hipaaError.getSegmentName());
		assertEquals("REF*49*ABC*XYZ~", hipaaError.getHipaaData());
		assertEquals("XYZ", hipaaError.getErrorFieldData());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("03", hipaaError.getPosition());		
	}	
}
