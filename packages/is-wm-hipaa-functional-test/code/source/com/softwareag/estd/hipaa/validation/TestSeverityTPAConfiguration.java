package com.softwareag.estd.hipaa.validation;

import java.util.HashSet;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

import junit.framework.TestCase;

public class TestSeverityTPAConfiguration  extends TestCase {
	
	String schemaLocation = "276-A1.xsd";
	
	public void testSeverityConfiguration1() {
		IData tpa = getRootTPA();
		TPATransactionInfo tpaTransaction = TPAHandler.getInstance().constructTPATransaction("5010", "005010X212", "276", tpa);
		
		
		IData hipaaData = IDataFactory.create();
		IData NM1_Segment = IDataFactory.create();
		ValuesEmulator.put(NM1_Segment, "DTP02__DateTimePeriodFormatQualifier", "RD8");
		ValuesEmulator.put(NM1_Segment, "DTP03__ClaimServicePeriod", "20040209");
		ValuesEmulator.put(hipaaData, "DTP_ClaimServiceDate_2200E", NM1_Segment);
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation, tpaTransaction);
		processor.validate();
		HashSet<HipaaError> errors = processor.getErrors();
		assertEquals(1, errors.size());
		HipaaError error = errors.iterator().next();
		System.out.println(error.getCustomMessage());
		System.out.println(error.getSeverity());
		assertEquals(HIPAAErrorCodes.ERROR_HIPAA_DATEFORMAT, error.getErrorCode());
		assertEquals("Warning", error.getSeverity());
		assertEquals("TestCustomMessage", error.getCustomMessage());
	}
	
	private IData getRootTPA() {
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
	
	private IData[] getInterchangeTPA() {
		IData[] interchanges = new IData[1];
		IData interchange =		IDataFactory.create();
		
		ValuesEmulator.put(interchange, "ControlVersion", "5010");
		ValuesEmulator.put(interchange, "SenderID", "Unknown");
		ValuesEmulator.put(interchange, "ReceiverID", "Unknown");
		ValuesEmulator.put(interchange, "TA1", "always");
		
		IData[] groups = getGroupsTPA();
		
		ValuesEmulator.put(interchange, "Group", groups);
		interchanges[0] = interchange;
		return interchanges;
		
	}
	
	private IData[] getGroupsTPA() {
		IData[] groups = new IData[1];
		IData group = IDataFactory.create();
		ValuesEmulator.put(group, "VersionNumber", "005010X212");
		ValuesEmulator.put(group, "SenderID", "Unknown");
		
		
		IData[] transactions = getTransactionsTPA();
		ValuesEmulator.put(group, "Transaction", transactions);
		
		groups[0] = group;
		return groups;
	}
	
	private IData[] getTransactionsTPA() {
		IData[] transactions = new IData[1];
		IData transaction = IDataFactory.create();
		ValuesEmulator.put(transaction, "TransactionID", "276");
		ValuesEmulator.put(transaction, "TransactionID", "276");
		
		IData severityDef = getSeverityDef();
		ValuesEmulator.put(transaction, "SeverityDefinition", severityDef);
		
		transactions[0] = transaction;
		return transactions;
	}
	
	private IData getSeverityDef() {
		IData severityDef = IDataFactory.create();
		IData severityConfig = IDataFactory.create();
		
		IData[] snip = getSNIPS();
		ValuesEmulator.put(severityConfig, "SNIP", snip);
		ValuesEmulator.put(severityDef, "SeverityConfig", severityConfig);
		return severityDef;
	}
	
	private IData[] getSNIPS() {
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
