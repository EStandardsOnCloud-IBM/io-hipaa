package com.softwareag.estd.hipaa.itrac;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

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

public class TestHipaaITrac_190To300 extends HIPAABaseTest {
	String itracWMH192 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000A_RDM01_BM_RDM03_Present_Error_1.dat";
	String itracWMH197 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000B_PER02_Missing_Error_1.dat";
	String itracWMH194 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000A_RDM04_Present_NotReqd_Error_1.dat";
	String itracWMH198 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000B_PER05_InvalidValue_EX_PER03_EM_Error_1.dat";
	String itracWMH199 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Valid_1000C_N101_ValidValue_C1_Error_0.dat";
	String itracWMH202 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000C_PER05_InvalidValue_EX_PER03_EM_Error_1.dat";
	String itracWMH203 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_2000A_ENT02_Missing_P020304_Error_2.dat";
	String itracWMH204 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_2000A_ENT03_InvalidValue_1_Error_1.dat";
	String itracWMH206 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_2300A_DTM02_Missing_DTM01_AAG_Error_2.dat";
	String itracWMH207 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_2310A_IT101_IncorrectSequence_Error_1.dat";
	String itracWMH209 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_2315A_SLN01_Incorrect_Sequence_Error_1.dat";
	String itracWMH212 = "./com/softwareag/estd/hipaa/itrac/5010_221A1_835_TRN03_StartWith_Invalid.txt";
	String itracWMH214 = "./com/softwareag/estd/hipaa/itrac/5010_270x279-ex1_2110C_EQ01_EQ02_Absent_Error_1.dat";
	String nm12120Situational = "./com/softwareag/estd/hipaa/itrac/5010_271-NM1_2120C_NM1_Situational_required_error_1.dat";
	String nm104Situational = "./com/softwareag/estd/hipaa/itrac/5010_270x279-NM04-Situational-required-nm.dat";
	@Test
	public void testWMH192() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH192);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("RDM*BM*XYZ INSURANCE*8001234567~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("RDM_PremiumReceiversRemittanceDeliveryMethod_1000A%%RDM03__PremiumReceiversCommunicationNumber", error1.getSegmentName());
		assertEquals("8001234567", error1.getErrorFieldData());
	}
	public void testNM12120CSituational() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(nm12120Situational);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("NM1*P3*2*JONES*G****SV*0202034~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("NM1_SubscriberBenefitRelatedEntityName_2120C%%NM104__BenefitRelatedEntityFirstName", error1.getSegmentName());
		assertEquals("G", error1.getErrorFieldData());
	}
	public void testNM104SituationalIn277() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(nm104Situational);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("NM1*41*2*XYZ SERVICE*AD****46*X67E~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("NM1_InformationReceiverName_2100B%%NM104__InformationReceiverFirstName", error1.getSegmentName());
	}
	
	public void testValidateItracWMH194() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH194);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElemIterator = segmentInfoList.get(0).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElemIterator.next();
		Set<HipaaError> errors = hipaaDataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("2", error.getSnipLevel());
		assertEquals("ERROR_HIPAA_SITUATIONAL_REQUIRED", error.getErrorCode());
		assertEquals("If field RDM01__RemittanceDeliveryMethodCode is FT, then field RDM03__PremiumReceiversCommunicationNumber is required.", error.getErrorMsg());
		assertEquals("RDM_PremiumReceiversRemittanceDeliveryMethod_1000A%%RDM03__PremiumReceiversCommunicationNumber", error.getSegmentName());

		hipaaDataElementValidationInfo = dataElemIterator.next();
		errors = hipaaDataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("2", error.getSnipLevel());
		assertEquals("ERROR_HIPAA_NOT_USED", error.getErrorCode());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", error.getErrorMsg());
		assertEquals("RDM_PremiumReceiversRemittanceDeliveryMethod_1000A%%RDM04", error.getSegmentName());
	}

	@Test
	public void testWMH197() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH197);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("PER_PremiumPayersAdministrativeContact_1000B", error1.getSegmentName());
		assertEquals("", error1.getErrorFieldData());
		assertEquals("PER*IC**TE*8001234567*EX*9876*FX*8008889999", error1.getHipaaData());
	}

	@Test
	public void testWMH198() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH198);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("PER_PremiumPayersAdministrativeContact_1000B%%PER03__CommunicationNumberQualifier", error1.getSegmentName());
		assertEquals("EM", error1.getErrorFieldData());
		assertEquals("PER*IC*JOHN*EM*JOHN@GMAIL.COM*EX*1234~", error1.getHipaaData());
	}

	@Test
	public void testWMH199() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH199);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	
	String itracWMH201 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000C_N102_Present_N103_Present_R0203_Error_1.dat";
	public void testWMH201() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH201);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, error1.getErrorCode());
		assertEquals("1", error1.getSnipLevel());
		assertEquals("N1_IntermediaryBankInformation_1000C%%N102__IntermediaryBankName", error1.getSegmentName());
		assertEquals("N1*ZL*DEUTSCHE BANK*57*123456789~", error1.getHipaaData());
	}

	@Test
	public void testWMH202() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH202);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("PER_IntermediaryBanksAdministrativeContact_1000C%%PER03__CommunicationNumberQualifier", error1.getSegmentName());
		assertEquals("EM", error1.getErrorFieldData());
		assertEquals("PER*IC*JOHN*EM*JOHN@GMAIL.COM*EX*1234~", error1.getHipaaData());
	}

	public void testValidateItracWMH203() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH203);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(2, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElemIterator = segmentInfoList.get(0).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElemIterator.next();
		Set<HipaaError> errors = hipaaDataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("2", error.getSnipLevel());
		assertEquals("ERROR_X12_ENUM", error.getErrorCode());
		assertEquals("ns:ENT02__EntityIdentifierCode", error.getSegmentName());
		assertEquals("\r\nENT*1**24*123456789", error.getHipaaData());
		errors = (Set<HipaaError>) segmentInfoList.get(1).getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals("1", error.getSnipLevel());
		assertEquals("ERROR_HIPAA_UnidentifiedData", error.getErrorCode());
	}

	@Test
	public void testWMH204() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH204);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("ENT_OrganizationSummaryRemittance_2000A%%ENT03__IdentificationCodeQualifier", error1.getSegmentName());
		assertEquals("1", error1.getErrorFieldData());
		assertEquals("ENT*1*UN*1*123456789~", error1.getHipaaData());
	}

	public void testWMH206() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH206);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataElemIterator = segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElemIterator.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		errors.addAll(dataElemIterator.next().getErrors());
		assertEquals(2, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			HipaaError error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED)) {
				assertEquals("DTM*AAG~", error1.getHipaaData());
				assertEquals("1", error1.getSnipLevel());
				assertEquals("DTM_OrganizationalCoveragePeriod_2300A%%DTM02__Date", error1.getSegmentName());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED)) {
				assertEquals("2", error1.getSnipLevel());
				assertEquals("DTM_OrganizationalCoveragePeriod_2300A%%DTM02__Date", error1.getSegmentName());
				assertEquals("DTM*AAG~", error1.getHipaaData());
			} else {
				fail("Unknown Error");
			}
		}
	}

	@Test
	public void testWMH207() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH207);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_INCREMENTAL, error1.getErrorCode());
		assertEquals("1", error1.getSnipLevel());
		assertEquals("Loop_2300A%%Loop_2310A%%IT1_SummaryLineItem_2310A%%IT101__LineItemControlNumber", error1.getSegmentName());
		assertEquals("2", error1.getErrorFieldData());
		String expectedMessage =
		        "RMR*1L*970501001*PO*16500~" + "REF*ZZ*123456789~" + "IT1*2~" + "SLN*1**O*5*IE~" + "SLN*2**O*75*10~";
		assertEquals(expectedMessage, error1.getHipaaData());
	}

	@Test
	public void testWMH209() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH209);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_INCREMENTAL, error1.getErrorCode());
		assertEquals("1", error1.getSnipLevel());
		assertEquals("Loop_2310A%%Loop_2315A%%SLN_MemberCount_2315A%%SLN01__LineItemControlNumber", error1.getSegmentName());
		assertEquals("7", error1.getErrorFieldData());
		String expectedMessage = "IT1*1~" + "SAC*C*G740***0~" + "SLN*1**O*5*10~" + "SLN*2**O*5*IE~" + "SLN*7**O*5*PR~";
		assertEquals(expectedMessage, error1.getHipaaData());
	}
	
	String itracWMH211 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Valid_2000B_ENT01_ValidValue_1_Error_0.dat";
	public void testWMH211() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH211);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}

	@Test
	public void testWMH212() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH212);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_STARTSWITH, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("TRN_ReassociationTraceNumber%%TRN03__PayerIdentifier", error1.getSegmentName());
		assertEquals("TRN*1*3920394930203*0311234567~", error1.getHipaaData());
		assertEquals("0311234567", error1.getErrorFieldData());
	}

	@Test
	public void testWMH214() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH214);
		assertEquals(3, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		itr.next();
		itr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, error1.getErrorCode());
		//TODO snip level should 1, should be rectified.
		assertEquals("2", error1.getSnipLevel());
		assertEquals("EQ_SubscriberEligibilityOrBenefitInquiry_2110C%%EQ01__ServiceTypeCode", error1.getSegmentName());
		assertEquals("EQ*30*AD:ABC*FAM~", error1.getHipaaData());
	}

	String itracWMH218 = "./com/softwareag/estd/hipaa/itrac/5010_278x217A1-invalid-HSD03-missing-error-1.dat";
	public void testWMH218() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH218);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("HSD_HealthCareServicesDelivery_2000E%%HSD03__UnitOrBasisForMeasurementCode", error1.getSegmentName());
		assertEquals("HSD*VS*1**1.5~", error1.getHipaaData());
	}
	
	String itracWMH220 = "./com/softwareag/estd/hipaa/itrac/5010_278x217A1-missing-PWK05-and-PWK06-when-PWK02-BM-error-2.dat";
	public void testWMH220() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH220);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataElementItr =  segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementItr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("PWK_AdditionalPatientInformation_2000E%%PWK05__IdentificationCodeQualifier", error1.getSegmentName());
		assertEquals("PWK*OB*BM~", error1.getHipaaData());
		
		dataElementValidationInfo = dataElementItr.next();
		errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("PWK_AdditionalPatientInformation_2000E%%PWK06__AttachmentControlNumber", error1.getSegmentName());
		assertEquals("PWK*OB*BM~", error1.getHipaaData());
	}
	
	String itracWMH222 = "./com/softwareag/estd/hipaa/itrac/5010_278x217A1-invalid-TRN03-error-1.dat";
	public void testWMH222() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH222);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_STARTSWITH, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("TRN_PatientEventTrackingNumber_2000E%%TRN03__TraceAssigningEntityIdentifier", error1.getSegmentName());
		assertEquals("TRN*1*111099*8012345678~", error1.getHipaaData());
	}
	
	String itracWMH223 = "./com/softwareag/estd/hipaa/itrac/5010_278x217A1-invalid-UM03-missing-error-1.dat";
	public void testWMH223() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH223);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	String itracWMH219 = "./com/softwareag/estd/hipaa/itrac/5010_278x217A1-invalid-NM109-error-1.dat";
	public void testWMH219() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH219);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("NM1_PatientEventProviderName_2010EA%%NM109__PatientEventProviderIdentifier", error1.getSegmentName());
		assertEquals("NM1*SJ*1*WATSON*SUSAN****34*987654321~", error1.getHipaaData());
	}
}
