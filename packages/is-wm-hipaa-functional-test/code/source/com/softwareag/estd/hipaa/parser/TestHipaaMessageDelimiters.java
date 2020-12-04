package com.softwareag.estd.hipaa.parser;

import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class TestHipaaMessageDelimiters extends TestCase{

	@Before
	public void setUp() throws Exception {
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public final void testHipaaMessageDelimiters() {
		// Default delimiters
		HipaaMessageDelimiters messageDelimiters = new HipaaMessageDelimiters();
		
		assertEquals("DEFAULT_SEGMENT_DELIMITER Error:", HipaaMessageDelimiters.DEFAULT_SEGMENT_DELIMITER, messageDelimiters.getSegmentDelimiter());
		assertEquals("DEFAULT_DATAELEMENT_DELIMITER Error:", HipaaMessageDelimiters.DEFAULT_DATAELEMENT_DELIMITER, messageDelimiters.getDataElementDelimiter());
		assertEquals("DEFAULT_COMPONENT_DELIMITER Error:", HipaaMessageDelimiters.DEFAULT_COMPONENT_DELIMITER, messageDelimiters.getComponentDelimiter());
		assertEquals("DEFAULT_REPETITION_DELIMITER Error:", HipaaMessageDelimiters.DEFAULT_REPETITION_DELIMITER, messageDelimiters.getRepetitionDelimiter());
	}

	@Test
	public final void testHipaaMessageDelimitersSpecified() {
		
		char segmentDelim = 'a';
		char dataElementDelim = 'b';
		char componentDelim = 'c';
		char repetitionDelim = 'd';
		HipaaMessageDelimiters messageDelimiters = new HipaaMessageDelimiters(segmentDelim, dataElementDelim, componentDelim, repetitionDelim);
		
		assertEquals("CUSTOM_SEGMENT_DELIMITER Error:", segmentDelim, messageDelimiters.getSegmentDelimiter());
		assertEquals("CUSTOM_DATAELEMENT_DELIMITER Error:", dataElementDelim, messageDelimiters.getDataElementDelimiter());
		assertEquals("CUSTOM_COMPONENT_DELIMITER Error:", componentDelim, messageDelimiters.getComponentDelimiter());
		assertEquals("CUSTOM_REPETITION_DELIMITER Error:", repetitionDelim, messageDelimiters.getRepetitionDelimiter());
	}
	
	@Test
	public final void testgetDelimiters(){
		
		String message = "ISA*00*          *00*          *01*123456789      *01*987654321      *031008*1040*U*00401*000000001*1*P*>~";
		
		HipaaMessageDelimiters messageDelimiters = HipaaMessageDelimiters.getDelimiters(message);
		assertEquals("FROMMsg_SEGMENT_DELIMITER Error:", '~', messageDelimiters.getSegmentDelimiter());
		assertEquals("FROMMsg_DATAELEMENT_DELIMITER Error:", '*', messageDelimiters.getDataElementDelimiter());
		assertEquals("FROMMsg_COMPONENT_DELIMITER Error:", '>', messageDelimiters.getComponentDelimiter());
		assertEquals("FROMMsg_REPETITION_DELIMITER Error:", 'U', messageDelimiters.getRepetitionDelimiter());
	}

}
