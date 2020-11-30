/* 
* Auto-generated text file from Localization Framework 7.7.5.4 Version=trunk Locale=
*/
package com.softwareag.estd.hipaa.core.logging;
import java.util.ListResourceBundle;

public class CoreLogMessagesBundle extends ListResourceBundle {
	public Object[][] getContents() {
        return contents;
    }
    static final Object[][] contents = {
		{"6018", "An exception occurred while getting TPA for sender [{0}] and receiver [{1}]."},
		{"6017", "Neither url is provided for the service nor available in TPA of sender[{0}] and receiver [{1}]."},
		{"6019", "Payload {0} cannot be recognized and may not be an X12 message."},
		{"6024", "No stream found in the incoming HTTP message pipeline."},
		{"6025", "The username {0} could not be verified."},
		{"6001", "Invalid input [{0}] provided for the service [{1}]."},
		{"6020", "Failed to process the MIME message."},
		{"6002", "An error occured while submitting the message to Trading Networks."},
		{"6021", "Failed to convert MIME inputstream to outputstream."},
		{"6003", "Unable to install HIPAA doctypes."},
		{"6022", "Input/output error occurred while dealing with the stream."},
		{"6004", "Unable to run the service [{0}]."},
		{"6023", "Failed to convert MIME inputstream to IData."},
		{"6005", "Cannot find the TN document type for the given inputMessageType [{0}] and ProcessingMode [{1}]."},
		{"6009", "The timestamp \"{0}\" is is not in the time format. "},
		{"6008", "The ReceiverID \"{0}\" exceeds the maximum length {1}."},
		{"6007", "The SenderID \"{0}\" exceeds the maximum length {1}."},
		{"6006", "Unknown PayloadType \"{0}\"."},
		{"6015", "{2} is required."},
		{"6016", "Information related to Core was not found in the SOAP/HTTP message."},
		{"6013", "Unknown ProcessingMode \"{0}\".Expected modes are {1}."},
		{"6014", "Illegal PayloadID \"{0}\"."},
		{"6011", "Expected CORERuleVersion={1}, Received CORERuleVersion={0}"},
		{"6012", "Unable to process the message."},
		{"1000", "{0}"},
		{"6010", "Unknown algorithm, or encoding type."}
    };
}
