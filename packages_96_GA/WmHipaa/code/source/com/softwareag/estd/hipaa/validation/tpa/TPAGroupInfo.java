package com.softwareag.estd.hipaa.validation.tpa;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class TPAGroupInfo {
	
	public static final String ACK_997 = "997";
	public static final String ACK_999 = "999";
	public static final String VERSION_NUMBER = "VersionNumber";
	public static final String TRANSACTION = "Transaction";
	
	private IData group = null;
	
	public TPAGroupInfo(IData idata) {
		group = idata;
	}
	
	public String get997() {
		return (String) ValuesEmulator.get(group, ACK_997);
	}
	
	public String get999() {
		return (String) ValuesEmulator.get(group, ACK_999);
	}
	
	public String getVersionNumber() {
		return (String) ValuesEmulator.get(group, VERSION_NUMBER);
	}
	public TPATransactionInfo getTransaction(String transactionID) {
		TPATransactionInfo retVal = null;
		IData[] transactions = (IData[])ValuesEmulator.get(group, TRANSACTION);
		String errMsg = LoggerFactory.getGeneralLogger().getMessage(4001, getVersionNumber(), transactionID);
		
		if(transactions.length == 0) {
			throw new HipaaException(errMsg);
		}
		for (int i = 0; i < transactions.length; i++) {
			IData transaction = transactions[i];
			String versionNumber = (String)ValuesEmulator.get(group, VERSION_NUMBER);
			String transID = (String)ValuesEmulator.get(transaction, TPATransactionInfo.TRANSACTION_ID);
			if (transID.equalsIgnoreCase(transactionID)) {
				retVal = createTPATransactionInfo(transaction, versionNumber);
				break;
			}
		}
		if (retVal == null) {
			throw new HipaaException(errMsg);
		}
		return retVal;
	}
	
	private TPATransactionInfo createTPATransactionInfo(IData transaction, String versionNum) {
		TPATransactionInfo retVal = new TPATransactionInfo();
		retVal.setIData(transaction);
		retVal.setTransactionVersionNumber(versionNum);
		return retVal;
	}
}
