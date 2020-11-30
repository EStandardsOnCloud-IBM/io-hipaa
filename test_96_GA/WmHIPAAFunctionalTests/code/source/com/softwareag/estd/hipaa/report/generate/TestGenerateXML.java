package com.softwareag.estd.hipaa.report.generate;

import java.util.HashSet;

import junit.framework.TestCase;

import org.junit.Test;

import com.softwareag.estd.hipaa.report.GenerateXML;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.ReportAnalyzer;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestGenerateXML extends TestCase {

	@Test
	public void testJaxbXMLToObject() throws Exception {
		String xmlOutput = getXMLReport();		

		System.out.println(xmlOutput);

		assertTrue("The generated xml report should contain the text 'ERROR_X12_MIN_LENGTH'",xmlOutput.contains("ERROR_X12_MIN_LENGTH"));

		assertTrue("Snip level should be 2",xmlOutput.contains("<Error ID=\"ERROR_HIPAA_DATATYPE\" SNIP=\"2\" Severity=\"Error\">"));
		assertTrue("Error data should be 1.A",xmlOutput.contains("<ErrData>1.A</ErrData>"));
		//To DO To assert for more particular elements from the xml

	}

	private String getXMLReport() {
		String schemaLocation = "276-A1.xsd";
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");

		//04 field is of type DT. Should be a date field but have provided a wrong value
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "1.A");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		String xmlOutput = GenerateXML.generateXML(errors,BHT_Segment);
		return xmlOutput;
	}

	public void testReportAnalyzer() throws Exception {
		String xmlReport = getXMLReport();
		System.out.println(xmlReport);
		boolean result = ReportAnalyzer.compareReports(xmlReport, xmlReport);
		assertEquals(true, result);		
	}

}
