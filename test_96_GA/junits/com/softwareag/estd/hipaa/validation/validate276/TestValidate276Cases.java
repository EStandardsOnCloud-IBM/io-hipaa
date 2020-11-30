package com.softwareag.estd.hipaa.validation.validate276;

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

public class TestValidate276Cases extends HIPAABaseTest {
	
	String missingNM104_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/5010_276_212-2100B_NM104_Missing_S0204_Error_1.dat";	
	String missing2100CNM104_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/5010_276_212-2100C_NM104_Missing_S0204_Error_1.dat";	
	String missing2100DNM104_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/5010_276_212-2100D_NM104_Missing_S0204_Error_1.dat";	

	String _REF_PayerClaimControlNumber_2200D_R0203_Error = "./com/softwareag/estd/hipaa/validation/validate276/5010_276_212-REF_PayerClaimControlNumber_2200D_R0203_1.dat";	
	String _REF_InstitutionalBillTypeIdentification_2200D_R0203_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_InstitutionalBillTypeIdentification_2200D_R0203_Error_1.dat";	
	String _REF_ApplicationOrLocationSystemIdentifier_2200D_R0203_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_ApplicationOrLocationSystemIdentifier_2200D_R0203_Error_1.dat";	
	String _REF_GroupNumber_2200D_R0203_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_GroupNumber_2200D_R0203_Error_1.dat";	
	String _REF_PatientControlNumber_2200D_R0203_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_PatientControlNumber_2200D_R0203_Error_1.dat";	
	String _REF_PharmacyPrescriptionNumber_2200D_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_PharmacyPrescriptionNumber_2200D_S0204_Error_1.dat";	
	String _REF_ClaimIdentificationNumberForClearinghousesAndOtherTransmissionIntermediaries_2200D_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_ClaimIdentificationNumberForClearinghousesAndOtherTransmissionIntermediaries_2200D_S0204_Error_1.dat";	
	String _REF_ServiceLineItemIdentification_2210D_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_ServiceLineItemIdentification_2210D_S0204_Error_1.dat";	
	String _REF_PayerClaimControlNumber_2200E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_PayerClaimControlNumber_2200E_S0204_Error_1.dat";	
	String _REF_InstitutionalBillTypeIdentification_2200E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_InstitutionalBillTypeIdentification_2200E_S0204_Error_1.dat";	
	String _REF_ApplicationOrLocationSystemIdentifier_2200E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_ApplicationOrLocationSystemIdentifier_2200E_S0204_Error_1.dat";	
	String _REF_GroupNumber_2200E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_GroupNumber_2200E_S0204_Error_1.dat";	
	String _REF_PatientControlNumber_2200E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_PatientControlNumber_2200E_S0204_Error_1.dat";	
	String _REF_PharmacyPrescriptionNumber_2200E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_PharmacyPrescriptionNumber_2200E_S0204_Error_1.dat";	
	String _REF_ClaimIdentificationNumberForClearinghousesAndOtherTransmissionIntermediaries_2200E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_ClaimIdentificationNumberForClearinghousesAndOtherTransmissionIntermediaries_2200E_S0204_Error_1.dat";	
	String _REF_ServiceLineItemIdentification_2210E_S0204_Error = "./com/softwareag/estd/hipaa/validation/validate276/_REF_ServiceLineItemIdentification_2210E_S0204_Error_1.dat";
	String _REF_ISA05_FederalTaxPayer_5010_276_validate_1 = "./com/softwareag/estd/hipaa/validation/validate276/5010_276_212-ex1_ISA05_30_ISA06_USFTIN_9DigitsZeroes_1.dat";
	String _REF_ISA05_FederalTaxPayer_5010_276_validate_2 = "./com/softwareag/estd/hipaa/validation/validate276/5010_276_212-ex1_ISA05_30_ISA06_USFTIN_9DigitsZeroes_2.dat";
	String _REF_ISA05_FederalTaxPayer_5010_276_validate_3 = "./com/softwareag/estd/hipaa/validation/validate276/5010_276_212-ex1_ISA05_30_ISA06_USFTIN_9DigitsZeroes_3.dat";

	@Test
	public void testValidateMissingNM104_S0204_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(missingNM104_S0204_Error);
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
	public void testValidateMissing_2100C_NM104_S0204_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(missing2100CNM104_S0204_Error);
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
	public void testValidateMissing_2100D_NM104_S0204_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(missing2100DNM104_S0204_Error);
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
	public void test_REF_R0203_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_PayerClaimControlNumber_2200D_R0203_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_InstitutionalBillTypeIdentification_2200D_R0203_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ApplicationOrLocationSystemIdentifier_2200D_R0203_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error3() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_GroupNumber_2200D_R0203_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error4() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_PatientControlNumber_2200D_R0203_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error5() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_PharmacyPrescriptionNumber_2200D_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error6() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ClaimIdentificationNumberForClearinghousesAndOtherTransmissionIntermediaries_2200D_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error7() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ServiceLineItemIdentification_2210D_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error8() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_PayerClaimControlNumber_2200E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error9() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_InstitutionalBillTypeIdentification_2200E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error10() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ApplicationOrLocationSystemIdentifier_2200E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error11() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_GroupNumber_2200E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error12() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_PatientControlNumber_2200E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error14() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_PharmacyPrescriptionNumber_2200E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error15() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ClaimIdentificationNumberForClearinghousesAndOtherTransmissionIntermediaries_2200E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_REF_R0203_Error16() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ServiceLineItemIdentification_2210E_S0204_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_5010_276_validate_ISA05_FederalTaxPayer_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ISA05_FederalTaxPayer_5010_276_validate_1);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_5010_276_validate_ISA05_FederalTaxPayer_2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ISA05_FederalTaxPayer_5010_276_validate_2);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
	}
	
	@Test
	public void test_5010_276_validate_ISA05_FederalTaxPayer_3() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_REF_ISA05_FederalTaxPayer_5010_276_validate_3);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
	}
}
