package com.softwareag.estd.hipaa.report.generate;

import java.io.File;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.report.GenerateHTML;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestHipaaHTMLReport extends HIPAABaseTest {
	String testCase =
	        "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_2200D_1K_REF02_Invalid_MaxLengthExceeded_Error_2.dat";
	String xslFile = "/com/softwareag/estd/hipaa/report/generate/Report.xsl";

	public void testWMH119() throws Exception {

		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(HIPAAUtils.getMessage(testCase), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		//System.out.println("---------------------------------Testing HTML generation------------------------");
		GenerateHTML htmlGenerator = new GenerateHTML();
		String current = System.getProperty("hipaa.junit.ISHomeDir");
		if (current == null) {
			current = System.getProperty("user.dir");
		}
		//System.out.println("Current dir:" + current + File.separator + xslFile);
		htmlGenerator.generateHTML(validateOutput, xmlReport, current + File.separator + xslFile);
		String htmlReport = ValuesEmulator.getString(validateOutput, "HTML_Report");
		assertEquals(false, HipaaStringUtils.isEmpty(htmlReport));
		//System.out.println("HTML_OUTPUT:-\n" + htmlReport);
		//System.out.println("---------------------------------HTML generation Done------------------------");

	}
}
