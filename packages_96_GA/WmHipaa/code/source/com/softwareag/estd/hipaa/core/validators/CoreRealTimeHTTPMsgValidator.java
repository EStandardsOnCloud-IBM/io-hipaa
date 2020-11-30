package com.softwareag.estd.hipaa.core.validators;

import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.message.ErrorCoreObject;
import com.softwareag.estd.hipaa.core.message.RequestCoreObject;
import com.softwareag.estd.hipaa.core.message.ResponseCoreObject;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class CoreRealTimeHTTPMsgValidator extends CoreValidator {

	@Override
	public ResponseCoreObject validateMessage(IData pipelineData) throws CoreTransportException {
		String requestEnvelptype = ValuesEmulator.getString(pipelineData, CoreConstants.CORE_ENVELOPE_TYPE);
		IData requestBodyIdata = (IData) ValuesEmulator.get(pipelineData, requestEnvelptype);
		if (requestBodyIdata == null) {
			ErrorCoreObject errorObject = new ErrorCoreObject(CoreConstants.CORE_FAILURE_ILLEGAL);
			CoreValidatorUtils.setErrorObject(errorObject, requestEnvelptype, "", "");
			ResponseCoreObject responseObj = new ResponseCoreObject(null, errorObject);
			return responseObj;
		}
		RequestCoreObject requestBodyObject = new RequestCoreObject(requestBodyIdata);
		ResponseCoreObject responseObj = new ResponseCoreObject(requestBodyObject, new ErrorCoreObject(CoreConstants.CORE_SUCCESS));
		// commenting the authorization for http message as its presumed that customer will do it by
		// themselves
		// CoreValidatorUtils.authorizeHTTPUser(requestBodyObject, responseObj);
		CoreValidatorUtils.validateGenericFieldsForNull(requestBodyObject, responseObj);
		ErrorCoreObject errorObj = CoreValidatorUtils.validateGenericFields(requestBodyObject, responseObj);
		if (errorObj.isSuccess()) {
			errorObj.setErrorMessage("None");
		}
		return responseObj;
	}

}
