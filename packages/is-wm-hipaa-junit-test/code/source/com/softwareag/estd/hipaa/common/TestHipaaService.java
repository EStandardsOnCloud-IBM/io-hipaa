package com.softwareag.estd.hipaa.common;

import java.io.IOException;

import org.junit.Test;

import pub.estd.hipaaImpl;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.wm.app.b2b.server.ServiceException;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestHipaaService extends HIPAABaseTest{

	@Test
	public void testConvertIDataToHipaa() throws IOException, Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
		IData hipaaIdata = HipaaService.getInstance().convertHipaaToIData(message, rootNode276, null, null);
		String hipaaMsg = HipaaService.getInstance().convertIDataToHipaa(hipaaIdata, null);
		String expectedMessage = cleanMsg(message);
		assertEquals(expectedMessage, cleanMsg(hipaaMsg));

	}
	
	@Test
	public void testConvertIDataToHipaaUsingStream() throws IOException, Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
		IData hipaaIdata =
		        HipaaService.getInstance()
		                .convertHipaaToIData(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "InboundParserData.txt"), rootNode276, null, null);
		String hipaaMsg = HipaaService.getInstance().convertIDataToHipaa(hipaaIdata, null);
		String expectedMessage = cleanMsg(message);
		assertEquals(expectedMessage, cleanMsg(hipaaMsg));

	}

	@Test
	public void testConvertIDataToHipaaWithDelimiter() throws IOException, Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
		IData hipaaIdata = HipaaService.getInstance().convertHipaaToIData(message, rootNode276, null, null);
		IData delimitersData = IDataFactory.create();
		ValuesEmulator.put(hipaaIdata, "segment", "~");
		ValuesEmulator.put(hipaaIdata, "dataElement", "*");
		ValuesEmulator.put(hipaaIdata, "componentElement", ":");
		ValuesEmulator.put(hipaaIdata, "repetition", "^");
		String hipaaMsg = HipaaService.getInstance().convertIDataToHipaa(hipaaIdata, delimitersData);
		String expectedMessage = cleanMsg(message);
		assertEquals(expectedMessage, cleanMsg(hipaaMsg));

	}

	@Test
	public void testConvertIDataToHipaaForRepeatFieldSeparator() throws IOException, Exception {
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "ValidFieldRepeatWithDifferentQualifier.txt");
		IData hipaaIdata = HipaaService.getInstance().convertHipaaToIData(message, rootNode270, null, null);
		// System.out.println("Hipaa Idata ****");
		// System.out.println(hipaaIdata);
		String hipaaMsg = HipaaService.getInstance().convertIDataToHipaa(hipaaIdata, null);
		String expectedMessage = cleanMsg(message);
		assertEquals(expectedMessage, cleanMsg(hipaaMsg));

	}

	public void testConvertIDataToHipaaMutipleEnvelope() throws IOException, Exception {
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "multiEnv");
		String expectClean = cleanMsg(message);		
		String hipaaCleam = convertHIPAAMessage(message);
		assertEquals(expectClean, hipaaCleam);
	}
	
	public void testConvertSingleEnvMultiGroup() throws IOException, Exception {
		String message = HIPAAXMLUtils.readFromFile(WrapperMsgDir + "singleEnvMultiGroup");
		String expectClean = cleanMsg(message);		
		String hipaaCleam = convertHIPAAMessage(message);
		assertEquals(expectClean, hipaaCleam);
	}

	@Test
	public void testNormalizeName() throws IOException, Exception {
		String normalizedName = HipaaService.getInstance().normalizeName("AB12()\"C.?=/JR /MD ESQ /MRS DR");
		assertEquals(normalizedName, "AB12C");

		normalizedName = HipaaService.getInstance().normalizeName("SMITH,SR,DR");
		assertEquals(normalizedName, "SMITH");

		normalizedName = HipaaService.getInstance().normalizeName("SMITH,SR,");
		assertEquals(normalizedName, "SMITH");

		normalizedName = HipaaService.getInstance().normalizeName("SMITH,SR,DR,MD.");
		assertEquals(normalizedName, "SMITH");

		normalizedName = HipaaService.getInstance().normalizeName("SMITH DR.");
		assertEquals(normalizedName, "SMITH");

		normalizedName = HipaaService.getInstance().normalizeName("SMITH DR.,");
		assertEquals(normalizedName, "SMITH");

		normalizedName = HipaaService.getInstance().normalizeName("SMITHWESSON, MD. SR.");
		assertEquals(normalizedName, "SMITHWESSON");

		normalizedName = HipaaService.getInstance().normalizeName("SMITH DR,,");
		assertEquals(normalizedName, "SMITH");

		normalizedName = HipaaService.getInstance().normalizeName("/JR /I  ESQ /MRS ,DR");
		assertEquals(normalizedName, "");
		normalizedName = HipaaService.getInstance().normalizeName("XYZ,III ,PHD");
		assertEquals(normalizedName, "XYZ");
		try{
		normalizedName = HipaaService.getInstance().normalizeName("abc,REV");
		fail("Expected Service Exception");
		}catch (ServiceException se){
			assertEquals("abc,REV is not a valid basicCharacterSet.Provide a valid name for the service normalizeName",se.getMessage());
		}
	}
	
	private String convertHIPAAMessage(String message) throws Exception {
		IData hipaaIdata = HipaaService.getInstance().convertHipaaToIData(message, rootNode276, null, null);
		String hipaaMsg = HipaaService.getInstance().convertIDataToHipaa(hipaaIdata, null);		
		String hipaaCleam = cleanMsg(hipaaMsg);
		return hipaaCleam;
	}



	private String cleanMsg(String msg) {
		msg = msg.replaceAll("\n", "");
		msg = msg.replaceAll("\r", "");
		return msg;
	}
	@Test
	public void testConvertHipaaToIData() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingEnvelops.txt");

		IData pipeline = IDataFactory.create();
		ValuesEmulator.put(pipeline, "hipaaMessage", message);
		ValuesEmulator.put(pipeline, "documentType", rootNode276);
		String idataString = "[Lcom.wm.data.IData;";
		try {
			hipaaImpl.convertHipaaToIData(pipeline);
			IData hipaaIData = (IData)ValuesEmulator.get(pipeline,"hipaaIData");
			String actual = hipaaIData.toString();
			actual = actual.contains(idataString) ? actual.replace(actual.substring(actual.indexOf(idataString),actual.indexOf("<<<")),""): actual;
			assertEquals(">>>BasicData:ISA=<<<",actual);
		} catch (ServiceException se){
			assertEquals("com.softwareag.estd.hipaa.exception.HipaaException: Not a valid X12 message", se.getMessage());
		}
	}

	@Test
	public void testConvertIDataToHIPAA() throws Exception {
		String message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
		IData hipaaIdata = HipaaService.getInstance().convertHipaaToIData(message, rootNode276, null, null);
		IData pipeline = IDataFactory.create();
		ValuesEmulator.put(pipeline, "hipaaIData", hipaaIdata);
		try {
			hipaaImpl.convertIDataToHipaa(pipeline);
			String hipaaMessage = (String) ValuesEmulator.get(pipeline, "hipaaMessage");
			String expectedMessage = cleanMsg(message);
			assertEquals(expectedMessage, cleanMsg(hipaaMessage));
		} catch (ServiceException se) {
			assertEquals("com.softwareag.estd.hipaa.exception.HipaaException: Not a valid IData", se.getMessage());
		}
	}

	@Test
	public void testValidate_TA1() throws Exception {
		String hipaaFile = "InvalidISA_HB5010-276.TXT";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] ta1Message = (String[])ValuesEmulator.get(validateOutput, "TA1");
		assertEquals("ISA*00*          *00*          *ZZ*Interchange Rec*ZZ*Interchange Sen*140911*0709*D*00501*000031033*0*T*:~TA1*000031033*061015*1037*A*000~IEA*0*000000000~".substring(0,69),cleanMsg(ta1Message[0]).substring(0,69));
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		assertEquals("Failed", validationInfo.getValidationResult());
		assertEquals(5, validationInfo.getTotalNumberOfErrors());
	}
	
	
	@Test
	public void testValidate_997() throws Exception {
		/*String hipaaFile = "C:\\Installations\\96Instance\\IntegrationServer\\instances\\default\\packages\\WmHIPAAFunctionalTests\\pub\\"
				+ "5010\\270\\messages\\ra_5010_270x279-ex1_2000D_HI01_optionalfields_empty_Error_1.dat";*/
		String hipaaFile = Parser_TestData + "InboundParserData.txt";
//		String hipaaFile = "C:\\Installations\\96Instance\\IntegrationServer\\instances\\default\\packages\\WmHIPAAFunctionalTests\\pub\\5010\\276\\messages\\5010_276_212-ex1_Default_ISA01_00_Valid.dat";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String actualMessage = message997[0].substring(message997[0].indexOf("ST"),message997[0].indexOf("GE"));
		String expectedMessage = "ST*997*0001~"
				+ "AK1*HR*123456*005010X212~"
				+ "AK2*276*0001*005010X212~"
				+ "AK3*BHT*2**8~"
				+ "AK4*01*1005*5*0010653645654656~"
				+ "AK4*01*1005*7*0010653645654656~"
				+ "AK4*04*373*4*2005091~"
				+ "AK4*04*373*8*2005091~"
				+ "AK3*SVC*34*2210E*8~"
				+ "AK4*04*234*I12*1234~" + "AK3*SVC*67*2210E*8~" + "AK4*04*234*I12*1234~"
				+ "AK5*R*5*4~"
				+ "AK9*R*1*1*0~"
				+ "SE*15*0001~";
		System.out.println(ValuesEmulator.getString(validateOutput, "XML_Report"));
		assertEquals(expectedMessage, actualMessage);
	}
	
	@Test
	public void testValidate_997_Ak3Ak4() throws Exception {

		String hipaaFile = MessageLevelValidations+"TestInvalidField.txt";
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(getMessage(hipaaFile),null,validateOutput);
		String[] message997 = (String[])ValuesEmulator.get(validateOutput, "997");
		String actualMessage = message997[0].substring(message997[0].indexOf("ST"),message997[0].indexOf("GE"));
		String expectedMessage = "ST*997*0001~AK1*HR*123456*005010X212~AK2*276*0001*005010X212~AK3*BHT*2**8~AK4*04*373*8*asdfghjk~AK3*HL*3*2000A*8~AK4*4**7*1~AK3*HL*5*2000B*3~AK5*R*5*3~AK9*R*1*1*0~SE*11*0001~";
		
		assertEquals(expectedMessage, actualMessage);
	}
	
	
	public static void main(String args[]) {
		System.out.println("ISA*00*          *00*          *ZZ*Interchange Rec*ZZ*Interchange Sen*140911*0709*D*00501*000031033*0*T*:~TA1*000031033*061015*1037*A*000~IEA*0*000000000~".substring(0,75));
	}
	
	
}
