package com.softwareag.estd.hipaa.validation.validate270;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaService;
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

public class TestValidate270Cases extends HIPAABaseTest {

	
	String hipaaFileCorrectData = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex1.txt";
	String hipaaFileRequiredAndPairedFail = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-RequiredFail.txt";
	String hipaaFileRequiredAndPairedFailDiffDelimiter = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-RequiredFailDiffDelimiter.txt";
	String hipaaFileConditionalRequiredAndNotUsedFail = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex1-ConditionalRequiredAndNotUsedFail.txt";
	String hipaaFileStRequiredFail = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex1-SituationalRequiredFail.txt";
	String hipaaFileStFixedValue = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex1-SituationalFixedValue.txt";
	String hipaaFileStFixedRequiredValue = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex1-STFixedRequiredValue.txt";
	String fieldRepeat = "./com/softwareag/estd/hipaa/validation/validate270/fieldRepeat.txt";
	String notUsed = "./com/softwareag/estd/hipaa/validation/validate270/notUsed.txt";
	String refMaxRepeatError = "./com/softwareag/estd/hipaa/validation/validate270/REF_RepeatMAXError.txt";
	String validWithDiffDelimiters = "./com/softwareag/estd/hipaa/validation/validate270/270ValidWithDiffDelimiters.txt";
	String invalidEB08requiredonEb01A = "./com/softwareag/estd/hipaa/validation/validate270/5010_271x279-ex1a_Loop2110C_EB08_Required_EB01_IS_A_error-1.dat";
	
	String _C1203_NM1_2100A_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-C1203_NM1_2100A_NoError.dat";
	String _C1203_NM1_2100B_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-C1203_NM1_2100B_NoError.dat";
	String _C1203_NM1_2100C_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-C1203_NM1_2100C_NoError.dat";
	String _C1203_NM1_2100D_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-C1203_NM1_2100D_NoError.dat";
	String _NM102_2_NM101_GP_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100A_NM102_2_NM101_GP_Error.dat";
	String _2100A_NM102_04_Required_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100A_NM102_04_Required_Error.dat";
	String _2100B_NM102_04_Required_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100B_NM102_04_Required_Error.dat";
	String _2100C_NM102_04_NotRequired_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_NM102_04_NotRequired_Error.dat";
	String _2100C_REF0203_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_REF0203_NoError.dat";
	String _2110C_REF0203_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2110C_REF0203_NoError.dat";
	String _2100D_REF0203_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100D_REF0203_NoError.dat";
	String _2110D_REF0203_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2110D_REF0203_NoError.dat";
	String _2110C_EQ0102_Exclusion_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2110C_EQ0102_Exclusion_Error.dat";
	String _2110D_EQ0102_Exclusion_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2110D_EQ0102_Exclusion_Error.dat";
	
	String _2100B_REF02_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100B_REF02_Error.dat";
	String _2100C_REF02_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_REF02_Error.dat";
	String _2100D_REF02_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100D_REF02_Error.dat";
	
	String _2100C_PRV03_SY_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_PRV03_SY_Error.dat";
	String _2100C_PRV03_EI_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_PRV03_EI_Error.dat";
	String _2100D_PRV03_SY_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100D_PRV03_SY_Error.dat";
	String _2100D_PRV03_EI_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100D_PRV03_EI_Error.dat";
	
	String _2100B_N4_S0403_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100B_N4_S0403_Error.dat";
	String _2100C_N4_S0403_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_N4_S0403_Error.dat";
	String _2100D_N4_S0403_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100D_N4_S0403_Error.dat";
	
	String _2100C_EQ05_HI_InvalidPointer_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_EQ05_HI_InvalidPointer_Error.dat";
	String _2100D_EQ05_HI_InvalidPointer_Error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100D_EQ05_HI_InvalidPointer_Error.dat";
	String _2100C_EQ05_HI_ValidPointer_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100C_EQ05_HI_ValidPointer_NoError.dat";
	String _2100D_EQ05_HI_ValidPointer_NoError = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-2100D_EQ05_HI_ValidPointer_NoError.dat";
	
	String _2100A_NM1_NM108_Valid02_Error_1 = "com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex1_2100A_NM1_NM108_Valid02_Error_1.dat";
	String invalid_HL_Child_Code_error = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-Invalid_HL_ChildCode_error.dat";
	String _2100C_DMG_Valid_Error_1 = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex3_DTP_2100C_Valid_Error_1.dat";
	String _2100C_INS_Valid_Error_1 = "./com/softwareag/estd/hipaa/validation/validate270/5010_270x279-ex3_INS_2100C_P1112_Error_1.dat";
	
	
	public void testInvalid_HL_Child_Code_error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalid_HL_Child_Code_error);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		HIPAADataElementValidationInfo elementInfo = segmentInfo.getDataElementInfoList().get(0);
		assertEquals(1, elementInfo.getDataElemetErrors());
		Set<HipaaError> errors = elementInfo.getErrors();
		for(HipaaError hipaaError : errors) {
			assertEquals(HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT, hipaaError.getErrorCode());
			assertEquals("HL_SubscriberLevel_2000C",
					hipaaError.getSegmentName());
		}		
	}
	
	public void testParseValidateCorrectData() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileCorrectData);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}

	
	public void testParseValidatePairedAndRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileRequiredAndPairedFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(2, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(2, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(2, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A", hipaaError.getSegmentName());
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("NM1*PR*2*ABC COMPANY******842610001~", hipaaError.getHipaaData());
		assertEquals("NM1_InformationSourceName_2100A%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
	}
	
	public void testParseValidateConditionalRequiredAndNotUsed() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileConditionalRequiredAndNotUsedFail);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		List<HIPAADataElementValidationInfo> dataElementInfoList = segmentValidationInfo.getDataElementInfoList();
		//HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A", error.getSegmentName());
		
		//segmentValidationInfo = segmentIterator.next();
/*		errors = dataElementInfoList.get(1).getErrors();
/*		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM112", error.getSegmentName());
		assertEquals("NM1*PR*2******PI*842610001***abc~", error.getHipaaData());
		
*/		errors = dataElementInfoList.get(1).getErrors();
		assertEquals(1, errors.size());
		error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM112", error.getSegmentName());
		assertEquals("NM1*PR*2******PI*842610001***abc~", error.getHipaaData());
	}
	
	public void testParseValidateSituationalRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileStRequiredFail);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM104__InformationSourceFirstName", error.getSegmentName());
		assertEquals("NM1*2B*2*JOHN*RER****PI*842610001~", error.getHipaaData());
		
	}
	public void testValidateEB08requiredForEB01IsA() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidEB08requiredonEb01A);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("EB_SubscriberEligibilityOrBenefitInformation_2110C%%EB07__BenefitAmount", error.getSegmentName());
		assertEquals("EB*A**30**GOLD 123 PLAN**100~", error.getHipaaData());
		
	}
	
	public void testParseValidateSituationalFixedValue() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileStFixedValue);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM102__EntityTypeQualifier", error.getSegmentName());
		assertEquals("NM1*PR*1*ABC COMPANY*PT****PI*842610001~", error.getHipaaData());
	}

	public void testParseValidateSituationalFixedValueAndRequired() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileStFixedRequiredValue);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		
		Iterator<HIPAASegmentValidationInfo> segmentIterator = segmentInfoList.iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentIterator.next();
		List<HIPAADataElementValidationInfo> dataElementInfoList = segmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementInfoList.get(0);
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error.getErrorCode());
		assertEquals("Value of data element NM102__EntityTypeQualifier is incorrect. If field NM101__EntityIdentifierCode is not GP, then field NM102__EntityTypeQualifier should not be 1.", error.getErrorMsg());
		assertEquals("NM1_InformationSourceName_2100A%%NM102__EntityTypeQualifier", error.getSegmentName());
		assertEquals("1", error.getErrorFieldData());
		assertEquals("02", error.getPosition());
		assertEquals("2", error.getSnipLevel());
		assertEquals("NM1*PR*1*Smith*John****PI*842610001~", error.getHipaaData());
		
//		dataElementValidationInfo = dataElementInfoList.get(1);
//		errors = dataElementValidationInfo.getErrors();
//		assertEquals(1, errors.size());
//		error = errors.iterator().next();
//		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
//		assertEquals("NM1_InformationSourceName_2100A%%Field_02", error.getSegmentName());
//		assertEquals("NM1*PR*1*ABC COMPANY*****PI*842610001~", error.getHipaaData());
		
	}
	
	public void testNotUsed() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(notUsed);
		
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(error.getErrorCode(), HIPAAErrorCodes.ERROR_HIPAA_NOT_USED);
		assertEquals("DMG*D8*19430121*F*t", error.getHipaaData().substring(0, error.getHipaaData().length()-1));
		assertEquals("DMG_DependentDemographicInformation_2100D"+HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR+"DMG04", error.getSegmentName());
		
	}
	
	
	
	
	public void testSegmentIdentifier() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo("ra_5010_270x279-ex1_2000D_HI_HI03_NotUsedField_Error_1.txt.dat");
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getComponentInfoList().iterator().next().getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("HI_DependentHealthCareDiagnosisCode_2100D%%HI03_HealthCareCodeInformation_2100D%%HI03_03", error.getSegmentName());
		assertEquals("22", segmentValidationInfo.getIdentifier());
	}
	
	public void testREFMax() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(refMaxRepeatError);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED, error.getErrorCode());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B", error.getSegmentName());
		assertEquals("6", segmentValidationInfo.getIdentifier());
	}

	@Test
	public void testValidateDifferentDelimiterWhichDoesNotRequiresEscape_01() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validWithDiffDelimiters);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void testValidateDifferentDelimiterWhichDoesNotRequiresEscape_02() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(hipaaFileRequiredAndPairedFailDiffDelimiter);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		assertEquals(2, interchangeValidationInfo.getNoOfInterchangeErrors());
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		assertEquals(2, groupValidationInfo.getNoOfGroupErrors());
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		assertEquals(2, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, hipaaError.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A", hipaaError.getSegmentName());
		hipaaDataElementValidationInfo = dataElementItr.next();
		hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED, hipaaError.getErrorCode());
		assertEquals("NM1+PR+2+ABC COMPANY++++++842610001!", hipaaError.getHipaaData());
		assertEquals("NM1_InformationSourceName_2100A%%NM108__IdentificationCodeQualifier", hipaaError.getSegmentName());
	}
	
	public void testC1203_NM1_2100A_NoConditionalError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_C1203_NM1_2100A_NoError);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM112", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", error.getErrorMsg());
		assertEquals("RT", error.getErrorFieldData());
		assertEquals("NM1*PR*2*BONE AND JOINT*****PI*842610001***RT~", error.getHipaaData());
		assertEquals("12", error.getPosition());
		assertEquals("4", segmentValidationInfo.getIdentifier());
	}
	
	public void testC1203_NM1_2100B_NoConditionalError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_C1203_NM1_2100B_NoError);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_InformationReceiverName_2100B%%NM112", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", error.getErrorMsg());
		assertEquals("RT", error.getErrorFieldData());
		assertEquals("NM1*1P*2*BONE AND JOINT CLINIC*****SV*2000035***RT~", error.getHipaaData());
		assertEquals("12", error.getPosition());
		assertEquals("6", segmentValidationInfo.getIdentifier());
	}
	
	public void testC1203_NM1_2100C_NoConditionalError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_C1203_NM1_2100C_NoError);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_SubscriberName_2100C%%NM112", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", error.getErrorMsg());
		assertEquals("RT", error.getErrorFieldData());
		assertEquals("NM1*IL*1*SMITH*ROBERT****MI*11122333301***RT~", error.getHipaaData());
		assertEquals("12", error.getPosition());
		assertEquals("9", segmentValidationInfo.getIdentifier());
	}
	
	public void testC1203_NM1_2100D_NoConditionalError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_C1203_NM1_2100D_NoError);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("NM1_DependentName_2100D%%NM112", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", error.getErrorMsg());
		assertEquals("RT", error.getErrorFieldData());
		assertEquals("NM1*03*1*SMITH*MARY LAO********RT~", error.getHipaaData());
		assertEquals("12", error.getPosition());
		assertEquals("16", segmentValidationInfo.getIdentifier());
	}
	
	public void testNM102_2_NM101_GP_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_NM102_2_NM101_GP_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM102__EntityTypeQualifier", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Value of data element NM102__EntityTypeQualifier is incorrect. If field NM101__EntityIdentifierCode is not GP, then field NM102__EntityTypeQualifier should not be 1.", error.getErrorMsg());
		assertEquals("1", error.getErrorFieldData());
		assertEquals("NM1*P5*1*BONE AND JOINT*COMP****PI*842610001~", error.getHipaaData());
		assertEquals("02", error.getPosition());
		assertEquals("4", segmentValidationInfo.getIdentifier());
	}
	
	public void test2100A_NM102_04_Required_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100A_NM102_04_Required_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM104__InformationSourceFirstName", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM104__InformationSourceFirstName is required.", error.getErrorMsg());
		assertEquals("", error.getErrorFieldData());
		assertEquals("NM1*GP*1*BONE AND JOINT*****PI*842610001~", error.getHipaaData());
		assertEquals("04", error.getPosition());
		assertEquals("4", segmentValidationInfo.getIdentifier());
	}
	
	public void test2100B_NM102_04_Required_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100B_NM102_04_Required_Error);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error.getErrorCode());
		assertEquals("NM1_InformationReceiverName_2100B%%NM104__InformationReceiverFirstName", error.getSegmentName());
		assertEquals("2", error.getSnipLevel());
		assertEquals("If field NM102__EntityTypeQualifier is 1, then field NM104__InformationReceiverFirstName is required.", error.getErrorMsg());
		assertEquals("", error.getErrorFieldData());
		assertEquals("NM1*1P*1*BONE AND JOINT CLINIC*****SV*2000035~", error.getHipaaData());
		assertEquals("04", error.getPosition());
		assertEquals("6", segmentValidationInfo.getIdentifier());
	}
	
	public void test2100C_NM102_04_NotRequired_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_NM102_04_NotRequired_Error);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void test2100C_REF0203_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_REF0203_NoError);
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
		assertEquals("REF_SubscriberAdditionalIdentification_2100C%%REF03", hipaaError.getSegmentName());
		assertEquals("Desc", hipaaError.getErrorFieldData());
		assertEquals("REF*18*660415*Desc~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("10", segmentInfo.getIdentifier());
	}
	
	public void test2110C_REF0203_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2110C_REF0203_NoError);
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
		assertEquals("REF_SubscriberAdditionalInformation_2110C%%REF03", hipaaError.getSegmentName());
		assertEquals("Desc", hipaaError.getErrorFieldData());
		assertEquals("REF*9F*660415*Desc~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("13", segmentInfo.getIdentifier());
	}
	
	public void test2100D_REF0203_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100D_REF0203_NoError);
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
		assertEquals("REF_DependentAdditionalIdentification_2100D%%REF03", hipaaError.getSegmentName());
		assertEquals("Desc", hipaaError.getErrorFieldData());
		assertEquals("REF*1L*660415*Desc~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("16", segmentInfo.getIdentifier());
	}
	
	public void test2110D_REF0203_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2110D_REF0203_NoError);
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
		assertEquals("REF_DependentAdditionalInformation_2110D%%REF03", hipaaError.getSegmentName());
		assertEquals("Desc", hipaaError.getErrorFieldData());
		assertEquals("REF*9F*660415*Desc~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("21", segmentInfo.getIdentifier());
	}

	public void test2110C_EQ0102_Exclusion_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2110C_EQ0102_Exclusion_Error);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, hipaaError.getErrorCode());
		assertEquals("The rule validation for E0102 failed.", hipaaError.getErrorMsg());
		assertEquals("EQ_SubscriberEligibilityOrBenefitInquiry_2110C%%EQ01__ServiceTypeCode", hipaaError.getSegmentName());
		//assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("EQ*30*HC:99202~", hipaaError.getHipaaData());
		assertEquals("01", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("12", segmentInfo.getIdentifier());
	}
	
	public void test2110D_EQ0102_Exclusion_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2110D_EQ0102_Exclusion_Error);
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
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_EXCLUSION, hipaaError.getErrorCode());
		assertEquals("The rule validation for E0102 failed.", hipaaError.getErrorMsg());
		assertEquals("EQ_DependentEligibilityOrBenefitInquiry_2110D%%EQ01__ServiceTypeCode", hipaaError.getSegmentName());
		//assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("EQ*30*HC:99202***1~", hipaaError.getHipaaData());
		assertEquals("01", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("21", segmentInfo.getIdentifier());
	}
	
	
	public void test2100B_REF02_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100B_REF02_Error);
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
		assertEquals("The data 660415 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF02__InformationReceiverAdditionalIdentifier", hipaaError.getSegmentName());
		assertEquals("660415", hipaaError.getErrorFieldData());
		assertEquals("REF*SY*660415~", hipaaError.getHipaaData());
		assertEquals("02", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("7", segmentInfo.getIdentifier());
	}
	
	public void test2100C_REF02_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_REF02_Error);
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
		assertEquals("The data 660415 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("REF_SubscriberAdditionalIdentification_2100C%%REF02__SubscriberSupplementalIdentifier", hipaaError.getSegmentName());
		assertEquals("660415", hipaaError.getErrorFieldData());
		assertEquals("REF*SY*660415~", hipaaError.getHipaaData());
		assertEquals("02", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("10", segmentInfo.getIdentifier());
	}
	
	public void test2100D_REF02_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100D_REF02_Error);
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
		assertEquals("The data 660415 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("REF_DependentAdditionalIdentification_2100D%%REF02__DependentSupplementalIdentifier", hipaaError.getSegmentName());
		assertEquals("660415", hipaaError.getErrorFieldData());
		assertEquals("REF*SY*660415~", hipaaError.getHipaaData());
		assertEquals("02", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("17", segmentInfo.getIdentifier());
	}
	
	public void test2100C_PRV03_SY_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_PRV03_SY_Error);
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
		assertEquals("The data 123489 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("PRV_ProviderInformation_2100C%%PRV03__ProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("123489", hipaaError.getErrorFieldData());
		assertEquals("PRV*RF*SY*123489~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("10", segmentInfo.getIdentifier());
	}
	
	public void test2100C_PRV03_EI_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_PRV03_EI_Error);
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
		assertEquals("The data 123489 is not in valid format. Expected format for Employer's Identification Number consists of 9 digits, two fields separated by hyphens: 00-0000000.", hipaaError.getErrorMsg());
		assertEquals("PRV_ProviderInformation_2100C%%PRV03__ProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("123489", hipaaError.getErrorFieldData());
		assertEquals("PRV*RF*EI*123489~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("11", segmentInfo.getIdentifier());
	}
	
	public void test2100D_PRV03_SY_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100D_PRV03_SY_Error);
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
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("The data 123489 is not in valid format. Expected format for Social Security Number consists of 9 digits, three fields separated by hyphens: AAA-GG-SSSS.", hipaaError.getErrorMsg());
		assertEquals("PRV_ProviderInformation_2100D%%PRV03__ProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("123489", hipaaError.getErrorFieldData());
		assertEquals("PRV*RF*SY*123489~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("17", segmentInfo.getIdentifier());
	}
	
	public void test2100D_PRV03_EI_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100D_PRV03_EI_Error);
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
		assertEquals("The data 123489 is not in valid format. Expected format for Employer's Identification Number consists of 9 digits, two fields separated by hyphens: 00-0000000.", hipaaError.getErrorMsg());
		assertEquals("PRV_ProviderInformation_2100D%%PRV03__ProviderIdentifier", hipaaError.getSegmentName());
		assertEquals("123489", hipaaError.getErrorFieldData());
		assertEquals("PRV*RF*EI*123489~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("17", segmentInfo.getIdentifier());
	}
	
	
	public void test2100B_N4_S0403_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100B_N4_S0403_Error);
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
		assertEquals("If field N404__CountryCode is not present, then field N403__InformationReceiverPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_InformationReceiverCityStateZIPCode_2100B%%N403__InformationReceiverPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("N4*MIAMI*MO~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("7", segmentInfo.getIdentifier());
	}
	
	public void test2100C_N4_S0403_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_N4_S0403_Error);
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
		assertEquals("If field N404__CountryCode is not present, then field N403__SubscriberPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_SubscriberCityStateZIPCode_2100C%%N403__SubscriberPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("N4*MIAMI*MO~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("10", segmentInfo.getIdentifier());
	}
	
	public void test2100D_N4_S0403_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100D_N4_S0403_Error);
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
		assertEquals("If field N404__CountryCode is not present, then field N403__DependentPostalZoneOrZIPCode is required.", hipaaError.getErrorMsg());
		assertEquals("N4_DependentCityStateZIPCode_2100D%%N403__DependentPostalZoneOrZIPCode", hipaaError.getSegmentName());
		assertEquals("", hipaaError.getErrorFieldData());
		assertEquals("N4*MIAMI*MO~", hipaaError.getHipaaData());
		assertEquals("03", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		assertEquals("18", segmentInfo.getIdentifier());
	}
	
	public void test2100C_EQ05_HI_InvalidPointer_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_EQ05_HI_InvalidPointer_Error);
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
		HIPAAComponentValidationInfo compInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		HipaaError hipaaError = compInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, hipaaError.getErrorCode());
		assertEquals("Value of sub-element EQ05_CompositeDiagnosisCodePointer_2110C is incorrect. Expected value is 1 through 3, inclusive.", hipaaError.getErrorMsg());
		assertEquals("Loop_2110C%%EQ_SubscriberEligibilityOrBenefitInquiry_2110C%%EQ05_CompositeDiagnosisCodePointer_2110C", hipaaError.getSegmentName());
		assertEquals("4", hipaaError.getErrorFieldData());
		assertEquals("EQ*30****1:2:3:4~", hipaaError.getHipaaData());
		assertEquals("05", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		//assertEquals("4", compInfo.getIdentifier);
		assertEquals("05", hipaaDataElementValidationInfo.getIdentifier());
		assertEquals("13", segmentInfo.getIdentifier());
	}
	
	public void test2100C_EQ05_HI_ValidPointer_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100C_EQ05_HI_ValidPointer_NoError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	public void test2100D_EQ05_HI_InvalidPointer_Error() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100D_EQ05_HI_InvalidPointer_Error);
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
		HIPAAComponentValidationInfo compInfo = hipaaDataElementValidationInfo.getComponentInfoList().iterator().next();
		HipaaError hipaaError = compInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT, hipaaError.getErrorCode());
		assertEquals("Value of sub-element EQ05_CompositeDiagnosisCodePointer_2110D is incorrect. Expected value is 1 through 3, inclusive.", hipaaError.getErrorMsg());
		assertEquals("Loop_2110D%%EQ_DependentEligibilityOrBenefitInquiry_2110D%%EQ05_CompositeDiagnosisCodePointer_2110D", hipaaError.getSegmentName());
		assertEquals("8", hipaaError.getErrorFieldData());
		assertEquals("EQ*30****1:2:3:8~", hipaaError.getHipaaData());
		assertEquals("05", hipaaError.getPosition());
		assertEquals("2", hipaaError.getSnipLevel());
		//assertEquals("4", compInfo.getIdentifier);
		assertEquals("05", hipaaDataElementValidationInfo.getIdentifier());
		assertEquals("20", segmentInfo.getIdentifier());
	}
	
	public void test2100D_EQ05_HI_ValidPointer_NoError() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(_2100D_EQ05_HI_ValidPointer_NoError);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	
	// This test validates the Federal Tax payer number for field NM109 when NM108
	// is FI.
	public void test_2100A_NM1_NM108_Valid02_Error_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(
				_2100A_NM1_NM108_Valid02_Error_1);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());

		List<HIPAAInterchangeValidationInfo> interchangeInfoList = validationInfo.getInterchangeInfoList();
		HIPAAInterchangeValidationInfo interchangeValidationInfo = interchangeInfoList.iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList()
				.iterator().next();
		assertEquals(1, transactionValidationInfo.getNoOfTransactionErrors());
		HIPAASegmentValidationInfo segmentInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		assertEquals(1, segmentInfo.getNoOfSegmentErrors());
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElementItr.next();
		HipaaError hipaaError = hipaaDataElementValidationInfo.getErrors().iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INVALID_ID_NUMBER, hipaaError.getErrorCode());
		assertEquals("NM1_InformationSourceName_2100A%%NM109__InformationSourcePrimaryIdentifier",
				hipaaError.getSegmentName());
	}	
	
	@Test
	public void testValidate_2100_DTP_999Ack() throws Exception {	
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2100C_DMG_Valid_Error_1),null,validateOutput);
		String[] message999 = (String[])ValuesEmulator.get(validateOutput, "999");
		String expectedMessage = "ST*999*0001*005010X231A1~AK1*HS*123456*005010X279A1~AK2*270*1234*005010X279A1~IK3*PRV*13*2100*8~IK4*3*127*I12*207Q00000X~IK3*DMG*14*2100*8~IK4*2*1251*8*194355190~CTX*SITUATIONAL TRIGGER*DMG*14*2100*1*1250~IK5*R*I5~AK9*R*1*1*0~SE*11*0001";
		String actualMessage = message999[0].substring(message999[0].indexOf("ST"),message999[0].indexOf("~GE"));
		assertEquals(expectedMessage,actualMessage);		
	}
	
	@Test
	public void testValidate_2100_INS_999Ack() throws Exception {	
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(_2100C_INS_Valid_Error_1),null,validateOutput);
		String[] message999 = (String[])ValuesEmulator.get(validateOutput, "999");
		String expectedMessage = "ST*999*0001*005010X231A1~AK1*HS*123456*005010X279A1~AK2*270*1234*005010X279A1~IK3*PRV*13*2100*8~IK4*3*127*I12*207Q00000X~IK3*INS*15*2100*8~IK4*12*1251*I10*t~IK5*R*I5~AK9*R*1*1*0~SE*10*0001";
		String actualMessage = message999[0].substring(message999[0].indexOf("ST"),message999[0].indexOf("~GE"));
		assertEquals(expectedMessage,actualMessage);		
	}
}
