package wm.estd.hipaa;

// -----( IS Java Code Template v1.2
// -----( CREATED: 2014-05-30 14:17:48 IST
// -----( ON-HOST: MCINSTE02.eur.ad.sag

import com.softwareag.estd.hipaa.caching.HipaaCacheManager;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.common.utils.ServerUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.TransportUtils;
import com.softwareag.estd.hipaa.core.doctype.DocTypeUtils;
import com.softwareag.estd.hipaa.core.response.CoreResponsePayloadManager;
import com.softwareag.estd.hipaa.core.services.CoreServicesFactory;
import com.softwareag.estd.hipaa.core.services.tn.TNTransactionStatus;
import com.softwareag.estd.hipaa.logging.HipaaLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
import com.wm.app.tn.doc.BizDocContentPart;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---
import com.wm.data.ValuesEmulator;

public final class util

{
	// ---( internal utility methods )---

	private util() {
		super();
	}

	final static util INSTANCE = new util();

	static util _newInstance() { return new util(); }

	static util _cast(Object o) { return (util)o; }

	// ---( server methods )---




	public static final void initLogger (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(initLogger)>> ---
		// @sigtype java 3.5

		try {
			
			// WMH-292: This property is added to distinguish between Hipaa and HipaaLink module.
			// An exception generates while trying to update Hipaa TPA as TN tries to invoke HipaaLink
			// module service without verifying the presence of HipaaLink module.
			System.setProperty(HIPAAConstants.HIPAA_MODULE_VERSION, "9.6");
			
			HipaaLogger.init();
			LoggerFactory.getGeneralLogger().logInfo(1003, (String)null);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---
           
	}


	public static final void shutdown (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(shutdown)>> ---
			// @sigtype java 3.5

			try {
				HipaaCacheManager.getInstance().shutdown();
			} catch (Exception e) {
				throw new ServiceException(e);
			}
			// --- <<IS-END>> ---
	           
		}

	public static final void logMessage (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(logMessage)>> ---
			// @sigtype java 3.5
			// [i] field:0:optional messageID
		
			int messageID = ValuesEmulator.getInt(pipeline, "messageID");
			LoggerFactory.getGeneralLogger().logInfo(messageID, (String)null);
			// --- <<IS-END>> ---
	           
		}
	
	public static final void addSolution (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(addSolution)>> ---
			// @sigtype java 3.5
		IData in = IDataFactory.create();
		ValuesEmulator.put(in, "callback", "wm.estd.hipaa.util:setParameter" );
		
		try {
			Service.doInvoke( "wm.server.ui", "addSolution", in );
		} catch(Exception e ) {
			throw new ServiceException(e);
		}
		
			// --- <<IS-END>> ---
	           
		}
	
	public static final void setParameter (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(setParameter)>> ---
			// @sigtype java 3.5
		ValuesEmulator.put(pipeline, "name", "HIPAA");
		ValuesEmulator.put(pipeline, "url", "../WmHipaa/");
		ValuesEmulator.put(pipeline, "target", "HIPAA");
		ValuesEmulator.put(pipeline, "text", "HIPAA");
		
			// --- <<IS-END>> ---
	           
		}
	
	public static final void extractContentFromBizdoc(IData pipeline) throws Exception {
		// --- <<IS-START(extractContentFromBizdoc)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [o] field:0:optional Payload
		// [o] field:0:optional PayloadID
		// [o] field:0:optional PayloadType
		// [o] field:0:optional ProcessingMode
		// [o] field:0:optional CORERuleVersion
		// [o] field:0:optional TimeStamp
		// [o] field:0:optional UserName
		// [o] field:0:optional Password
		// [o] field:0:optional senderInternalId
		// [o] field:0:optional receiverInternalId
		
		try {
			BizDocEnvelope requestBizdoc = (BizDocEnvelope) ValuesEmulator.get(pipeline, "bizdoc");
			if (requestBizdoc == null) {
				throw new ServiceException("Bizdoc is not present in pipeline");
			}

			BizDocContentPart paylod = requestBizdoc.getContentPart(CoreConstants.CORE_PAYLOAD);
			BizDocContentPart paylodId = requestBizdoc.getContentPart(CoreConstants.CORE_PAYLOAD_ID);
			BizDocContentPart paylodType = requestBizdoc.getContentPart(CoreConstants.CORE_PAYLOAD_TYPE);
			BizDocContentPart processingMode = requestBizdoc.getContentPart(CoreConstants.CORE_PROCESSING_MODE);
			BizDocContentPart coreRuleVersion = requestBizdoc.getContentPart(CoreConstants.CORE_CORERULE_VERSION);
			BizDocContentPart timeStamp = requestBizdoc.getContentPart(CoreConstants.CORE_TIME_STAMP);
			BizDocContentPart username = requestBizdoc.getContentPart(CoreConstants.CORE_USERNAME);
			BizDocContentPart password = requestBizdoc.getContentPart(CoreConstants.CORE_PASSWORD);
			String senderId = requestBizdoc.getSenderId();
			String receiverID = requestBizdoc.getReceiverId();
			
			if (paylod != null) {
				populatePipelineWithContent(CoreConstants.CORE_PAYLOAD, paylod, pipeline);				
			}
			if (paylodId != null) {
				populatePipelineWithContent(CoreConstants.CORE_PAYLOAD_ID, paylodId, pipeline);
			}
			if (paylodType != null) {
				populatePipelineWithContent(CoreConstants.CORE_PAYLOAD_TYPE, paylodType, pipeline);
			}
			if (processingMode != null) {
				populatePipelineWithContent(CoreConstants.CORE_PROCESSING_MODE, processingMode, pipeline);
			}
			if (coreRuleVersion != null) {
				populatePipelineWithContent(CoreConstants.CORE_CORERULE_VERSION, coreRuleVersion, pipeline);
			}
			if (timeStamp != null) {
				populatePipelineWithContent(CoreConstants.CORE_TIME_STAMP, timeStamp, pipeline);
			}
			if (username != null) {
				populatePipelineWithContent(CoreConstants.CORE_USERNAME, username, pipeline);
			}
			if (password != null) {
				populatePipelineWithContent(CoreConstants.CORE_PASSWORD, password, pipeline);
			}
			if (senderId != null) {
				ValuesEmulator.put(pipeline, "senderInternalId" , senderId);
			}
			if (receiverID != null) {
				ValuesEmulator.put(pipeline, "receiverInternalId" , receiverID);
			}			
		} catch (Exception exc) {
			throw new ServiceException(exc);
		}

		// --- <<IS-END>> ---
	}
	
	private static void populatePipelineWithContent(String contentType, BizDocContentPart contentPart, IData pipeline) throws Exception {
		IData tempIdata = IDataFactory.create();
		ValuesEmulator.put(tempIdata, "bytes", contentPart.getContent());
		Service.doInvoke("pub.string", "bytesToString", tempIdata);
		ValuesEmulator.put(pipeline, contentType , ValuesEmulator.get(tempIdata, "string"));
	}
	
	public static final void addResponsePayload(IData pipeline) throws Exception {
		// --- <<IS-START(addResponsePayload)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required ResponsePayload
		// [i] field:0:required PayloadID
		
		try {
			String payloadID = ValuesEmulator.getString(pipeline, CoreConstants.CORE_PAYLOAD_ID);
			String responsePayload = ValuesEmulator.getString(pipeline, CoreConstants.CORE_RESPONSE_PAYLOAD);
			if (payloadID == null || responsePayload == null) {
				throw new ServiceException("Pipeline input variable "  + ((payloadID == null) ? "payloadID" : "responsePayload") + " is missing.");
			}
			CoreResponsePayloadManager.getInstance().setPayload(payloadID, responsePayload);
		} catch (Exception exc) {
			throw new ServiceException(exc);
		}

		// --- <<IS-END>> ---
	}
	
	public static final void getDocTypes(IData pipeline) throws Exception {
		// --- <<IS-START(getDocTypes)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [o] record:1:required schemas
		// [o] - field:0:required name
		// [o] - field:0:required description
		// [o] - field:0:required type
		// [o] - field:0:required docType
		// [o] - field:0:required namespace
		
		try {
			IData[] schemas = DocTypeUtils.getDocTypesAsIData();
			ValuesEmulator.put(pipeline, "schemas", schemas);
		} catch (Throwable exc) {
			throw new ServiceException(exc);
		}

		// --- <<IS-END>> ---
	}
	
	public static final void loadDocTypes(IData pipeline) throws Exception {
		// --- <<IS-START(loadDocTypes)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		try {
			DocTypeUtils.loadDocTypes();
		} catch (Throwable exc) {
			throw new ServiceException(exc);
		}

		// --- <<IS-END>> ---
	}
}

