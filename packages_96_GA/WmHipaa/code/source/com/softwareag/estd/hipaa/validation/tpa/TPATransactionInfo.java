package com.softwareag.estd.hipaa.validation.tpa;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.ServerUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.wm.app.b2b.server.Server;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class TPATransactionInfo {
	
	public static final String TRANSACTION_ID = "TransactionID";
	public static final String ACKNOWLEDGEMENT_OPTION = "AcknowledgementOption";
	public static final String SCHEMA_PATH = "schemaPath";
	public static final String ISDOC_PATH = "ISDocPath";
	public static final String SEVERITY_DEFINITION = "SeverityDefinition";
	
	private IData transaction = null;
	private String transactionVersionNumber = null;
	
	private static Map<String, String> defaultISDocPath = new HashMap<String, String>();
	private static Map<String, String> defaultSchemaPath = new HashMap<String, String>();
	
	static {
		defaultISDocPath.put("005010X221A1_835", "HIPAASchema.X12.V5010.HP.X221:T835DT");
		defaultISDocPath.put("005010X220A1_834", "HIPAASchema.X12.V5010.BE.X220:T834DT");
		defaultISDocPath.put("005010X218_820", "HIPAASchema.X12.V5010.RA.X218:T820DT");
		defaultISDocPath.put("005010X279A1_271", "HIPAASchema.X12.V5010.HB.X279:T271DT");
		defaultISDocPath.put("005010X279A1_270", "HIPAASchema.X12.V5010.HS.X279:T270DT");
		defaultISDocPath.put("005010X279_270", "HIPAASchema.X12.V5010.HS.X279:T270DT");
		defaultISDocPath.put("005010X212_277", "HIPAASchema.X12.V5010.HN.X212:T277DT");
		defaultISDocPath.put("005010X212_276", "HIPAASchema.X12.V5010.HR.X212:T276DT");
		defaultISDocPath.put("005010X222A1_837", "HIPAASchema.X12.V5010.HC.X222:T837DT");
		defaultISDocPath.put("005010X223A2_837", "HIPAASchema.X12.V5010.HC.X223:T837DT");
		defaultISDocPath.put("005010X224A2_837", "HIPAASchema.X12.V5010.HC.X224:T837DT");
		
		//TODO: 278 has both request and response in hipaalink module. Confirm how to bundle 
		//and handle this
		defaultISDocPath.put("005010X217_278-Req", "HIPAASchema.X12.V5010.HI.X217.Req:T278ReqDT");
		defaultISDocPath.put("005010X217_278-Res", "HIPAASchema.X12.V5010.HI.X217.Res:T278ResDT");
		
		String schemaPath = "";
		
		if(!ServerUtils.isJunitRunning()) 
		{
			// RGHADPESTBL-3842 : During IS startup we are loading the xsd's but ServerUtils.isServerRunning() returns false,
			// so skipping server running status for populating schemaPath properly.
			File isHome = ServerUtils.getHomeDirectory();
			// WMH-339 : Updated schema path creation to have correct package name "WmHipaa" instead of "WmHIPAA" as linux platform is case sensitive.
			schemaPath = isHome.getAbsolutePath() + File.separator + HIPAAConstants.WM_PACKAGES_DIR + File.separator + HIPAAConstants.WM_HIPAA_PACKAGE + File.separator+ HIPAAConstants.PACKAGE_RESOURCES_DIR + File.separator
					+ HIPAAConstants.SCHEMA_RESOURCES_DIR + File.separator;
		}
		
		defaultSchemaPath.put("005010X221A1_835", schemaPath + "835-W1A1.xsd");
		defaultSchemaPath.put("005010X220A1_834", schemaPath + "834-A1A1.xsd");
		defaultSchemaPath.put("005010X218_820", schemaPath + "820-A1.xsd");
		defaultSchemaPath.put("005010X279A1_271", schemaPath + "271-B1A1.xsd");
		defaultSchemaPath.put("005010X279A1_270", schemaPath + "270-B1A1.xsd");
		defaultSchemaPath.put("005010X279_270", schemaPath + "270-B1A1.xsd");
		defaultSchemaPath.put("005010X212_277", schemaPath + "277-A1.xsd");   
		defaultSchemaPath.put("005010X212_276", schemaPath + "276-A1.xsd");
		
		defaultSchemaPath.put("005010X222A1_837", schemaPath + "837-Q1A1.xsd"); 
		defaultSchemaPath.put("005010X223A2_837", schemaPath + "837-Q3A2.xsd");
		defaultSchemaPath.put("005010X224A2_837", schemaPath + "837-Q2A2.xsd");
		
		//TODO: 278 has both request and response in hipaalink module. Confirm how to bundle 
		//and handle this
		defaultSchemaPath.put("005010X217_278-Req", schemaPath + "278-A1.xsd");
		defaultSchemaPath.put("005010X217_278-Res", schemaPath + "278-A3.xsd");
	}
	
	public TPATransactionInfo() {
	}
	
	
	public void setIData(IData data) {
		transaction = data;
	}
	public void setTransactionVersionNumber(String transVerNum) {
		this.transactionVersionNumber = transVerNum;
	}
	
	public String getTransactionVersionNumber() {
		return this.transactionVersionNumber;
	}
	
	
	public String getSchemaPath() {
		String schemaPath = null;
		if (transaction != null) {
			schemaPath = (String)ValuesEmulator.get(transaction, SCHEMA_PATH);
		}
		
		if (HipaaStringUtils.isBlank(schemaPath )) {
			String key = transactionVersionNumber + "_" + getTransactionID();
			schemaPath  = defaultSchemaPath.get(key);
		}
		
		return schemaPath;
	}

	public String getISDocPath() {
		
		String isDocPath = null;
		String key = null;
		if (transaction != null) {
			isDocPath = (String)ValuesEmulator.get(transaction, ISDOC_PATH);
		}
		if (HipaaStringUtils.isBlank(isDocPath)) {
			key = transactionVersionNumber + "_" + getTransactionID();
			isDocPath = defaultISDocPath.get(key);
		}
		
		if(isDocPath ==null) {
			throw new HipaaException("Not able to find IS document path in TPA as well as default location for key " + key);
		}
		
		return isDocPath;

	}
	
	public String getTransactionID() {
		String transactionID = null;
		if (transaction != null) {
			transactionID = (String)ValuesEmulator.get(transaction, TRANSACTION_ID);
		}
		return transactionID;
	}
	
	public TPAAcknowledgementOptionInfo getAcknowledgementOption () {
		TPAAcknowledgementOptionInfo ackInfo = null;
		if (transaction != null) {
			IData ack = (IData)ValuesEmulator.get(transaction, ACKNOWLEDGEMENT_OPTION);
			if (ack != null) {
				ackInfo = new TPAAcknowledgementOptionInfo(ack);
			}
		}
		return ackInfo;
		
	}
	public TPASeverityDefinitionInfo getSeverityDefinition() {
		
		TPASeverityDefinitionInfo sevDef = null;
		if (transaction != null) {
			IData sev = (IData)ValuesEmulator.get(transaction, SEVERITY_DEFINITION);
			if (sev != null) {
				sevDef = new TPASeverityDefinitionInfo(sev);
			}
		}
		return sevDef;
	}
}
