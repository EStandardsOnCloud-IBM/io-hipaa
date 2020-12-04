package com.softwareag.estd.hipaa.validation;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.softwareag.estd.hipaa.validation.tpa.TPAInterchangeInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestSeverityTPAConfiguration  extends HIPAABaseTest {
	
	
	public void testSeverityConfiguration1() {
		IData tpa = getRootTPA();
		//TPATransactionInfo tpaTransaction = TPAHandler.getInstance().constructTPATransaction("00501", "005010X212", "276", tpa);
		//TPATransactionInfo tpaTransaction = TPAHandler.getInstance().constructTPATransaction("00501", "005010X212", "276", tpa);
		//TPAInterchangeInfo tpaInterchange = TPAHandler.getInstance().readInterchangeInforFromTPA("00501", tpa);
		TPAInterchangeInfo tpaInterchange = null;
		TPATransactionInfo tpaTransaction = null;
		try {
			tpaInterchange = TPAHandler.getInstance().getTPAInterchangeInfo("Unknown", "Unknown", "00501");
			tpaTransaction = tpaInterchange.getGroup("005010X212").getTransaction("276");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "RD8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HIPAATransactionValidationInfo transactionValidationInfo = new HIPAATransactionValidationInfo();
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation276, tpaTransaction, transactionValidationInfo, null);
		processor.validate(new LinkedHashMap());
		transactionValidationInfo.prepareReport();
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = transactionValidationInfo.getSegmentInfoList().get(0);
		List<HIPAADataElementValidationInfo> dataElementInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
		assertEquals(1, dataElementInfoList.size());
		Set<HipaaError> errors = dataElementInfoList.get(0).getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("2", error.getSnipLevel());
		assertEquals("Warning", error.getSeverity());
		assertEquals("TestCustomMessage", error.getCustomMessage());
	}
	
	public static  IData getRootTPA() {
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
	
	public static IData[] getInterchangeTPA() {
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
	
	public static IData[] getGroupsTPA() {
		IData[] groups = new IData[1];
		IData group = IDataFactory.create();
		ValuesEmulator.put(group, "VersionNumber", "005010X212");
		ValuesEmulator.put(group, "SenderID", "Unknown");
		
		
		IData[] transactions = getTransactionsTPA();
		ValuesEmulator.put(group, "Transaction", transactions);
		
		groups[0] = group;
		return groups;
	}
	
	public static IData[] getTransactionsTPA() {
		IData[] transactions = new IData[1];
		IData transaction = IDataFactory.create();
		ValuesEmulator.put(transaction, "TransactionID", "276");
		ValuesEmulator.put(transaction, "TransactionID", "276");
		
		IData severityDef = getSeverityDef();
		ValuesEmulator.put(transaction, "SeverityDefinition", severityDef);
		
		transactions[0] = transaction;
		return transactions;
	}
	
	public static IData getSeverityDef() {
		IData severityDef = IDataFactory.create();
		IData severityConfig = IDataFactory.create();
		
		IData[] snip = getSNIPS();
		ValuesEmulator.put(severityConfig, "SNIP", snip);
		ValuesEmulator.put(severityDef, "SeverityConfig", severityConfig);
		return severityDef;
	}
	
	public static IData[] getSNIPS() {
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
	
}
