package com.softwareag.estd.hipaa.messageReader;

import org.junit.Test;

import com.softwareag.estd.hipaa.envelopes.GE_Segment;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.envelopes.SE_Segment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.parser.HipaaMessageReader;

import junit.framework.TestCase;

public class TestMessageReader extends TestCase{

	@Test
	public final void testgetISASegment() throws Exception {
		String hipaadata = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*U*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(hipaadata);
		
		ISASegment segment = messageReader.getISASegment();
		
		assertNotNull(segment);
		assertEquals("Sender ID is not matching", "Interchange Sen",segment.getSenderIDISA06());

	}

	@Test
	public final void testgetGSSegment() throws Exception {
		String hipaadata = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*U*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(hipaadata);
		
		GS_Segment segment = messageReader.getGS_Segment();
		
		assertNotNull(segment);
		assertEquals("Sender ID is not matching", "Sample Sen",segment.getSenderID_GS02());

	}
	
	@Test
	public final void testgetGESegment() throws Exception {
		String hipaadata = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*U*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(hipaadata);
		
		GE_Segment segment = messageReader.getGE_Segment();
		
		assertNotNull(segment);
		assertEquals("Control number is not matching", "123456",segment.getGrpCtrlNum_GE02());

	}
	
	@Test
	public final void testgetSTSegment() throws Exception {
		String hipaadata = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*U*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X212~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(hipaadata);
		
		ST_Segment segment = messageReader.getST_Segment();
		
		assertNotNull(segment);
		assertEquals("Control number is not matching", "0001",segment.getTxnSetCtrlNum_ST02());

	}
	
	@Test
	public final void testgetSESegment() throws Exception {
		String hipaadata = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*U*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(hipaadata);
		
		SE_Segment segment = messageReader.getSE_Segment();
		
		assertNotNull(segment);
		assertEquals("Control number is not matching", "0001",segment.getTxnSetCtrlNum_SE02());

	}
	
	@Test
	public final void testgetIEASegment() throws Exception {
		String hipaadata = "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*U*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		
		HipaaMessageReader messageReader = HipaaMessageReader.getHipaaMessageReader(hipaadata);
		
		IEASegment segment = messageReader.getIEASegment();
		
		assertNotNull(segment);
		assertEquals("Control number is not matching", "000031033",segment.getIEA02ControlNumber());

	}
}
