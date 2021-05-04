package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.info.HIPAABalanceValidationInfoElement;

public class HIPAASNIPLevel3ClaimPaymentValidator implements HIPAASNIPLevel3ValidatorInterface {

	private HIPAABalanceValidationInfoElement balanceValidatorElem;
	private HIPAASNIPLevel3LoopValidator hipaaSnipLevel3LoopValidator;

	public HIPAASNIPLevel3ClaimPaymentValidator(HIPAASNIPLevel3LoopValidator hipaasnipLevel3LoopValidator,
	        HIPAABalanceValidationInfoElement balanceValidatorElem) {
		this.hipaaSnipLevel3LoopValidator = hipaasnipLevel3LoopValidator;
		this.balanceValidatorElem = balanceValidatorElem;
	}

	public void validate() {
		// get the svd01 Key for the bal elem
		HashMap<String, HIPAABalanceValidationInfoElement> allFormulaKeys = hipaaSnipLevel3LoopValidator
				.getForumlaLinkMap().get(balanceValidatorElem.getBalanceValidObj().getSegmentInfo());
		Set<String> svd01Keys = allFormulaKeys.keySet();
		String svd01 = null;
		for (String svd01Key : svd01Keys) {
			if (allFormulaKeys.get(svd01Key).equals(balanceValidatorElem)) {
				svd01 = svd01Key;
				break;
			}
		}
		
		if (svd01 != null) {
			double finalCalculatedCASValue = 0;
			Map<String, Double> casCalcMap = new HashMap<>();
			
			HashMap<String, ArrayList<String>> allElemValues = hipaaSnipLevel3LoopValidator.elemLinkDataMap
					.get("2430_SVD01_02_VALUE");
			
			// WMH-519 Generating error if the service line is present for this payer svd01
			if (allElemValues != null && allElemValues.containsKey(svd01)) {
				double linePaymentTotal = hipaaSnipLevel3LoopValidator.getSegElemLinkDataMapSum("2430_SVD01_02_VALUE",
						svd01);
				ArrayList<String[]> casValues = hipaaSnipLevel3LoopValidator.getLoopLinkDataMap("2320_CAS_VALUES", svd01);

				HIPAABalanceValidationInfoElement finalAMT2320Value = hipaaSnipLevel3LoopValidator
						.getForumlaLinkMapValues(balanceValidatorElem.getBalanceValidObj().getSegmentInfo(), svd01);
				String AMT02_2320_PaidAmount = finalAMT2320Value.getValue();

				// WMH-519: Was considering only one CAS segment
				/*if (casValues != null) {
					String[] valueArray = casValues.get(0);
					Object[] values = new String[20];
					Arrays.fill(values, "0");
					System.arraycopy(valueArray, 0, values, 0, valueArray.length);
					finalCalculatedCASValue = Double.parseDouble((String) values[3])
							+ Double.parseDouble((String) values[6]) + Double.parseDouble((String) values[9])
							+ Double.parseDouble((String) values[12]) + Double.parseDouble((String) values[15])
							+ Double.parseDouble((String) values[18]);
					casCalcMap.put(svd01, finalCalculatedCASValue);
				}
				Double finalCalCASValue = casCalcMap.get(svd01) == null ? 0 : casCalcMap.get(svd01);
				
				 * HIPAABalanceValidationInfoElement finalAMT2320Value =
				 * hipaaSnipLevel3LoopValidator.getForumlaLinkMapValues(balanceValidatorElem.
				 * getBalanceValidObj() .getSegmentInfo(), svd01);
				 
				Double finalcal = linePaymentTotal - finalCalCASValue;*/
				
				Double cas2320Val = 0D;
				// Adding all cas_2320 values
				if (casValues != null) {
					for (String[] casVal : casValues) {
						
						String[] valueArray = casVal;
						Object[] values = new String[20];
						Arrays.fill(values, "0");
						System.arraycopy(valueArray, 0, values, 0, valueArray.length);
						try {
							cas2320Val =  cas2320Val + Double.parseDouble((String) values[3])
								+ Double.parseDouble((String) values[6]) + Double.parseDouble((String) values[9])
								+ Double.parseDouble((String) values[12]) + Double.parseDouble((String) values[15])
								+ Double.parseDouble((String) values[18]);
						} catch (Exception exc) {
							LoggerFactory.getValidationLogger().logTrace(HIPAAUtils.getStackTraceMessage(exc));
						}
					}
				}
				
				Double finalcal = linePaymentTotal - cas2320Val;
				String errorMsg = HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(finalcal, AMT02_2320_PaidAmount,
						9028, balanceValidatorElem.getElementName(), svd01,
						hipaaSnipLevel3LoopValidator.getCurrentLoopIdentifier());
				if (errorMsg != null) {
					hipaaSnipLevel3LoopValidator.updateError(errorMsg, balanceValidatorElem,
							String.valueOf(AMT02_2320_PaidAmount));
				}
			}
		}
	}
}
