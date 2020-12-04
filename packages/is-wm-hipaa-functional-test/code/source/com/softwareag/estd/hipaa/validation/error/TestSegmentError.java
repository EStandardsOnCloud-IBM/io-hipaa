package com.softwareag.estd.hipaa.validation.error;

import java.util.HashSet;

import junit.framework.TestCase;

import org.junit.Test;

import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestSegmentError extends TestCase {

	SegmentError segmentError = new SegmentError("DTP_ClaimServiceDate_2200E");
	@Test
	public void testGetHipaaErrors() {
		String schemaLocation = "276-A1.xsd";
		String segmentIdentifier = "SE_TransactionSetTrailer";
		SegmentError segmentError = new SegmentError(segmentIdentifier);
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();
		
		ValuesEmulator.put(BHT_Segment, "SE01__TransactionSegmentCount", "123.2");
		ValuesEmulator.put(BHT_Segment, "SE02__TransactionSetControlNumber", "123");
		ValuesEmulator.put(hipaa212, "SE_TransactionSetTrailer", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			segmentError.addHipaaError(hipaaError);
		}
		assertEquals(2, segmentError.getHipaaErrors().size());
		
	}
		

	@Test
	public void testSegmentError() {
		assertEquals("DTP_ClaimServiceDate_2200E",segmentError.getSegmentIdentifier());
	}

}
