package com.softwareag.estd.hipaa.core.validators;

import com.softwareag.estd.hipaa.core.CoreConstants;

/**
 * Factory class for creating different core message Type validators
 * 
 * @author krna
 */
public class CoreValidatorFactory {
	public static CoreValidator getCoreMessgValidator(String messageType) {
		if (messageType.equals(CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE)) {
			return new CoreRealTimeMessgValidator();
		}
		if (messageType.equals(CoreConstants.CORE_REALTIME_HTTP_REQUEST)) {
			return new CoreRealTimeHTTPMsgValidator();
		}
		return null;
	}
}
