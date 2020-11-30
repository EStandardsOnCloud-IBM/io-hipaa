package com.softwareag.estd.hipaa.parser;

import java.util.LinkedHashMap;

import junit.framework.TestCase;

import org.junit.Before;
import org.junit.Test;

public class TestHipaaDataElement extends TestCase {
	
	public HipaaDataElement dataElementWithComponents;
	public HipaaDataElement dataElementWithoutComponents;
	public LinkedHashMap<String,String> componentList = new LinkedHashMap<String,String>();
	
	
	@Before
	public void setUp() throws Exception {
		
		componentList.put("CLM05_01", "1234");
		componentList.put("CLM05_02", "abcd");
		dataElementWithComponents = new HipaaDataElement("CLM05", componentList);
		dataElementWithoutComponents = new HipaaDataElement("NM101", "PR");
	}


	@Test
	public void testHipaaDataElementStringString() {
		
		assertEquals("Data Element Name is not matching CLM05","CLM05", dataElementWithComponents.getDataElementName());
		
		
	}

	@Test
	public void testHipaaDataElementStringLinkedHashMapOfStringString() {
		
		assertEquals("Data Element Name is not matching 'NM101'","NM101", dataElementWithoutComponents.getDataElementName());
		
	}

	@Test
	public void testHasComponents() {
		assertEquals(true,dataElementWithComponents.hasComponents());
	}

	@Test
	public void testGetComponentList() {
		assertEquals("The component list is not matching", dataElementWithComponents.getComponentList(), componentList);
	}

	@Test
	public void testGetDataElementValue() {
		assertEquals("The component list is not matching 'PR'", "PR",dataElementWithoutComponents.getDataElementValue());
	}

}
