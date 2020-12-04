package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

import com.softwareag.estd.hipaa.validation.info.HIPAABalanceValidationInfoElement;

public class HIPAASNIPLevel3ValidatorFactory {

	public static HIPAASNIPLevel3ValidatorInterface getValidtor(
	        HIPAASNIPLevel3LoopValidator hipaasnipLevel3LoopValidator,
	        HIPAABalanceValidationInfoElement balanceValidatorElem) {
		if (balanceValidatorElem.getFormula().startsWith("SUM")) {
			return new HIPAASNIPLevel3SUMValidator(hipaasnipLevel3LoopValidator, balanceValidatorElem);
		} else if (balanceValidatorElem.getFormula().startsWith("EQUAL")) {
			return new HIPAASNIPLevel3EqualValidator(hipaasnipLevel3LoopValidator, balanceValidatorElem);
		} else if (balanceValidatorElem.getFormula().equals("Claim_Pay_Amt")) {
			// Formula (SUM(Bal_001))-(SUM(Bal_CAS_001)) = 2320%%AMT%%AMT02 value
			return new HIPAASNIPLevel3ClaimPaymentValidator(hipaasnipLevel3LoopValidator, balanceValidatorElem);
		}
		return null;
	}

}
