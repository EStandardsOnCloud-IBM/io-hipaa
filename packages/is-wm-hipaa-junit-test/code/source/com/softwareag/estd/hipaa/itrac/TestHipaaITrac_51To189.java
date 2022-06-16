package com.softwareag.estd.hipaa.itrac;

import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import pub.estd.hipaaImpl;
//import sun.misc.IOUtils;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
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
import com.wm.app.tn.doc.BizDocContentPart;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
//import sun.misc.BASE64Decoder;

public class TestHipaaITrac_51To189 extends HIPAABaseTest {

	String itracWMH54 = "./com/softwareag/estd/hipaa/itrac/itracWMH54.txt";
	String itracWMH55 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA01_Missing_Error_1.dat";
	String itracWMH56 = "./com/softwareag/estd/hipaa/itrac/itracWMH56.txt";
	String itracWMH57 = "./com/softwareag/estd/hipaa/itrac/itracWMH57.txt";
	String itracWMH71a = "./com/softwareag/estd/hipaa/itrac/itracWMH71a.txt";
	String itracWMH71b = "./com/softwareag/estd/hipaa/itrac/itracWMH71b.txt";
	String itracWMH83a= "./com/softwareag/estd/hipaa/itrac/itracWMH83a.txt";
	String itracWMH83b = "./com/softwareag/estd/hipaa/itrac/itracWMH83b.txt";
	String itracWMH105 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_BHT05_Invalid_HHMMSSxx_Error_1.dat";
	String itracWMH106 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2000A_HL_Invalid_Insubordination_Error_2.dat";
	String itracWMH109 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2000A_HL03_Invalid_Missing_Error_1.dat";
	String itracWMH112 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2100A_NM102_Invalid_Missing_Error_1.dat";
	String itracWMH111 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2100A_NM108_Invalid_Value_Error_1.dat";
	String itracWMH140 = "./com/softwareag/estd/hipaa/itrac/itracWMH140.dat";
	String itracWMH139 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2100E_NM103_Invalid_Missing_Error_1.dat";
	String itracWMH136 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2000E_DMG02_Invalid_YYYYMMDDHH_Error_2.dat";
	String itracWMH130 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210D_SVC07_Invalid_Missing_Error_1.dat";
	String itracWMH129 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210D_SVC01_2_Invalid_Missing_SVC01_1_HC_Error_1.dat";
	String itracWMH119 =
	        "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2200D_1K_REF02_Invalid_MaxLengthExceeded_Error_2.dat";
	String itracWMH124 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210D_SVC01_4_Invalid_HC_SVC01_2_CodeSource130_SVC01_4_NonCodeSource132_value_Error_1.dat";
	String itracWMH122 = "./com/softwareag/estd/hipaa/itrac/WMH122_Error_1.dat";
	String itracWMH125 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210D_SVC01_1_ER_Invalid_NotUsed_Error_1.dat";
	String itracWMH115 = "./com/softwareag/estd/hipaa/itrac/itracWMH115.dat";
	String itracWMH134 = "./com/softwareag/estd/hipaa/itrac/itracWMH134.dat";
	String itracWMH128 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210D_SVC01_1_Invalid_MaxLengthExceeded_Error_2.dat";
	String itracWMH143 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210E_SVC01_1_ER_Invalid_NotUsed_Error_1.dat";
	String itracWMH127 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210D_SVC01_1_NU_Invalid_SVC04_Present_Error_1.dat";
	String itracWMH146 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210E_SVC01_1_NU_Invalid_SVC04_Present_Error_1.dat";
	String itracWMH148 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210E_SVC04_Invalid_MaxLengthExceeded_SVC01_1_HC_Error_1.dat";
	String itracWMH145 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210E_SVC01_1_IV_Invalid_NotUsed_Error_1.dat";
	String itracWMH126 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2210D_SVC01_1_IV_Invalid_NotUsed_Error_1.dat";
	String itracWMH116 =
	        "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2100D_NM108_Invalid_Missing_NM109_Present_P0809_Error_2.dat";
	String itracWMH163_1 = "./com/softwareag/estd/hipaa/itrac/5010_834x220A1-2330-NM103-NM109-Situational-missing-error-1.dat";
	String itracWMH163_2 = "./com/softwareag/estd/hipaa/itrac/5010_834x220A1-2330-NM102-NM104-NM109-Situational-missing-error-1.dat";
	String itracWMH164 = "./com/softwareag/estd/hipaa/itrac/5010_834x220A1-SE02-missing-error-2.dat";
	String itracWMH165 = "./com/softwareag/estd/hipaa/itrac/5010_837x222_2400_DTP_Required-error-1.dat";
	String itracWMH167 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1-Invalid_ST03_Value_Error_1.dat";
	String itracWMH168_1 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR01_Value_Not_I_BPR07_Missing_Error_1.dat";
	String itracWMH168_2 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR01_Value_I_BPR07_isPresent_Error_1.dat";
	String itracWMH169 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR04_Value_NON_BPR01_Not_I_Error_1.dat";
	String itracWMH171 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR05_Present_BPR04_NotACH_Error_1.dat";
	String itracWMH172 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR05_NotPresent_BPR04_ACH_Error_1.dat";
	String itracWMH174 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR12_Missing_BPR04_ACH_Error_1.dat";
	String itracWMH175 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR13_Missing_BPR04_ACH_Error_2.dat";
	String itracWMH177 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR14_Missing_BPR04_ACH_Error_1.dat";
	String itracWMH178 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_BPR15_Missing_BPR04_ACH_Error_2.dat";
	String itracWMH186 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000A_N102_Present_N103_Present_R0203_Error_1.dat";
	String itracWMH188 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_1000A_N402_N404_Mutual_Exclusion_Error_1.dat";
	String itracWMH184 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_DTM06_CoveragePeriod_Missing_Rule_P0506_Error_2.dat";
	String itracWMH181 = "./com/softwareag/estd/hipaa/itrac/5010_820x218A1_Invalid_REF04_Present_NotReqd_Error_1.dat";
	
	public void testWMH55_ShouldValidateISASegmentErrorMessage() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH55);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		//assertEquals("Repetition separator 0 at the position 83 is invalid as it is a Digit,verify the ISA segment  ",validationInfo.getErrors().iterator().next().getErrorMsg());

	}

	public void testWMH126() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH126);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> itr = segmentValidationInfo.getDataElementInfoList().iterator();
		//itr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = itr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getComponentInfoList().iterator().next().getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_X12_ENUM", error.getErrorCode());
		assertEquals("2", error.getSnipLevel());

	}
	
	public void testWMH145() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH145);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> itr = segmentValidationInfo.getDataElementInfoList().iterator();
		//itr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = itr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getComponentInfoList().iterator().next().getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_X12_ENUM", error.getErrorCode());
		assertEquals("2", error.getSnipLevel());

	}
	public void testWMH146() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH146);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_SITUATIONAL_REQUIRED", error.getErrorCode());
		assertEquals("2", error.getSnipLevel());

	}
	
	public void testWMH127() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH127);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_SITUATIONAL_REQUIRED", error.getErrorCode());
		assertEquals("2", error.getSnipLevel());

	}

	public void testWMH143() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH143),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		assertEquals(
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"0\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"1\" NumberOfInfoErrors=\"0\"><ValidationResult>Passed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><ValidationResult>Passed</ValidationResult><Group GroupErrors=\"1\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Passed</ValidationResult><Transaction TransactionErrors=\"1\" Version=\"005010X212\" ControlNumber=\"0001\"><ValidationResult>Passed</ValidationResult><Segment SegmentErrors=\"1\" Identifer=\"18\"><DataElement Identifer=\"01\" DataElementErrors=\"1\"><Component ComponentErrors=\"1\" Identifer=\"01\"><Error><ErrorCode>ERROR_X12_ENUM</ErrorCode><ErrorMessage>The data [ER]  is not in the allowed list of enumeration values</ErrorMessage><Data>SVC*ER:ABC*800*****12~</Data><FieldData>ER</FieldData><SNIPLevel>2</SNIPLevel><SegmentName>SVC_ServiceLineInformation_2210E%%SVC01_CompositeMedicalProcedureIdentifier_2210E%%SVC01_01_ProductOrServiceIDQualifier</SegmentName><Position>01</Position><Severity>Warning</Severity><CustomMessage>TestCustomMessage</CustomMessage></Error></Component></DataElement></Segment></Transaction></Group></Interchange></HIPAAMessageValidationInfo>",xmlReport);
	}

	public void testWMH148() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH148),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		 System.out.println(xmlReport);
		assertEquals(
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"2\" NumberOfNormalErrors=\"2\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"0\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"2\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"2\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"2\" Version=\"005010X212\" ControlNumber=\"0001\"><ValidationResult>Failed</ValidationResult><Segment SegmentErrors=\"2\" Identifer=\"18\"><DataElement Identifer=\"04\" DataElementErrors=\"2\"><Error><ErrorCode>ERROR_X12_MAX_LENGTH</ErrorCode><ErrorMessage>The length of the field SVC04__RevenueCode is 54, expected maximum length is 48.</ErrorMessage><Data>SVC*HC:99204*800**011112345678901234567890123456789012345678901234567890***12~</Data><FieldData>011112345678901234567890123456789012345678901234567890</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>SVC_ServiceLineInformation_2210E%%SVC04__RevenueCode</SegmentName><Position>04</Position><Severity>Error</Severity></Error><Error><ErrorCode>ERROR_HIPAA_CODE_SOURCE</ErrorCode><ErrorMessage>The value [011112345678901234567890123456789012345678901234567890] is not present in the code source [132]</ErrorMessage><Data>SVC*HC:99204*800**011112345678901234567890123456789012345678901234567890***12~</Data><FieldData>011112345678901234567890123456789012345678901234567890</FieldData><SNIPLevel>5</SNIPLevel><SegmentName>SVC_ServiceLineInformation_2210E%%SVC04__RevenueCode</SegmentName><Position>04</Position><Severity>Error</Severity></Error></DataElement></Segment></Transaction></Group></Interchange></HIPAAMessageValidationInfo>",xmlReport);
	}

	public void testWMH125() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH125),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		assertEquals(
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"1\" NumberOfNormalErrors=\"0\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"1\" NumberOfInfoErrors=\"0\"><ValidationResult>Passed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"1\" Version=\"00501\"><ValidationResult>Passed</ValidationResult><Group GroupErrors=\"1\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Passed</ValidationResult><Transaction TransactionErrors=\"1\" Version=\"005010X212\" ControlNumber=\"0001\"><ValidationResult>Passed</ValidationResult><Segment SegmentErrors=\"1\" Identifer=\"16\"><DataElement Identifer=\"01\" DataElementErrors=\"1\"><Component ComponentErrors=\"1\" Identifer=\"01\"><Error><ErrorCode>ERROR_X12_ENUM</ErrorCode><ErrorMessage>The data [ER]  is not in the allowed list of enumeration values</ErrorMessage><Data>SVC*ER:ABC*800*****12~</Data><FieldData>ER</FieldData><SNIPLevel>2</SNIPLevel><SegmentName>SVC_ServiceLineInformation_2210D%%SVC01_CompositeMedicalProcedureIdentifier_2210D%%SVC01_01_ProductOrServiceIDQualifier</SegmentName><Position>01</Position><Severity>Warning</Severity><CustomMessage>TestCustomMessage</CustomMessage></Error></Component></DataElement></Segment></Transaction></Group></Interchange></HIPAAMessageValidationInfo>",xmlReport);
	}

	public void testWMH122() throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(itracWMH122),null,validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println(xmlReport);
		assertEquals(
		        "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><HIPAAMessageValidationInfo NumberOfAllErrors=\"4\" NumberOfNormalErrors=\"3\" NumberOfIgnoredErrors=\"0\" NumberOfWarningErrors=\"1\" NumberOfInfoErrors=\"0\"><ValidationResult>Failed</ValidationResult><Interchange ControlNumber=\"000031033\" InterchangeErrors=\"4\" Version=\"00501\"><ValidationResult>Failed</ValidationResult><Group GroupErrors=\"4\" Version=\"005010X212\" ControlNumber=\"123456\"><ValidationResult>Failed</ValidationResult><Transaction TransactionErrors=\"4\" Version=\"005010X212\" ControlNumber=\"0001\"><ValidationResult>Failed</ValidationResult><Segment SegmentErrors=\"1\" Identifer=\"16\"><DataElement Identifer=\"02\" DataElementErrors=\"1\"><Error><ErrorCode>ERROR_HIPAA_CODE_SOURCE</ErrorCode><ErrorMessage>An error occurred while retrieving the installed version of codes from the code source ID.</ErrorMessage><Data>SVC01*HP*99204~</Data><FieldData>99204</FieldData><SNIPLevel>5</SNIPLevel><SegmentName>SVC01_CompositeMedicalProcedureIdentifier_2210D%%SVC01_02_ProcedureCode</SegmentName><Position>02</Position><Severity>Error</Severity></Error></DataElement><DataElement Identifer=\"04\" DataElementErrors=\"1\"><Error><ErrorCode>ERROR_HIPAA_CODE_SOURCE</ErrorCode><ErrorMessage>The value [0111] is not present in the code source [132]</ErrorMessage><Data>SVC*HP:99204*800**0111***12~</Data><FieldData>0111</FieldData><SNIPLevel>5</SNIPLevel><SegmentName>SVC_ServiceLineInformation_2210D%%SVC04__RevenueCode</SegmentName><Position>04</Position><Severity>Error</Severity></Error></DataElement></Segment><Segment SegmentErrors=\"2\" Identifer=\"23\"><DataElement Identifer=\"02\" DataElementErrors=\"2\"><Error><ErrorCode>ERROR_X12_MAX_LENGTH</ErrorCode><ErrorMessage>The length of the field REF02__PatientControlNumber is 64, expected maximum length is 50.</ErrorMessage><Data>REF*EJ*JO234567JO234567JO234567JO234567JO234567JO234567JO234567JO234567~</Data><FieldData>JO234567JO234567JO234567JO234567JO234567JO234567JO234567JO234567</FieldData><SNIPLevel>1</SNIPLevel><SegmentName>REF_PatientControlNumber_2200D%%REF02__PatientControlNumber</SegmentName><Position>02</Position><Severity>Error</Severity></Error><Error><ErrorCode>ERROR_HIPAA_MAX_LENGTH</ErrorCode><ErrorMessage>The length of the field REF02__PatientControlNumber is 64, expected maximum length is 20.</ErrorMessage><Data>REF*EJ*JO234567JO234567JO234567JO234567JO234567JO234567JO234567JO234567~</Data><FieldData>JO234567JO234567JO234567JO234567JO234567JO234567JO234567JO234567</FieldData><SNIPLevel>2</SNIPLevel><SegmentName>REF_PatientControlNumber_2200D%%REF02__PatientControlNumber</SegmentName><Position>02</Position><Severity>Warning</Severity><CustomMessage>TestCustomMessage</CustomMessage></Error></DataElement></Segment></Transaction></Group></Interchange></HIPAAMessageValidationInfo>"
,xmlReport);
	
	}
	
	public void testWMH124() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH124);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_CODE_SOURCE", error.getErrorCode());
		assertEquals("5", error.getSnipLevel());
	}
	
	public void testWMH129() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH129);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo compValidationInfo = dataElementValidationInfo.getComponentInfoList().iterator().next();
		Set<HipaaError> errors = compValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals("1", error1.getSnipLevel());
	}

	public void testWMH130() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH130);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentValidationInfo.getDataElementInfoList().iterator();
		dataElementItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementItr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals("2", error1.getSnipLevel());
	}

	public void testWMH106() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH106);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> segValidIterator = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segValidIterator.next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		/*segmentValidationInfo = segValidIterator.next();
		errors.add(segmentValidationInfo.getErrors().iterator().next());*/
		Iterator<HipaaError> iterator = errors.iterator();
		assertEquals(2, errors.size());
		while (iterator.hasNext()) {
			HipaaError error = iterator.next();
			if (error.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT)) {
				assertEquals("\r\nHL*1**22*1", error.getHipaaData());
				assertEquals("22", error.getErrorFieldData());
				assertEquals("1", error.getSnipLevel());
			} else if (error.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA)) {
				assertEquals("1", error.getSnipLevel());
			} else {
				fail("Another unexpected error has been thrown :- " + error.getErrorCode());
			}
		}
	}

	public void testWMH109() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH109);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> segValidIterator = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = segValidIterator.next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		//segmentValidationInfo = segValidIterator.next();
		//errors.add(segmentValidationInfo.getErrors().iterator().next());
		Iterator<HipaaError> iterator = errors.iterator();
		assertEquals(2, errors.size());
		while (iterator.hasNext()) {
			HipaaError error = iterator.next();
			if (error.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT)) {
				assertEquals("\r\nHL*1***1", error.getHipaaData());
				assertEquals("1", error.getSnipLevel());
			} else if (error.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA)) {
				assertEquals("1", error.getSnipLevel());
			} else {
				fail("Another unexpected error has been thrown :- " + error.getErrorCode());
			}
		}
	}

	public void testWMH136() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH136);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(2, errors.size());
		Iterator<HipaaError> iterator = errors.iterator();
		while (iterator.hasNext()) {
			HipaaError error1 = iterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH)) {
				assertEquals("1", error1.getSnipLevel());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_DATE)) {
				assertEquals("2", error1.getSnipLevel());
			}
		}
	}

	public void testWMH139() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH139);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_REQUIRED", error.getErrorCode());
		assertEquals("2", error.getSnipLevel());
	}

	public void testWMH140() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH140);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("ERROR_HIPAA_MAX_COUNT_EXCEEDED", error.getErrorCode());
		assertEquals("2", error.getSnipLevel());
	}
	
	public void testWMH56() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH56);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF04", error.getSegmentName());
		assertEquals("REF*1D*ABC**XY~", error.getHipaaData());
	}
	
	
	

	public void testWMH54_validateMessage() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH54);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error.getErrorCode());

	}
	public void testWMH57_validateMessage() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH57);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_MAX_USE_EXCEEDED, error.getErrorCode());

	}
	
	public void testWMH71_a_validateMessage() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH71a);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("The data [20100401] is either not in the date format CCYYMMDD-CCYYMMDD as suggested by MPI06__DateTimePeriodFormatQualifier = RD8 or end date is earlier than the start date.", error.getErrorMsg());
	}
	
	public  void testWMH59() throws Exception {
		IData pipeline = IDataFactory.create();
		InputStream stream = HIPAAXMLUtils.readFileDataAsStream(itracWMH56);
		//byte[] bytes = IOUtils.readFully(stream, -1, false);
		byte[] bytes = convertInputStreamToByteArray(stream);
		BizDocContentPart ediContentPart = new BizDocContentPart("EDIData",null,bytes,0,949,null,null);
		ValuesEmulator.put(pipeline, "ediDataContentPart", ediContentPart);
		hipaaImpl.validate(pipeline);
		String xmlReport = ValuesEmulator.getString(pipeline,"XML_Report");
		 HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED, error.getErrorCode());
		assertEquals("REF_InformationReceiverAdditionalIdentification_2100B%%REF04", error.getSegmentName());
		assertEquals("REF*1D*ABC**XY~", error.getHipaaData());
		// System.out.println(pipeline);
	}
	public  void testWMH105() throws Exception {
		IData pipeline = IDataFactory.create();
		InputStream stream = HIPAAXMLUtils.readFileDataAsStream(itracWMH105);
		//byte[] bytes = IOUtils.readFully(stream, -1, false);
		byte[] bytes = convertInputStreamToByteArray(stream);
		BizDocContentPart ediContentPart = new BizDocContentPart("EDIData",null,bytes,0,949,null,null);
		ValuesEmulator.put(pipeline, "ediDataContentPart", ediContentPart);
		hipaaImpl.validate(pipeline);
		String xmlReport = ValuesEmulator.getString(pipeline,"XML_Report");
		System.out.println(xmlReport); 
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE_TIME, error.getErrorCode());
		assertEquals("2", error.getSnipLevel());
	}
	
	public  void testWMH112() throws Exception {
		IData pipeline = IDataFactory.create();
		InputStream stream = HIPAAXMLUtils.readFileDataAsStream(itracWMH112);
		//byte[] bytes = IOUtils.readFully(stream, -1, false);
		byte[] bytes = convertInputStreamToByteArray(stream);
		BizDocContentPart ediContentPart = new BizDocContentPart("EDIData",null,bytes,0,949,null,null);
		ValuesEmulator.put(pipeline, "ediDataContentPart", ediContentPart);
		hipaaImpl.validate(pipeline);
		String xmlReport = ValuesEmulator.getString(pipeline,"XML_Report");
		 HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error.getErrorCode());
		assertEquals("1", error.getSnipLevel());
	}

	public  void testWMH111() throws Exception {
		IData pipeline = IDataFactory.create();
		InputStream stream = HIPAAXMLUtils.readFileDataAsStream(itracWMH111);
		//byte[] bytes = IOUtils.readFully(stream, -1, false);
		byte[] bytes = convertInputStreamToByteArray(stream);
		BizDocContentPart ediContentPart = new BizDocContentPart("EDIData",null,bytes,0,949,null,null);
		ValuesEmulator.put(pipeline, "ediDataContentPart", ediContentPart);
		hipaaImpl.validate(pipeline);
		String xmlReport = ValuesEmulator.getString(pipeline,"XML_Report");
		 HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, error.getErrorCode());
		assertEquals("2", error.getSnipLevel());
	}

	
	public void testWMH71_b_validateMessage() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH71b);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("The data [20100401-20100401] is either not in the date format CCYYMMDD as suggested by MPI06__DateTimePeriodFormatQualifier = D8 or end date is earlier than the start date.", error.getErrorMsg());
	}
	
	public void testWMH83_a_validateMessage() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH83a);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("The data [20060511-20060711-20060801] is either not in the date format CCYYMMDD-CCYYMMDD as suggested by DTP02__DateTimePeriodFormatQualifier = RD8 or end date is earlier than the start date.", error.getErrorMsg());
	}
	
	public void testWMH83_b_validateMessage() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH83b);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("The data [20060501-20060701] is either not in the date format CCYYMMDD as suggested by DTP02__DateTimePeriodFormatQualifier = D8 or end date is earlier than the start date.", error.getErrorMsg());
	}
	
	public void testWMH83_b_validateSegmentName() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH83b);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("DTP_ClaimServiceDate_2200E%%DTP03__ClaimServicePeriod", error.getSegmentName());
	}

	public void testWMH119() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH119);
		HIPAAInterchangeValidationInfo interchangeValidationInfo =
		        validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo =
		        groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo =
		        transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo =
		        segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		HipaaError error1 = errorIterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, error1.getErrorCode());
		// HipaaError error2 = errorIterator.next();
		// assertEquals(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, error2.getErrorCode());
	}

	public void testWMH115() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH115);
		HIPAAInterchangeValidationInfo interchangeValidationInfo =
		        validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo =
		        groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo =
		        transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo =
		        segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		HipaaError error1 = errorIterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("2", error1.getSnipLevel());
	}

	public void testWMH116() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH116);
		HIPAAInterchangeValidationInfo interchangeValidationInfo =
		        validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo =
		        groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentValidationInfoIterator =
		        transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo1 = segmentValidationInfoIterator.next();
		//HIPAASegmentValidationInfo segmentValidationInfo2 = segmentValidationInfoIterator.next();
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentValidationInfo1.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo1 =
				dataElementItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo2 =
				dataElementItr.next();
		Set<HipaaError> errors = dataElementValidationInfo1.getErrors();
		errors.addAll(dataElementValidationInfo2.getErrors());
		assertEquals(2, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			HipaaError error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED)) {
				assertEquals("2", error1.getSnipLevel());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED)) {
				assertEquals("1", error1.getSnipLevel());
			}
		}
	}

	public void testWMH134() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH134);
		HIPAAInterchangeValidationInfo interchangeValidationInfo =
		        validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo =
		        groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo =
		        transactionValidationInfo.getSegmentInfoList().iterator().next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		HipaaError error1 = errorIterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error1.getErrorCode());
		assertEquals("Loop_2000E", error1.getErrorFieldData());
		assertEquals("2", error1.getSnipLevel());
	}

	public void testWMH128() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH128);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> transSegmentIterator = transactionValidationInfo.getSegmentInfoList().iterator();
		HIPAASegmentValidationInfo segmentValidationInfo = transSegmentIterator.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		HIPAAComponentValidationInfo compInfoList = dataElementValidationInfo.getComponentInfoList().iterator().next();
		Set<HipaaError> errors = compInfoList.getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		HipaaError error1 = errorIterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_X12_ENUM, error1.getErrorCode());
		assertEquals("HC1", error1.getErrorFieldData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("\r\nSVC*HC1:99204*800*****12", error1.getHipaaData());
		segmentValidationInfo = transSegmentIterator.next();
		dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		errors = dataElementValidationInfo.getComponentInfoList().iterator().next().getErrors();
		//assertEquals(2, errors.size());
		assertEquals(1, errors.size());
		errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH)) {
				assertEquals("1", error1.getSnipLevel());
				assertEquals("HC1", error1.getErrorFieldData());
				assertEquals("SVC*HC1:99204*800*****12~", error1.getHipaaData());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_X12_ENUM)) {
				assertEquals("2", error1.getSnipLevel());
				assertEquals("HC1", error1.getErrorFieldData());
				assertEquals("SVC*HC1:99204*800*****12~", error1.getHipaaData());
			}
		}
	}

	public void testWMH163_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH163_1);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> segmentInfoItr = transactionValidationInfo.getSegmentInfoList().iterator();
		//HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		segmentInfoItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segmentInfoItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("", error1.getErrorFieldData());
		assertEquals("NM1*GW*2~", error1.getHipaaData());
	}

	public void testWMH163_2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH163_2);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Set<HipaaError> errors = transactionValidationInfo.getErrors();
		assertEquals(0, errors.size());
		//We are no longer checking 2310's NM104, NM105,NM106,NM107 dependent on NM109
//		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
//		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
//		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
//		assertEquals(1, errors.size());
//		HipaaError error1 = errors.iterator().next();
//		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
//		assertEquals("Required", error1.getErrorFieldData());
//		assertEquals("NM1*P3*1*HELLO**HEGDE*COMP*YES***25~", error1.getHipaaData());
	}

	public void testWMH164() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH164);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> segItr = transactionValidationInfo.getSegmentInfoList().iterator();
		segItr.next();
		segItr.next();
		segItr.next();
		HIPAASegmentValidationInfo segmentValidationInfo = segItr.next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error1.getErrorCode());
		assertEquals("", error1.getErrorFieldData());
		errors = transactionValidationInfo.getErrors();
		assertEquals(1, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		error1 = errorIterator.next();
		assertEquals(HIPAAErrorCodes.ERROR_TXN_SET_CONTROLNUMBER_MISMATCH, error1.getErrorCode());
		assertEquals("12345", error1.getErrorFieldData());
	}

	public void testWMH165() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH165);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		Iterator<HIPAASegmentValidationInfo> itr = transactionValidationInfo.getSegmentInfoList().iterator();
		itr.next(); // N403 validation added in fix18
		HIPAASegmentValidationInfo segmentValidationInfo = itr.next();
		Set<HipaaError> errors = segmentValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, error1.getErrorCode());
		assertEquals("Loop_2400", error1.getErrorFieldData());
		assertEquals("DTP_DateServiceDate_2400", error1.getSegmentName());
	}

	public void testWMH167() throws Exception {
		IData pipeline = IDataFactory.create();
		InputStream stream = HIPAAXMLUtils.readFileDataAsStream(itracWMH167);
		//byte[] bytes = IOUtils.readFully(stream, -1, false);
		byte[] bytes = convertInputStreamToByteArray(stream);
		BizDocContentPart ediContentPart = new BizDocContentPart("EDIData", null, bytes, 0, 949, null, null);
		ValuesEmulator.put(pipeline, "ediDataContentPart", ediContentPart);
		hipaaImpl.validate(pipeline);
		String errorMessage = ValuesEmulator.getString(pipeline, "errorMessage");
		assertNotNull(errorMessage);
	}

	public void testWMH168_1() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH168_1);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("C", error1.getErrorFieldData());
		assertEquals("BPR*C*19000*C*CHK****DA*12345678*1030449999******20070516~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("BPR_FinancialInformation%%BPR07__OriginatingDepositoryFinancialInstitutionDFIIdentifier", error1.getSegmentName());
	}

	public void testWMH168_2() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH168_2);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataElementItr = segmentValidationInfo.getDataElementInfoList().iterator();
		// Modified test as part of fix 11 changes
		HIPAADataElementValidationInfo dataElementValidationInfo = dataElementItr.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("01", error1.getErrorFieldData());
		assertEquals("BPR*I*19000*C*NON**01*000000204***1030449999******20070516~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("BPR_FinancialInformation%%BPR06__DepositoryFinancialInstitutionDFIIdentificationNumberQualifier", error1.getSegmentName());
		
		dataElementValidationInfo = dataElementItr.next();
		errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("000000204", error1.getErrorFieldData());
		assertEquals("BPR*I*19000*C*NON**01*000000204***1030449999******20070516~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("BPR_FinancialInformation%%BPR07__OriginatingDepositoryFinancialInstitutionDFIIdentifier", error1.getSegmentName());
	}

	public void testWMH169() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH169);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_FIXED_VALUE, error1.getErrorCode());
		assertEquals("C", error1.getErrorFieldData());
		assertEquals("BPR*C*19000*C*NON**02*PTSAUSAA*DA*12345678*1030449999******20070516~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("BPR_FinancialInformation%%BPR01__TransactionHandlingCode", error1.getSegmentName());
	}

	public void testWMH171() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH171);
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		HIPAADataElementValidationInfo dataElementValidationInfo = segmentValidationInfo.getDataElementInfoList().iterator().next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error1 = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED, error1.getErrorCode());
		assertEquals("CCP", error1.getErrorFieldData());
		assertEquals("BPR*I*19000*C*NON*CCP*****1030449999******20070516~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("BPR_FinancialInformation%%BPR05__PaymentFormatCode", error1.getSegmentName());
	}

	public void testWMH172() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH172);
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
		assertEquals("BPR*P*19000*C*ACH**02*PTSAUSAAXXX*DA*123456*1030449999*987654321*01*000000204*DA*98765*20070516~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("BPR_FinancialInformation%%BPR05__PaymentFormatCode", error1.getSegmentName());
	}

	public void testWMH174() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH174);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataSegIterator = segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataSegIterator.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		errors.addAll(dataSegIterator.next().getErrors());
		assertEquals(2, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			HipaaError error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED)) {
				assertEquals("BPR*P*19000*C*ACH*CTX*02*PTSAUSAAXXX*DA*123456*1030449999*987654321**000000204*DA*98765*20070516~", error1.getHipaaData());
				assertEquals("2", error1.getSnipLevel());
				assertEquals("BPR_FinancialInformation%%BPR12__DepositoryFinancialInstitutionDFIIdentificationNumberQualifier", error1.getSegmentName());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED)) {
				assertEquals("", error1.getErrorFieldData());
				assertEquals("BPR_FinancialInformation%%BPR12__DepositoryFinancialInstitutionDFIIdentificationNumberQualifier", error1.getSegmentName());
				assertEquals("BPR*P*19000*C*ACH*CTX*02*PTSAUSAAXXX*DA*123456*1030449999*987654321**000000204*DA*98765*20070516~", error1.getHipaaData());
			} else {
				fail("Unknown Error");
			}
		}
	}

	public void testWMH175() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH175);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataSegIterator = segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataSegIterator.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		errors.addAll(dataSegIterator.next().getErrors());
		assertEquals(2, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			HipaaError error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED)) {
				assertEquals("BPR*P*19000*C*ACH*CTX*02*PTSAUSAAXXX*DA*123456*1030449999*987654321*02**DA*98765*20070516~", error1.getHipaaData());
				assertEquals("2", error1.getSnipLevel());
				assertEquals("BPR_FinancialInformation%%BPR13__ReceivingDepositoryFinancialInstitutionDFIIdentifier", error1.getSegmentName());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_PAIRED)) {
				assertEquals("", error1.getErrorFieldData());
				assertEquals("BPR_FinancialInformation%%BPR13__ReceivingDepositoryFinancialInstitutionDFIIdentifier", error1.getSegmentName());
				assertEquals("BPR*P*19000*C*ACH*CTX*02*PTSAUSAAXXX*DA*123456*1030449999*987654321*02**DA*98765*20070516~", error1.getHipaaData());
			} else {
				fail("Unknown Error");
			}
		}
	}

	public void testWMH177() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH177);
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
		assertEquals("BPR*P*19000*C*ACH*CTX*02*PTSAUSAAXXX*DA*123456*1030449999*987654321*01*000000204**98765*20070516~", error1.getHipaaData());
		assertEquals("2", error1.getSnipLevel());
		assertEquals("BPR_FinancialInformation%%BPR14__AccountNumberQualifier", error1.getSegmentName());
	}

	public void testWMH178() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH178);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		HIPAASegmentValidationInfo segmentValidationInfo = transactionValidationInfo.getSegmentInfoList().iterator().next();
		Iterator<HIPAADataElementValidationInfo> dataSegIterator = segmentValidationInfo.getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo dataElementValidationInfo = dataSegIterator.next();
		Set<HipaaError> errors = dataElementValidationInfo.getErrors();
		errors.addAll(dataSegIterator.next().getErrors());
		assertEquals(2, errors.size());
		Iterator<HipaaError> errorIterator = errors.iterator();
		while (errorIterator.hasNext()) {
			HipaaError error1 = errorIterator.next();
			if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_SITUATIONAL_REQUIRED)) {
				assertEquals("BPR*P*19000*C*ACH*CTX*02*PTSAUSAAXXX*DA*123456*1030449999*987654321*01*000000204*DA**20070516~", error1.getHipaaData());
				assertEquals("2", error1.getSnipLevel());
				assertEquals("BPR_FinancialInformation%%BPR15__ReceiverBankAccountNumber", error1.getSegmentName());
			} else if (error1.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_CONDITIONAL)) {
				assertEquals("1", error1.getSnipLevel());
				assertEquals("BPR_FinancialInformation%%BPR15__ReceiverBankAccountNumber", error1.getSegmentName());
				assertEquals("BPR*P*19000*C*ACH*CTX*02*PTSAUSAAXXX*DA*123456*1030449999*987654321*01*000000204*DA**20070516~", error1.getHipaaData());
			} else {
				fail("Unknown Error");
			}
		}
	}
	
	public void testValidateItracWMH181() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH181 );
		assertEquals(1, validationInfo.getTotalNumberOfErrors());

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElemIterator = segmentInfoList.get(0).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElemIterator.next();
		Set<HipaaError> errors = hipaaDataElementValidationInfo.getErrors();
		/*hipaaDataElementValidationInfo = dataElemIterator.next();
		errors.addAll(hipaaDataElementValidationInfo.getErrors());*/
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("2", error.getSnipLevel());
		assertEquals("ERROR_HIPAA_NOT_USED", error.getErrorCode());
		assertEquals("This Element is marked as 'Excluded' and therefore must not be present in the data.", error.getErrorMsg());
		assertEquals("REF_PremiumReceiversIdentificationKey%%REF04", error.getSegmentName());
	}
	
	public void testValidateItracWMH184() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH184);
		assertEquals(2, validationInfo.getTotalNumberOfErrors());

		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		HIPAAGroupValidationInfo groupValidationInfo = interchangeValidationInfo.getGroupInfoList().iterator().next();
		HIPAATransactionValidationInfo transactionValidationInfo = groupValidationInfo.getTransactionInfoList().iterator().next();
		List<HIPAASegmentValidationInfo> segmentInfoList = transactionValidationInfo.getSegmentInfoList();
		assertEquals(1, segmentInfoList.size());
		Iterator<HIPAADataElementValidationInfo> dataElemIterator = segmentInfoList.get(0).getDataElementInfoList().iterator();
		HIPAADataElementValidationInfo hipaaDataElementValidationInfo = dataElemIterator.next();
		Set<HipaaError> errors = hipaaDataElementValidationInfo.getErrors();
		/*hipaaDataElementValidationInfo = dataElemIterator.next();
		errors.addAll(hipaaDataElementValidationInfo.getErrors());*/
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals("2", error.getSnipLevel());
		assertEquals("Missing Mandatory DataElement: ns:DTM06__CoveragePeriod", error.getErrorMsg());
		assertEquals("DTM_CoveragePeriod", error.getSegmentName());

	}

	public void testWMH186() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH186);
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
		assertEquals("N1*PE*JUDE*FI*012222222~", error1.getHipaaData());
		assertEquals("1", error1.getSnipLevel());
		assertEquals("N1_PremiumReceiversName_1000A%%N102__PremiumReceiversLastOrOrganizationName", error1.getSegmentName());
	}

	public void testWMH188() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(itracWMH188);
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
		assertEquals("N4*CHICAGO*AK*60707*IL~", error1.getHipaaData());
		assertEquals("1", error1.getSnipLevel());
		assertEquals("N4_PremiumReceiversCityStateAndZIPCode_1000A%%N402__PremiumReceiversStateCode", error1.getSegmentName());
	}

}
