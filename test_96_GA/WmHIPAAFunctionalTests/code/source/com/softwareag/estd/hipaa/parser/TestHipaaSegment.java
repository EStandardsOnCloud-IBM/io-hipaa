package com.softwareag.estd.hipaa.parser;

import java.util.LinkedHashMap;

import junit.framework.TestCase;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import org.junit.Test;

public class TestHipaaSegment extends TestCase {
	
	HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*', ':','^');
	HipaaSegment segment = new HipaaSegment("CLM", delimiters);
	
	@Test
	public void testHipaaSegmentStringString() {
		
		HipaaSegment segment = new HipaaSegment("HL*2*1*22*1~", "HL");
		assertEquals("Segment name does not match 'HL'","HL",segment.getSegmentName());
		assertEquals("Segment data does not match 'HL*2*1*22*1~'","HL*2*1*22*1~",segment.getSegmentData());
	}

	@Test
	public void testHipaaSegmentStringHipaaMessageDelimiters() {
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*', ':','^');
		HipaaSegment segment = new HipaaSegment("HL", delimiters);
		assertEquals("Segment name does not match 'HL'","HL",segment.getSegmentName());
		assertEquals("The Segment Delimiter does not match '~'",'~',segment.segmentDelimiter);
		assertEquals("The data element Delimiter does not match '*'",'*',segment.dataElementDelimiter);
		assertEquals("The Component Delimiter does not match ':'",':',segment.componentDelimiter);
		assertEquals("The Repetition Delimiter does not match '^'",'^',segment.repetitionDelimiter);
	}
	

	@Test
	public void testSetDataElement() {
		
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*', ':','^');
		HipaaSegment segment = new HipaaSegment("CLM", delimiters);
		
		HipaaDataElement dataElement = new HipaaDataElement("CLM01", "A37YH556");
		segment.setDataElement(dataElement);
		segment.setDataElement(new HipaaDataElement("CLM02", "500"));
		LinkedHashMap<String, String> componentList = new LinkedHashMap<String,String>();
		componentList.put("CLM05-01", "11");
		componentList.put("CLM05-02", "B");
		componentList.put("CLM05-03", "1");
		segment.setDataElement(new HipaaDataElement("CLM05", componentList));
		
		assertEquals("The number of the data elements does not match 5",5,segment.getAllDataElements().size());
	}

	@Test
	public void testConstructSegment() {
		
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*', ':','^');
		HipaaSegment segment = new HipaaSegment("SBR", delimiters);
		
		segment.setDataElement(new HipaaDataElement("SBR01", "P"));
		segment.setDataElement(new HipaaDataElement("SBR03", "GRP01020102"));
		segment.setDataElement(new HipaaDataElement("SBR09", "CI"));
		
		assertEquals("The constructed segment is not correct", "SBR*P**GRP01020102******CI~",segment.constructSegment());
		
	}
	
	@Test
	public void testgetAllDataElements(){
		
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*', ':','^');
		HipaaSegment segment = new HipaaSegment("N3", delimiters);
		
		segment.setDataElement(new HipaaDataElement("N301", "123 MAIN STREET"));
		
		assertEquals("The data element name does not match N301","N301",segment.getAllDataElements().get(0).getDataElementName());
	
	}
	

}
