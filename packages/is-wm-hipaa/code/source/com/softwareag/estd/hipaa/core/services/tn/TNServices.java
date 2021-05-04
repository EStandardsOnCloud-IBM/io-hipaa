package com.softwareag.estd.hipaa.core.services.tn;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.TransportUtils;
import com.softwareag.estd.hipaa.core.doctype.DocTypesRepo;
import com.softwareag.estd.hipaa.core.doctype.HipaaDocType;
import com.softwareag.estd.hipaa.core.logging.CoreLogMessages;
import com.softwareag.estd.hipaa.core.message.SecurityAuthObject;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.webmethods.sc.StringUtils;
import com.wm.app.b2b.server.InvokeState;
import com.wm.app.b2b.server.PackageManager;
import com.wm.app.b2b.server.Server;
import com.wm.app.b2b.server.User;
import com.wm.app.b2b.server.UserManager;
import com.wm.app.tn.db.BizDocTypeStore;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.app.tn.doc.BizDocType;
import com.wm.app.tn.profile.Destination;
import com.wm.app.tn.profile.Profile;
import com.wm.data.IData;
import com.wm.data.IDataCursor;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TNServices {
	private static final String DUNS = "DUNS";

	private static final BaseLogger LOGGER = LoggerFactory.getCoreLogger();

	private DocTypesRepo docTypesRepo;

	public BizDocEnvelope submitMessage(IData envelopeIdata, String senderID, String receiverID, String message, String messageType,
	        String processingMode, String userStatus, String systemStatus, SecurityAuthObject inputAuthObj) {
		BizDocType bizDocType = docTypesRepo.getDocType(messageType, processingMode);
		try {
			IData iData = IDataFactory.create();
			BizDocEnvelope bizDocEnvelope = bizDocType.createEnvelope(iData);
			populateBizDocEnvelope(envelopeIdata, senderID, receiverID, message, userStatus, bizDocEnvelope, systemStatus, inputAuthObj);
			iData = IDataFactory.create();
			ValuesEmulator.put(iData, "bizdoc", bizDocEnvelope);
			LOGGER.logDebug("submitMessage():- Persisting the bizdoc");
			TransportUtils.executeService("wm.tn.doc:persist", iData);
			return bizDocEnvelope;
		} catch (Throwable e) {
			// e.printStackTrace();
			LOGGER.logError(CoreLogMessages.TN_SUBMISSION_FAILED, HIPAAUtils.getStackTraceMessage((Exception)e));
			throw new CoreTransportException(e);
		}
	}

	private void populateBizDocEnvelope(IData envelopeIdata, String senderID, String receiverID, String message, String userStatus,
	        BizDocEnvelope bizDocEnvelope, String systemStatus, SecurityAuthObject inputAuthObj) {
		LOGGER.logDebug("populateBizDocEnvelope():- Populating the bizdoc");
		String tnProfileID = getTNProfileID(senderID, null);
		String payloadId = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_PAYLOAD_ID);
		String errorCode = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_ERROR_CODE);
		String processingMode = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_PROCESSING_MODE);
		String errorMessage = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_ERROR_MESSAGE);
		String coreRuleVersion = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_CORERULE_VERSION);
		String timestamp = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_TIME_STAMP);
		String payloadType = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_PAYLOAD_TYPE);
		if (payloadType == null) {
			payloadType = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_OUTPUT_RESPONSE_MESSAGE_TYPE);
		}
		String coreAuthUser = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_USERNAME);
		String coreAuthPass = (String) ValuesEmulator.get(envelopeIdata, CoreConstants.CORE_PASSWORD);
		if (inputAuthObj != null) {
			coreAuthUser = inputAuthObj.getMessageUserName();
			coreAuthPass = inputAuthObj.getMessagePassword();
		}
		if (!HipaaStringUtils.isEmpty(tnProfileID)) {
			bizDocEnvelope.setSenderId(tnProfileID);
		}
		tnProfileID = getTNProfileID(receiverID, null);
		if (!HipaaStringUtils.isEmpty(tnProfileID)) {
			bizDocEnvelope.setReceiverId(tnProfileID);
		}
		int i = 0;
		if (!HipaaStringUtils.isEmpty(senderID)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_SENDER_ID, "text/plain", senderID.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(receiverID)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_RECEIVER_ID, "text/plain", receiverID.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(message)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_PAYLOAD, "text/plain", message.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(payloadId)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_PAYLOAD_ID, "text/plain", payloadId.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(payloadType)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_PAYLOAD_TYPE, "text/plain", payloadType.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(processingMode)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_PROCESSING_MODE, "text/plain", processingMode.getBytes(),
					i++);
		}
		if (!HipaaStringUtils.isEmpty(coreRuleVersion)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_CORERULE_VERSION, "text/plain", coreRuleVersion.getBytes(),
					i++);
		}
		if (!HipaaStringUtils.isEmpty(timestamp)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_TIME_STAMP, "text/plain", timestamp.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(errorCode)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_ERROR_CODE, "text/plain", errorCode.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(errorMessage)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_ERROR_MESSAGE, "text/plain", errorMessage.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(coreAuthUser)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_USERNAME, "text/plain", coreAuthUser.getBytes(), i++);
		}
		if (!HipaaStringUtils.isEmpty(coreAuthPass)) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_PASSWORD, "text/plain", coreAuthPass.getBytes(), i++);
		}
		// In case of Soap Fault
		Object faultReasonData = ValuesEmulator.get(envelopeIdata, "reasons");
		if (faultReasonData != null && faultReasonData instanceof IData[] && ((IData[]) faultReasonData).length > 0) {
			bizDocEnvelope.addContentPart(CoreConstants.CORE_OUTPUT_ISFAULT, "text/plain", "true".getBytes(), i++);
			String faultDetails =
			        ValuesEmulator.getString(((IData[]) faultReasonData)[0], CoreConstants.IS_CONN_OUTPUT_SOAP_SECURITY_PASSWORD_VALUE);
			if (!HipaaStringUtils.isEmpty(faultDetails)) {
				bizDocEnvelope.addContentPart(CoreConstants.CORE_OUTPUT_FAULT, "text/plain", faultDetails.getBytes(), i++);
			}
		}
		if (!HipaaStringUtils.isEmpty(userStatus)) {
			bizDocEnvelope.setUserStatus(userStatus);
		}
		if (!HipaaStringUtils.isEmpty(systemStatus)) {
			bizDocEnvelope.setSystemStatus(systemStatus);
		}
	}

	public String getTNProfileID(String id, String idType) {
		if (!HipaaStringUtils.isEmpty(id)) {
			IData iData = IDataFactory.create();
			ValuesEmulator.put(iData, "id", id);
			if (StringUtils.isBlank(idType)) {
				idType = DUNS;
			}
			ValuesEmulator.put(iData, "idType", idType);
			TransportUtils.executeService("wm.tn.profile:getInternalID", iData);
			IDataCursor cursor = iData.getCursor();
			if (true == cursor.first("partnerID")) {
				return (String) cursor.getValue();
			}
		}
		return null;
	}

	public Destination getTNDelivery(String id, String idType) {
		if (!HipaaStringUtils.isEmpty(id)) {
			IData iData = IDataFactory.create();
			ValuesEmulator.put(iData, "partnerID", id);
			if (StringUtils.isBlank(idType)) {
				idType = DUNS;
			}
			ValuesEmulator.put(iData, "idType", idType);
			TransportUtils.executeService("wm.tn.profile:getProfile", iData);
			IDataCursor cursor = iData.getCursor();
			if (true == cursor.first("profile")) {
				Profile profile = (Profile) cursor.getValue();
				Destination preferredDestination = profile.getPreferredDestination();
				if (preferredDestination != null) {
					return preferredDestination;
				}
			}
		}
		return null;
	}

	public void installDocTypes() {
		try {
			Collection<String> bizDoctypes = docTypesRepo.getDocTypeNames();
			List<String> docTypeList = new ArrayList<String>();
			for (String bizDocTypeName : bizDoctypes) {
				LOGGER.logDebug("installDocTypes():- installing the docType:- " + bizDocTypeName);
				BizDocType bizDocType = BizDocTypeStore.getByName(bizDocTypeName, false, true);
				HipaaDocType newDocType = new HipaaDocType(bizDocTypeName);
				newDocType.setDocName(docTypesRepo.getDocName(bizDocTypeName));
				IData iData = IDataFactory.create();
				ValuesEmulator.put(iData, "type", newDocType);
				if (bizDocType != null) {
					newDocType.setId(bizDocType.getId());
					TransportUtils.executeService("wm.tn.doctype:update", iData);
				} else {
					TransportUtils.executeService("wm.tn.doctype:add", iData);
				}
				docTypesRepo.add(bizDocTypeName, newDocType);
				if (docTypesRepo.getDocName(bizDocTypeName)
						.equals(CoreConstants.CORE_270_REQUEST + " " + CoreConstants.CORE_REAL_TIME)) {
					docTypeList.add(newDocType.getId());
				}
			}
			addProcessingRule("Core Payload Response Rule", docTypeList.toArray(new String[docTypeList.size()]), "async",
					"pub.estd.hipaa:attachResponsePayload");
		} catch (Throwable e) {
			LOGGER.logError(CoreLogMessages.INSTALL_DOCTYPE_FAILED, HIPAAUtils.getStackTraceMessage(e));
			throw new CoreTransportException(e);
		}

	}

	public void setDocTypesRepo(DocTypesRepo docTypesRepo) {
		this.docTypesRepo = docTypesRepo;
	}

	public void updateStatus(String bizDocId, String userStatus, String systemStatus) {
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, "docId", bizDocId);
		ValuesEmulator.put(input, "newUserStatus", userStatus);
		ValuesEmulator.put(input, "newSystemStatus", systemStatus);
		TransportUtils.executeService("wm.tn.doc:changeStatus", input);
	}

	public void log(TNActivityLogType type, String bizDocId, String message) {
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, "entryType", type.toString());
		ValuesEmulator.put(input, "relatedDocId", bizDocId);
		ValuesEmulator.put(input, "briefMessage", message);
		TransportUtils.executeService("wm.tn:log", input);
	}

	public void invokeProcessingRule(BizDocEnvelope bizDoc) throws CoreTransportException {

		String prtIgnoreDocument = Boolean.FALSE.toString();
		// If PRT package is not present set prtIgnoreDocument to TRUE
		File packagePRTManifest = Server.getResources().getPackageManifest("WmPRT");

		if (packagePRTManifest == null || !packagePRTManifest.exists()) {
			prtIgnoreDocument = Boolean.TRUE.toString();
		} else if (!PackageManager.isEnabled("WmPRT")) {
			// If disabled...
			prtIgnoreDocument = Boolean.TRUE.toString();
		}
		// Get the first matching rule
		final IData routeData = IDataFactory.create();
		ValuesEmulator.put(routeData, "bizdoc", bizDoc);
		ValuesEmulator.put(routeData, "prtIgnoreDocument", prtIgnoreDocument);
		TransportUtils.executeService("wm.tn.route:routeBizdoc", routeData);

	}

	public void relateDocuments(BizDocEnvelope from, BizDocEnvelope to, String relationship) {
		try {
			IData pipeline = IDataFactory.create();
			ValuesEmulator.put(pipeline, "fromdoc", from);
			ValuesEmulator.put(pipeline, "todoc", to);
			ValuesEmulator.put(pipeline, "relationship", relationship);
			TransportUtils.executeService("wm.tn.doc:relateDocuments", pipeline);
		} catch (Exception e) {
			LOGGER.logError(CoreLogMessages.SERVICE_EXECUTION_FAILED, "wm.tn.doc:relateDocuments");
		}
	}

	public void changeStatus(String docId, String userStatus) throws CoreTransportException {

		BizDocEnvelope bizdoc = getBizDocWithInternalId(docId, false);
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, "bizdoc", bizdoc);
		ValuesEmulator.put(input, "docId", docId);
		ValuesEmulator.put(input, "newUserStatus", userStatus);
		TransportUtils.executeService("wm.tn.doc:changeStatus", input);
	}

	public BizDocEnvelope getBizDocWithInternalId(String internalID, boolean getContent) throws CoreTransportException {
		BizDocEnvelope bizDoc = null;
		User currentUser = InvokeState.getCurrentUser();
		if (currentUser.getName().equals("Default")) {
			InvokeState.setCurrentUser(new com.wm.app.b2b.server.User("Administrator"));
		}
		IData document = IDataFactory.create();
		ValuesEmulator.put(document, "internalId", internalID);
		ValuesEmulator.put(document, "getContent", getContent);
		TransportUtils.executeService("wm.tn.doc:view", document);
		Object bizDocObject = ValuesEmulator.get(document, "bizdoc");
		if (bizDocObject != null) {
			bizDoc = (BizDocEnvelope) bizDocObject;
			return bizDoc;
		}
		return bizDoc;

	}

	private void setCurrentUserinStateIfNull() {
		InvokeState state = InvokeState.getCurrentState();
		if (state != null && state.getUser() == null) {
			User user = UserManager.getUser("Administrator");
			state.setUser(user);
		}
	}

	public boolean addProcessingRule(String ruleName, String[] docType, String serviceType, String serviceName) {

		// Check if the rule already exists...
		final IData result = IDataFactory.create();
		ValuesEmulator.put(result, "ruleName", ruleName);
		setCurrentUserinStateIfNull();
		try {
			TransportUtils.executeService("wm.tn.route:containsRuleName", result);
			if (ValuesEmulator.getString(result, "result").equals("false")) {
				// Create the rule
				final IData ruleData = IDataFactory.create();

				ValuesEmulator.put(ruleData, "name", ruleName);
				ValuesEmulator.put(ruleData, "description", ruleName + " description");
				ValuesEmulator.put(ruleData, "docTypeId", docType);
				ValuesEmulator.put(ruleData, "disabled", "false");
				ValuesEmulator.put(ruleData, "serviceName", serviceName);
				ValuesEmulator.put(ruleData, "serviceType", serviceType);
				ValuesEmulator.put(ruleData, "senderId", new String[] { "Any" });
				ValuesEmulator.put(ruleData, "receiverId", new String[] { "Any" });
				ValuesEmulator.put(ruleData, "hasErrors", "don't care");

				TransportUtils.executeService("wm.tn.route:create", ruleData);

				final Object rule = ValuesEmulator.get(ruleData, "rule");

				if (rule != null) {
					final IData addRuleData = IDataFactory.create();

					TransportUtils.executeService("wm.tn.route:getLastChangeID", addRuleData);

					ValuesEmulator.put(addRuleData, "rule", rule);
					TransportUtils.executeService("wm.tn.route:add", addRuleData);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
