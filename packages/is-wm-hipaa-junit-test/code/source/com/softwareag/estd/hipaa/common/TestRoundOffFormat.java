package com.softwareag.estd.hipaa.common;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.mocks.HipaaConfigMock;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3.HIPAASNIPLevel3LoopValidator;

public class TestRoundOffFormat extends HIPAABaseTest {

	public void testRoundOffFormat() {
		assertEquals(true, HipaaStringUtils.matchStringPattern("#.#", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(true, HipaaStringUtils.matchStringPattern("#.##", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(true, HipaaStringUtils.matchStringPattern("#.###", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#.####", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#.", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#####", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("##.###", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern(".####", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#.#.####", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("abc", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("1.2", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("1.a", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("!.#", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#.@", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#.12", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
		assertEquals(false, HipaaStringUtils.matchStringPattern("#.0", HIPAAConstants.ROUNDOFF_PATTERN_REGEX));
	}

	public void testRoundOffFormat1() {

		// Validation using source data
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);

		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.54"),
				"237.54", 9026, null, null, null)));
		assertEquals(
				"Data Element nulls value 237.54 does not match calculated value 237.5 from the data elements null of the Claim Submit Identifier null",
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.5"), "237.54", 9026,
						null, null, null)));// false-true
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.53999999999"),
				"237.54", 9026, null, null, null)));
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.54"), "237.5",
				9026, null, null, null)));
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.49999"),
				"237.5", 9026, null, null, null)));
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.49999"),
				"237.50", 9026, null, null, null)));
		assertEquals(null, HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.50999"),
				"237.51", 9026, null, null, null));
		assertEquals(null, HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.50999"),
				"237.51", 9026, null, null, null));
		assertEquals(
				"Data Element nulls value 237.5 does not match calculated value 237.4 from the data elements null of the Claim Submit Identifier null",
				HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.40999"), "237.5", 9026,
						null, null, null));
		assertEquals(
				"Data Element nulls value 237.51 does not match calculated value 237.41 from the data elements null of the Claim Submit Identifier null",
				HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.40999"), "237.51", 9026,
						null, null, null));
		assertEquals(null,
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(0.0D, "0.0", 9026, null, null, null)));
		assertEquals(
				"Data Element nulls value 237.59 does not match calculated value 237.51 from the data elements null of the Claim Submit Identifier null",
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.51"), "237.59", 9026,
						null, null, null)));
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.58999"),
				"237.59", 9026, null, null, null)));
		assertEquals(
				"Data Element nulls value 237.54 does not match calculated value 237.51 from the data elements null of the Claim Submit Identifier null",
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.51"), "237.54", 9026,
						null, null, null)));
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.5"), "237.50",
				9026, null, null, null)));
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.49999999999"),
				"237.50", 9026, null, null, null)));
		assertEquals(
				"Data Element nulls value 237.59 does not match calculated value 237.56 from the data elements null of the Claim Submit Identifier null",
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.56"), "237.59", 9026,
						null, null, null)));
		assertEquals(null,
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("69928.49999999999"),
						"69,928.5", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.#");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.49999"),
				"237.5", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.49999"),
				"237.50", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.###");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.49999"),
				"237.5", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.50999"),
				"237.51", 9026, null, null, null));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.###");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.50999"),
				"237.51", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.51"),
				"237.51", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.5"), "237.51",
				9026, null, null, null)));// false-true

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(
				"Data Element nulls value 237 does not match calculated value 237.5 from the data elements null of the Claim Submit Identifier null",
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.5"), "237", 9026, null,
						null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(
				"Data Element nulls value null does not match calculated value 237.5 from the data elements null of the Claim Submit Identifier null",
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.5"), null, 9026, null,
						null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("0"), null, 9026,
				null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(0D, null, 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(0D, "0", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null,
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(0.0D, "0.0", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "abc");
		assertEquals(null,
				(HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(0.0D, "0.0", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "abc");
		assertEquals("Data Element nulls value 1 does not match calculated value 0 from the data elements null of the Claim Submit Identifier null", (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(0.0D, "1", 9026, null, null, null)));

		// Special corner cases
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals("Data Element nulls value 237.59 does not match calculated value 237.51 from the data elements null of the Claim Submit Identifier null", (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.51"), "237.59",
				9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.#");
		assertEquals("Data Element nulls value 237.59 does not match calculated value 237.5 from the data elements null of the Claim Submit Identifier null", (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.51"), "237.59",
				9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.58999"),
				"237.59", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("11592.356"),
				"11,592.36", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals("Data Element nulls value 11592 does not match calculated value 11,592.36 from the data elements null of the Claim Submit Identifier null", (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("11592.356"),
				"11,592", 9026, null, null, null)));
		
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("11592.356"),
				"11,592.36", 9026, null, null, null)));

		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.#");
		assertEquals(null, (HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(Double.parseDouble("237.58999"),
				"237.59", 9026, null, null, null)));// true-false

		// isEqual(Expected, Source)

		/*
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.54"),
		 * "237.54"))); assertEquals(false,
		 * (HIPAAUtils.isEqual(Double.parseDouble("237.5"), "237.54")));// false-true
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.53999999999"),
		 * "237.54"))); assertEquals(true,
		 * (HIPAAUtils.isEqual(Double.parseDouble("237.54"), "237.5")));
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.49999"),
		 * "237.5"))); assertEquals(true,
		 * (HIPAAUtils.isEqual(Double.parseDouble("237.49999"), "237.50")));
		 * assertEquals(true, HIPAAUtils.isEqual(Double.parseDouble("237.50999"),
		 * "237.51")); assertEquals(true,
		 * HIPAAUtils.isEqual(Double.parseDouble("237.50999"), "237.51"));
		 * assertEquals(false, HIPAAUtils.isEqual(Double.parseDouble("237.40999"),
		 * "237.5")); assertEquals(false,
		 * HIPAAUtils.isEqual(Double.parseDouble("237.40999"), "237.51"));
		 * assertEquals(true , (HIPAAUtils.isEqual(0.0D, "0.0"))); assertEquals(false ,
		 * (HIPAAUtils.isEqual(Double.parseDouble("237.51"), "237.59")));
		 * assertEquals(true , (HIPAAUtils.isEqual(Double.parseDouble("237.58999"),
		 * "237.59"))); assertEquals(false,
		 * (HIPAAUtils.isEqual(Double.parseDouble("237.51"), "237.54")));
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.5"),
		 * "237.50"))); assertEquals(true,
		 * (HIPAAUtils.isEqual(Double.parseDouble("237.49999999999"), "237.50")));
		 * assertEquals(false, (HIPAAUtils.isEqual(Double.parseDouble("237.56"),
		 * "237.59"))); assertEquals(true,
		 * (HIPAAUtils.isEqual(Double.parseDouble("69928.49999999999"), "69,928.5")));
		 */

		// Validation using test data
		/*
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.#");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.49999"),
		 * "237.5")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.49999"),
		 * "237.50")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.###");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.49999"),
		 * "237.5")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, HIPAAUtils.isEqual(Double.parseDouble("237.50999"),
		 * "237.51"));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.###");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.50999"),
		 * "237.51")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.51"),
		 * "237.51")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.5"),
		 * "237.51")));// false-true
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(false, (HIPAAUtils.isEqual(Double.parseDouble("237.5"),
		 * "237")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(false, (HIPAAUtils.isEqual(Double.parseDouble("237.5"), null)));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("0"), null)));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(0D, null)));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(0D, "0")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(0.0D, "0.0")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "abc");
		 * assertEquals(true, (HIPAAUtils.isEqual(0.0D, "0.0")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "abc");
		 * assertEquals(false, (HIPAAUtils.isEqual(0.0D, "1")));
		 * 
		 * // Special corner cases
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(false, (HIPAAUtils.isEqual(Double.parseDouble("237.51"),
		 * "237.59")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.#");
		 * assertEquals(false, (HIPAAUtils.isEqual(Double.parseDouble("237.51"),
		 * "237.59")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.58999"),
		 * "237.59")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("11592.356"),
		 * "11,592.36")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.##");
		 * assertEquals(false, (HIPAAUtils.isEqual(Double.parseDouble("11592.356"),
		 * "11,592")));
		 * 
		 * HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, "#.#");
		 * assertEquals(true, (HIPAAUtils.isEqual(Double.parseDouble("237.58999"),
		 * "237.59")));// true-false
		 */
		HipaaConfigMock.setValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
	}
}
