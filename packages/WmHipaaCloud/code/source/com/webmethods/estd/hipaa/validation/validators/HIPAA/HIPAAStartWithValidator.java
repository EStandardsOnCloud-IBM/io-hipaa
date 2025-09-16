package com.webmethods.estd.hipaa.validation.validators.HIPAA;

import java.util.Arrays;
import java.util.List;

import com.webmethods.estd.hipaa.common.HipaaStringUtils;
import com.webmethods.estd.hipaa.logging.LoggerFactory;
import com.webmethods.estd.hipaa.validation.data.HIPAASTDInfo;
import com.webmethods.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.webmethods.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.webmethods.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.webmethods.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class HIPAAStartWithValidator implements HIPAAFieldValidator {

	@Override
	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		HIPAASTDInfo stdInfo = validationInfo.getStdInfo();
		if (stdInfo != null && !HipaaStringUtils.isEmpty(stdInfo.getStartsWith())) {
			String fieldValues = stdInfo.getStartsWith();
			if (!HipaaStringUtils.isEmpty(fieldValues)) {
				String[] expectedStartWithArray = fieldValues.split("%%");
					for (String expectedStartWith: expectedStartWithArray) {
						if (data.startsWith(expectedStartWith)) 
							return null;
					}
					String errMsg = LoggerFactory.getValidationLogger().getMessage(9038, data, Arrays.asList(expectedStartWithArray));
					HipaaError error =
					        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_STARTSWITH, null, errMsg, data, validationInfo
					                .getElementName());
					return error;
			}
		}
		return null;
	}

	@Override
	public HipaaError validate(String data, IData[] datas, HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}

}
