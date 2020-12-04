package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import com.softwareag.estd.hipaa.parser.HipaaElementType;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.validators.RuleValidator;

public class HIPAASegmentCountValidator implements RuleValidator{
	
	public HipaaError validate(int count, HIPAAXSDValidationInfo info, HipaaElementType elementType) {
		String maxOccurs = info.getMaxOccurs();
		String minOccurs = info.getMinOccurs();
		if(maxOccurs!=null && !"unbounded".equals(maxOccurs) && count> Integer.parseInt(maxOccurs)) {
			String errorMsg = "This " + elementType + " has a maximum use of limit " + maxOccurs;
			HipaaError hipaaError =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_MAX_COUNT_EXCEEDED, errorMsg, null);
			return hipaaError;
		}
		
		if(minOccurs!=null && count<Integer.parseInt(minOccurs)) {
			String errorMsg = "This " + elementType + " has a minimum use of limit " + minOccurs;
			HipaaError hipaaError =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_MIN_COUNT_UNDERFLOW, errorMsg, null);
			return hipaaError;
		}
		
		return null;
	}

}
