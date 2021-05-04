package com.softwareag.estd.hipaa.core.validators;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.UUID;

import javax.mail.BodyPart;
import javax.mail.MessagingException;
import javax.mail.internet.InternetHeaders;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;
import javax.xml.bind.DatatypeConverter;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.logging.CoreLogMessages;
import com.softwareag.estd.hipaa.core.logging.CoreLogger;
import com.softwareag.estd.hipaa.core.message.ErrorCoreObject;
import com.softwareag.estd.hipaa.core.message.RequestCoreObject;
import com.softwareag.estd.hipaa.core.message.ResponseCoreObject;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.webmethods.sc.StringUtils;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

/**
 * Utility class for core message use cases
 * 
 * @author krna
 */
public class CoreValidatorUtils {

	private static BaseLogger LOGGER = LoggerFactory.getCoreLogger();
	/**
	 * Validates each of the generic elements in the core message envelope for null and empty. If there is an
	 * error, sets the error object of the response object with error code and error message
	 * 
	 * @param RequestCore
	 *            object
	 * @return ErrorCore object of the responseCore object.
	 */
	public static ErrorCoreObject validateGenericFieldsForNull(RequestCoreObject requestBodyObject,
	        ResponseCoreObject responseObj) {
		LOGGER.logDebug("validateGenericFieldsForNull():- Validating genericFields for null value");
		ErrorCoreObject errorObject = responseObj.getErrorObject();
		if (!errorObject.isSuccess()) {
			// There is already an error
			return errorObject;
		}
		errorObject.setErrorCode(CoreConstants.CORE_FAILURE_REQUIRED);
		if (HipaaStringUtils.isEmpty(requestBodyObject.getPayloadType())) {
			return setErrorObject(errorObject, CoreConstants.CORE_PAYLOAD_TYPE, "", "");
		}
		if (HipaaStringUtils.isEmpty(requestBodyObject.getPayload())) {
			errorObject.setErrorCode(CoreConstants.CORE_FAILURE_ILLEGAL);
			return setErrorObject(errorObject, CoreConstants.CORE_PAYLOAD, "", "");
		}
		if (HipaaStringUtils.isEmpty(requestBodyObject.getProcessingMode())) {
			return setErrorObject(errorObject, CoreConstants.CORE_PROCESSING_MODE, "", "");
		}
		if (HipaaStringUtils.isEmpty(requestBodyObject.getPayloadId())) {
			return setErrorObject(errorObject, CoreConstants.CORE_PAYLOAD_ID, "", "");
		}
		if (HipaaStringUtils.isEmpty(requestBodyObject.getTimeStamp())) {
			return setErrorObject(errorObject, CoreConstants.CORE_TIME_STAMP, "", "");
		}
		if (HipaaStringUtils.isEmpty(requestBodyObject.getSenderID())) {
			return setErrorObject(errorObject, CoreConstants.CORE_SENDER_ID, "", "");
		}
		if (HipaaStringUtils.isEmpty(requestBodyObject.getReceiverId())) {
			return setErrorObject(errorObject, CoreConstants.CORE_RECEIVER_ID, "", "");
		}
		if (HipaaStringUtils.isEmpty(requestBodyObject.getCoreRuleVersion())) {
			return setErrorObject(errorObject, CoreConstants.CORE_CORERULE_VERSION, "", "");
		}
		if (!HipaaStringUtils.isEmpty(requestBodyObject.getPassword()) && HipaaStringUtils.isEmpty(requestBodyObject.getUserName())) {
			return setErrorObject(errorObject, CoreConstants.CORE_USERNAME, "", "");
		}
		// No error here,set it to success
		errorObject.setErrorCode(CoreConstants.CORE_SUCCESS);
		LOGGER.logDebug("Exiting validateGenericFieldsForNull()");
		return errorObject;
	}

	/**
	 * Validates each of the generic elements in the core message envelope for correct values. If there is an
	 * error, sets the error object of the response object with error code and error message
	 * 
	 * @param RequestCore
	 *            object, ResponseCore object
	 * @return ErrorCore object.
	 */

	public static ErrorCoreObject validateGenericFields(RequestCoreObject requestBodyObject,
	        ResponseCoreObject responseObj) {
		LOGGER.logDebug("validateGenericFields():- Validating genericFields for error");
		ErrorCoreObject errorObject = responseObj.getErrorObject();
		if (!errorObject.isSuccess()) {
			// There is already an error
			return errorObject;
		}
		errorObject.setErrorCode(CoreConstants.CORE_FAILURE_ILLEGAL);
		if (!CoreConstants.allowedPayloadType.containsKey(requestBodyObject.getPayloadType())) {
			return setErrorObject(errorObject, CoreConstants.CORE_PAYLOAD_TYPE, requestBodyObject.getPayloadType(),
			        HipaaStringUtils.convertMapToString(CoreConstants.allowedPayloadType));
		}
		if (!CoreConstants.allowedProcessingMode.contains(requestBodyObject.getProcessingMode())) {
			return setErrorObject(errorObject, CoreConstants.CORE_PROCESSING_MODE,
			        requestBodyObject.getProcessingMode(), CoreConstants.allowedProcessingMode.toString());
		}
		// PayloadID will conform to ISO UUID standards (described at
		// ftp://ftp.rfc-editor.org/in-notes/rfc4122.txt), with hexadecimal notation, generated using a
		// combination of local timestamp (in milliseconds) as well as the hardware (MAC) address33, to
		// ensure uniqueness.
		// TODO parse the payload ID
		try {
			// Need to see, Do we have to set the timezone to GMT
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CoreConstants.CORE_TIMESTAMP_FORMAT);
			simpleDateFormat.setTimeZone(TimeZone.getTimeZone(CoreConstants.CORE_TIMESTAMP_TIMEZONE));
			simpleDateFormat.setLenient(false);
			simpleDateFormat.parse(requestBodyObject.getTimeStamp());
			// parse generically
			DatatypeConverter.parseDateTime(requestBodyObject.getTimeStamp());
		} catch (IllegalArgumentException ex) {
			return setErrorObject(errorObject, CoreConstants.CORE_TIME_STAMP, requestBodyObject.getTimeStamp(), "");
		} catch (ParseException e) {
			return setErrorObject(errorObject, CoreConstants.CORE_TIME_STAMP, requestBodyObject.getTimeStamp(), "");
		}
		if (requestBodyObject.getSenderID().length() > 50) {
			return setErrorObject(errorObject, CoreConstants.CORE_SENDER_ID, requestBodyObject.getSenderID(), "50");
		}
		if (requestBodyObject.getReceiverId().length() > 50) {
			return setErrorObject(errorObject, CoreConstants.CORE_RECEIVER_ID, requestBodyObject.getReceiverId(), "50");
		}
		if (!CoreConstants.allowedCoreRuleVersion.contains(requestBodyObject.getCoreRuleVersion())) {
			errorObject.setErrorCode(CoreConstants.CORE_FAILURE_VERSION_MISMATCH);
			return setErrorObject(errorObject, CoreConstants.CORE_CORERULE_VERSION,
			        requestBodyObject.getCoreRuleVersion(), CoreConstants.allowedCoreRuleVersion.toString());
		}
		if (!isUUID(requestBodyObject.getPayloadId())) {
			return setErrorObject(errorObject, CoreConstants.CORE_PAYLOAD_ID, requestBodyObject.getPayloadId(), "");
		}
		// No error here,set it to success
		errorObject.setErrorCode(CoreConstants.CORE_SUCCESS);
		LOGGER.logDebug("Exiting validateGenericFields()");
		return errorObject;
	}

	private static boolean isUUID(String string) {
		try {
			UUID.fromString(string);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}

	/**
	 * Authorizes the incoming core HTTP message based on user name and password content with TN profile's
	 * delivery settings
	 * 
	 * @param RequestCoreObject
	 *            requestBodyObject,ResponseCoreObject responseObj
	 * @return ErrorCoreObject
	 */

	// Commenting the class as we don't manually do the Authorization of the incoming message
	// public static ErrorCoreObject authorizeHTTPUser(RequestCoreObject requestBodyObject, ResponseCoreObject
	// responseObj) {
	// LOGGER.logDebug("authorizeUser():- Authorizing the user");
	// ErrorCoreObject errorObject = responseObj.getErrorObject();
	// if (!errorObject.isSuccess()) {
	// // There is already an error
	// return errorObject;
	// }
	// String userName = requestBodyObject.getUserName();
	// String pass = requestBodyObject.getPassword();
	// if (HipaaStringUtils.isEmpty(userName)) {
	// errorObject.setErrorCode(CoreConstants.CORE_FAILURE_REQUIRED);
	// return setErrorObject(errorObject, CoreConstants.CORE_USERNAME, "", "");
	// }
	// if (HipaaStringUtils.isEmpty(pass)) {
	// errorObject.setErrorCode(CoreConstants.CORE_FAILURE_REQUIRED);
	// return setErrorObject(errorObject, CoreConstants.CORE_PASSWORD, "", "");
	// }
	// String senderId = requestBodyObject.getSenderID();
	// String internalId = CoreServicesFactory.getTnServices().getTNProfileID(senderId, null);
	// Destination prefferedDelivery = CoreServicesFactory.getTnServices().getTNDelivery(internalId, null);
	// String tnProfileUserName = prefferedDelivery.getUser();
	// String tnProfilePass = prefferedDelivery.getPassword();
	// if (!userName.equals(tnProfileUserName) || !tnProfilePass.equals(pass)) {
	// errorObject.setErrorCode(CoreConstants.CORE_FAILURE_UNAUTHORIZED);
	// return setErrorObject(errorObject, CoreConstants.CORE_USERNAME, userName, "");
	// }
	// return errorObject;
	// }

	/**
	 * Based on error code sets the error releated information in the error object
	 * 
	 * @param ErrorCore
	 *            object, error element name, error element value, expected value
	 * @return ErrorCore object.
	 */

	public static ErrorCoreObject setErrorObject(ErrorCoreObject errorObject, String errorElemName,
	        String errorElemValue, String expectedValue) {
		int errorId = CoreConstants.allErrors.get(errorObject.getErrorCode() + errorElemName);
		String errorMessage =
		        CoreLogger.getInstance().getMessage(errorId, errorElemValue, expectedValue, errorElemName);
		errorObject.setErrorElementName(errorElemName);
		errorObject.setErrorElementValue(errorElemValue);
		errorObject.setErrorMessage(errorMessage);
		return errorObject;
	}

	public static ErrorCoreObject setErrorObject(ErrorCoreObject errorObject, String errorElemName, String errorFieldData) {
		int errorId = CoreConstants.allErrors.get(errorObject.getErrorCode() + errorElemName);
		String errorMessage = CoreLogger.getInstance().getMessage(errorId, errorFieldData);
		errorObject.setErrorElementName(errorElemName);
		errorObject.setErrorMessage(errorMessage);
		return errorObject;
	}

	/**
	 * Creates an IData to create soap/http message from the provided core send service input
	 * 
	 * @param send
	 *            service IData input, service input type
	 * @return IData output.
	 */

	public static IData createInput(IData iData, String requestType) {
		LOGGER.logDebug("createInput():- Creating InputIData from user input");
		IData input = IDataFactory.create();
		IData request = IDataFactory.create();
		ValuesEmulator.put(input, requestType, request);
		ValuesEmulator
		        .put(request, CoreConstants.CORE_PAYLOAD_TYPE, ValuesEmulator.getString(iData, CoreConstants.CORE_INPUT_MESSAGE_TYPE));
		ValuesEmulator
		        .put(request, CoreConstants.CORE_PROCESSING_MODE, ValuesEmulator.getString(iData, CoreConstants.CORE_PROCESSING_MODE));
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD_ID, UUID.randomUUID().toString());
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
		ValuesEmulator.put(request, CoreConstants.CORE_TIME_STAMP, simpleDateFormat.format(new Date()));
		IData auth = (IData) ValuesEmulator.get(iData, CoreConstants.CORE_AUTHENTICATION);
		if (null != auth) {
			IData messageAuth = (IData) ValuesEmulator.get(auth, CoreConstants.CORE_MESSAGE);
			if (null != messageAuth) {
				String userName = ValuesEmulator.getString(messageAuth, CoreConstants.CORE_USERNAME);
				if (!StringUtils.isEmpty(userName)) {
					LOGGER.logDebug("createInput():- Adding Message AuthData");
					IData authData = IDataFactory.create();
					IData authMessageData = IDataFactory.create();
					ValuesEmulator.put(authMessageData, "user", userName);
					ValuesEmulator.put(authMessageData, "pass", ValuesEmulator.getString(messageAuth, CoreConstants.CORE_PASSWORD));
					ValuesEmulator.put(authData, CoreConstants.IS_CONN_INPUT_MESSAGE_AUTH, authMessageData);
					ValuesEmulator.put(input, CoreConstants.IS_CONN_INPUT_AUTH, authData);
				} else {
					throw new CoreTransportException("Username for message authentication is not specified");
				}
			}
			IData TransportAuth = (IData) ValuesEmulator.get(auth, CoreConstants.CORE_TRANSPORT_AUTH);
			if (null != TransportAuth) {
				String userName = ValuesEmulator.getString(TransportAuth, CoreConstants.CORE_USERNAME);
				if (!StringUtils.isEmpty(userName)) {
					LOGGER.logDebug("createInput():- Adding Transport AuthData");
					IData authData = (IData) ValuesEmulator.get(input, CoreConstants.IS_CONN_INPUT_AUTH);
					if (authData == null) {
						authData = IDataFactory.create();
					}
					IData authTransportData = IDataFactory.create();
					ValuesEmulator.put(authTransportData, "user", userName);
					ValuesEmulator.put(authTransportData, "pass", ValuesEmulator.getString(TransportAuth, CoreConstants.CORE_PASSWORD));
					ValuesEmulator.put(authData, CoreConstants.IS_CONN_INPUT_TRANSPORT, authTransportData);
					ValuesEmulator.put(input, CoreConstants.IS_CONN_INPUT_AUTH, authData);
				} else {
					throw new CoreTransportException("Username for tranpsort authentication is not specified");
				}
			}
		}
		ValuesEmulator.put(request, CoreConstants.CORE_SENDER_ID, ValuesEmulator.getString(iData, CoreConstants.CORE_SENDER_ID));
		ValuesEmulator.put(request, CoreConstants.CORE_RECEIVER_ID, ValuesEmulator.getString(iData, CoreConstants.CORE_RECEIVER_ID));
		ValuesEmulator.put(request, CoreConstants.CORE_CORERULE_VERSION, "2.2.0");
		ValuesEmulator.put(request, CoreConstants.CORE_PAYLOAD, ValuesEmulator.getString(iData, CoreConstants.CORE_INPUT_MESSAGE));
		ValuesEmulator.put(input, "_url", ValuesEmulator.getString(iData, CoreConstants.CORE_URL));
		LOGGER.logDebug("Exiting createInput()");
		return input;
	}

	/**
	 * Adds Bodypart to a mime multipart for each of the key present in IData
	 * 
	 * @param IData
	 *            ,keys,mimeMultipart
	 */
	public static void addMimeBodyPart(IData requestData, String[] allKeys, MimeMultipart mm) throws CoreTransportException {
		LOGGER.logDebug("addMimeBodyPart():-Adding bodyPart to MimeMultipart");
		if (!HipaaStringUtils.isEmpty(allKeys)) {
			for (int i = 0; i < allKeys.length; i++) {
				String paramName = allKeys[i];
				String value = ValuesEmulator.getString(requestData, allKeys[i]);
				InternetHeaders header = new InternetHeaders();
				header.setHeader(CoreConstants.MIME_CONTENT_DISPOSITION, "form-data; name=\"" + getReplacedParam(paramName) + "\"");
				MimeBodyPart bodyPart;
				try {
					bodyPart = new MimeBodyPart(header, value.getBytes());
					mm.addBodyPart(bodyPart);
				} catch (MessagingException e) {
					LOGGER.logError(HIPAAUtils.getStackTraceMessage(e),e);
					throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_PROCESSING_FAILED), e);
				}
			}
		}
		LOGGER.logDebug("Exiting addMimeBodyPart()");
	}

	private static String getReplacedParam(String paramName) {
		if (paramName.equals("user")) {
			return CoreConstants.CORE_USERNAME;
		}
		if (paramName.equals("pass")) {
			return CoreConstants.CORE_PASSWORD;
		}
		return paramName;
	}

	/**
	 * Converts inputStream to ByteArrayOutputStream TODO handle largedoc using reservation
	 * 
	 * @param InputStream
	 * @return ByteArrayOutputStream
	 */
	public static final ByteArrayOutputStream createReservationIfRequired(InputStream inputStream) throws CoreTransportException {
		LOGGER.logDebug("createReservationIfRequired():- Reading InputStream");
		byte data[] = new byte[CoreConstants.MIME_DEFAULT_BUFFER_SIZE];
		ByteArrayOutputStream dataStream = new ByteArrayOutputStream();
		// ByteArrayInputStream memoryInputStream = null;
		int totalSize = 0;
		try {
			while (true) {
				int length = inputStream.read(data);
				if (length == -1)
					break;
				totalSize = totalSize + length;
				dataStream.write(data, 0, length);
			}

			// byte[] inputStreamBytes = dataStream.toByteArray();
			// memoryInputStream = new ByteArrayInputStream(inputStreamBytes);
			// dataStream = null;
			data = null;
		} catch (IOException e) {
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(e),e);
			throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_INPUTSTREAM_BYTESTREAM), e);
		}
		LOGGER.logDebug("Exiting createReservationIfRequired()");
		return dataStream;
	}

	/**
	 * Converts inputStream to IData by extracting each body part and its name from the header
	 * 
	 * @param InputStream
	 * @return IData
	 */

	public static final IData createMIMEPartPipelineData(InputStream inputStream) throws CoreTransportException {
		LOGGER.logDebug("createMIMEPartPipelineData():- Creating data from InputStream");
		ByteArrayOutputStream byteOutputStream = CoreValidatorUtils.createReservationIfRequired(inputStream);
		byte[] inputStreamBytes = byteOutputStream.toByteArray();
		IData requestIdata = IDataFactory.create();
		try {
			ByteArrayDataSource content = new ByteArrayDataSource(inputStreamBytes, CoreConstants.MIME_MULTIPART_RELATED);
			MimeMultipart mm = new MimeMultipart(content);
			for (int i = 0; i < mm.getCount(); i++) {
				BodyPart body = mm.getBodyPart(i);
				InputStream bodyContentStream = null;
				ByteArrayOutputStream byteBodyOutputStream = null;
				try {
					String[] dispo = body.getHeader(CoreConstants.MIME_CONTENT_DISPOSITION);
					if (!HipaaStringUtils.isEmpty(dispo)) {
						String name = dispo[0].split(CoreConstants.MIME_HEADER_NAME)[1];
						name = name.replace("\"", "");
						bodyContentStream = body.getInputStream();
						byteBodyOutputStream = CoreValidatorUtils.createReservationIfRequired(bodyContentStream);
						String bodyContent = new String(byteBodyOutputStream.toByteArray());
						ValuesEmulator.put(requestIdata, name, bodyContent);
						LOGGER.logDebug("BodyName:-" + name + "\n" + "BodyContent:-" + bodyContent);
					}
				} catch (IOException e) {
					LOGGER.logError(HIPAAUtils.getStackTraceMessage(e),e);
					throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_INPUTSTREAM_IDATA), e);

				} finally {
					if (bodyContentStream != null) {
						try {
							bodyContentStream.close();
						} catch (IOException e) {
							LOGGER.logError(e);
							throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_INPUT_OUTPUT_ERROR), e);
						}
						bodyContentStream = null;
					}
					if (byteBodyOutputStream != null) {
						try {
							byteBodyOutputStream.close();
						} catch (IOException e) {
							LOGGER.logError(e);
							throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_INPUT_OUTPUT_ERROR), e);
						}
						byteBodyOutputStream = null;
					}
				}
			}
		} catch (MessagingException e) {
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(e),e);
			throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_PROCESSING_FAILED), e);
		}
		LOGGER.logDebug("Exiting createMIMEPartPipelineData()");
		return requestIdata;
	}

	/**
	 * Converts MimeMultipart to ByteArrayInputStream
	 * 
	 * @param MimeMultipart
	 * @return ByteArrayInputStream
	 */
	public static ByteArrayInputStream createInputStreamFromMultipart(MimeMultipart responseMultiPart) throws CoreTransportException {
		LOGGER.logDebug("createInputStreamFromMultipart():- Converting MimeMultipart to InputStream");
		ByteArrayOutputStream byteOutputStream = null;
		ByteArrayInputStream stream = null;
		byteOutputStream = new ByteArrayOutputStream(CoreConstants.MIME_DEFAULT_BUFFER_SIZE);
		try {
			responseMultiPart.writeTo(byteOutputStream);
			byteOutputStream.flush();
			stream = new ByteArrayInputStream(byteOutputStream.toByteArray());
		} catch (IOException | MessagingException e) {
			LOGGER.logError(e);
			throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_INPUT_OUTPUT_ERROR), e);
		} finally {
			if (byteOutputStream != null) {
				try {
					byteOutputStream.close();
				} catch (IOException e) {
					LOGGER.logError(e);
					throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_INPUT_OUTPUT_ERROR), e);
				}
			}
			if (stream != null) {
				try {
					stream.close();
				} catch (IOException e) {
					LOGGER.logError(e);
					throw new CoreTransportException(LOGGER.getMessage(CoreLogMessages.MIME_INPUT_OUTPUT_ERROR), e);
				}
			}
		}
		LOGGER.logDebug("Exiting createInputStreamFromMultipart()");
		return stream;
	}

	public static String getRequestType(String envelopeStandard, String processingMode) {
		// For the time being initialize a default value
		String requestType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
		if (envelopeStandard.equals(CoreConstants.CORE_ENVELOPE_HTTP)) {
			if (processingMode.equals(CoreConstants.CORE_REAL_TIME)) {
				requestType = CoreConstants.CORE_REALTIME_HTTP_REQUEST;
			}
		}
		if (envelopeStandard.equals(CoreConstants.CORE_ENVELOPE_SOAP)) {
			if (processingMode.equals(CoreConstants.CORE_REAL_TIME)) {
				requestType = CoreConstants.CORE_REALTIME_REQUEST_ENVELOPE;
			}
		}
		return requestType;
	}

	/**
	 * Extracts SOAP security header and from the secured soap message and puts the username and password into
	 * requestBodyIdata
	 * 
	 * @param pipelineIData
	 *            ,requestBodyIData
	 */
	public static void extractSoapHeaderAndUpdateAuth(IData pipelineData, IData requestBodyIdata) {
		String coreAuthUser = null;
		String coreAuthPass = null;
		// In case of secured SOAP message
		IData soapHeaderData = (IData) ValuesEmulator.get(pipelineData, CoreConstants.IS_CONN_OUTPUT_SOAPHEADERS);
		if (soapHeaderData != null) {
			Object headerData = ValuesEmulator.get(soapHeaderData, CoreConstants.IS_CONN_OUTPUT_SOAPHEADERS_SECURITY);
			if (headerData != null) {
				if (headerData instanceof IData[] && ((IData[]) headerData).length > 0) {
					IData userNameTokenData =
					        (IData) ValuesEmulator.get(((IData[]) headerData)[0], CoreConstants.IS_CONN_OUTPUT_SOAP_SECURITY_USERNAMETOKEN);
					if (userNameTokenData != null) {
						coreAuthUser = ValuesEmulator.getString(userNameTokenData, CoreConstants.IS_CONN_OUTPUT_SOAP_SECURITY_USERNAME);
						ValuesEmulator.put(requestBodyIdata, CoreConstants.CORE_USERNAME, coreAuthUser);
						IData coreAuthPassData =
						        (IData) ValuesEmulator.get(userNameTokenData, CoreConstants.IS_CONN_OUTPUT_SOAP_SECURITY_PASSWORD);
						if (coreAuthPassData != null) {
							coreAuthPass =
							        ValuesEmulator.getString(coreAuthPassData, CoreConstants.IS_CONN_OUTPUT_SOAP_SECURITY_PASSWORD_VALUE);
							ValuesEmulator.put(requestBodyIdata, CoreConstants.CORE_PASSWORD, coreAuthPass);
						}
					}
				}
			}
		}

	}
}
