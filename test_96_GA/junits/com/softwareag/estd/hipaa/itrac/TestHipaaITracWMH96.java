package com.softwareag.estd.hipaa.itrac;

import java.util.Set;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;

public class TestHipaaITracWMH96 extends HIPAABaseTest{

	String invalidHIN = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_20_ISA06_HIN_Invalid_Error_1.txt";
	String invalidDUNS = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_01_ISA06_DUNS_Invalid_Error_1.txt";
	String invalidDUNS4 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_14_ISA06_DUNS4_Invalid_Error_1.txt";
	String invalidFIT = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_30_ISA06_FIT_Invalid_Error_1.txt";
	String invalidNAIC = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_33_ISA06_NAIC_Invalid_Error_1.txt";
	String validHIN = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_20_ISA06_HIN_valid_Error_0.txt";
	String validDUNS= "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_01_ISA06_DUNS_valid_Error_0.txt";
	String validDUNS4 = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_14_ISA06_DUNS4_valid_Error_0.txt";
	String validFIT = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_30_ISA06_FIT_valid_Error_0.txt";
	String validNAIC = "./com/softwareag/estd/hipaa/itrac/5010_276_212-ex1_ISA05_33_ISA06_NAIC_valid_Error_0.txt";

	
	public void testWMH96_validateISASegmentInvalidHIN() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidHIN);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_HIN, error.getErrorCode());
		assertEquals("ISA", error.getSegmentName());
		assertEquals("ISA*00*Authorizat*00*Security I*20*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:*00*Authorizat*00*Security I*20*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~", error.getHipaaData());
		assertEquals("123456789      ", error.getErrorFieldData());
		assertEquals("Incorrect HIN data. Failed due to [121] codesource value mismatch as the actual value is 123456789       and the expected format for HIN qualifier is 9 alphanumeric characters with seventh check digit. ", error.getErrorMsg());
	}
	public void testWMH96_validateISASegmentInvalidDUNS() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidDUNS);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_DUNS, error.getErrorCode());
		assertEquals("ISA", error.getSegmentName());
		assertEquals("ISA*00*Authorizat*00*Security I*01*12345678       *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:*00*Authorizat*00*Security I*01*12345678       *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~", error.getHipaaData());
		assertEquals("12345678       ", error.getErrorFieldData());
		assertEquals("Incorrect format for DUNS. The actual value is 12345678        but the expected format is 9 digits.", error.getErrorMsg());
	}
	public void testWMH96_validateISASegmentInvalidDUNS4() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidDUNS4);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_DUNS4, error.getErrorCode());
		assertEquals("ISA", error.getSegmentName());
		assertEquals("ISA*00*Authorizat*00*Security I*14*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:*00*Authorizat*00*Security I*14*123456789      *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~", error.getHipaaData());
		assertEquals("123456789      ", error.getErrorFieldData());
		assertEquals("Incorrect format for DUNS+. The actual value is 123456789       but the expected format is 13 digits.", error.getErrorMsg());
	}
	public void testWMH96_validateISASegmentInvalidFIT() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidFIT);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_FTI, error.getErrorCode());
		assertEquals("ISA", error.getSegmentName());
		assertEquals("ISA*00*Authorizat*00*Security I*30*12345678       *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:*00*Authorizat*00*Security I*30*12345678       *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~", error.getHipaaData());
		assertEquals("12345678       ", error.getErrorFieldData());
		assertEquals("Incorrect FTI data. The actual value is 12345678        but the expected format for the FTI qualifier is 9 digits, that is, either 000-00-0000 or 00-0000000.", error.getErrorMsg());
	}
	public void testWMH96_validateISASegmentInvalidNAIC() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(invalidNAIC);
		assertEquals(1, validationInfo.getTotalNumberOfErrors());
		HIPAAInterchangeValidationInfo interchangeValidationInfo = validationInfo.getInterchangeInfoList().iterator().next();
		Set<HipaaError> errors = interchangeValidationInfo.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_INTERCHANGE_INVALID_NAIC, error.getErrorCode());
		assertEquals("ISA", error.getSegmentName());
		assertEquals("ISA*00*Authorizat*00*Security I*33*12345678       *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:*00*Authorizat*00*Security I*33*12345678       *ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~", error.getHipaaData());
		assertEquals("12345678       ", error.getErrorFieldData());
		assertEquals("Incorrect NAIC data. Failed due to [245] code source value mismatch as the actual value is 12345678       .", error.getErrorMsg());
	
	}
	public void testWMH96_validateISASegmentValidHIN() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validHIN);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	public void testWMH96_validateISASegmentValidDUNS() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validDUNS);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	public void testWMH96_validateISASegmentValidDUNS4() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validDUNS4);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	public void testWMH96_validateISASegmentValidFIT() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validFIT);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}
	public void testWMH96_validateISASegmentValidNAIC() throws Exception {
		HIPAAMessageValidationInfo validationInfo = validateMessageAndGetValidationInfo(validNAIC);
		assertEquals(0, validationInfo.getTotalNumberOfErrors());
	}

}
