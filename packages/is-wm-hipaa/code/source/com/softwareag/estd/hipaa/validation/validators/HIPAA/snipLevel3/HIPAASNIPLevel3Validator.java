package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

import java.util.ArrayList;
import java.util.HashMap;

import com.softwareag.estd.hipaa.validation.info.HIPAABalanceValidationInfoElement;

public class HIPAASNIPLevel3Validator {

	ArrayList<HIPAASNIPLevel3LoopValidator> loopValidators = new ArrayList<>();
	HIPAASNIPLevel3LoopValidator currentLoopValidator;

	public void validate() {
		for (HIPAASNIPLevel3LoopValidator validator : loopValidators) {
			validator.validate();
		}
	}

	public void setCreateAndSetCurrentLoopIdentifier(String primEementLinkIdDataValue) {
		HIPAASNIPLevel3LoopValidator loopValidator = new HIPAASNIPLevel3LoopValidator(primEementLinkIdDataValue);
		currentLoopValidator = loopValidator;
		loopValidators.add(loopValidator);
	}

	public void updateLoopLinkDataMap(String uniqueLinkId, String primEementLinkIdDataValue, String[] allSegementValues) {
		currentLoopValidator.updateLoopLinkDataMap(uniqueLinkId, primEementLinkIdDataValue, allSegementValues);
	}

	public void addBalValInfo(HIPAABalanceValidationInfoElement balanceValidInfoElem) {
		currentLoopValidator.addBalValInfo(balanceValidInfoElem);
	}

	public void updatFormulaLinkMap(String secondaryLinkId, String primEementLinkIdDataValue,
	        HIPAABalanceValidationInfoElement balanceValidInfoElem) {
		currentLoopValidator.updatFormulaLinkMap(secondaryLinkId, primEementLinkIdDataValue, balanceValidInfoElem);

	}

	public void updateSegElemLinkDataMap(String uniqueLinkId, String primElementLinkIdDataValue,
	        String seconElemLinkIdDataValue) {
		currentLoopValidator.updateSegElemLinkDataMap(uniqueLinkId, primElementLinkIdDataValue,
		        seconElemLinkIdDataValue);

	}

	public HashMap<String, HIPAABalanceValidationInfoElement> getForumlaLinkMapValues(String segmentInfo) {
		return currentLoopValidator.getForumlaLinkMapValues(segmentInfo);
	}

}
