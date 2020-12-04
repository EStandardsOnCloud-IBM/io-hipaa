package com.softwareag.estd.hipaa.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import com.softwareag.estd.hipaa.core.logging.CoreLogMessages;

public final class CoreConstants {
	public static final String CORE_SUCCESS = "Success";
	public static final String CORE_FAILURE_ILLEGAL = "Illegal";
	public static final String CORE_FAILURE_REQUIRED = "Required";
	public static final String CORE_FAILURE_EMPTY_FIELD = "Empty";
	public static final String CORE_FAILURE_NOT_SUPPORTED = "NotSupported";
	public static final String CORE_FAILURE_VERSION_MISMATCH = "VersionMismatch";
	public static final String CORE_FAILURE_NOTUNDERSTOOD = "NotUnderstood";
	public static final String CORE_FAILURE_CHECKSUM_MISMATCH = "ChecksumMismatched";
	public static final String CORE_FAULT_SENDER = "Sender";
	public static final String CORE_FAULT_RECEIVER = "Receiver";
	public static final String CORE_FAILURE_UNAUTHORIZED = "UnAuthorized";

	// Send service inputs
	public static final String CORE_INPUT_ENVELOPE_STANDARD = "EnvelopeStandard";
	public static final String CORE_INPUT_MESSAGE_TYPE = "InputMessageType";
	public static final String CORE_INPUT_MESSAGE = "InputMessage";
	public static final String CORE_MESSAGE = "Message";
	public static final String CORE_AUTHENTICATION = "Authentication";
	// changing value should change input enum option of respective IS services.
	public static final String CORE_270_REQUEST = "X12_270_Request_005010X279A1";
	public static final String CORE_URL = "URL";
	public static final String CORE_REAL_TIME = "RealTime";
	public static final String CORE_271_RESPONSE = "X12_271_Response_005010X279A1";
	public static final String CORE_999_RESPONSE = "X12_999_Response_005010X231A1";
	public static final String CORE_997_RESPONSE = "X12_997_Response_005010X231A3";
	public static final String CORE_TA1_RESPONSE = "X12_TA1_Response_00501X231A1";
	public static final String CORE_UNKNOWN = "HIPAA Core Unknown";
	public static final String CORE_999_ERROR = "CORE_999_ERROR";
	public static final String CORE_RESPONSE_TYPE = "Response Type";

	public static final String CORE_OUTPUT_RESPONSE_MESSAGE_TYPE = "responseMessageType";
	public static final String CORE_OUTPUT_RESPONSE_MESSAGE = "responseMessage";
	public static final String CORE_OUTPUT_ERRORCODE = "errorCode";
	public static final String CORE_OUTPUT_ERRORMESSAGE = "errorMessage";
	public static final String CORE_OUTPUT_FAULT = "fault";
	public static final String CORE_OUTPUT_ISENVELOPE_ERROR = "isEnvelopeError";
	public static final String CORE_OUTPUT_ISFAULT = "isFault";

	public static final String CORE_ENVELOPE_SOAP = "SOAP";
	public static final String CORE_ENVELOPE_HTTP = "HTTP";

	public static final String CORE_ENVELOPE_ERROR = "CoreEnvelopeError";
	public static final String CORE_ENVELOPE_TYPE = "CoreEnvelopeType";
	public static final String CORE_UNKNOWN_ERROR = "CoreUnknownError";

	public static final String CORE_REALTIME_REQUEST_ENVELOPE = "ns1:COREEnvelopeRealTimeRequest";
	public static final String CORE_REALTIME_RESPONSE_ENVELOPE = "ns1:COREEnvelopeRealTimeResponse";
	public static final String CORE_REALTIME_HTTP_REQUEST = "COREEnvelopeRealTimeHTTPRequest";
	public static final String CORE_REALTIME__HTTP_RESPONSE = "COREEnvelopeRealTimeHTTPResponse";
	public static final String CORE_PAYLOAD_TYPE = "PayloadType";
	public static final String CORE_PROCESSING_MODE = "ProcessingMode";
	public static final String CORE_PAYLOAD_ID = "PayloadID";
	public static final String CORE_TIME_STAMP = "TimeStamp";
	public static final String CORE_TIMESTAMP_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
	public static final String CORE_TIMESTAMP_TIMEZONE = "GMT";
	public static final String CORE_SENDER_ID = "SenderID";
	public static final String CORE_RECEIVER_ID = "ReceiverID";
	public static final String CORE_CORERULE_VERSION = "CORERuleVersion";
	public static final String CORE_PAYLOAD = "Payload";
	public static final String CORE_PAYLOAD_LENGTH = "PayloadLength";
	public static final String CORE_CHECKSUM = "CheckSum";
	public static final String CORE_USERNAME = "UserName";
	public static final String CORE_PASSWORD = "Password";
	public static final String CORE_ERROR_CODE = "ErrorCode";
	public static final String CORE_ERROR_MESSAGE = "ErrorMessage";
	public static final String CONTROL_VERSION = "00501";
	public static final String CORE_TRANSPORT_AUTH = "Transport";
	public static final String CORE_RESPONSE_PAYLOAD = "ResponsePayload";
	public static final String CORE_RESPONSE_TIMEOUT = "Response Timeout";


	// IS Connector input
	public static final String IS_CONN_INPUT_AUTH = "auth";
	public static final String IS_CONN_INPUT_MESSAGE_AUTH = "message";
	public static final String IS_CONN_INPUT_TRANSPORT = "transport";
	public static final String IS_CONN_INPUT_PASS = "pass";
	public static final String IS_CONN_INPUT_USER = "user";
	public static final String IS_CONN_INPUT_TYPE = "type";
	public static final String IS_CONN_INPUT_URL = "url";
	public static final String IS_CONN_INPUT_METHOD = "method";
	public static final String IS_CONN_INPUT_LOADAS = "loadAs";
	public static final String IS_CONN_INPUT_DATA = "data";
	public static final String IS_CONN_INPUT_HEADERS = "headers";
	public static final String IS_CONN_INPUT_HEADER = "header";

	public static final String IS_CONN_OUTPUT_SOAPHEADERS = "soapHeaders";
	public static final String IS_CONN_OUTPUT_SOAPHEADERS_SECURITY = "HDRDOC1:Security";
	public static final String IS_CONN_OUTPUT_SOAP_SECURITY_USERNAMETOKEN = "wsse:UsernameToken";
	public static final String IS_CONN_OUTPUT_SOAP_SECURITY_USERNAME = "wsse:Username";
	public static final String IS_CONN_OUTPUT_SOAP_SECURITY_PASSWORD = "wsse:Password";
	public static final String IS_CONN_OUTPUT_SOAP_SECURITY_PASSWORD_VALUE = "*body";

	// IS public service inputs
	public static final String IS_SERVICE_RESPONSE_STREAM = "responseStream";
	public static final String IS_SERVICE_CONTENT_TYPE = "contentType";

	// HTTP MIME-constants
	public static final String MIME_FORM_DATA = "form-data";
	public static final String MIME_STREAM = "stream";
	public static final String MIME_CONTENT_TYPE = "Content-Type";
	public static final int MIME_DEFAULT_BUFFER_SIZE = 1024;
	public static final String MIME_CONTENT_DISPOSITION = "Content-Disposition";
	public static final String MIME_VERSION = "MIME-Version";
	public static final String MIME_MULTIPART_RELATED = "multipart/related";
	public static final String MIME_HEADER_NAME = "name=";
	public static final String MIME_CONTENTSTREAM = "contentStream";

	public static final String HTTP_STATUS_MESSAGE = "statusMessage";
	public static final String HTTP_BODY = "body";
	public static final String HTTP_STATUS_CODE = "statusCode";
	public static final String HTTP_STATUS = "status";
	public static final Object HTTP_STATUS_200 = "200";

	public static final String CORE_SEND_CONNECTOR_REALTIME =
	        "wm.estd.hipaa.core.connectors:CORETransactions_RealTimeTransaction";
	public static final String CORE_SECURITY_SEND_CONNECTOR_REALTIME =
	        "wm.estd.hipaa.core.send_security_auth_.connectors:CORETransactions_RealTimeTransaction";
	public static final HashMap<String, String> allowedPayloadType = new HashMap<String, String>() {
		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;

		{
			put(CORE_270_REQUEST, CORE_271_RESPONSE);
			put(CORE_999_RESPONSE, CORE_999_RESPONSE);
			put(CORE_TA1_RESPONSE, CORE_TA1_RESPONSE);
		}
	};

	public static final HashMap<String, Integer> allErrors = new HashMap<String, Integer>() {
		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;

		{
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE,
			        CoreLogMessages.ILLEGAL_MESSAGE);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_REALTIME_HTTP_REQUEST, CoreLogMessages.ILLEGAL_MESSAGE);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_PAYLOAD_TYPE,
			        CoreLogMessages.ILLEGAL_PAYLOADTYPE);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_PROCESSING_MODE,
			        CoreLogMessages.ILLEGAL_PROCESSINGMODE);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_PAYLOAD_ID, CoreLogMessages.ILLEGAL_PAYLOADID);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_PAYLOAD, CoreLogMessages.ILLEGAL_PAYLOAD);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_SENDER_ID, CoreLogMessages.ILLEGAL_SENDERID);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_RECEIVER_ID, CoreLogMessages.ILLEGAL_RECEIVERID);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_TIME_STAMP, CoreLogMessages.ILLEGAL_TIME_STAMP);
			put(CoreConstants.CORE_FAILURE_ILLEGAL + CoreConstants.CORE_CHECKSUM, CoreLogMessages.ILLEGAL_CHECKSUM);
			put(CoreConstants.CORE_FAILURE_VERSION_MISMATCH + CoreConstants.CORE_CORERULE_VERSION,
			        CoreLogMessages.VERSION_MISMATCH);

			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_PAYLOAD_TYPE, CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_PROCESSING_MODE,
			        CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_USERNAME, CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_PAYLOAD_ID, CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_SENDER_ID, CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_RECEIVER_ID, CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_TIME_STAMP, CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_CHECKSUM, CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_CORERULE_VERSION,
			        CoreLogMessages.REQUIRED_FIELD);
			put(CoreConstants.CORE_FAILURE_REQUIRED + CoreConstants.CORE_CORERULE_VERSION, CoreLogMessages.REQUIRED_FIELD);

			put(CoreConstants.CORE_FAILURE_NOTUNDERSTOOD + CoreConstants.CORE_PAYLOAD, CoreLogMessages.ILLEGAL_PAYLOAD);

			put(CoreConstants.CORE_FAILURE_UNAUTHORIZED + CoreConstants.CORE_USERNAME, CoreLogMessages.UNAUTHORIZED);
		}
	};
	public static final ArrayList<String> allowedProcessingMode = new ArrayList<String>(Arrays.asList("RealTime",
	        "Batch"));
	public static final ArrayList<String> allowedCoreRuleVersion = new ArrayList<String>(Arrays.asList("2.2.0"));
	public static final String DOCTYPE = "doctype";
}
