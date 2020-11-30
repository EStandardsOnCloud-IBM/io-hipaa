package com.softwareag.estd.hipaa.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;


public class AssertUtilsTest
{
	@Test
	public void testAssertNullOrEmptyShouldThrowCoreTransportExceptionIfInputIsNull() throws Exception
	{
		try
		{
			AssertUtils.assertNullOrEmpty(null, "abc", "param");
			fail("Expected Core Transport Exception");
		}
		catch (CoreTransportException e)
		{
			assertEquals(e.getMessage(), "Invalid input [param] provided for the service [abc].");
		}
	}
	
	@Test
	public void testAssertNullOrEmptyShouldThrowCoreTransportExceptionIfInputIsEmpty() throws Exception
	{
		try
		{
			AssertUtils.assertNullOrEmpty(" ", "abc", "param");
			fail("Expected Core Transport Exception");
		}
		catch (CoreTransportException e)
		{
			assertEquals(e.getMessage(), "Invalid input [param] provided for the service [abc].");
		}
	}
}
