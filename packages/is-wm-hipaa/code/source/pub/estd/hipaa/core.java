package pub.estd.hipaa;

//-----( IS Java Code Template v1.2
//--- <<IS-START-IMPORTS>> ---

import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.core.CoreTransportException;
import com.softwareag.estd.hipaa.core.services.CoreServicesFactory;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.ServiceException;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

//--- <<IS-END-IMPORTS>> ---

public class core {

	private static final String PUB_ESTD_TRANSPORT_SEND = "pub.estd.hipaa.transport:send";
	private static final BaseLogger LOGGER = LoggerFactory.getCoreLogger();
	private core() {

	}

	public static final void send(IData pipeline) throws Exception {
		// --- <<IS-START(send)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required EnvelopeStandard {"SOAP","HTTP"}
		// [i] field:0:required InputMessageType {"X12_270_Request_005010X279A1"}
		// [i] field:0:required InputMessage
		// [i] field:0:required SenderID
		// [i] field:0:required ReceiverID
		// [i] field:0:required ProcessingMode {"RealTime"}
		// [i] field:0:optional URL
		// [i] record:0:optional Authentication
		// [i] - record:0:optional Message
		// [i] -- field:0:optional UserName
		// [i] -- field:0:optional Password
		// [i] - record:0:optional Transport
		// [i] -- field:0:optional UserName
		// [i] -- field:0:optional Password
		// [o] field:0:required responseMessageType
		// [o] field:0:required responseMessage
		// [o] field:0:optional errorCode
		// [o] field:0:optional errorMessage
		// [o] record:0:optional fault
		// [o] field:0:optional isEnvelopeError
		// [o] field:0:optional isFault
		// [o] field:0:optional statusCode
		// [o] field:0:optional statusMessage
		try {
		CoreServicesFactory.getTransportServices().send(pipeline, PUB_ESTD_TRANSPORT_SEND);
		} catch (CoreTransportException ct) {
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(ct),ct);
		}
		// --- <<IS-END>> ---

	}

	public static final void normalizeName(IData pipeline) throws ServiceException {
		// --- <<IS-START(normalizeName)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required name
		// [o] field:0:required normalizedName
		// [o] field:0:optional errorCode
		// [o] field:0:optional errorMessage

		String name = (String) ValuesEmulator.get(pipeline, "name"); // mandatory

		if (name == null) {
			ValuesEmulator.put(pipeline, "errorCode", 73);
			ValuesEmulator.put(pipeline, "errorMessage", "Invalid/Missing Name");
			throw new ServiceException(LoggerFactory.getGeneralLogger().getMessage(2015, name, "normalizeName"));
		}

		try {
			String normalizedName = HipaaService.getInstance().normalizeName(name);
			ValuesEmulator.put(pipeline, "normalizedName", normalizedName);

		} catch (ServiceException he) {
			ValuesEmulator.put(pipeline, "errorCode", 73);
			ValuesEmulator.put(pipeline, "errorMessage", "Invalid/Missing Name");
			LOGGER.logError(HIPAAUtils.getStackTraceMessage(he),he);
		}

		// --- <<IS-END>> ---

	}
}
