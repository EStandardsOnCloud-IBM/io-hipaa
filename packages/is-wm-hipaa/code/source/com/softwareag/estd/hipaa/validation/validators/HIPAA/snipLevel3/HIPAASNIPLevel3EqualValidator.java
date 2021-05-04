package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.info.HIPAABalanceValidationInfoElement;

public class HIPAASNIPLevel3EqualValidator implements HIPAASNIPLevel3ValidatorInterface {

	private HIPAABalanceValidationInfoElement balanceValidatorElem;
	private HIPAASNIPLevel3LoopValidator hipaaSnipLevel3LoopValidator;
	private String finalValue;

	public HIPAASNIPLevel3EqualValidator(HIPAASNIPLevel3LoopValidator hipaasnipLevel3LoopValidator,
	        HIPAABalanceValidationInfoElement balanceValidatorElem) {
		this.hipaaSnipLevel3LoopValidator = hipaasnipLevel3LoopValidator;
		this.balanceValidatorElem = balanceValidatorElem;
		this.finalValue = balanceValidatorElem.getValue();
	}

	public void validate() {
		String childrenKey = hipaaSnipLevel3LoopValidator.getChildrenKey(balanceValidatorElem.getFormula());
		ArrayList<HIPAABalanceValidationInfoElement> allChildNode =
		        hipaaSnipLevel3LoopValidator.getSnipLevel3Map().get(childrenKey);
		if (allChildNode != null) {
			for (int i = 0; i < allChildNode.size(); i++) {
				HIPAABalanceValidationInfoElement balInfoElem = allChildNode.get(i);
				Double val = 0D;
				try {
					val = Double.parseDouble(balInfoElem.getValue());
				} catch (Exception exc) {
					LoggerFactory.getValidationLogger().logTrace(HIPAAUtils.getStackTraceMessage(exc));
				}
				String errorMsg = HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(val, finalValue, 9027,
						balanceValidatorElem.getElementName(), balInfoElem.getElementName(),
						hipaaSnipLevel3LoopValidator.getCurrentLoopIdentifier());
				if (errorMsg != null) {
				/*if (!HIPAAUtils.isEqual(val,finalValue)) {
					String errorMsg = LoggerFactory.getValidationLogger().getMessage(9027,
							balanceValidatorElem.getElementName(), finalValue, val, balInfoElem.getElementName(),
							hipaaSnipLevel3LoopValidator.getCurrentLoopIdentifier());*/
				
					hipaaSnipLevel3LoopValidator.updateError(errorMsg, balanceValidatorElem, finalValue);
				}
			}
		}
		
		// WMH-519 Adding check for the following rule : (CLM02 = the claim level prior
		// payer paid amount + all claim adjustment amounts (CAS) at both the claim and
		// service line (2320 and 2430))
		HashMap<String, HIPAABalanceValidationInfoElement> allFormulaKeys = hipaaSnipLevel3LoopValidator
				.getForumlaLinkMap().get(HIPAAConstants.FIELD_AMT_2320_FORMULA_MAP_KEY);
		// TODO Need to fix the issue when AMT segment is not present still need to check this case if CAS_VALUES_2430 and CAS_VALUES_2320 is present.
		/*HashMap<String, ArrayList<String[]>> allElemValues = hipaaSnipLevel3LoopValidator.loopLinkDataMap.get(HIPAAConstants.CAS_VALUES_2320);
		allElemValues = (allElemValues != null ? allElemValues : hipaaSnipLevel3LoopValidator.loopLinkDataMap.get(HIPAAConstants.CAS_VALUES_2430));
		if (allFormulaKeys != null || allElemValues != null) {
			Set<String> svd01Keys = allFormulaKeys != null ? allFormulaKeys.keySet() : allElemValues.keySet();*/	
		if (allFormulaKeys != null) {
			Set<String> svd01Keys =  allFormulaKeys.keySet();
			if (svd01Keys != null) {
				for (String svd01 : svd01Keys) {
					//if (allElemValues != null && allElemValues.containsKey(svd01)) {
						ArrayList<String[]> casValues = hipaaSnipLevel3LoopValidator.getLoopLinkDataMap(HIPAAConstants.CAS_VALUES_2320, svd01);
						ArrayList<String[]> casValues2430 = hipaaSnipLevel3LoopValidator.getLoopLinkDataMap(HIPAAConstants.CAS_VALUES_2430,
								svd01);
			
						HIPAABalanceValidationInfoElement finalAMT2320Value = hipaaSnipLevel3LoopValidator
								.getForumlaLinkMapValues(HIPAAConstants.FIELD_AMT_2320_FORMULA_MAP_KEY, svd01);
						String AMT02_2320_PaidAmount = finalAMT2320Value != null ? finalAMT2320Value.getValue() : "0d";
											
						Double cas2320Val = 0D;
						// Adding all cas_2320 values
						if (casValues != null) {
							for (String[] casVal : casValues) {
								
								String[] valueArray = casVal;
								Object[] values = new String[20];
								Arrays.fill(values, "0");
								System.arraycopy(valueArray, 0, values, 0, valueArray.length);
								cas2320Val =  cas2320Val + Double.parseDouble((String) values[3])
										+ Double.parseDouble((String) values[6]) + Double.parseDouble((String) values[9])
										+ Double.parseDouble((String) values[12]) + Double.parseDouble((String) values[15])
										+ Double.parseDouble((String) values[18]);
							}
						}
						
						Double casTotal = cas2320Val;
						// Adding all cas_2430 values
						if (casValues2430 != null) {
							for (String[] casVal : casValues2430) {
								
								String[] valueArray = casVal;
								Object[] values = new String[20];
								Arrays.fill(values, "0");
								System.arraycopy(valueArray, 0, values, 0, valueArray.length);
								casTotal =  casTotal + Double.parseDouble((String) values[3])
										+ Double.parseDouble((String) values[6]) + Double.parseDouble((String) values[9])
										+ Double.parseDouble((String) values[12]) + Double.parseDouble((String) values[15])
										+ Double.parseDouble((String) values[18]);
							}
						}
						Double finalcal = Double.parseDouble(AMT02_2320_PaidAmount) + casTotal;
						String clm02 = hipaaSnipLevel3LoopValidator.getClm02Val();
						clm02 = HipaaStringUtils.isEmpty(clm02) ? "0" : clm02;
						String errorMsg = HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(finalcal, clm02,
								9080, HIPAAConstants.CLM02_FIELD, svd01,
								hipaaSnipLevel3LoopValidator.getCurrentLoopIdentifier());
						if (errorMsg != null) {
							hipaaSnipLevel3LoopValidator.updateError(errorMsg, allFormulaKeys.get(svd01),
									String.valueOf(AMT02_2320_PaidAmount));
							/*if (allFormulaKeys != null) {
								hipaaSnipLevel3LoopValidator.updateError(errorMsg, allFormulaKeys.get(svd01),
									String.valueOf(AMT02_2320_PaidAmount));
							} else {
								hipaaSnipLevel3LoopValidator.updateError(errorMsg, balanceValidatorElem,
									String.valueOf(AMT02_2320_PaidAmount));
							}*/
						}
					//}
				}
			}
		}
	}
}
