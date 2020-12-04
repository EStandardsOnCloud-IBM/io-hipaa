package com.softwareag.estd.hipaa.acks;

import java.util.Set;

import junit.framework.TestCase;

import org.junit.Test;

import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.validators.ValidatorFactory;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAISAGroupSegmentValidator;

public class TestHipaaTA1 extends TestCase {
	
	private HIPAAInterchangeValidationInfo getInterchangeValidationInfo(String hipaaData)
	{
		HIPAAMessageWrapper wrapper = new HIPAAMessageWrapper(hipaaData);
		HIPAAEnvelopeWrapper envWrapper = wrapper.getEnvelopeWrappers().get(0);
		HIPAAInterchangeValidationInfo iinterchangeValidationInfo = new HIPAAInterchangeValidationInfo(wrapper.getEnvelopeWrappers().get(0).getIsaSegment().getControlNumberISA13());
		iinterchangeValidationInfo.setEnvelopeWrapper(envWrapper);
		iinterchangeValidationInfo.setVersion(envWrapper.getIsaSegment().getControlVersionNumberISA12());
		return iinterchangeValidationInfo;
	}
	
	@Test
	public void testGenerate() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		HipaaTA1 generateTA1 = new HipaaTA1(getInterchangeValidationInfo(hipaaData),hipaaISASegmentValidator.getErrorCode());
		ISASegment isaSegment = generateTA1.isaSegment;
		assertEquals("ISA", isaSegment.getSegmentName());
		assertEquals("ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:", isaSegment.getSegmentData());
	}

	@Test
	public void testGetTA1Segment() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		HipaaTA1 generateTA1 = new HipaaTA1(getInterchangeValidationInfo(hipaaData),hipaaISASegmentValidator.getErrorCode());
		String ta1Message = generateTA1.getTA1Message();
		String generatedTa1Message = ta1Message.substring(ta1Message.indexOf("TA1"),ta1Message.indexOf("IEA"));
		
		String expectedMessage = "TA1*000031033*021126*1037*R*017~";
		assertEquals(expectedMessage,generatedTa1Message);
	}
	
	

	@Test
	public void testValidateISA() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("017",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA01() {
		String hipaaData = "ISA*0*Aut horizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("010",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA02() {
		String hipaaData = "ISA*00*Authoriza*00*Security  I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("011",hipaaISASegmentValidator.getErrorCode());
	}
	
	@Test
	public void testValidateISA03() {
		String hipaaData = "ISA*00*Authorizat*0* Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("012",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA04() {
		String hipaaData = "ISA*00*Authorizat*00*Security  I*ZZ*InterchangeSen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("013",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA05() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*50*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);;
		assertEquals("005",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA06() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen *ZZ*InterchangeRec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("006",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA07() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*50*InterchangeRec*0 21126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("007",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA08() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*InterchangeRec*02 1126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("008",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA0910_Date() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*abcdef*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("014",hipaaISASegmentValidator.getErrorCode());
	}
	
	@Test
	public void testValidateISA0910_Time() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*abcd*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("015",hipaaISASegmentValidator.getErrorCode());
	}
	
	/* Commenting this test case as ISA11(Repetition separator is alraedy validated in HipaamessageDelimiter class
	@Test
	public void testValidateISA11() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*UID*001*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HipaaTA1 generateTA1 = new HipaaTA1(getInterchangeValidationInfo(hipaaData));
		assertEquals("016",hipaaISASegmentValidator.getErrorCode());
	}
*/
	@Test
	public void testValidateISA12() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("017",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA13() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*00031033*0 *T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*00031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("018",hipaaISASegmentValidator.getErrorCode());
	}
	
	@Test
	public void testValidateISA13_CtrlNumber_Mismatch() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031034~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("001",hipaaISASegmentValidator.getErrorCode());
	}

	
	@Test
	public void testValidateISA13_CtrlNumber_NotInteger() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*abcdefghi*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*abcdefghi~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("018",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA14() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*4*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("019",hipaaISASegmentValidator.getErrorCode());
	}

	@Test
	public void testValidateISA15() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*Y*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("020",hipaaISASegmentValidator.getErrorCode());
	}

	
	@Test
	public void testGetErrors() {
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*Y*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidationInfo = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidationInfo);
		Set<HipaaError> hipaaErrors = interchangeValidationInfo.getErrors();
		HipaaError error1= hipaaErrors.iterator().next();
		assertEquals("Data Element ISA15 does not contain a valid identification code: \"Y\" is not allowed.",error1.getErrorMsg());
		assertEquals("Y",error1.getErrorFieldData());
		assertEquals("ERROR_X12_ENUM",error1.getErrorCode());
		assertEquals("020",hipaaISASegmentValidator.getErrorCode());
		
	}
	
	@Test
	public void testGroupIncluded()
	{
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*P*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*5*000031033~";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("021",hipaaISASegmentValidator.getErrorCode());
	}
	
	
	/*@Test
	public void testInvalidGroup()
	{
		String hipaaData = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00501*000031033*0*P*:~IS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*0*000031033~";
		HipaaTA1 generateTA1 = new HipaaTA1(getInterchangeValidationInfo(hipaaData));
		assertEquals("024",hipaaISASegmentValidator.getErrorCode());
	}*/
	
	@Test
	public void testInvalidIE02()
	{
	
		String hipaaData ="ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*061015*1037*^*00501*000000001*0*T*:~\nGS*HR*Sample Sen*Sample Rec*20061015*1037*123456*X*005010X212~\nST*276*0001*005010X212~\nBHT*0010*13*ABC276XXX*20050915*1425~\nHL*1**20*1~\nNM1*PR*2*ABC INSURANCE*****PI*12345~\nHL*2*1*21*1~\nNM1*41*2*XYZ SERVICE*****46*X67E~\nHL*3*2*19*1~\nNM1*1P*2*HOME HOSPITAL*****XX*1666666668~\nHL*4*3*22*0~\nDMG*D8*19301210*M~\nNM1*IL*1*SMITH*FRED****MI*123456789A~\nTRN*1*ABCXYZ1~\nREF*BLT*111~\nREF*EJ*SM123456~\nAMT*T3*8513.88~\nDTP*472*RD8*20050831-20050906~\nHL*5*3*22*0~\nDMG*D819301115*F~\nNM1*IL*1*JONES*MARY****MI*234567890A~\nTRN*1*ABCXYZ2~\nREF*BLT*111~\nREF*EJ*JO234567~\nAMT*T3*7599~\nDTP*472*RD8*20050731-20050809~\nHL*6*2*19*1~\nNM1*1P*2*HOME HOSPITAL PHYSICIANS*****XX*1666666668~\nHL*7*6*22*1~\nNM1*IL*1*MANN*JOHN****MI*345678901~\nHL*8*7*23~\nDMG*D8*19951101*M~\nNM1*QC*1*MANN*JOSEPH~\nTRN*1*ABCXYZ3~\nREF*EJ*MA345678~\nSVC*HC:99203*150*****1~\nDTP*472*D8*20050501~\nSE*36*0001~\nGE*1*123456~\nIEA*1*abcdefghi~\n";
		HIPAAInterchangeValidationInfo interchangeValidateData = getInterchangeValidationInfo(hipaaData);
		HIPAAISAGroupSegmentValidator hipaaISASegmentValidator = ValidatorFactory.getHipaaISAGroupSegmentValidator();
		hipaaISASegmentValidator.validate(interchangeValidateData);
		assertEquals("001",hipaaISASegmentValidator.getErrorCode());
		
	}

}
