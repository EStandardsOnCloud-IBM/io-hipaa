package com.softwareag.estd.hipaa.validation;


import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;

import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.parser.TestInboundParser;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.CodeSourceHandler;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class TestValidateService extends TestCase{

	String schemaLocation = "276-A1.xsd";
	String hipaaFile = "HB5010-276.TXT";
	String nodeDef = "node_276_ISDef.ndf";
	private String rootNode = "services:X12_276_A1";
	
	@Before
	public void setUp() throws Exception {
		
		CodeSourceHandler handler =  CodeSourceHandler.getInstance();

		handler.importCodeSource("135", null, null, ".\\code_source\\135.txt");
		handler.importCodeSource("235", null, null, ".\\code_source\\235.txt");
		handler.importCodeSource("236", null, null, ".\\code_source\\236.txt");
		handler.importCodeSource("843", null, null, ".\\code_source\\843.txt");
		handler.importCodeSource("537", null, null, ".\\code_source\\537.txt");
		handler.importCodeSource("540", null, null, ".\\code_source\\540.txt");
		TestInboundParser.createRecord(nodeDef);
	}

	@After
	public void tearDown() throws Exception {
	}
	
	public void testValidate() throws Exception {
	
	IData validateOutput = HipaaService.getInstance().validate(hipaaFile, schemaLocation, rootNode);
	
	String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
	String ta1Message = ValuesEmulator.getString(validateOutput, "TA1");
	assertNotNull(xmlReport);
	assertTrue(xmlReport.contains("<ValidationStatus>Failed</ValidationStatus>"));
	
	assertNotNull(ta1Message);
	String expectedTA1 = "ISA*00*          *00*          *01*123456789      *01*987654321      *031008*1040*U*00401*000000001*1*P*>~\nTA1*000000001*031008*1040*R*017~\nIEA*2*000000002~\n";
	assertEquals(expectedTA1, ta1Message);
	
	}


}
