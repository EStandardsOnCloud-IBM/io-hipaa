package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;

import junit.framework.TestCase;

import org.w3c.dom.Document;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestHipaaValidationProcessor extends TestCase {
	
	String schemaLocation = "276-A1.xsd";

	public  void testDocumentCreation() throws Exception {

		HipaaValidationProcessor proc = new HipaaValidationProcessor(null, schemaLocation);
		Document document = proc.getDocument();
		String nodeName = document.getFirstChild().getNodeName();
		assertEquals("xs:schema", nodeName);
	}

	public void testX12MinLengthValidation1() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_X12_MIN_LENGTH)) {
				assertEquals("Comparing the min length error codes for x12 validator",
						HIPAAErrorCodes.ERROR_X12_MIN_LENGTH, hipaaError.getErrorCode());
				assertEquals("1", hipaaError.getSnipLevel());
				return;
			}
		}
		fail("Min length error is expected.");
	}
	
	public void testHIPAADataTypeANValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		ValuesEmulator.put(BHT_Segment, "BHT03__ReferenceIdentification", "1.A");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("The datatype validation error should not have occured");
				return;
			}
		}
	}

	public void testHIPAADataTypeWrongDateFormatValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong value
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "1.A");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				assertEquals(hipaaError.getSnipLevel(), "2");
				return;
			}
		}
		fail("Datatype error for datatype DT should have occured.");

	}

	public void testHIPAADataTypeCorrectDateFormatValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Provided a correct date format
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "20141220");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype Date error should not have occured");
				return;
			}
		}
	}

	public void testHIPAADataTypeWrongMonthValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "20141320");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype DT should have occured for wrong month.");
	}

	public void testHIPAADataTypeWrongDayValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT04__TransactionSetCreationDate", "20141132");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype DT should have occured for wrong month.");
	}

	public void testHIPAADataTypeWrongTimeValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "abcd");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype TM should have occured for wrong time.");
	}
	
	public void testHIPAADataTypeWrongHourValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "3012");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype TM should have occured for wrong time.");
	}

	public void testHIPAADataTypeWrongMinuteValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "1276");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype TM should have occured for wrong time.");
	}

	public void testHIPAADataTypeWrongSecondsValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "121272");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype TM should have occured for wrong time.");
	}

	public void testHIPAADataTypeWrongDecimalSecondsValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "121272100");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype TM should have occured for wrong time.");
	}
	
	public void testHIPAADataTypeCorrectTimeValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "1234");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype error for datatype TM should not have occured for correct time.");
				return;
			}
		}
	}

	public void testHIPAADataTypeCorrectTimeValue2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "123432");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype error for datatype TM should not have occured for correct time.");
				return;
			}
		}
	}

	public void testHIPAADataTypeCorrectTimeValue3Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "1");
		
		//04 field is of type DT. Should be a date field but have provided a wrong month value
		ValuesEmulator.put(BHT_Segment, "BHT05__TransactionSetCreationTime", "12343234");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype error for datatype TM should not have occured for correct time.");
				return;
			}
		}
	}

	public void testHIPAADataTypeDecimalValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();
		
		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "12343234");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype error for datatype R should not have occured for correct value.");
				return;
			}
		}
	}
	
	public void testHIPAADataTypeDecimal2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();
		
		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "12343234.234");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype error for datatype R should not have occured for correct value 12343234.234.");
				return;
			}
		}
	}
	
	public void testHIPAADataTypeDecimal3Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();
		
		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "1250E-4");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype error for datatype R should not have occured for correct value 1250E-4.");
				return;
			}
		}
	}
	
	public void testHIPAADataTypeWrongDecimalValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "abc");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatype R should have occured for wrong decimal value 'abc' for field AMT02__TotalClaimChargeAmount.");
	}

	public void testHIPAADataTypeWrongDecimalValue2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "123E20");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype length error for datatype R should have occured for wrong decimal value '123E20' for field AMT02__TotalClaimChargeAmount.");
	}

	public void testHIPAADataTypeWrongDecimalLengthValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "1234567891234567892345");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype length error for datatype R should have occured for wrong decimal value '1234567891234567892345' for field AMT02__TotalClaimChargeAmount.");
	}

	public void testHIPAADataTypeWrongDecimalLength2Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "AMT02__TotalClaimChargeAmount", "123456.789123");
		ValuesEmulator.put(hipaa212, "AMT_ClaimSubmittedCharges_2200D", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype length error for datatype R should have occured for wrong decimal value '123456.789123' for field AMT02__TotalClaimChargeAmount.");
	}
	
	public void testHIPAADataTypeWrongNumericValueValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		
		ValuesEmulator.put(BHT_Segment, "SE01__TransactionSegmentCount", "abc");
		ValuesEmulator.put(hipaa212, "SE_TransactionSetTrailer", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals(hipaaError.getErrorMsg(),
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Datatype error for datatypeNR should have occured for wrong numeric value 'abc' for field SE01__TransactionSegmentCount.");
	}

	public void testHIPAADataCorrectNumericValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();
		
		ValuesEmulator.put(BHT_Segment, "SE01__TransactionSegmentCount", "123");
		ValuesEmulator.put(hipaa212, "SE_TransactionSetTrailer", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				fail("Datatype error for datatype N should not have occured for correct value.");
				return;
			}
		}
	}

	public void testHIPAADataWrongNumeric1Validation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();
		
		ValuesEmulator.put(BHT_Segment, "SE01__TransactionSegmentCount", "123.2");
		ValuesEmulator.put(hipaa212, "SE_TransactionSetTrailer", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_HIPAA_DATATYPE)) {
				assertEquals("The length of decimal digits is wrong",
						HIPAAErrorCodes.ERROR_HIPAA_DATATYPE, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Numeric N error should have occured");
		
	}

	public void testX12MaxLengthValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "189");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH)) {
				assertEquals("Comparing the max length error codes for x12 validator",
						HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Max length error is expected.");
	}
	
	public void testEnumValidation() {
		IData hipaa212 = IDataFactory.create();
		IData BHT_Segment = IDataFactory.create();

		ValuesEmulator.put(BHT_Segment, "BHT02__TransactionSetPurposeCode", "15");
		ValuesEmulator.put(hipaa212, "BHT_BeginningOfHierarchicalTransaction", BHT_Segment);

		HipaaValidationProcessor proc = new HipaaValidationProcessor(hipaa212, schemaLocation);
		proc.validate();
		HashSet<HipaaError> errors = proc.getErrors();
		for (HipaaError hipaaError : errors) {
			if(hipaaError == null) continue;
			
			if(hipaaError.getErrorCode().equals(HIPAAErrorCodes.ERROR_X12_ENUM)) {
				assertEquals("Comparing the enum error code for x12 validator",
						HIPAAErrorCodes.ERROR_X12_ENUM, hipaaError.getErrorCode());
				return;
			}
		}
		fail("Enum validation error expected.");
	}

	
	

}
