package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import java.util.List;

import com.softwareag.estd.hipaa.codesource.CodeSetManager;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.wm.data.IData;

public class HIPAACodeSourceValidator implements HIPAAFieldValidator {

	private static final BaseLogger VALIDATION_LOGGER = LoggerFactory.getValidationLogger();

	public HipaaError validate(String data, HIPAAXSDValidationInfo validationInfo) {
		HipaaError error = null;
		if(HipaaStringUtils.isEmpty(data)) {
			return null;
		}
		
		if(validationInfo.getRuleInfo()==null){
			return null;
		}
		List<String> codeList = validationInfo.getRuleInfo().getCodeList();
		if (!codeList.isEmpty()) {
			error = validateCodeSource(data, codeList);
		}
		return error;
	}

	private HipaaError validateCodeSource(String data, List<String> codeSourceList) {
		HipaaError error = null;
		boolean isPresent = false;
		CodeSetManager manager = CodeSetManager.getInstance();
		String errMsg = null;
		for (int i = 0; i < codeSourceList.size(); i++) {
			try {
				isPresent = manager.isCodePresent(data, codeSourceList.get(i));
				if (isPresent) {
					break;
				}
			} catch(Exception e) {
				errMsg = VALIDATION_LOGGER.getMessage(9015, data, codeSourceList.get(i));
				VALIDATION_LOGGER.logDebug(9015, errMsg);
				isPresent = false;
				errMsg = e.getMessage();
				break;
			}
		}
		if (!isPresent) {
			if (errMsg == null) {
				errMsg = VALIDATION_LOGGER.getMessage(9003, data, removeDecimalPartIfPresent(codeSourceList));
			}
			error = HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_CODE_SOURCE, errMsg, data);
		}
		return error;
	}

	private List<String> removeDecimalPartIfPresent(List<String> codeSourceList) {
		int index = 0;
		for (String codeSourceID : codeSourceList) {
			if (codeSourceID.indexOf(".") != -1) {
				codeSourceList.set(index, codeSourceID.substring(0, codeSourceID.indexOf(".")));
			}
			index++;
		}
		return codeSourceList;
	}

	@Override
	public HipaaError validate(String data, IData[] datas,
			HIPAAXSDValidationInfo validationInfo) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
