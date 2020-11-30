package com.softwareag.estd.hipaa.core.validators;

import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.message.ErrorCoreObject;
import com.softwareag.estd.hipaa.core.message.RequestCoreObject;
import com.softwareag.estd.hipaa.core.message.ResponseCoreObject;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

/**
 * Concrete implementation for realTime message envelope. 1. Validates each element values for null or empty
 * 2. Validates each element for the correct value as per spec
 * 
 * @author krna
 */
public class CoreRealTimeMessgValidator extends CoreValidator {

	@Override
	public ResponseCoreObject validateMessage(IData pipelineData) {
		String requestEnvelptype = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_ENVELOPE_TYPE);
		IData requestBodyIdata = (IData) ValuesEmulator.get(pipelineData, requestEnvelptype);
		if (requestBodyIdata == null) {
			ErrorCoreObject errorObject = new ErrorCoreObject(CoreConstants.CORE_FAILURE_ILLEGAL);
			CoreValidatorUtils.setErrorObject(errorObject, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE, "", "");
			ResponseCoreObject responseObj = new ResponseCoreObject(null, errorObject);
			return responseObj;
		}
		RequestCoreObject requestBodyObject = new RequestCoreObject(requestBodyIdata);
		ResponseCoreObject responseObj =
		        new ResponseCoreObject(requestBodyObject, new ErrorCoreObject(CoreConstants.CORE_SUCCESS));
		CoreValidatorUtils.validateGenericFieldsForNull(requestBodyObject, responseObj);
		CoreValidatorUtils.validateGenericFields(requestBodyObject, responseObj);
		return responseObj;
	}

}
