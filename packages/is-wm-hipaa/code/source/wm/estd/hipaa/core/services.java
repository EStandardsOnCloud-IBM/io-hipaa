package wm.estd.hipaa.core;

// -----( IS Java Code Template v1.2
// -----( CREATED: 2014-05-30 14:17:48 IST
// -----( ON-HOST: MCINSTE02.eur.ad.sag

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import javax.mail.internet.MimeMultipart;

import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.TransportUtils;
import com.softwareag.estd.hipaa.core.message.ResponseCoreObject;
import com.softwareag.estd.hipaa.core.response.HIPAAHTTPContentInfo;
import com.softwareag.estd.hipaa.core.validators.CoreValidatorFactory;
import com.softwareag.estd.hipaa.core.validators.CoreValidatorUtils;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.InvokeState;
import com.wm.app.b2b.server.ServiceException;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class services

{
	// ---( internal utility methods )---

	final static services _instance = new services();
	private static final BaseLogger LOGGER = LoggerFactory.getCoreLogger();

	static services _newInstance() {
		return new services();
	}

	static services _cast(Object o) {
		return (services) o;
	}

	// ---( server methods )---

	public static final void batchResultsAckSubmitTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(batchResultsAckSubmitTransaction)>> ---
		// @sigtype java 3.5

		// --- <<IS-END>> ---
	}

	public static final void batchResultsRetrievalTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(batchResultsRetrievalTransaction)>> ---
		// @sigtype java 3.5

		// --- <<IS-END>> ---
	}

	public static final void batchSubmitAckRetrievalTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(batchSubmitAckRetrievalTransaction)>> ---
		// @sigtype java 3.5

		// --- <<IS-END>> ---
	}

	public static final void batchSubmitTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(batchSubmitTransaction)>> ---
		// @sigtype java 3.5

		// --- <<IS-END>> ---
	}

	public static final void genericBatchReceiptConfirmationTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(genericBatchReceiptConfirmationTransaction)>> ---
		// @sigtype java 3.5

		// --- <<IS-END>> ---
	}

	public static final void genericBatchRetrievalTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(genericBatchRetrievalTransaction)>> ---
		// @sigtype java 3.5

		// --- <<IS-END>> ---
	}

	public static final void genericBatchSubmissionTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(genericBatchSubmissionTransaction)>> ---
		// @sigtype java 3.5

		// --- <<IS-END>> ---
	}

	public static final void realTimeTransaction(IData pipeline) throws ServiceException {
		// --- <<IS-START(realTimeTransaction)>> ---
		// @sigtype java 3.5
		// [i] record:0:optional ns1:COREEnvelopeRealTimeRequest
		// [i] - field:0:required PayloadType
		// [i] - field:0:required ProcessingMode
		// [i] - field:0:required PayloadID
		// [i] - field:0:required TimeStamp
		// [i] - field:0:required SenderID
		// [i] - field:0:required ReceiverID
		// [i] - field:0:required CORERuleVersion
		// [i] - field:0:required Payload
		// [o] record:0:optional ns1:COREEnvelopeRealTimeResponse
		// [o] - field:0:required PayloadType
		// [o] - field:0:required ProcessingMode
		// [o] - field:0:required PayloadID
		// [o] - field:0:required TimeStamp
		// [o] - field:0:required SenderID
		// [o] - field:0:required ReceiverID
		// [o] - field:0:required CORERuleVersion
		// [o] - field:0:optional Payload
		// [o] - field:0:required ErrorCode
		// [o] - field:0:required ErrorMessage

		try {
			LOGGER.logDebug("realTimeTransaction():- Received a Core SOAP RealTime message");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
			// In case of secured SOAP message
			IData requestBodyIdata = (IData) ValuesEmulator.get(pipeline, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
			CoreValidatorUtils.extractSoapHeaderAndUpdateAuth(pipeline, requestBodyIdata);

			ResponseCoreObject responseCoreObject =
			        CoreValidatorFactory.getCoreMessgValidator(CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE).saveAndValidate(pipeline);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_RESPONSE_TYPE, CoreConstants.CORE_REALTIME_RESPONSE_ENVELOPE);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_REALTIME_RESPONSE_ENVELOPE, responseCoreObject.getResponseCoreIData());
		} catch (CoreTransportException ct) {
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(ct),ct);
		}
		LOGGER.logDebug("Exiting realTimeTransaction()");
		// --- <<IS-END>> ---
	}


	public static final void receiveRealtimeHTTPCoreMessage(final IData pipeline) throws ServiceException {
		// --- <<IS-START(receiveRealtimeHTTPCoreMessage)>> ---
		// @sigtype java 3.5
		// [i] object:0:required contentStream
		try {
			LOGGER.logDebug("receiveRealtimeHTTPCoreMessage():- Received a Core Http message");
			InputStream inputStream = (InputStream) ValuesEmulator.get(pipeline, CoreConstants.MIME_CONTENTSTREAM);
			if (inputStream != null) {
				final InvokeState currentState = InvokeState.getCurrentState();
				final HIPAAHTTPContentInfo info = new HIPAAHTTPContentInfo(currentState.getContentInfo().getContentTypeString());
				String contentType = info.getContentType();
				LOGGER.logDebug("Incoming ContentType:-" + contentType);
				IData requestIdata = CoreValidatorUtils.createMIMEPartPipelineData(inputStream);
				ValuesEmulator.put(pipeline, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_HTTP_REQUEST);
				ValuesEmulator.put(pipeline, CoreConstants.CORE_REALTIME_HTTP_REQUEST, requestIdata);
				ResponseCoreObject responseCoreObject =
				        CoreValidatorFactory.getCoreMessgValidator(CoreConstants.CORE_REALTIME_HTTP_REQUEST).saveAndValidate(pipeline);
				IData responseData = responseCoreObject.getResponseCoreIData();
				ValuesEmulator.put(pipeline, CoreConstants.CORE_REALTIME__HTTP_RESPONSE, responseCoreObject.getResponseCoreIData());

				String[] allKeys = ValuesEmulator.getKeys(responseData);
				MimeMultipart responseMultiPart = new MimeMultipart(CoreConstants.MIME_FORM_DATA);
				CoreValidatorUtils.addMimeBodyPart(responseData, allKeys, responseMultiPart);
				ByteArrayInputStream stream = CoreValidatorUtils.createInputStreamFromMultipart(responseMultiPart);

				LOGGER.logDebug("receiveRealtimeHTTPCoreMessage():- Sending the a Core Http response message");
				IData responseInputData = IDataFactory.create();
				ValuesEmulator.put(responseInputData, CoreConstants.IS_SERVICE_RESPONSE_STREAM, stream);
				ValuesEmulator.put(responseInputData, CoreConstants.IS_SERVICE_CONTENT_TYPE, responseMultiPart.getContentType());
				TransportUtils.executeService("pub.flow:setResponse2", responseInputData);
			} else {
				LOGGER.error("ContentStream not present in the incoming data", new CoreTransportException(""));
			}
		} catch (CoreTransportException ct) {
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(ct),ct);
		}
		LOGGER.logDebug("Exiting receiveRealtimeHTTPCoreMessage()");
		// --- <<IS-END>> ---
	}

}
