package com.softwareag.estd.hipaa.validation.tpa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class TPASeverityDefinitionInfo {
	public static final String SEVERITY_CONFIG = "SeverityConfig";
	public static final String SNIP = "SNIP";
	public static final String VALIDATION_LEVEL = "ValidationLevel";
	public static final String ERROR_IDS = "ErrorIDs";
	public static final String SEVERITY = "Severity";
	public static final String CUSTOM_ERROR_MESSAGE = "CustomErrorMessage";
	
	private IData severityDefinition = null;
	
	public TPASeverityDefinitionInfo(IData data) {
		severityDefinition = data;
	}
	
	public CustomSeverity getSeverityLevel(String snipLevel, String errorID) {
		
		CustomSeverity customSeverity = null;
		
		IData severityConfig = (IData)ValuesEmulator.get(severityDefinition, SEVERITY_CONFIG);
		IData[] snips = (IData[])ValuesEmulator.get(severityConfig, "SNIP");
		
		if (snips != null) {
			for (int i = 0; i < snips.length; i++) {
				
				IData snip = snips[i];
				String level = (String)ValuesEmulator.get(snip, VALIDATION_LEVEL);
				if (level.equalsIgnoreCase(snipLevel)) {
					String[] errorIDs = (String[])ValuesEmulator.get(snip, ERROR_IDS);
					if (errorIDs != null && errorIDs.length > 0) {
						for (int j = 0; j < errorIDs.length; j++) {
							String err = errorIDs[j];
							if (err.equalsIgnoreCase(errorID)) {
								String severity = (String) ValuesEmulator.get(snip, SEVERITY);
								String customErrorMessage = (String) ValuesEmulator.get(snip, CUSTOM_ERROR_MESSAGE);
								customSeverity = new CustomSeverity(severity, customErrorMessage);
								return customSeverity;
							}
						}
					}
					 String severity = (String) ValuesEmulator.get(snip, SEVERITY);
					if (customSeverity == null || !HIPAAConstants.SNIP_ERR_SEVERITY_IGNORE.equalsIgnoreCase(severity)) {
						String customErrorMessage = (String) ValuesEmulator.get(snip, CUSTOM_ERROR_MESSAGE);
						customSeverity = new CustomSeverity(severity, customErrorMessage);
					}
				}
			}
		}
		return customSeverity;
	}
	
	public List<String> getIgnoredSeverityLevelSNIPList() {
		ArrayList<String> ignoredSeverityLevelSNIPList = new ArrayList<>();
		IData severityConfig = (IData)ValuesEmulator.get(severityDefinition, SEVERITY_CONFIG);
		if (severityConfig != null) {
			IData[] snips = (IData[])ValuesEmulator.get(severityConfig, "SNIP");
			if (snips != null ) {
				for (int i = 0; i < snips.length; i++) {
					IData snip = snips[i];
					String severity = (String) ValuesEmulator.get(snip, SEVERITY);
					if ("Ignore".equalsIgnoreCase(severity)) {
						ignoredSeverityLevelSNIPList.add((String)ValuesEmulator.get(snip, VALIDATION_LEVEL));
					}
				}
			}
		}		
		return ignoredSeverityLevelSNIPList;
	}
	
	public Map<String, Map<String, List<String>>> getIgnoredSeverityLevelSNIPMap() {
		Map<String, Map<String, List<String>>> ignoredSeverityLevelSNIPMap= new HashMap<String, Map<String, List<String>>> ();
		IData severityConfig = (IData)ValuesEmulator.get(severityDefinition, SEVERITY_CONFIG);
		if (severityConfig != null) {
			IData[] snips = (IData[])ValuesEmulator.get(severityConfig, "SNIP");
			if (snips != null ) {
				//Map<String, List<String>> errorIDsMap =  new HashMap();
				//List<String> errorIDList = new ArrayList<String>();
				for (int i = 0; i < snips.length; i++) {
					IData snip = snips[i];
					String severity = (String) ValuesEmulator.get(snip, SEVERITY);
					String snipLevel = (String)ValuesEmulator.get(snip, VALIDATION_LEVEL);
					String[] errorIDs = (String[])ValuesEmulator.get(snip, ERROR_IDS);
					Map<String, List<String>> errorIDsMap = ignoredSeverityLevelSNIPMap.containsKey(snipLevel) ?
							ignoredSeverityLevelSNIPMap.get(snipLevel) : new HashMap();
					List<String> errorIDList = errorIDsMap.containsKey(severity) ?
							errorIDsMap.get(severity) : new ArrayList<String>();
					if (errorIDs != null) {
						errorIDList.addAll(Arrays.asList(errorIDs));
					}
					errorIDsMap.put(severity, errorIDList);
					ignoredSeverityLevelSNIPMap.put(snipLevel, errorIDsMap);
					//}
				}
			}
		}		
		return ignoredSeverityLevelSNIPMap;
	}

}
