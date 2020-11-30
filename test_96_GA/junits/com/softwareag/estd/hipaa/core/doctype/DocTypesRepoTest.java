package com.softwareag.estd.hipaa.core.doctype;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Collection;

import org.junit.Before;
import org.junit.Test;

import com.softwareag.estd.hipaa.core.CoreConstants;


public class DocTypesRepoTest
{
	private DocTypesRepo docTypesRepo;
	
	@Before
	public void setup()
	{
		docTypesRepo = new DocTypesRepo();
	}
	
	@Test
	public void testGetDocTypesShouldReturnValidValue() throws Exception
	{
		Collection<String> docTypeNames = docTypesRepo.getDocTypeNames();
		assertTrue(docTypeNames.contains("HIPAA 270 Realtime Request"));
		HipaaDocType bizDocType = new HipaaDocType("abc");
		docTypesRepo.add("HIPAA 270 Realtime Request", bizDocType);
		assertEquals(bizDocType.getName(),
		        docTypesRepo.getDocType("X12_270_Request_005010X279A1", CoreConstants.CORE_REAL_TIME).getName());
	}
}
