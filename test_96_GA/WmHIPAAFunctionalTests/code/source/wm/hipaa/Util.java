package wm.hipaa;

import java.io.IOException;

import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
//-----( IS Java Code Template v1.2
import com.wm.app.b2b.client.Context;
import com.wm.app.b2b.client.ServiceException;
import com.wm.app.b2b.server.Service;
import com.wm.app.tn.doc.BizDocContentPart;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.app.tn.profile.Constants;
import com.wm.app.tn.profile.Corporation;
import com.wm.app.tn.profile.Destination;
import com.wm.app.tn.profile.ID;
import com.wm.app.tn.profile.Profile;
import com.wm.app.tn.route.RoutingRule;
import com.wm.app.tn.util.TNFixedDataCursor;
import com.wm.data.BasicIDataCodable;
import com.wm.data.DataException;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.IDataSharedCursor;
import com.wm.data.ISMemDataImpl;
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSName;
import com.wm.util.coder.IDataCodable;

//--- <<IS-START-IMPORTS>> ---
//--- <<IS-END-IMPORTS>> ---
public final class  Util {
	
	// ---( internal utility methods )---

	final static Util _instance = new Util();
	private static String DEFAULT_HOST = "localhost:5555";

	static Util _newInstance() { return new Util(); }

	static Util _cast(Object o) { return (Util)o; }

	// ---( server methods )---

	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void createRuleIfAbsent(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(createRuleIfAbsent)>> ---
		// @sigtype java 3.5
		// [i] field:0:required server
		// [i] field:0:required TypeID
		// [i] field:0:required ruleName
		// [i] field:0:required ruleDesc
		// [i] field:0:required serviceName
		// [o] field:0:required result
		String server = ValuesEmulator.getString(pipeline, "server");
		String TypeId = ValuesEmulator.getString(pipeline, "TypeID");
		String ruleDesc = ValuesEmulator.getString(pipeline, "ruleDesc");
		String serviceName = ValuesEmulator.getString(pipeline, "serviceName");
		
		String result = null;
		try {
			
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			
			IData out = context.invoke("wm.tn.route", "containsRuleName", pipeline);
			
			result = "" + ValuesEmulator.get(out, "result");
			if (result.equals("false")) {
				IData idata = IDataFactory.create();
				ValuesEmulator.put(idata, "name", ValuesEmulator.getString(pipeline, "ruleName"));
				ValuesEmulator.put(idata, "description", ruleDesc);
				ValuesEmulator.put(idata, "disabled",  "false");
				ValuesEmulator.put(idata, "docTypeId", new String[] {TypeId});
				ValuesEmulator.put(idata, "serviceName", serviceName);
				ValuesEmulator.put(idata, "serviceType", "sync");
				ValuesEmulator.put(idata, "senderId", new String[] { "Any" });
				ValuesEmulator.put(idata, "receiverId", new String[] { "Any" });
				ValuesEmulator.put(idata, "hasErrors", "don't care");
				out = context.invoke("wm.tn.route", "create", idata);
		
				final Object rule = ValuesEmulator.get(out, "rule");
				System.out.println("rule : " + rule );
				if (rule != null) {
					final IData addRuleData = IDataFactory.create();
					out = context.invoke("wm.tn.route", "getLastChangeID", out);
		
					ValuesEmulator.put(addRuleData, "rule", rule);
					out = context.invoke("wm.tn.route", "add", out);
				}
				
			}
			
			ValuesEmulator.put(pipeline, "result", result);
		
			context.disconnect();
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---  
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void deleteTransactions(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(deleteTransactions)>> ---
		// @sigtype java 3.5
		// [i] field:0:required server
		// [o] field:0:required deleteCount
		String server = ValuesEmulator.getString(pipeline, "server");
		ValuesEmulator.put(pipeline, "deleteAfterDays", ".0001");
		
		try {
			
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			IData out = context.invoke("wm.tn.archive", "archive", pipeline);
			ValuesEmulator.put(pipeline, "deleteCount", ValuesEmulator.get(out, "deleteCount"));
		
			context.disconnect();
		} catch (com.wm.app.b2b.client.ServiceException e) {
		
			throw new ServiceException(e);
		}
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void extractContent(IData pipeline) throws ServiceException {
		// --- <<IS-START(extractContent)>> ---
		// @sigtype java 3.5
		// [i] field:0:required segment
		// [i] field:0:required content
		// [o] field:0:required output
		String segment = (String) ValuesEmulator.get(pipeline, "segment");
		String content = (String) ValuesEmulator.get(pipeline, "content");
		String output = "";
		if (segment.equals("TA1") && content.contains("TA1")) {
			output = content.substring(content.indexOf("TA1"), content.indexOf("IEA"));
		} else if (segment.equals("ST") && content.contains("ST")) {
			output = content.substring(content.indexOf("ST"), content.indexOf("GE"));
		}
		ValuesEmulator.put(pipeline, "output", output.trim());
		
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void hipaaDummyProcessingRuleService(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(hipaaDummyProcessingRuleService)>> ---
		// @sigtype java 3.5
		// [i] field:0:required bizdoc
		BizDocEnvelope bizdoc = (BizDocEnvelope) ValuesEmulator.get(pipeline, "bizdoc");
		
		String docId = "InternalID=";
		try {
			if (bizdoc != null) {
				IData input = IDataFactory.create();
				ValuesEmulator.put(input, "docId", bizdoc.getInternalId());
				ValuesEmulator.put(input, "comments", "Execute hipaaDummyProcessingRuleService Successfully.");
				Service.doInvoke("wm.tn.doc", "updateComments", input);
			}
		} catch (Exception e) {
			throw new ServiceException(e);
		}	
		
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void queryBizdocContent(IData pipeline)
			throws ServiceException {
		
		// --- <<IS-START(queryBizdocContent)>> ---
		// @sigtype java 3.5
		// [i] field:0:required server
		// [i] field:0:required partName
		// [i] field:0:required internalId
		// [o] field:0:required content
		String server = ValuesEmulator.getString(pipeline, "server");
		ValuesEmulator.put(pipeline, "getContent", "true");
		
		try {
			
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			IData out = context.invoke("wm.tn.doc", "viewAs", pipeline);
			BizDocEnvelope bizdoc = (BizDocEnvelope) ValuesEmulator.get(out, "bizdoc");
			if (bizdoc != null) {
				/*ValuesEmulator.put(out, "partName", ValuesEmulator.get(pipeline, "partName"));
				out = context.invoke("wm.tn.doc", "getContentPart", out);
				System.out.println("Pipeline " + out);
				byte[] bytes = (byte[]) ValuesEmulator.get((IData) ValuesEmulator.get(out, "contentPart"), "Bytes");*/
				BizDocContentPart bytes = bizdoc.getContentPart(ValuesEmulator.getString(pipeline, "partName"));
				try {
					ValuesEmulator.put(out, "bytes", bytes.getContent());
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				out = context.invoke("pub.string", "bytesToString", out);
				ValuesEmulator.put(pipeline, "content", ValuesEmulator.get(out, "string"));
			}
			context.disconnect();
		} catch (com.wm.app.b2b.client.ServiceException e) {	
			throw new ServiceException(e);
		}
		
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void queryTransaction(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(queryTransaction)>> ---
		// @sigtype java 3.5
		// [i] field:0:required server
		// [i] field:0:required query
		// [i] field:0:optional maxRowCount
		// [o] field:0:required resultCount
		// [o] record:1:required results
		String server = ValuesEmulator.getString(pipeline, "server");
		ValuesEmulator.put(pipeline, "disablePaging", "true");
		String defaultRowCount = "2";
		
		try {
			if (ValuesEmulator.getString(pipeline, "maxRowCount") == null) {
				ValuesEmulator.put(pipeline, "maxRowCount", defaultRowCount);
			}
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			System.out.println("Executing service wm.tn.query:documentQuery on server " + server);
			IData out = context.invoke("wm.tn.query", "documentQuery", pipeline);
			ValuesEmulator.put(pipeline, "resultCount", ValuesEmulator.getString(out, "resultCount"));
			ValuesEmulator.put(pipeline, "results", ValuesEmulator.get(out, "results"));
			ValuesEmulator.remove(pipeline, "disablePaging");
		
			context.disconnect();
		} catch (com.wm.app.b2b.client.ServiceException e) {
		
			throw new ServiceException(e);
		
		}
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void recognizeTNDoc(IData pipeline) throws ServiceException {
		// --- <<IS-START(recognizeTNDoc)>> ---
		// @sigtype java 3.5
		// [i] field:0:required server
		// [o] field:0:required TypeID
		// [o] field:0:required TypeName
		String server = ValuesEmulator.getString(pipeline, "server");
		
		try {
			
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			IData out = context.invoke("wm.tn.doc", "recognize", pipeline);
			
			BizDocEnvelope bizdoc = (BizDocEnvelope) ValuesEmulator.get(out, "bizdoc");
			if (bizdoc != null) {
				IDataCodable doctypeIdata = (IDataCodable) bizdoc.get("DocType");
				if (doctypeIdata != null) {
					IData idata = doctypeIdata.getIData();
					String TypeID = ValuesEmulator.getString(idata, "TypeID");
					String TypeName = ValuesEmulator.getString(idata, "TypeName");
					ValuesEmulator.put(pipeline, "TypeID", TypeID);
					ValuesEmulator.put(pipeline, "TypeName", TypeName);
				}
			}
			context.disconnect();
		} catch (com.wm.app.b2b.client.ServiceException e) {
		
			throw new ServiceException(e);
		}
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void validateBizdocContent(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(validateBizdocContent)>> ---
		// @sigtype java 3.5
		// [i] field:0:required expectedContent
		// [i] field:0:required actualContent
		// [o] field:0:required status
		String status = "FAIL";
		String expectedContent = (String) ValuesEmulator.get(pipeline, "expectedContent");
		String actualContent = (String) ValuesEmulator.get(pipeline, "actualContent");
		expectedContent = expectedContent.replaceAll("[\r\n]", "");
		actualContent = actualContent.replaceAll("[\r\n]", "");
		if (expectedContent != null && actualContent != null && expectedContent.equals(actualContent)) {
			status =  "PASS";
		}
		ValuesEmulator.put(pipeline, "status", status);
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void validateDocType(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(validateDocType)>> ---
		// @sigtype java 3.5
		// [i] field:0:required requestType
		// [i] field:0:required responseType
		// [i] record:1:required results
		// [o] field:0:required isDocTypeRecognized
		boolean isValid = true;
		String requestType = (String) ValuesEmulator.get(pipeline, "requestType");
		String responseType = (String) ValuesEmulator.get(pipeline, "responseType");
		IData[] data = (IData[]) ValuesEmulator.get(pipeline, "results");
		if (data != null && data.length == 2) {
			
			String actualResponseDocType = (String) ValuesEmulator.get(data[0], "TypeName");
			String actualRequestDocType = (String) ValuesEmulator.get(data[1], "TypeName");
			if (!requestType.equals(actualRequestDocType) || !responseType.equals(actualResponseDocType)) {
				isValid = false;
			}
		}
		
		ValuesEmulator.put(pipeline, "isDocTypeRecognized", isValid);
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void validateDummyProcessingRuleExecution(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(validateDummyProcessingRuleExecution)>> ---
		// @sigtype java 3.5
		// [i] field:0:required docName
		// [i] field:0:required expectedComment
		// [i] record:1:required results
		// [o] field:0:required status
		String docName = (String) ValuesEmulator.get(pipeline, "docName");
		String expectedComment = (String) ValuesEmulator.get(pipeline, "expectedComment");
		String status = "FAIL";
		IData[] datas = (IData[]) ValuesEmulator.get(pipeline, "results");
		for (IData data : datas) {
			if (((String) ValuesEmulator.get(data, "TypeName")).equals(docName)) {
				String actualComment = (String) ValuesEmulator.get(data, "Comments");
				if (actualComment != null ? expectedComment != null ? actualComment.equals(expectedComment) : false : false) {
					status = "PASS";
				}
				break;
			}
		}
		
		ValuesEmulator.put(pipeline, "status", status);
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void validateTransaction(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(validateTransaction)>> ---
		// @sigtype java 3.5
		// [i] field:0:required requestType
		// [i] field:0:required responseType
		// [i] field:0:required requestUserStatus
		// [i] field:0:required responseUserStatus
		// [i] record:1:required results
		// [o] field:0:required status
		// [o] field:0:required requestDocId
		// [o] field:0:required responseDocId
		String result = "PASS";
		String requestType = (String) ValuesEmulator.get(pipeline, "requestType");
		String responseType = (String) ValuesEmulator.get(pipeline, "responseType");
		String requestUserStatus = (String) ValuesEmulator.get(pipeline, "requestUserStatus");
		String responseUserStatus = (String) ValuesEmulator.get(pipeline, "responseUserStatus");
		IData[] data = (IData[]) ValuesEmulator.get(pipeline, "results");
		if (data != null && data.length == 2) {
			
			String actualResponseDocType = (String) ValuesEmulator.get(data[0], "TypeName");
			String actualRequestDocType = (String) ValuesEmulator.get(data[1], "TypeName");
			String actualResponseUserStatus = (String) ValuesEmulator.get(data[0], "UserStatus");
			String actualRequestUserStatus = (String) ValuesEmulator.get(data[1], "UserStatus");
			System.out.println("requestType " + requestType + " responseType " + responseType + " requestUserStatus " + requestUserStatus + " responseUserStatus " + responseUserStatus);
			System.out.println("actualRequestDocType " + actualRequestDocType + " actualResponseDocType " + actualResponseDocType + " actualRequestUserStatus " + actualRequestUserStatus + " actualResponseUserStatus " + actualResponseUserStatus);
			if (!requestType.equals(actualRequestDocType) || !responseType.equals(actualResponseDocType)
			 || !actualRequestUserStatus.equals(requestUserStatus) || !actualResponseUserStatus.equals(responseUserStatus)) {
				result = "FAIL";
			}
		}
		
		ValuesEmulator.put(pipeline, "status", result);
		ValuesEmulator.put(pipeline, "requestDocId", (String) ValuesEmulator.get(data[1], "DocID"));
		ValuesEmulator.put(pipeline, "responseDocId", (String) ValuesEmulator.get(data[0], "DocID"));
		
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void validateReceivedDocInTN(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(validateReceivedDocInTN)>> ---
		// @sigtype java 3.5
		// [i] field:1:required docTypeList
		// [i] record:1:required results
		// [o] field:0:required status
		String status = "PASS";
		try {
			String[] expectedDocList = (String []) ValuesEmulator.get(pipeline, "docTypeList");
			IData[] actualDocList = (IData[]) ValuesEmulator.get(pipeline, "results");
			
			if (expectedDocList == null || actualDocList == null || expectedDocList.length != (actualDocList.length)) {
				status = "FAIL";
			} else {
				for (int i = 0; i < expectedDocList.length; i++) {
					String expectedDocName = expectedDocList[i];
					String actualDocName = (String) ValuesEmulator.get(actualDocList[i], "TypeName");
					if (expectedDocName == null || actualDocName == null || !expectedDocName.equals(actualDocName)) {
						status = "FAIL";
						break;
					}
				}
			}
			
			ValuesEmulator.put(pipeline, "status", status);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void createPartnerProfile(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(createPartnerProfile)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required server
		// [i] field:0:required companyName
		// [i] field:0:required dunsNumber
		// [i] field:0:required serviceLocation {host:port:servicepath}
		// [i] field:0:required hostProfile {"false","true"}
		// [o] field:0:required partnerID
		String server = ValuesEmulator.getString(pipeline, "server");
		String companyName = ValuesEmulator.getString(pipeline, "companyName");
		String dunsNumber = ValuesEmulator.getString(pipeline, "dunsNumber");
		String hostProfile = ValuesEmulator.getString(pipeline, "hostProfile");
		String serviceLocation = ValuesEmulator.getString(pipeline, "serviceLocation");
		try {
			boolean enterprise = false;
			if (hostProfile != null && !hostProfile.isEmpty()) {
				enterprise = Boolean.parseBoolean(hostProfile);
			}

			if (companyName == null || dunsNumber == null || serviceLocation == null) {
				return;
			}

			if (server == null)
				server = DEFAULT_HOST ;
			Profile profile = null;
			boolean profileExists = checkIfProfileExists(server, companyName, dunsNumber, enterprise, profile);
			if (profileExists) {
				String[] ipPortAndService = serviceLocation.split(":");
				Destination dest = profile.getPreferredDestination();
				if (dest != null ? !dest.getLocation().equals(ipPortAndService[2]) : false) {
					
					dest = new Destination();
					dest.setHost(ipPortAndService[0]);
					dest.setPort(ipPortAndService[1]);
					dest.setUser("Administrator");
					dest.setPassword("manage");
					dest.setPrimary(false);
					dest.setLocation(ipPortAndService[2]);
					dest.setProtocol("http");
					profile.addDestination(dest);
					profile.getCorporation().setPreferredProtocol("Secondary HTTP");
					Context context = new Context();
					context.connect(server, "Administrator", "manage");
					ValuesEmulator.put(pipeline, "profile", profile);
					IData out = context.invoke("wm.tn.profile", "updateProfile", pipeline);
					ValuesEmulator.put(pipeline, "partnerID", ValuesEmulator.get(out, "partnerID"));
					context.disconnect();
				}
				return;
			}
			// create profile
			profile = new Profile();
			// corporation info
			Corporation corp = new Corporation();
			corp.setCorporationName(companyName);
			corp.setPartnerType(Constants.PARTNER_TYPE_SERVER);
			corp.setStatus(Constants.PARTNER_STATUS_ACTIVE);
			corp.setDeliveryRetries((new Short("10")).shortValue());
			corp.setDeliveryWait(5000);
			corp.setPreferredProtocol("Primary HTTP");
			Destination dest = null;
			if (enterprise) {
				System.out.println("Creating enterprise profile for " + companyName + " on server " + server);
				corp.setSelf(true);
			} else {
				System.out.println("Creating partner profile for " + companyName + " on server " + server);
				dest = new Destination();
				String[] ipPortAndService = serviceLocation.split(":");
				dest.setHost(ipPortAndService[0]);
				dest.setPort(ipPortAndService[1]);
				dest.setUser("Administrator");
				dest.setPassword("manage");
				dest.setPrimary(true);
				dest.setLocation(ipPortAndService[2]);
				dest.setProtocol("http");
				profile.addDestination(dest);;
				corp.setSelf(false);
			}
			profile.setCorporation(corp);
			

			// external ID
			ID extID = new ID();
			extID.setIDType(1); // DUNS
			extID.setExternalID(dunsNumber);
			profile.addID(extID);

			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			ValuesEmulator.put(pipeline, "profile", profile);
			IData out = context.invoke("wm.tn.profile", "addProfile", pipeline);
			ValuesEmulator.put(pipeline, "partnerID", ValuesEmulator.get(out, "partnerID"));
			context.disconnect();

		} catch (Exception e1) {
			e1.printStackTrace();
			System.out.println("Error creating profile for " + companyName + " on server " + server
			        + ". Error message:" + e1.getMessage());
		}
		// --- <<IS-END>> ---
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void deleteUserProfile(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(deleteUserProfile)>> ---
		// @sigtype java 3.5
		// [i] field:0:required server
		// [i] field:1:required partnerIDs
		// [o] field:0:required status
		String status = "PASS";
		String server = ValuesEmulator.getString(pipeline, "server");
		try {
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			String[] partnerID = ValuesEmulator.getStringArray(pipeline, "partnerIDs");
			IData profilePipeLine = IDataFactory.create();
			for (String partnerId :partnerID) {
				ValuesEmulator.put(profilePipeLine, "partnerID", partnerId);
				context.invoke("wm.tn.profile", "deleteProfile", profilePipeLine);
				ValuesEmulator.remove(profilePipeLine, "partnerID");
			}
			
			ValuesEmulator.put(pipeline, "status", status);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void deleteProcessingRule(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(deleteProcessingRule)>> ---
		// @sigtype java 3.5
		// [i] field:0:required server
		// [i] field:0:required ruleName
		// [o] field:0:required status
		String status = "PASS";
		String server = ValuesEmulator.getString(pipeline, "server");
		try {
			Context context = new Context();
			context.connect(server, "Administrator", "manage");
			IData ruleData = IDataFactory.create();
			ValuesEmulator.put(ruleData, "refresh", true);
			IData out = context.invoke("wm.tn.route", "list",ruleData);
			String lastChangeID = ValuesEmulator.getString(out, "lastChangeID");
			ValuesEmulator.put(ruleData, "ruleName", ValuesEmulator.get(pipeline, "ruleName"));
			IData rule = context.invoke("wm.tn.route", "getRule", ruleData);
			RoutingRule values = (RoutingRule) ValuesEmulator.get(rule, "rule");
			String ruleID = (String) values.get("RuleID");
			ValuesEmulator.put(rule, "ruleIDs",new String[] { ruleID});
			ValuesEmulator.put(rule, "lastChangeID",lastChangeID);
			context.invoke("wm.tn.route", "delete",rule);
			ValuesEmulator.put(pipeline, "status", status);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---
	}
	
	private static boolean checkIfProfileExists(String server, String companyName, String dunsNumber, boolean enterprise, Profile profile2)
	        throws Exception {
		try {

			// check if there's an existing enterprise profile..
			IData in = IDataFactory.create();
			Service.doInvoke(NSName.create("wm.tn.profile:getHostProfile"), in);
			Profile profile = (Profile) ValuesEmulator.get(in, "profile");
			if (profile != null) {
				System.out.println("Skipping creating enterprise profile for " + companyName + " on server " + server + " .Profile already exists!");
				Corporation corpname = profile.getCorporation();
				if (corpname != null ? corpname.getName().equals(companyName) : false) {
					profile2 = profile;
					return true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServiceException(e);
		}
		return false;
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void getDocInternalIdFromResults(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(getDocInternalIdFromResults)>> ---
		// @sigtype java 3.5
		// [i] record:1:required results
		// [i] field:0:required typeName
		// [o] field:0:required internalId
		
		try {
			IData[] results = (IData[]) ValuesEmulator.get(pipeline, "results");
			String typeName =  ValuesEmulator.getString(pipeline, "typeName");
			if (results == null || typeName == null) {
				return;
			}
			
			for (IData result : results) {
				String type = ValuesEmulator.getString(result, "TypeName");
				if (type != null? type.equals(typeName) : false)
					ValuesEmulator.put(pipeline, "internalId", ValuesEmulator.getString(result, "DocID"));
			}
		} catch (Exception e) {
			throw new ServiceException(e);
		}	
		
		// --- <<IS-END>> --- 
	}
	
	/** 
	 * The primary method for the Java service
	 *
	 * @param pipeline
	 *            The IData pipeline
	 * @throws ServiceException
	 */
	public static final void processHipaaMessageProcessingRule(IData pipeline)
			throws ServiceException {
		// --- <<IS-START(processHipaaMessageProcessingRule)>> ---
		// @sigtype java 3.5
		// [i] field:0:required bizdoc
		BizDocEnvelope bizdoc = (BizDocEnvelope) ValuesEmulator.get(pipeline, "bizdoc");
		try {
			if (bizdoc != null) {
				//bizdoc.get
				BizDocContentPart[] hipaaMessage = bizdoc.getContentParts();
				if (hipaaMessage != null && hipaaMessage.length > 0) {
					IData input = IDataFactory.create();
					ValuesEmulator.put(input, "bytes", hipaaMessage[0].getBytes());
					Service.doInvoke(NSName.create("pub.string:bytesToString"), input);
					ValuesEmulator.put(input, "hipaaMessage", ValuesEmulator.getString(input, "string"));
					//HipaaService.getInstance().validate(messageString, documentType, validationOutput);
					Service.doInvoke(NSName.create("pub.estd.hipaa:validate"), input);
					String xmlReport = ValuesEmulator.getString(input, "XML_Report");
					//System.out.println(xmlReport);
					HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
					if (validationInfo.getTotalNumberOfErrors() > 0) {
						HIPAAInterchangeValidationInfo interchangeInfo = validationInfo.getInterchangeInfoList().iterator().next();
						HIPAAGroupValidationInfo groupInfo =  interchangeInfo.getGroupInfoList().iterator().next();
						if (groupInfo.getValidationResult().equals("Passed") && !interchangeInfo.getValidationResult().equals("Passed")) {
							sendTA1Response(bizdoc, input);
						} else if (groupInfo.getValidationResult().equals("Failed")) {
							send999Response(bizdoc, input);
						}
					}
				}
			}
		} catch (Exception e) {
			throw new ServiceException(e);
		}	
		
		// --- <<IS-END>> --- 
	}

	private static void send999Response(BizDocEnvelope bizdoc, IData input) throws ServiceException {
		try {
			if (bizdoc == null || input == null) {
				return;
			}
			String[] Input999 = ValuesEmulator.getStringArray(input, "999");
			IData data =  IDataFactory.create();
			ValuesEmulator.put(data, "string", Input999[0].trim());
			
			System.out.println("9999 input : " + Input999.toString());
			Service.doInvoke(NSName.create("pub.string:stringToBytes"), data);
			Service.doInvoke(NSName.create("pub.io:bytesToStream"), data);
			ValuesEmulator.remove(data, "string");
			ValuesEmulator.remove(data, "bytes");
			String senderId = bizdoc.getSenderId();
			IData profile = IDataFactory.create();
			ValuesEmulator.put(profile, "partnerID", senderId);
			Service.doInvoke(NSName.create("wm.tn.profile:getProfile"), profile);
			Profile partnerProfile = (Profile) ValuesEmulator.get(profile, "profile");
			Destination dest = (Destination) partnerProfile.getPreferredDestination();
			if (dest == null) {
				throw new ServiceException("Please set the delivery method for the partner profile : " + partnerProfile.getDisplayName());
			}
			String url = "http://" + dest.getHost() + ":" + dest.getPort() +  "/invoke/pub.estd.hipaa/receive";
			IData auth = IDataFactory.create();
			ValuesEmulator.put(auth,"user", dest.getUser());
			ValuesEmulator.put(auth,"pass", dest.getPassword());
			IData headersIdata = IDataFactory.create();
			 ValuesEmulator.put(headersIdata, "Content-Type", "application/EDIStream");
			IData pipeline = IDataFactory.create();
			ValuesEmulator.put(pipeline,"url", url);
			ValuesEmulator.put(pipeline,"method", "post");
			ValuesEmulator.put(pipeline,"data", data);
			ValuesEmulator.put(pipeline,"auth", auth);
			ValuesEmulator.put(pipeline,"headers",headersIdata);
			Service.doInvoke(NSName.create("pub.client:http"), pipeline);
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServiceException(e);
		}
	}

	private static void sendTA1Response(BizDocEnvelope bizdoc, IData input) throws ServiceException {
		try {
			if (bizdoc == null || input == null) {
				return;
			}
			String[] InputTA1 = ValuesEmulator.getStringArray(input, "TA1");
			IData data =  IDataFactory.create();
			ValuesEmulator.put(data, "string", InputTA1[0].trim());
			Service.doInvoke(NSName.create("pub.string:stringToBytes"), data);
			Service.doInvoke(NSName.create("pub.io:bytesToStream"), data);
			ValuesEmulator.remove(data, "string");
			ValuesEmulator.remove(data, "bytes");
			String senderId = bizdoc.getSenderId();
			IData profile = IDataFactory.create();
			ValuesEmulator.put(profile, "partnerID", senderId);
			Service.doInvoke(NSName.create("wm.tn.profile:getProfile"), profile);
			Profile partnerProfile = (Profile) ValuesEmulator.get(profile, "profile");
			Destination dest = (Destination) partnerProfile.getDestinationVector().iterator().next();
			String url = "http://" + dest.getHost() + ":" + dest.getPort() +  "/invoke/pub.estd.hipaa/receive";
			IData auth = IDataFactory.create();
			ValuesEmulator.put(auth,"user", dest.getUser());
			ValuesEmulator.put(auth,"pass", dest.getPassword());
			IData headersIdata = IDataFactory.create();
			 ValuesEmulator.put(headersIdata, "Content-Type", "application/x-wmflatfile");
			IData pipeline = IDataFactory.create();
			ValuesEmulator.put(pipeline,"url", url);
			ValuesEmulator.put(pipeline,"method", "post");
			ValuesEmulator.put(pipeline,"data", data);
			ValuesEmulator.put(pipeline,"auth", auth);
			ValuesEmulator.put(pipeline,"headers",headersIdata);
			Service.doInvoke(NSName.create("pub.client:http"), pipeline);
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServiceException(e);
		}	
	} 
}
