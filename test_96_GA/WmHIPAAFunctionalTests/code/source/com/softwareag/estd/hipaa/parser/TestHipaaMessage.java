package com.softwareag.estd.hipaa.parser;

import junit.framework.TestCase;

import org.junit.Test;

public class TestHipaaMessage extends TestCase {
	
	public HipaaMessage hipaaMsg = new HipaaMessage();


	@Test
	public void testAppend() {
		
		hipaaMsg.append("BEG*00*SA*548177**20030627~");
		hipaaMsg.append("REF*AN*547794~");
		assertEquals("The message is not appended properly", "BEG*00*SA*548177**20030627~\nREF*AN*547794~\n",hipaaMsg.getHipaaMsg());
	}

}
