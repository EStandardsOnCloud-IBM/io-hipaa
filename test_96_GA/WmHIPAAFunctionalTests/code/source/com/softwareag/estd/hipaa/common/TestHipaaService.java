package com.softwareag.estd.hipaa.common;

import junit.framework.TestCase;

import org.junit.Before;
import org.junit.Test;

import pub.estd.hipaa;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.CodeSourceHandler;
import com.wm.app.b2b.server.ServiceException;
import com.wm.app.b2b.server.ns.Namespace;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSRecord;
import com.wm.util.Values;
import com.wm.util.coder.XMLCoder;

public class TestHipaaService extends TestCase{
	private String Parser_TestData = ".\\Parser_TestData\\";
	private String rootNode276 = "services:X12_276_A1";
	private String nodeFile276 = "node_276_ISDef.ndf";
	
	 @Before
	    public void setUp() throws Exception {
	    	createRecord(nodeFile276);
	    	CodeSourceHandler handler =  CodeSourceHandler.getInstance();
			handler.importCodeSource("135", null, null, ".\\code_source\\135.txt");
			handler.importCodeSource("235", null, null, ".\\code_source\\235.txt");
			handler.importCodeSource("236", null, null, ".\\code_source\\236.txt");
			handler.importCodeSource("843", null, null, ".\\code_source\\843.txt");
			handler.importCodeSource("537", null, null, ".\\code_source\\537.txt");
			handler.importCodeSource("540", null, null, ".\\code_source\\540.txt");
		   }


	@Test
	public void testConvertIDataToHipaa() {
		String message = null;
		try {
			message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
			IData hipaaIdata = HipaaService.getInstance().convertHipaaToIData(message, rootNode276,null);
			String hipaaMsg = HipaaService.getInstance().convertIDataToHipaa(hipaaIdata, null);
			String generatedmsg ="ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~\n"
					+ "GS*HR*Sample Sen*Sample Rec*20061015*1037*123456*X*005010X212~\n"
					+ "ST*276*0001*005010X212~\nBHT*0010653645654656*13*ABC276XXX*2005091*1425~\nHL*1**20*1~\nNM1*PR*2*ABC INSURANCE*****PI*12345~\nHL*2*1*21*1~\n"
					+ "NM1*41*2*XYZ SERVICE*****46*X67E~\nHL*3*2*19*1~\nNM1*1P*2*HOME HOSPITAL*****XX*1666666668~\nHL*4*3*22*0~\nDMG*D8*19301210*M~\nNM1*IL*1*SMITH*FRED****MI*123456789A~\n"
					+ "TRN*1*ABCXYZ1~\nREF*BLT*112~\nREF*EJ*SM123456~\nAMT*T3*8513.88~\nDTP*472*RD8*20050831-20050906~\nHL*5*3*22*0~\nDMG*D8*19301115*F~\nNM1*IL*1*JONES*MARY****MI*234567890A~\n"
					+ "TRN*1*ABCXYZ2~\nREF*BLT*111~\nREF*EJ*JO234567~\nAMT*T3*7599~\nDTP*472*RD8*20050731-20050809~\nHL*6*2*19*1~\nNM1*1P*2*HOME HOSPITAL PHYSICIANS*****XX*1666666668~\nHL*7*6*22*1~\n"
					+ "NM1*IL*1*MANN*JOHN****MI*345678901~\nHL*8*7*23~\nDMG*D8*19951101*M~\nNM1*QC*1*MANN*JOSEPH~\nTRN*1*ABCXYZ3~\nREF*EJ*MA345678~\nSVC*HC:99203::::::*150**1234***1~\nDTP*472*D8*20050501~\n"
					+ "HL*9**20*1~\nNM1*PR*2*ABC INSURANCE*****PI*12345~\nHL*10*1*21*1~\nNM1*41*2*XYZ SERVICE*****46*X67E~\nHL*11*2*19*1~\nNM1*1P*2*HOME HOSPITAL*****XX*1666666668~\nHL*12*3*22*0~\n"
					+ "DMG*D8*19301210*M~\nNM1*IL*1*SMITH*FRED****MI*123456789A~\nTRN*1*ABCXYZ1~\nREF*BLT*112~\nREF*EJ*SM123456~\nAMT*T3*8513.88~\nDTP*472*RD8*20050831-20050906~\nHL*13*3*22*0~\n"
					+ "DMG*D8*19301115*F~\nNM1*IL*1*JONES*MARY****MI*234567890A~\nTRN*1*ABCXYZ2~\nREF*BLT*111~\nREF*EJ*JO234567~\nAMT*T3*7599~\nDTP*472*RD8*20050731-20050809~\nHL*14*2*19*1~\n"
					+ "NM1*1P*2*HOME HOSPITAL PHYSICIANS*****XX*1666666668~\nHL*15*6*22*1~\nNM1*IL*1*MANN*JOHN****MI*345678901~\nHL*16*7*23~\nDMG*D8*19951101*M~\nNM1*QC*1*MANN*JOSEPH~\n"
					+ "TRN*1*ABCXYZ3~\nREF*EJ*MA345678~\nSVC*HC:99203::::::*150**1234***1~\nDTP*472*D8*20050502~\nSE*36*0001~\nGE*1*123456~\nIEA*1*000031033~\n";
					
			assertEquals(generatedmsg, hipaaMsg);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Test
	public void testConvertHipaaToIData() {
		String message = null;
		try {
			message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingEnvelops.txt");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		IData pipeline = IDataFactory.create();
		ValuesEmulator.put(pipeline, "hipaaMessage", message);
		ValuesEmulator.put(pipeline, "documentType", rootNode276);

		boolean testPass = false;
		
		try {
			hipaa.convertHipaaToIData(pipeline);
		} catch (ServiceException se){
			testPass = true;
		}
		
		assertTrue(testPass);
	}

	@Test
	public void testValidateStringStringString() {
		String schemaLocation = "276-A1.xsd";
		String hipaaFile = "HB5010-276.TXT";
		
				
		IData validateOutput = HipaaService.getInstance().validate(hipaaFile, schemaLocation, rootNode276);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		assertNotNull(xmlReport);
		System.out.println(xmlReport);
		assertTrue(xmlReport.contains("<ValidationStatus>Failed</ValidationStatus>"));
	}
	
	@Test
	public void testValidate_TA1() throws Exception {
		
		String schemaLocation = "276-A1.xsd";
		String hipaaFile = "InvalidISA_HB5010-276.TXT";
		IData validateOutput = HipaaService.getInstance().validate(hipaaFile, schemaLocation, rootNode276);
		
		String ta1Message = ValuesEmulator.getString(validateOutput, "TA1");
		assertNotNull(ta1Message);
		System.out.println(ta1Message);
		assertTrue(ta1Message.contains("ISA*00*          *00*          *ZZ*Interchange Rec*ZZ*Interchange Sen*"));
		assertTrue(ta1Message.contains("TA1*000031033*061015*1037*R*016~"));
	}

	/*@Test
	public void testValidateString() {
		fail("Not yet implemented");
	}*/

	public static void createRecord(String nodeFile) throws Exception {
		XMLCoder xmlCoder = new XMLCoder();
        Values values = xmlCoder.decodeFromBytes(HIPAAXMLUtils.readFromFile(nodeFile).getBytes());
        Values recVal = values.getValues("record");
		System.out.println(recVal);

		NSRecord rec = NSRecord.createRecord(Namespace.current(), recVal);
		Namespace.current().putNode(rec);
	}
}
