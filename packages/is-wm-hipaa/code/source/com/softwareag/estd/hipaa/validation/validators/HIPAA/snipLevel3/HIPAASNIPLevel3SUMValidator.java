package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

import java.util.ArrayList;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.info.HIPAABalanceValidationInfoElement;

public class HIPAASNIPLevel3SUMValidator implements HIPAASNIPLevel3ValidatorInterface {

	private HIPAABalanceValidationInfoElement balanceValidatorElem;
	private HIPAASNIPLevel3LoopValidator hipaaSnipLevel3LoopValidator;
	private String finalValue;

	public HIPAASNIPLevel3SUMValidator(HIPAASNIPLevel3LoopValidator hipaasnipLevel3LoopValidator,
	        HIPAABalanceValidationInfoElement balanceValidatorElem) {
		this.hipaaSnipLevel3LoopValidator = hipaasnipLevel3LoopValidator;
		this.balanceValidatorElem = balanceValidatorElem;
		this.finalValue = balanceValidatorElem.getValue();
	}

	public void validate() {
		String childrenKey = hipaaSnipLevel3LoopValidator.getChildrenKey(balanceValidatorElem.getFormula());
		ArrayList<HIPAABalanceValidationInfoElement> allChildNode =
		        hipaaSnipLevel3LoopValidator.getSnipLevel3Map().get(childrenKey);
		String segmentName = balanceValidatorElem.getBalanceValidObj().getUniqueId();
		if (allChildNode != null) {
			Double finalCalculatedValue = 0D;
			for (int i = 0; i < allChildNode.size(); i++) {
				HIPAABalanceValidationInfoElement balInfoElem = allChildNode.get(i);
				String val = balInfoElem.getValue();
				try {
					finalCalculatedValue = Double.parseDouble(val) + finalCalculatedValue;
				} catch (Exception exc) {
					LoggerFactory.getValidationLogger().logTrace(HIPAAUtils.getStackTraceMessage(exc));
				}
				segmentName = balInfoElem.getElementName();
			}
			String errorMsg = HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(finalCalculatedValue, finalValue, 9026,
					balanceValidatorElem.getElementName(), segmentName,
					hipaaSnipLevel3LoopValidator.getCurrentLoopIdentifier());
			if (errorMsg != null) {
			/*if (!HIPAAUtils.isEqual(finalCalculatedValue,finalValue)) {
				String errorMsg = LoggerFactory.getValidationLogger().getMessage(9026,
						balanceValidatorElem.getElementName(), finalValue, finalCalculatedValue, segmentName,
						hipaaSnipLevel3LoopValidator.getCurrentLoopIdentifier());*/
			
				hipaaSnipLevel3LoopValidator.updateError(errorMsg, balanceValidatorElem, finalValue);
			}
		}

	}

}
