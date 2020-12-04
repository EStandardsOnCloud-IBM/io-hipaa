package com.softwareag.estd.hipaa.core.services;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.UUID;

import javax.mail.internet.MimeMultipart;

import mockit.Expectations;
import mockit.Mock;
import mockit.MockUp;
import mockit.Mocked;

import org.junit.Assert;
import org.junit.Test;

import com.softwareag.estd.hipaa.HIPAABaseTest;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransactionStatus;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.TransportUtils;
import com.softwareag.estd.hipaa.core.doctype.DocTypesRepo;
import com.softwareag.estd.hipaa.core.doctype.HipaaDocType;
import com.softwareag.estd.hipaa.core.message.ResponseCoreObject;
import com.softwareag.estd.hipaa.core.message.SecurityAuthObject;
import com.softwareag.estd.hipaa.core.response.CoreHTTPResponseProcessor;
import com.softwareag.estd.hipaa.core.response.ResponseProcessors;
import com.softwareag.estd.hipaa.core.services.tn.TNActivityLogType;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;
import com.softwareag.estd.hipaa.core.services.tn.TNTransactionStatus;
import com.softwareag.estd.hipaa.core.validators.CoreRealTimeHTTPMsgValidator;
import com.softwareag.estd.hipaa.core.validators.CoreRealTimeMessgValidator;
import com.softwareag.estd.hipaa.core.validators.CoreValidator;
import com.softwareag.estd.hipaa.core.validators.CoreValidatorFactory;
import com.softwareag.estd.hipaa.core.validators.CoreValidatorUtils;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;


public class TransportServicesTest{
	private static TransportServices ts = new TransportServices();
	private static DocTypesRepo docTypesRepo = new DocTypesRepo();
	String samplePayload1 = "./com/softwareag/estd/hipaa/core/samplePayload/itracWMH83b.txt";
	String httpResponseFile = "./com/softwareag/estd/hipaa/core/HttpResponseFile.txt";
	String httpErrorResponseFile = "./com/softwareag/estd/hipaa/core/HttpErrorResponseFile.txt";
	
	static {
		docTypesRepo.add("HIPAA 270 Realtime Request", new HipaaDocType("sample"));
		ts.setDocTypesRepo(docTypesRepo);
		ts.setTnServices(new TNServices());
    }

	@Test
	public void testSendShouldThrowExceptionForMissingInputMessageType() throws Exception {
		try {
			ts.send(IDataFactory.create(), "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid input [InputMessageType] provided for the service [service].",
			        e.getMessage());
		}
	}

	@Test
	public void testCreateHTTPInputMessage() throws Exception {
		try {

			IData pipeline = IDataFactory.create();
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD, "HTTP");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_SENDER_ID, "sender");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_RECEIVER_ID, "receiver");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_MESSAGE, "message");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "X12_270_Request_005010X279A1");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_URL, "url");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_PROCESSING_MODE, "RealTime");
			IData auth = IDataFactory.create();
			IData authMessageData = IDataFactory.create();
			ValuesEmulator.put(authMessageData, CoreConstants.CORE_USERNAME, "Administrator");
			ValuesEmulator.put(authMessageData, CoreConstants.CORE_PASSWORD, "manage");
			ValuesEmulator.put(auth, CoreConstants.CORE_MESSAGE, authMessageData);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_AUTHENTICATION, auth);
			IData authTransportData = IDataFactory.create();
			ValuesEmulator.put(authTransportData, CoreConstants.CORE_USERNAME, "Administrator");
			ValuesEmulator.put(authTransportData, CoreConstants.CORE_PASSWORD, "manage");
			ValuesEmulator.put(auth, CoreConstants.CORE_TRANSPORT_AUTH, authTransportData);
			ValuesEmulator.put(pipeline, CoreConstants.CORE_AUTHENTICATION, auth);
			String requestType = CoreValidatorUtils.getRequestType("HTTP", "RealTime");
			IData input = CoreValidatorUtils.createInput(pipeline, requestType);
			Assert.assertNotNull(ValuesEmulator.get(input, "_url"));
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid Input message", e.getMessage());
		}
	}

	@Test
	public void testCreateSOAPInputMessage() throws Exception {
		try {

			IData pipeline = IDataFactory.create();
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD, "SOAP");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_SENDER_ID, "sender");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_RECEIVER_ID, "receiver");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_MESSAGE, "message");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "X12_270_Request_005010X279A1");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_URL, "url");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_PROCESSING_MODE, "RealTime");
			String requestType = CoreValidatorUtils.getRequestType("SOAP", "RealTime");
			IData input = CoreValidatorUtils.createInput(pipeline, requestType);
			Assert.assertNotNull(ValuesEmulator.get(input, "_url"));
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid Input message", e.getMessage());
		}
	}

	@Test
	public void testCreateInputStreamFromMultiPartMessage() throws Exception {
		try {
			IData pipeline = IDataFactory.create();
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD, "HTTP");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_SENDER_ID, "sender");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_RECEIVER_ID, "receiver");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_MESSAGE, "message");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "X12_270_Request_005010X279A1");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_URL, "url");
			ValuesEmulator.put(pipeline, CoreConstants.CORE_PROCESSING_MODE, "RealTime");
			String requestType = CoreValidatorUtils.getRequestType("SOAP", "RealTime");
			IData requestInput = CoreValidatorUtils.createInput(pipeline, requestType);
			ValuesEmulator.put(pipeline, "input", requestInput);
			IData requestData = (IData) ValuesEmulator.get(requestInput, requestType);
			String[] allKeys = ValuesEmulator.getKeys(requestData);
			MimeMultipart multiPart = new MimeMultipart(CoreConstants.MIME_FORM_DATA);
			CoreValidatorUtils.addMimeBodyPart(requestData, allKeys, multiPart);
			ByteArrayInputStream stream = CoreValidatorUtils.createInputStreamFromMultipart(multiPart);
			Assert.assertNotNull(stream);
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid Input message", e.getMessage());
		}
	}

	@Test
	public void testSendShouldThrowExceptionForMissingInputMessage() throws Exception {
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "abc");
		try {
			ts.send(input, "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid input [InputMessage] provided for the service [service].",
			        e.getMessage());
		}
	}

	@Test
	public void testSendShouldThrowExceptionForMissingSenderID() throws Exception {
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "abc");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, "abc");
		try {
			ts.send(input, "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid input [SenderID] provided for the service [service].", e.getMessage());
		}
	}

	@Test
	public void testSendShouldThrowExceptionForMissingReceiverID() throws Exception {
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "abc");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, "message");
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, "sender");
		try {
			ts.send(input, "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid input [ReceiverID] provided for the service [service].", e.getMessage());
		}
	}
	
	@Test
	public void testSendShouldThrowExceptionForMissingURL() throws Exception {
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "abc");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, "message");
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, "sender");
		ValuesEmulator.put(input, CoreConstants.CORE_RECEIVER_ID, "receiver");
		try {
			ts.send(input, "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals("Neither url is provided for the service nor available in TPA of sender[sender] and receiver [receiver].", e.getMessage());
		}
	}
	
	@Test
	public void testSendShouldThrowExceptionForNoInputURLAndTPANotFound(@Mocked final TPAHandler tpaHandler) throws Exception {
		new Expectations() {
			{
				TPAHandler.getInstance();
				tpaHandler.getTPAInterchangeInfo("sender", "receiver", CoreConstants.CONTROL_VERSION);
				result = new HipaaApplicationException("message");
			}
		};
		
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "abc");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, "message");
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, "sender");
		ValuesEmulator.put(input, CoreConstants.CORE_RECEIVER_ID, "receiver");
		try {
			ts.send(input, "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals("An exception occurred while getting TPA for sender [sender] and receiver [receiver].", e.getMessage());
		}
	}
	
	@Test
	public void testSendShouldThrowExceptionForMissingProcessingMode() throws Exception {
		
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "abc");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, "message");
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, "sender");
		ValuesEmulator.put(input, CoreConstants.CORE_RECEIVER_ID, "receiver");
		ValuesEmulator.put(input, CoreConstants.CORE_URL, "url");
		try {
			ts.send(input, "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals("Invalid input [ProcessingMode] provided for the service [service].",
			        e.getMessage());
		}
	}
	
	@Test
	public void testSendShouldThrowExceptionForInvalidProcessingModeOrMessageType() throws Exception {
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD, "SOAP");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, "abc");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, "message");
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, "sender");
		ValuesEmulator.put(input, CoreConstants.CORE_RECEIVER_ID, "receiver");
		ValuesEmulator.put(input, CoreConstants.CORE_URL, "url");
		ValuesEmulator.put(input, CoreConstants.CORE_PROCESSING_MODE, "RealTime");
		try {
			ts.send(input, "service");
			Assert.fail("Expected CoreTransport Exception");
		} catch (CoreTransportException e) {
			Assert.assertEquals(
"Cannot find the TN document type for the given inputMessageType [abc] and ProcessingMode [RealTime].",
			        e.getMessage());
		}
	}
	
	
	@Test
	public void testSendShouldCreateValidPipelineForTheConnector(@Mocked final TNServices tnServices) throws Exception {
		
		final String actualMessageType = "X12_270_Request_005010X279A1";
		final String actualProcessingMode = "RealTime";
		final String actualSenderId = "sender";
		final String actualReceiverId = "receiver";
		final String actualPayload = "message";
		final String actualURL = "url";
		new MockUp<TransportUtils>() {
			@Mock
			public IData executeService(String serviceName, IData iData)
			{
				Assert.assertEquals(CoreConstants.CORE_SEND_CONNECTOR_REALTIME, serviceName);
				IData request = (IData) ValuesEmulator.get(iData, "ns1:COREEnvelopeRealTimeRequest");
				String payloadType = ValuesEmulator.getString(request, CoreConstants.CORE_PAYLOAD_TYPE);
				Assert.assertEquals(actualMessageType, payloadType);
				String processingMode = ValuesEmulator.getString(request, CoreConstants.CORE_PROCESSING_MODE);
				Assert.assertEquals(actualProcessingMode, processingMode);
				String payloadID = ValuesEmulator.getString(request, CoreConstants.CORE_PAYLOAD_ID);
				Assert.assertTrue(payloadID.matches("[0-9a-f]{8}-[0-9a-f]{4}-[1-5][0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}"));
				String timeStamp = ValuesEmulator.getString(request, "TimeStamp");
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
				try {
	                simpleDateFormat.parse(timeStamp);
                } catch (ParseException e) {
	               Assert.fail("time stamp is not in correct format");
                }
				String senderID = ValuesEmulator.getString(request, CoreConstants.CORE_SENDER_ID);
				Assert.assertEquals(actualSenderId, senderID);
				String receiverID = ValuesEmulator.getString(request, CoreConstants.CORE_RECEIVER_ID);
				Assert.assertEquals(actualReceiverId, receiverID);
				String coreRuleVersion = ValuesEmulator.getString(request, "CORERuleVersion");
				Assert.assertEquals("2.2.0", coreRuleVersion);
				String payload = ValuesEmulator.getString(request, "Payload");
				Assert.assertEquals(actualPayload, payload);
				
				String url = ValuesEmulator.getString(iData, "_url");
				Assert.assertEquals(actualURL, url);
				
				return request;
			}
		};
		
		new Expectations() {
			{
				tnServices
				        .submitMessage((IData) any, anyString, anyString, anyString, anyString, anyString, anyString, anyString, (SecurityAuthObject) any);
				tnServices.log((TNActivityLogType) any, anyString, anyString);
				tnServices.updateStatus(anyString, anyString, anyString);
				new TNServices(); minTimes = 0;
				tnServices.setDocTypesRepo((DocTypesRepo) any); minTimes = 0;
				tnServices.updateStatus(anyString, anyString, anyString);
				tnServices.log((TNActivityLogType) any, anyString, anyString);
				tnServices
				        .submitMessage((IData) any, anyString, anyString, anyString, anyString, anyString, anyString, anyString, (SecurityAuthObject) any);
				tnServices.relateDocuments((BizDocEnvelope) any, (BizDocEnvelope) any, anyString); minTimes = 0;
				tnServices.invokeProcessingRule((BizDocEnvelope) any);minTimes = 0;
			}
		};
		
		
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD, "SOAP");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, actualMessageType);
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, actualPayload);
		ValuesEmulator.put(input, CoreConstants.CORE_PROCESSING_MODE, actualProcessingMode);
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, actualSenderId);
		ValuesEmulator.put(input, CoreConstants.CORE_RECEIVER_ID, actualReceiverId);
		ValuesEmulator.put(input, CoreConstants.CORE_URL, actualURL);
		ValuesEmulator.put(input, actualProcessingMode, actualProcessingMode);
		try {
			ts.send(input, "service");
		} catch (Exception e) {
			Assert.assertEquals("Response message is empty", e.getLocalizedMessage());
			Assert.assertTrue(true);
		}
	}
	
	@Test
	public void testSendShouldProcessResponseAndAddToTNFor270_271Flow(@Mocked final TNServices tnServices) throws Exception {
		
		final String actualMessageType = "X12_270_Request_005010X279A1";
		final String actualProcessingMode = "RealTime";
		final String actualSenderId = "sender";
		final String actualReceiverId = "receiver";
		final String actualPayload = "message";
		final String actualURL = CoreConstants.CORE_URL;
		
		final String resPayloadType = "X12_270_Response_005010X279A1";
		final String resPayload = "271 message";
		new MockUp<TransportUtils>() {
			@Mock
			public IData executeService(String serviceName, IData iData)
			{
				IData response = IDataFactory.create();
				ValuesEmulator.put(response, CoreConstants.CORE_PAYLOAD_TYPE, resPayloadType);
				ValuesEmulator.put(response, CoreConstants.CORE_PROCESSING_MODE, actualProcessingMode);
				ValuesEmulator.put(response, CoreConstants.CORE_SENDER_ID, actualReceiverId);
				ValuesEmulator.put(response, CoreConstants.CORE_RECEIVER_ID, actualSenderId);
				ValuesEmulator.put(response, "Payload", resPayload);
				ValuesEmulator.put(response, CoreConstants.CORE_PAYLOAD_ID, UUID.randomUUID().toString());
				ValuesEmulator.put(iData, "ns1:COREEnvelopeRealTimeResponse", response);
				return response;
			}
		};
		
		new Expectations() {
			{
				tnServices
				        .submitMessage((IData) any, actualSenderId, actualReceiverId, actualPayload, actualMessageType, actualProcessingMode, CoreTransactionStatus.CREATED, null, (SecurityAuthObject) any);
				tnServices.log(TNActivityLogType.MESSAGE, anyString, anyString);
				tnServices.updateStatus(anyString, CoreTransactionStatus.WAITING_FOR_RESPONSE, null); minTimes = 0;
				new TNServices(); minTimes = 0;
				tnServices.setDocTypesRepo((DocTypesRepo) any); minTimes = 0;
				tnServices.updateStatus(anyString, CoreTransactionStatus.RESPONSE_RECEIVED, TNTransactionStatus.STATUS_DONE);minTimes = 0;
				tnServices.log(TNActivityLogType.MESSAGE, anyString, anyString);
				tnServices
				        .submitMessage((IData) any, actualReceiverId, actualSenderId, resPayload, resPayloadType, actualProcessingMode, CoreTransactionStatus.RESPONSE, TNTransactionStatus.STATUS_DONE, (SecurityAuthObject) any);minTimes = 0;
				tnServices.relateDocuments((BizDocEnvelope) any, (BizDocEnvelope) any, anyString);minTimes = 0;
				tnServices.invokeProcessingRule((BizDocEnvelope) any);minTimes = 0;
			}
		};
		
		
		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD, "SOAP");
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, actualMessageType);
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, actualPayload);
		ValuesEmulator.put(input, CoreConstants.CORE_PROCESSING_MODE, actualProcessingMode);
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, actualSenderId);
		ValuesEmulator.put(input, CoreConstants.CORE_RECEIVER_ID, actualReceiverId);
		ValuesEmulator.put(input, CoreConstants.CORE_URL, actualURL);
		ValuesEmulator.put(input, actualProcessingMode, actualProcessingMode);
			ts.send(input, "service");
		
		Assert.assertEquals(resPayload,ValuesEmulator.getString(input, "responseMessage"));
		Assert.assertEquals(resPayloadType,ValuesEmulator.getString(input, "responseMessageType"));
		Assert.assertEquals(false,ValuesEmulator.getBoolean(input, "isEnvelopeError"));
		Assert.assertEquals(false,ValuesEmulator.getBoolean(input, "isFaultError"));
		
	}
	


	@Test
	public void testReceiveAndValidateEnvelope() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_SUCCESS, responseObj.getErrorObject().getErrorCode());
	}

	@Test
	public void testcoreResponseIDateConversion() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_SUCCESS, responseObj.getErrorObject().getErrorCode());
		IData responseIData = responseObj.getResponseCoreIData();
		Assert.assertNotNull(ValuesEmulator.get(responseIData, CoreConstants.CORE_PAYLOAD_ID));
	}

	@Test
	public void testReceiveEnvelopeWithMessageTypeError() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD_TYPE, "X12_270_Request_005010X279A2");
			ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_ILLEGAL, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_PAYLOAD_TYPE, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithMessageTypeEmpty() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD_TYPE, "");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_REQUIRED, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_PAYLOAD_TYPE, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithProcessingModeError() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_PROCESSING_MODE, "MultiTime");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_ILLEGAL, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_PROCESSING_MODE, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithProcessingModeEmpty() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_PROCESSING_MODE, "");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_REQUIRED, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_PROCESSING_MODE, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithSenderIDError() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_SENDER_ID,
		        "MultiTime123456712345678987654321234567898765432123456789");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_ILLEGAL, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_SENDER_ID, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithSenderIDEmty() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_SENDER_ID, "");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_REQUIRED, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_SENDER_ID, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithRecevierIDError() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_RECEIVER_ID,
		        "MultiTime123456712345678987654321234567898765432123456789");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_ILLEGAL, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_RECEIVER_ID, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithRecevierIDEmpty() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_RECEIVER_ID, "");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_REQUIRED, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_RECEIVER_ID, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithTimeStampError() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_TIME_STAMP, "2015-07-26");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_ILLEGAL, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_TIME_STAMP, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithTimeStampEmpty() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_TIME_STAMP, "");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_REQUIRED, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_TIME_STAMP, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithCoreRuleVersionError() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_CORERULE_VERSION, "2.2.1");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_VERSION_MISMATCH, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_CORERULE_VERSION, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void testReceiveEnvelopeWithCoreRuleVersionEmpty() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_CORERULE_VERSION, "");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = new CoreRealTimeMessgValidator().validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_REQUIRED, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_CORERULE_VERSION, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void test999ReceiveEnvelopeWithoutTA1OrIAError() throws Exception {
		HIPAABaseTest.mockServer();
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, "");
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		CoreValidator coreValidator = new CoreRealTimeMessgValidator();
		ResponseCoreObject responseObj = coreValidator.validateMessage(input);
		coreValidator.validateAndAdd999MessageIfError(responseObj);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_NOTUNDERSTOOD, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_PAYLOAD, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void test999ReceiveSOAPEnvelopeWithPayloadError() throws Exception {
		HIPAABaseTest.mockServer();
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		String payload = HIPAAXMLUtils.readFromFile(HIPAABaseTest.Parser_TestData + "ValidFieldRepeatWithDifferentQualifier.txt");
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, payload);
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		CoreValidator coreValidator = CoreValidatorFactory.getCoreMessgValidator(CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		ResponseCoreObject responseObj = coreValidator.validateMessage(input);
		coreValidator.validateAndAdd999MessageIfError(responseObj);
		Assert.assertEquals(CoreConstants.CORE_SUCCESS, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_999_RESPONSE, responseObj.getErrorObject().getErrorElementName());
	}

	@Test
	public void test999ReceiveHTTPEnvelopeWithPayloadError() throws Exception {
		HIPAABaseTest.mockServer();
		String requestMessageType = CoreConstants.CORE_REALTIME_HTTP_REQUEST;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		String payload = HIPAAXMLUtils.readFromFile(HIPAABaseTest.Parser_TestData + "ValidFieldRepeatWithDifferentQualifier.txt");
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, payload);
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_HTTP_REQUEST);
		CoreValidator coreValidator = CoreValidatorFactory.getCoreMessgValidator(CoreConstants.CORE_REALTIME_HTTP_REQUEST);
		ResponseCoreObject responseObj = coreValidator.validateMessage(input);
		coreValidator.validateAndAdd999MessageIfError(responseObj);
		Assert.assertEquals(CoreConstants.CORE_SUCCESS, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_999_RESPONSE, responseObj.getErrorObject().getErrorElementName());
	}
	
	@Test
	public void test999ReceiveHTTPEnvelopeWithInputError() throws Exception {
		HIPAABaseTest.mockServer();
		String requestMessageType = CoreConstants.CORE_REALTIME_HTTP_REQUEST;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		String payload = HIPAAXMLUtils.readFromFile(HIPAABaseTest.Parser_TestData + "ValidFieldRepeatWithDifferentQualifier.txt");
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, payload);
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_HTTP_REQUEST);
		ValuesEmulator.remove(input, CoreConstants.CORE_REALTIME_HTTP_REQUEST);
		CoreValidator coreValidator = new CoreRealTimeHTTPMsgValidator();
		ResponseCoreObject responseObj = coreValidator.validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_ILLEGAL, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_REALTIME_HTTP_REQUEST, responseObj.getErrorObject().getErrorElementName());
		Assert.assertNull(responseObj.getRequestCoreObject());
	}

	@Test
	public void test999ReceiveSOAPEnvelopeWithInputError() throws Exception {
		HIPAABaseTest.mockServer();
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		String payload = HIPAAXMLUtils.readFromFile(HIPAABaseTest.Parser_TestData + "ValidFieldRepeatWithDifferentQualifier.txt");
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, payload);
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, requestMessageType);
		ValuesEmulator.remove(input, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		CoreValidator coreValidator = CoreValidatorFactory.getCoreMessgValidator(requestMessageType);
		ResponseCoreObject responseObj = coreValidator.validateMessage(input);
		Assert.assertEquals(CoreConstants.CORE_FAILURE_ILLEGAL, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(requestMessageType, responseObj.getErrorObject().getErrorElementName());
		Assert.assertNull(responseObj.getRequestCoreObject());
	}

	@Test
	public void testTA1ReceiveEnvelopeWithPayloadError() throws Exception {
		String requestMessageType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		IData input = createInput(requestMessageType);
		IData request = (IData) ValuesEmulator.get(input, requestMessageType);
		String payload =
		        "ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*021126*1037*^*00401*000031033*0*T*:~GS*HR*Sample Sen*Sample Rec*20021126*1037*123456*X*004010X093A1~ST*276*0001*005010X279A1~BHT*0010*13**20021126~HL*1**20*1~NM1*PR*2*ABC INSURANCE*****PI*12345~HL*2*1*21*1~NM1*41*2*XYZ SERVICE*****46*X67E~HL*3*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*987666~HL*4*3*22*0~DMG*D8*19201210*M~NM1*QC*1*SMITH*FRED****MI*123456789A~TRN*1*1625032606~REF*BLT*111~AMT*T3*8513.88~DTP*232*RD8*20021026-20021030~HL*5*3*22*0~DMG*D8*19201115*F~NM1*QC*1*JONES*MARY****MI*234567890A~TRN*1*1622241518~AMT*T3*7599~DTP*232*RD8*20021026-20021027~HL*6*2*19*1~NM1*1P*2*HOME HOSPITAL*****SV*124567890~HL*7*6*22*1~NM1*IL*1*MANN*JOHN****MI*345678901~HL*8*7*23~DMG*D8*19651101*M~NM1*QC*1*MANN*JOSEPH****MI*345678901-02~TRN*1*16270853402~REF*1K*961681010827~REF*BLT*131~AMT*T3*4899.5~DTP*232*RD8*20021026-20021030~SE*34*0001~GE*1*123456~IEA*1*000031033~";
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, payload);
		ValuesEmulator.put(input, CoreConstants.CORE_ENVELOPE_TYPE, CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE);
		CoreValidator coreValidator = new CoreRealTimeMessgValidator();
		ResponseCoreObject responseObj = coreValidator.validateMessage(input);
		coreValidator.validateAndAdd999MessageIfError(responseObj);
		Assert.assertEquals(CoreConstants.CORE_SUCCESS, responseObj.getErrorObject().getErrorCode());
		Assert.assertEquals(CoreConstants.CORE_TA1_RESPONSE, responseObj.getErrorObject().getErrorElementName());
	}

	private IData createInput(String requestMessageType) {
		final String actualMessageType = CoreConstants.CORE_270_REQUEST;
		final String actualProcessingMode = CoreConstants.CORE_REAL_TIME;
		final String actualSenderId = "123456789";
		final String actualReceiverId = "987654321";
		final String actualPayload = "message";
		final String actualURL = CoreConstants.CORE_URL;

		IData request = IDataFactory.create();
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD_TYPE, actualMessageType);
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, actualPayload);
		ValuesEmulator.put(request, CoreConstants.CORE_PROCESSING_MODE, actualProcessingMode);
		ValuesEmulator.put(request, CoreConstants.CORE_SENDER_ID, actualSenderId);
		ValuesEmulator.put(request, CoreConstants.CORE_RECEIVER_ID, actualReceiverId);
		ValuesEmulator.put(request, CoreConstants.CORE_URL, actualURL);
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD_ID, UUID.randomUUID().toString());
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CoreConstants.CORE_TIMESTAMP_FORMAT);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone(CoreConstants.CORE_TIMESTAMP_TIMEZONE));
		ValuesEmulator.put(request, CoreConstants.CORE_TIME_STAMP, simpleDateFormat.format(new Date()));
		ValuesEmulator.put(request, CoreConstants.CORE_CORERULE_VERSION, "2.2.0");

		IData input = IDataFactory.create();
		ValuesEmulator.put(input, requestMessageType, request);

		IData authData = IDataFactory.create();
		IData authMessageData = IDataFactory.create();
		ValuesEmulator.put(authMessageData, "user", "Administrator");
		ValuesEmulator.put(authMessageData, "pass", "manage");
		ValuesEmulator.put(authData, "message", authMessageData);
		ValuesEmulator.put(authData, "transport", authMessageData);
		ValuesEmulator.put(input, "auth", authData);
		ValuesEmulator.put(input, "_url", actualURL);

		return input;
	}

	@Test
	public void testSendHTTPMessageAndProcessResponseAndAddToTNFor270_271Flow(@Mocked final TNServices tnServices) throws Exception {

		final String actualMessageType = "X12_270_Request_005010X279A1";
		final String actualProcessingMode = "RealTime";
		final String actualSenderId = "sender";
		final String actualReceiverId = "receiver";
		final String actualPayload = "message";
		final String actualURL = CoreConstants.CORE_URL;
		final String envelopeStandard = "HTTP";
		final String resPayloadType = "X12_271_Response_005010X279A1";
		final String resPayload = "271 HIPAA Core Response message";

		new MockUp<TransportUtils>() {
			@Mock
			public IData executeService(final String serviceName, final IData iData) {
				InputStream fileStream = null;
				try {
					fileStream = HIPAAXMLUtils.readFileDataAsStream(httpResponseFile);
					IData errorStreamIData = IDataFactory.create();
					ValuesEmulator.put(errorStreamIData, CoreConstants.MIME_STREAM, fileStream);
					ValuesEmulator.put(iData, CoreConstants.HTTP_BODY, errorStreamIData);
					IData headerData = IDataFactory.create();
					ValuesEmulator.put(headerData, CoreConstants.HTTP_STATUS, "200");
					ValuesEmulator.put(headerData, CoreConstants.HTTP_STATUS_MESSAGE, "OK");
					ValuesEmulator.put(iData, CoreConstants.IS_CONN_INPUT_HEADER, headerData);
				} catch (FileNotFoundException e) {
					e.printStackTrace();
				}
				return iData;
			}
		};

		new Expectations() {
			{
				tnServices
				        .submitMessage((IData) any, actualSenderId, actualReceiverId, actualPayload, actualMessageType, actualProcessingMode, CoreTransactionStatus.CREATED, null, (SecurityAuthObject) any);
				tnServices.log(TNActivityLogType.MESSAGE, anyString, anyString);
				tnServices.updateStatus(anyString, CoreTransactionStatus.WAITING_FOR_RESPONSE, null);
				new TNServices();
				minTimes = 0;
				tnServices.setDocTypesRepo((DocTypesRepo) any);
				minTimes = 0;
				tnServices.updateStatus(anyString, CoreTransactionStatus.RESPONSE_RECEIVED, TNTransactionStatus.STATUS_DONE);
				tnServices.log(TNActivityLogType.MESSAGE, anyString, anyString);
				tnServices
				        .submitMessage((IData) any, actualReceiverId, actualSenderId, resPayload, resPayloadType, actualProcessingMode, CoreTransactionStatus.RESPONSE, TNTransactionStatus.STATUS_DONE, (SecurityAuthObject) any);
				tnServices.relateDocuments((BizDocEnvelope) any, (BizDocEnvelope) any, anyString);
				tnServices.invokeProcessingRule((BizDocEnvelope) any);
			}
		};

		IData input = IDataFactory.create();
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_ENVELOPE_STANDARD, envelopeStandard);
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE_TYPE, actualMessageType);
		ValuesEmulator.put(input, CoreConstants.CORE_INPUT_MESSAGE, actualPayload);
		ValuesEmulator.put(input, CoreConstants.CORE_PROCESSING_MODE, actualProcessingMode);
		ValuesEmulator.put(input, CoreConstants.CORE_SENDER_ID, actualSenderId);
		ValuesEmulator.put(input, CoreConstants.CORE_RECEIVER_ID, actualReceiverId);
		ValuesEmulator.put(input, CoreConstants.CORE_URL, actualURL);
		ValuesEmulator.put(input, actualProcessingMode, actualProcessingMode);
		IData auth = IDataFactory.create();
		IData authTransportData = IDataFactory.create();

		ValuesEmulator.put(authTransportData, CoreConstants.CORE_USERNAME, "Administrator");
		ValuesEmulator.put(authTransportData, CoreConstants.CORE_PASSWORD, "manage");
		ValuesEmulator.put(auth, CoreConstants.CORE_TRANSPORT_AUTH, authTransportData);
		ValuesEmulator.put(input, CoreConstants.CORE_AUTHENTICATION, auth);
		ts.send(input, "service");
		Assert.assertEquals(resPayload, ValuesEmulator.getString(input, CoreConstants.CORE_OUTPUT_RESPONSE_MESSAGE));
		Assert.assertEquals(resPayloadType, ValuesEmulator.getString(input, CoreConstants.CORE_OUTPUT_RESPONSE_MESSAGE_TYPE));
		Assert.assertEquals(false, ValuesEmulator.getBoolean(input, CoreConstants.CORE_OUTPUT_ISENVELOPE_ERROR));
		Assert.assertEquals("200", ValuesEmulator.getString(input, CoreConstants.HTTP_STATUS_CODE));
	}

	@Test
	public void testProcessHTTPErrorResponseAndAddToTNFor270_271Flow(@Mocked final TNServices tnServices) throws Exception {

		final String resPayloadType = CoreConstants.CORE_ENVELOPE_ERROR;
		final String resErrorMessage = "PayloadType \"X12_270_Request_003010X279A1\" is unknown.";

		IData errorResponseData = IDataFactory.create();
		InputStream fileStream = HIPAAXMLUtils.readFileDataAsStream(httpErrorResponseFile);
		IData errorStreamIData = IDataFactory.create();
		ValuesEmulator.put(errorStreamIData, CoreConstants.MIME_STREAM, fileStream);
		ValuesEmulator.put(errorResponseData, CoreConstants.HTTP_BODY, errorStreamIData);
		IData headerData = IDataFactory.create();
		ValuesEmulator.put(headerData, CoreConstants.HTTP_STATUS, "200");
		ValuesEmulator.put(headerData, CoreConstants.HTTP_STATUS_MESSAGE, "OK");
		ValuesEmulator.put(errorResponseData, CoreConstants.IS_CONN_INPUT_HEADER, headerData);
		IData inputPipeline = IDataFactory.create();

		CoreHTTPResponseProcessor responseProcessor = new CoreHTTPResponseProcessor(CoreServicesFactory.getTnServices());
		responseProcessor.handleHTTPResponse(errorResponseData, inputPipeline);

		Assert.assertEquals(resErrorMessage, ValuesEmulator.getString(inputPipeline, CoreConstants.CORE_OUTPUT_ERRORMESSAGE));
		Assert.assertEquals(resPayloadType, ValuesEmulator.getString(inputPipeline, CoreConstants.CORE_OUTPUT_RESPONSE_MESSAGE_TYPE));
		Assert.assertEquals(true, ValuesEmulator.getBoolean(inputPipeline, CoreConstants.CORE_OUTPUT_ISENVELOPE_ERROR));
		Assert.assertEquals("200", ValuesEmulator.getString(inputPipeline, CoreConstants.HTTP_STATUS_CODE));
	}

	@Test
	public void testProcessHTTPErrorResponseAndAddToTNFor270_271Flow_1(@Mocked final TNServices tnServices) throws Exception {
		IData errorResponseData = IDataFactory.create();
		InputStream fileStream = HIPAAXMLUtils.readFileDataAsStream(httpErrorResponseFile);
		IData errorStreamIData = IDataFactory.create();
		ValuesEmulator.put(errorStreamIData, CoreConstants.MIME_STREAM, fileStream);
		ValuesEmulator.put(errorResponseData, CoreConstants.HTTP_BODY, errorStreamIData);
		IData headerData = IDataFactory.create();
		ValuesEmulator.put(headerData, CoreConstants.HTTP_STATUS_MESSAGE, "OK");
		ValuesEmulator.put(errorResponseData, CoreConstants.IS_CONN_INPUT_HEADER, headerData);
		IData inputPipeline = IDataFactory.create();
		CoreHTTPResponseProcessor responseProcessor =
		        (CoreHTTPResponseProcessor) ResponseProcessors.getResponseProcessor(CoreConstants.CORE_REALTIME__HTTP_RESPONSE);
		responseProcessor.handleHTTPResponse(errorResponseData, inputPipeline);
		Assert.assertEquals(CoreConstants.CORE_UNKNOWN_ERROR, ValuesEmulator.getString(inputPipeline, CoreConstants.CORE_OUTPUT_ERRORCODE));
		Assert.assertNotNull(ValuesEmulator.getString(inputPipeline, CoreConstants.CORE_OUTPUT_ERRORMESSAGE));

	}

	@Test
	public void testProcessHTTPErrorResponseAndAddToTNFor270_271Flow_2(@Mocked final TNServices tnServices) throws Exception {
		IData errorResponseData = IDataFactory.create();
		InputStream fileStream = HIPAAXMLUtils.readFileDataAsStream(httpErrorResponseFile);
		IData errorStreamIData = IDataFactory.create();
		ValuesEmulator.put(errorStreamIData, CoreConstants.MIME_STREAM, fileStream);
		IData headerData = IDataFactory.create();
		ValuesEmulator.put(headerData, CoreConstants.HTTP_STATUS_MESSAGE, "OK");
		ValuesEmulator.put(errorResponseData, CoreConstants.IS_CONN_INPUT_HEADER, headerData);
		IData inputPipeline = IDataFactory.create();
		CoreHTTPResponseProcessor responseProcessor =
		        (CoreHTTPResponseProcessor) ResponseProcessors.getResponseProcessor(CoreConstants.CORE_REALTIME__HTTP_RESPONSE);
		responseProcessor.handleHTTPResponse(errorResponseData, inputPipeline);
		Assert.assertEquals(CoreConstants.CORE_UNKNOWN_ERROR, ValuesEmulator.getString(inputPipeline, CoreConstants.CORE_OUTPUT_ERRORCODE));
		Assert.assertNotNull(ValuesEmulator.getString(inputPipeline, CoreConstants.CORE_OUTPUT_ERRORMESSAGE));

	}

}
