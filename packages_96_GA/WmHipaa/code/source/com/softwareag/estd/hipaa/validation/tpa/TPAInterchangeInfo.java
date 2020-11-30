package com.softwareag.estd.hipaa.validation.tpa;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;


public class TPAInterchangeInfo {
	//Constatns for the Interchange related fields.
	//These names are same as defined in HipaaParameters ISDoc structure
	public static final String CONTROL_VERSION = "ControlVersion";
	public static final String SENDER_ID = "SenderID";
	public static final String RECEIVER_ID = "ReceiverID";
	public static final String TA1 = "TA1";
	public static final String SENDER_QUALIFIER = "SenderQualifier";
	public static final String RECEIVER_QUALIFIER = "ReceiverQualifier";
	public static final String GROUP = "Group";
	public static final String CORE_PARAMETERS = "CoreParameters";
	
	IData interchange = null;

	public TPAInterchangeInfo(IData idata) {
		interchange = idata;
	}
	
	public String getControlVersion() {
		return (String) ValuesEmulator.get(interchange, CONTROL_VERSION);

	}
	
	public String getSenderID() {
		return (String) ValuesEmulator.get(interchange, SENDER_ID);

	}
	
	public String getReceiverID() {
		return (String) ValuesEmulator.get(interchange, RECEIVER_ID);
	}
	
	public String getTA1() {
		return (String)ValuesEmulator.get(interchange, TA1);
	}
	
	public String getSenderQualifier() {
		return (String) ValuesEmulator.get(interchange, SENDER_QUALIFIER);
	}
	
	public String getReceiverQualifier() {
		return (String) ValuesEmulator.get(interchange, RECEIVER_QUALIFIER);
	}
	
	public TPAGroupInfo getGroup(String versionNumber) {
		TPAGroupInfo retVal = null;
		IData[] groups = (IData[])ValuesEmulator.get(interchange, GROUP);
		String errMsg = LoggerFactory.getGeneralLogger().getMessage(4000, getControlVersion(), versionNumber);
		if(groups == null) {
			throw new HipaaException(errMsg);
		}
		for (int i = 0; i < groups.length; i++) {
			IData group = groups[i];
			if (group == null){
				throw new HipaaException(errMsg);
			}
			String verNum = (String)ValuesEmulator.get(group, TPAGroupInfo.VERSION_NUMBER);
			if (versionNumber.equalsIgnoreCase(verNum)) {
				retVal = new TPAGroupInfo(group);
				break;
			}
		}
		if (retVal == null) {
			throw new HipaaException(errMsg);
		}
		return retVal;
	}
	
	public TPACoreParameters getCoreParameters()
	{
		return new TPACoreParameters((IData) ValuesEmulator.get(interchange, CORE_PARAMETERS));
	}

}
