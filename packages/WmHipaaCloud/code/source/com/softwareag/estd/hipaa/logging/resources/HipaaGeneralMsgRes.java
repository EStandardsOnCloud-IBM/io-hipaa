/* 
* Auto-generated text file from Localization Framework 7.7.5.4 Version=trunk Locale=
*/
package com.softwareag.estd.hipaa.logging.resources;
import java.util.ListResourceBundle;

public class HipaaGeneralMsgRes extends ListResourceBundle {
	public Object[][] getContents() {
        return contents;
    }
    static final Object[][] contents = {
		{"2008", "Exception while closing closable"},
		{"1003", "HIPAA Logger initialized."},
		{"2009", "Exception while releasing database connection"},
		{"1004", "HIPAA default TPA initialized."},
		{"1001", "Initializing HIPAA Logger"},
		{"2006", "Error while accessing cache."},
		{"1002", "Internal Error: Error during initialization of logger, JournalLog Handler could not be retrieved."},
		{"2007", "Exception while invoking service {0}"},
		{"2004", "End of stream encountered."},
		{"2005", "Document Type is not valid."},
		{"2002", "No data to read from inputStream."},
		{"2003", "Couldn't initialize the hipaaMessageReader."},
		{"4002", "Could not find a TPA entry for Interchange Control Version {0}."},
		{"4003", "An error occurred while retrieving the TPA for Sender {0}, Receiver {1}, Control Version {2}. Detailed Error {3}."},
		{"4000", "Could not find TPA entry for Interchange Control Version {0} and Group Version {1}.  Either the Group Version in GS08 of the input message is incorrect, or the Group Version is missing in the TPA."},
		{"4001", "Could not find a TPA entry for Group Version {0} and Transaction ID {1}. Either the Transaction ID in ST01 of the input message is incorrect, or this transaction is missing in the TPA."},
		{"2012", "Delimiter {0} identified for {1} is already set as {2} delimiter, different delimiters cannot have the same character assignment,verify the ISA segment "},
		{"2011", "{0} separator {1} at the position {2} is invalid ,verify the ISA segment "},
		{"2010", "The service is missing the required input. Provide {0} as input to the {1} service."},
		{"2013", "{0} separator {1} at the position {2} is invalid as it is a {3},verify the ISA segment  "},
		{"2014", "Invalid integer [{0}]"},
		{"2015", "{0} is not a valid basicCharacterSet.Provide a valid name for the service {1}"},
		{"5000", "Invalid key. Key should not be null."},
		{"3000", "Adding CodeSource for key {0} into ehcache."},
		{"5001", "Actual Error: {0}"},
		{"3001", "Searching for CodeSource using the key {0} from ehcache."},
		{"2001", "Unsupported java charset encoding \"{0}\"."},
		{"1000", "{0}"},
		{"2000", "input parameter cannot be null for {0}"},
		{"2016", "Either default TPA is missing or not in active state.\""},
		{"2017", "Unable to find active TPA for sender : {0} receiver : {1}. Loading default TPA."},
		{"2018", "Initialized cloud doctypes"},
		{"2019", "Received input doctype : {0} ."}
    };
}
