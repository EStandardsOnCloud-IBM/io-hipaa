package com.softwareag.estd.hipaa.report.generate;

import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestHIPAASplit extends HIPAABaseTest {
	String splitValid_Invalid_Data =
	        "./com/softwareag/estd/hipaa/report/generate/5010_270x279-ex1_2Segments_Good_Bad_valid_MultipleGroups.dat";
	String validDataCase1 = "./com/softwareag/estd/hipaa/report/generate/validCase1.dat";
	String invalidDataCase1 = "./com/softwareag/estd/hipaa/report/generate/invalidCase1.dat";

	String splitValid_Invalid_Data2 =
	        "./com/softwareag/estd/hipaa/report/generate/5010_270x279-ex1_2Segments_Good_Bad_valid_MultipleTransactions.dat";
	String validDataCase2 = "./com/softwareag/estd/hipaa/report/generate/validCase2.dat";
	String invalidDataCase2 = "./com/softwareag/estd/hipaa/report/generate/invalidCase2.dat";

	String splitValid_Invalid_Data3 = "./com/softwareag/estd/hipaa/report/generate/5010_270x279-ex1_Valid_Error_0.dat";
	String validDataCase3 = "./com/softwareag/estd/hipaa/report/generate/validCase3.dat";

	private String cleanMsg(String msg) {
		msg = msg.replaceAll("\n", "");
		msg = msg.replaceAll("\r", "");
		return msg;
	}

	@Test
	public void testSplitValidAndInvalidMultipleGroups() throws Exception {
		IData validateOutput = IDataFactory.create();
		ValuesEmulator.put(validateOutput, "split", true);
		HipaaService.getInstance().validate(getMessage(splitValid_Invalid_Data), null, validateOutput);
		String validData = ValuesEmulator.getString(validateOutput, "validData");
		String inValidData = ValuesEmulator.getString(validateOutput, "invalidData");
		String actualValidata = cleanMsg(validData);
		String actualInValidata = cleanMsg(inValidData);
		String expectedValidData = cleanMsg(getMessage(validDataCase1));
		String expectedInValidData = cleanMsg(getMessage(invalidDataCase1));
		assertNotNull(validData);
		assertNotNull(inValidData);
		assertEquals(expectedValidData, actualValidata);
		assertEquals(expectedInValidData, actualInValidata);
	}

	@Test
	public void testSplitValidAndInvalidMultipletransactions() throws Exception {
		IData validateOutput = IDataFactory.create();
		ValuesEmulator.put(validateOutput, "split", true);
		HipaaService.getInstance().validate(getMessage(splitValid_Invalid_Data2), null, validateOutput);
		String validData = ValuesEmulator.getString(validateOutput, "validData");
		String inValidData = ValuesEmulator.getString(validateOutput, "invalidData");
		String actualValidata = cleanMsg(validData);
		String actualInValidata = cleanMsg(inValidData);
		String expectedValidData = cleanMsg(getMessage(validDataCase2));
		String expectedInValidData = cleanMsg(getMessage(invalidDataCase2));
		assertNotNull(validData);
		assertNotNull(inValidData);
		assertEquals(expectedValidData, actualValidata);
		assertEquals(expectedInValidData, actualInValidata);
	}

	@Test
	public void testdisabledSplit() throws Exception {
		IData validateOutput = IDataFactory.create();
		ValuesEmulator.put(validateOutput, "split", false);
		HipaaService.getInstance().validate(getMessage(splitValid_Invalid_Data), null, validateOutput);
		String validData = ValuesEmulator.getString(validateOutput, "validData");
		String inValidData = ValuesEmulator.getString(validateOutput, "invalidData");
		assertNull(validData);
		assertNull(inValidData);
	}

	@Test
	public void testOnlyValidataSplit() throws Exception {
		IData validateOutput = IDataFactory.create();
		ValuesEmulator.put(validateOutput, "split", true);
		HipaaService.getInstance().validate(getMessage(splitValid_Invalid_Data3), null, validateOutput);
		String validData = ValuesEmulator.getString(validateOutput, "validData");
		String inValidData = ValuesEmulator.getString(validateOutput, "invalidData");
		String actualValidata = cleanMsg(validData);
		String expectedValidData = cleanMsg(getMessage(validDataCase3));
		assertEquals(expectedValidData, actualValidata);
		assertNull(inValidData);
	}

}
