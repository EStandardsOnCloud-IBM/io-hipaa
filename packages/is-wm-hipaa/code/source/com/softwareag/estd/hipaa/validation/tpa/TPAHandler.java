package com.softwareag.estd.hipaa.validation.tpa;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.UnknownServiceException;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSName;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TPAHandler {

	private static String TPAID = "HIPAA";

	private static String UNKNOWN_PARTNER_ID = "Unknown";

	private static TPAHandler tpaHandlerInstance = null;

	//Cache the TPA IData structure for perfomance enhancement.
	//Any change to the TN TPA requires a reload of the package, because
	//the TPA is picked up from the cache.
	private Map<String, IData> tpaInfoData = new HashMap<String, IData>();

	private TPAHandler() {

	}

	public static TPAHandler getInstance() {
		if (tpaHandlerInstance == null) {
			tpaHandlerInstance = new TPAHandler();
		}
		return tpaHandlerInstance;
	}

	/**
	 * THis method returns the Trading Partner Agreement for the given filter parameters
	 * @param sender  The sender Name
	 * @param receiver The receiver Name
	 * @param controlVersion The control version number for which the TPA needs to be picked up
	 * @param transactionVersion The transaction version number for which the TPA needs to be picked up
	 * @param transaction The transaction number
	 * @return
	 * @throws HipaaApplicationException
	 * @throws Exception
	 */
	public TPAInterchangeInfo getTPAInterchangeInfo(String sender, String receiver, String controlVersion) throws HipaaApplicationException {
		TPAInterchangeInfo tpaInterchangeInfo = null;

		try {
			IData tpa = tpaInfoData.get(constructKey(sender, receiver));

			if (tpa == null) {
				tpa = getTPA(sender, receiver);
				if (tpa != null) {
					tpaInfoData.put(constructKey(sender,receiver), tpa);
				}
			}
			tpaInterchangeInfo = readInterchangeInforFromTPA(controlVersion, tpa);

		} catch(UnknownServiceException ex) {
			tpaInterchangeInfo = getDefaultInterchangeInfo(controlVersion);
		} catch (Exception e) {
			throw new HipaaApplicationException(HIPAAUtils.getStackTraceMessage(e));
		}
		return tpaInterchangeInfo;

	}

	public TPAGroupInfo getTPAGroupInfo(String sender, String receiver, String controlVersion, String groupVersion) throws HipaaApplicationException {
		TPAInterchangeInfo interchangeInfo = getTPAInterchangeInfo(sender, receiver, controlVersion);
		return interchangeInfo.getGroup(groupVersion);
	}


	public TPATransactionInfo getTPATransactionInfo(String sender, String receiver, String controlVersion,
													String groupVersion, String transactionID) throws HipaaApplicationException {
		TPAGroupInfo tpaGroupInfo = getTPAGroupInfo(sender, receiver, controlVersion, groupVersion);
		return tpaGroupInfo.getTransaction(transactionID);
	}

	private TPAInterchangeInfo getDefaultInterchangeInfo(String controlVersion) {
		IData rootTPA = constructDefaultTPA();
		return readInterchangeInforFromTPA(controlVersion, rootTPA);
	}



	private IData getTPA(String sender, String receiver) throws Exception {
		String serviceName = "wm.tn.tpa:getTPA";
		if(sender == null || sender.isEmpty()){
			sender = "Unknown";
		}
		if(receiver == null || receiver.isEmpty()){
			receiver = "Unknown";
		}
		IData idata = IDataFactory.create();
		ValuesEmulator.put(idata, "senderID", sender);
		ValuesEmulator.put(idata, "receiverID", receiver);
		ValuesEmulator.put(idata, "agreementID", TPAID);
		Service.doInvoke(NSName.create(serviceName), idata);
		IData tpa = (IData)ValuesEmulator.get(idata, "tpa");
		String tpaState = tpa != null ? ValuesEmulator.getString(tpa, "status") : null;
		// Accepting TPA having 'proposed' or 'agreed' status.
		if (tpaState == null || "disabled".equalsIgnoreCase(tpaState)) {
			String errMsg = LoggerFactory.getGeneralLogger().getMessage(2017, sender, receiver);
			LoggerFactory.getGeneralLogger().logDebug(errMsg);
			ValuesEmulator.put(idata, "senderID", "Unknown");
			ValuesEmulator.put(idata, "receiverID", "Unknown");
			Service.doInvoke(NSName.create(serviceName), idata);
			tpa = (IData)ValuesEmulator.get(idata, "tpa");
			tpaState = tpa != null ? ValuesEmulator.getString(tpa, "status") : null;
			// Accepting TPA having 'proposed' or 'agreed' status.
			if ((HipaaStringUtils.isEmpty(tpaState) || "disabled".equalsIgnoreCase(tpaState)))
			{
				errMsg = LoggerFactory.getGeneralLogger().getMessage(2016);
				LoggerFactory.getGeneralLogger().logDebug(errMsg);
				throw new HipaaException(errMsg);
			}
		}
		return tpa;
	}

	public TPAInterchangeInfo readInterchangeInforFromTPA(String controlVersion, IData tpa) {
		IData tpaData = (IData) ValuesEmulator.get(tpa, "tpaData");
		IData[] interchanges = (IData[]) ValuesEmulator.get(tpaData, "Interchange");
		TPAInterchangeInfo interchange = null;
		for (int j = 0; j < interchanges.length; j++) {
			interchange = new TPAInterchangeInfo(interchanges[j]);

			String controlVer = interchange.getControlVersion();
			if (controlVersion != null && controlVersion.equalsIgnoreCase(controlVer)) {
				break;
			}
		}
		if (interchange == null) {
			String errMsg = LoggerFactory.getGeneralLogger().getMessage(4002, controlVersion);
			throw new HipaaException(errMsg);
		}
		return interchange;

	}

	private static  IData constructDefaultTPA() {
		IData tpa = IDataFactory.create();

		IData tpaData = IDataFactory.create();
		ValuesEmulator.put(tpa, "tpaData", tpaData);
		ValuesEmulator.put(tpa, "senderId", "Unknown");
		ValuesEmulator.put(tpa, "ReceiverId", "Unknown");
		ValuesEmulator.put(tpa, "AgreementID", "HIPAA");

		IData[] interchange = getInterchangeTPA();
		ValuesEmulator.put(tpaData, "Interchange", interchange);
		return tpa;

	}

	private static IData[] getInterchangeTPA() {
		IData[] interchanges = new IData[1];
		IData interchange =		IDataFactory.create();

		ValuesEmulator.put(interchange, "ControlVersion", "00501");
		ValuesEmulator.put(interchange, "SenderID", "Unknown");
		ValuesEmulator.put(interchange, "ReceiverID", "Unknown");
		ValuesEmulator.put(interchange, "TA1", "always");

		IData[] groups = getGroupsTPA();

		ValuesEmulator.put(interchange, "Group", groups);
		interchanges[0] = interchange;
		return interchanges;

	}

	private static IData[] getGroupsTPA() {
		IData[] groups = new IData[11];


		IData group = createGroup("005010X212");
		IData[] transactions = new IData[2];
		transactions[0] = getTransactionTPA("276");
		transactions[1] = getTransactionTPA("277");
		ValuesEmulator.put(group, "Transaction", transactions);
		groups[0] = group;

		IData group2 = createGroup("005010X217");
		IData[] grp2transactions = new IData[2];
		grp2transactions[0] = getTransactionTPA("278-Req");
		grp2transactions[1] = getTransactionTPA("278-Res");
		ValuesEmulator.put(group2, "Transaction", grp2transactions);
		groups[1] = group2;

		IData group3 = createGroup("005010X218");
		IData[] grp3transactions = new IData[1];
		grp3transactions[0] = getTransactionTPA("820");
		ValuesEmulator.put(group3, "Transaction", grp3transactions);
		groups[2] = group3;

		IData group4 = createGroup("005010X220A1");
		IData[] grp4transactions = new IData[1];
		grp4transactions[0] = getTransactionTPA("834");
		ValuesEmulator.put(group4, "Transaction", grp4transactions);
		groups[3] = group4;

		IData group5 = createGroup("005010X221A1");
		IData[] grp5transactions = new IData[1];
		grp5transactions[0] = getTransactionTPA("835");
		ValuesEmulator.put(group5, "Transaction", grp5transactions);
		groups[4] = group5;

		IData group6 = createGroup("005010X222A1");
		IData[] grp6transactions = new IData[1];
		grp6transactions[0] = getTransactionTPA("837");
		ValuesEmulator.put(group6, "Transaction", grp6transactions);
		groups[5] = group6;

		IData group7 = createGroup("005010X279A1");
		IData[] grp7transactions = new IData[2];
		grp7transactions[0] = getTransactionTPA("270");
		grp7transactions[1] = getTransactionTPA("271");
		ValuesEmulator.put(group7, "Transaction", grp7transactions);
		groups[6] = group7;

		IData group8 = createGroup("005010X223A2");
		IData[] grp8transactions = new IData[1];
		grp8transactions[0] = getTransactionTPA("837");
		ValuesEmulator.put(group8, "Transaction", grp8transactions);
		groups[7] = group8;

		IData group9 = createGroup("005010X224A2");
		IData[] grp9transactions = new IData[1];
		grp9transactions[0] = getTransactionTPA("837");
		ValuesEmulator.put(group9, "Transaction", grp9transactions);
		groups[8] = group9;

		IData group10 = createGroup("005010X279");
		IData[] grp10transactions = new IData[1];
		grp10transactions[0] = getTransactionTPA("270");
		ValuesEmulator.put(group10, "Transaction", grp10transactions);
		groups[9] = group10;

		return groups;
	}

	private static IData createGroup(String grpVersionNumber) {
		IData group = IDataFactory.create();
		ValuesEmulator.put(group, "VersionNumber", grpVersionNumber);
		ValuesEmulator.put(group, "997", "always");
		ValuesEmulator.put(group, "999", "always");
		return group;

	}
	private static IData getTransactionTPA(String transactionID) {
		IData transaction = IDataFactory.create();
		ValuesEmulator.put(transaction, "TransactionID", transactionID);
		IData ackOption = createAckOption();
		ValuesEmulator.put(transaction, "AcknowledgementOption", ackOption);
		ValuesEmulator.put(transaction, "schemaPath", null);
		ValuesEmulator.put(transaction, "ISDocPath", null);

		IData severityDef = getSeverityDef(transactionID);
		ValuesEmulator.put(transaction, "SeverityDefinition", severityDef);


		return transaction;
	}

	private static IData createAckOption() {
		IData ackOption = IDataFactory.create();
		ValuesEmulator.put(ackOption, "277A", "always");
		return ackOption;
	}

	private static IData getSeverityDef(String transaction) {
		IData severityDef = IDataFactory.create();
		IData severityConfig = IDataFactory.create();

		IData[] snips = null;

		//snips = getSNIPS();
		if (transaction != null && "276".equals(transaction)) {
			snips = getSNIPS();
		}
		ValuesEmulator.put(severityConfig, "SNIP", snips);
		ValuesEmulator.put(severityDef, "SeverityConfig", severityConfig);
		return severityDef;
	}

	private static IData[] getSNIPS() {
		IData[] snips = new IData[1];
		IData snip = IDataFactory.create();
		ValuesEmulator.put(snip, "ValidationLevel", "2");
		ValuesEmulator.put(snip, "Severity", "Warning");
		ValuesEmulator.put(snip, "CustomErrorMessage", "TestCustomMessage");

		String[] errorIDs = new String[1];
		errorIDs[0] = new String(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT);
		ValuesEmulator.put(snip, "ErrorIDs", errorIDs);
		snips[0] = snip;
		return snips;
	}

/*	private static IData[] getSNIPS() {
		IData[] snips = new IData[2];
		IData snip = IDataFactory.create();
		ValuesEmulator.put(snip, "ValidationLevel", "2");
		ValuesEmulator.put(snip, "Severity", "Warning");
		ValuesEmulator.put(snip, "CustomErrorMessage", "TestCustomMessage");

		String[] errorIDs = new String[1];
		errorIDs[0] = new String(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT);
		ValuesEmulator.put(snip, "ErrorIDs", errorIDs);
		snips[0] = snip;

		IData snip1 = IDataFactory.create();
		ValuesEmulator.put(snip1, "ValidationLevel", "5");
		ValuesEmulator.put(snip1, "Severity", "Ignore");
		ValuesEmulator.put(snip1, "CustomErrorMessage", "TestCustomMessage");

		errorIDs = new String[1];
		errorIDs[0] = new String(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT);
		ValuesEmulator.put(snip1, "ErrorIDs", errorIDs);
		snips[1] = snip1;
		return snips;
	}*/

	private String constructKey(String sender, String receiver) {
		return sender + "_" + receiver + "_" + TPAID;
	}

	public static void main(String[] args) throws HipaaApplicationException {
		IData tpa;
		try {
			tpa = new TPAHandler().getTPA("s", "r");
		} catch (Exception e) {
			throw new HipaaApplicationException(e);
		}
		LoggerFactory.getCodeSourceLogger().logDebug(tpa.toString());

	}

	// WMH-292: Changes done to TPA require IS restart, during reload class doesn't reloads as HIPAA jar is present
	// in static folder. To resolve this, during startup reloading the TPA which are already cached.
	public void reloadTPACache() {

		Set<String> cacheTPAKeys = tpaInfoData.keySet();
		LoggerFactory.getGeneralLogger().logDebug("Refreshing tpa cache, existing tpa in cache: " + cacheTPAKeys);
		for (String cachedTPAKey : cacheTPAKeys) {

			String keyComp[] = cachedTPAKey.split("_");
			String sender = keyComp[0];
			String receiver = keyComp[1];

			IData newTPA = null;
			try {
				newTPA = getTPA(sender, receiver);
				if (newTPA != null) {
					tpaInfoData.put(cachedTPAKey, newTPA);
				} else {
					LoggerFactory.getGeneralLogger().logDebug("Removing cache entry for TPA key " + cachedTPAKey);
					tpaInfoData.remove(cachedTPAKey);
				}

			} catch (HipaaException e) {
				LoggerFactory.getGeneralLogger().logDebug("Removing cache entry for TPA key " + cachedTPAKey);
				tpaInfoData.remove(cachedTPAKey);
				LoggerFactory.getGeneralLogger().logDebug(HIPAAUtils.getStackTraceMessage(e));
			} catch (Exception e) {
				LoggerFactory.getGeneralLogger().logDebug(HIPAAUtils.getStackTraceMessage(e));
			}
		}
	}
}
