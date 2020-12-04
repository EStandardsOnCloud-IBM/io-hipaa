/* 
* Auto-generated text file from Localization Framework 7.7.5.4 Version=trunk Locale=
*/
package com.softwareag.estd.hipaa.logging.resources;
import java.util.ListResourceBundle;

public class HipaaCodeSourceRes extends ListResourceBundle {
	public Object[][] getContents() {
        return contents;
    }
    static final Object[][] contents = {
		{"5040", "The value {0} specified for the {1} property is invalid. Refer to the WmHIPAA IUG for information about this property and specify a valid value."},
		{"5007", "An error occurred while retrieving the codes from the database for code source ID {0}. Detailed Error: {1}"},
		{"5005", "An error occurred while reading the codes from the code source files of code source ID {0}, version {1}. Detailed Error: {2}"},
		{"5020", "Retrieving the data for code source {0} from database."},
		{"5006", "An error occurred while inserting codes into the database from code source ID {0}, version {1}. Detailed Error: {2}"},
		{"5025", "An error occurred while adding custom codes into the code source database table for the code source ID {0}, version {1}. Detailed Message: {2}"},
		{"5026", "Inserting custom codes for : code source {0}, version {1}.Number of codes {2}"},
		{"5041", "An error occurred while {0} code source values. Check the logs for more information."},
		{"5023", "The code source id {0} is not imported."},
		{"5009", "Searching for CodeSource using the key {0} from ehcache."},
		{"5042", "An error occurred while retrieving the installed version of codes from the code source ID."},
		{"5024", "An error occurred while retrieving the installed version of codes of the code source ID {0}. Either the database tables for the code source are not created or, there is a problem connecting to the database. Detailed error {1}"},
		{"5019", "Cleanup of existing codes if any completed for : code source {0}, version {1}"},
		{"5018", "Reading of code set data for: code source {0}, version {1} completed. Number of codes {2}"},
		{"5017", "Caching the data for code source Id {0}"},
		{"5016", "Completed inserting code set for: code source {0}, version {1}. Time Taken: {2} milliseconds."},
		{"5015", "Inserting code set data for: code source {0}, version {1}.Number of codes {2}"},
		{"5014", "Caching failed for code source ID {0}, version {1}. Detailed Error: {2}"},
		{"5039", "The CodeColumnNumber property is missing from the metadata.txt for codesource {0} and version {1}. Refer to the WmHIPAA IUG for information about this property and specify a valid value."},
		{"5038", "The Delimiter property is missing from the metadata.txt for codesource {0} and version {1}. Refer to the WmHIPAA IUG for information about this property and specify a valid value."},
		{"5030", "The parameter {0} is mandatory."},
		{"5031", "There was an error while setting the pagination size for code sets."},
		{"5032", "There was an error while retrieving the pagination size for code sets. The code set initialization steps might not have been done.  Refer the WmHIPAA IUG for initilization steps and try again: Detailed message {0}"},
		{"5033", "There was an error while retrieving the codes. The code set initialization steps might not have been done.  Refer the WmHIPAA IUG for initilization steps and try again: Detailed message {0}"},
		{"5034", "Custom delete of codes for: code source {0}. Number of codes {1}"},
		{"5035", "Completed the deletion of codes for code source {0}."},
		{"5036", "The directory {0} is not in valid format. Ignoring this directory"},
		{"5037", "The CodeSetFile property is missing from the metadata.txt for codesource {0} and version {1}. Refer to the WmHIPAA IUG for information about this property and specify a valid value."},
		{"5028", "Reading of custom code data for : code source {0}, version {1} completed. Number of codes {2}"},
		{"5027", "Completed inserting custom codes : code source {0}, version {1}."},
		{"5000", "Error retrieving the metadata.txt file for the code source ID {0}, version {1}. Ensure that the metadata.txt file is present in the packages\\WmHipaa\resources\\codesources\\version<x>\\codesource_<codesourceid> directory.  "},
		{"5029", "The value {0} for parameter {1} is invalid."},
		{"5002", "An error occured while closing the input stream created for reading the code source metadata  for codesource id {0} and version {1}. Detailed error: {2}"},
		{"5001", "An error occurred while reading the metadata.txt file for the code source ID {0}, version {1}. Detailed error: {2}"},
		{"5004", "Could not find the [CodeSetHandler] property in the metadata.txt file for code source ID {0}, version {1}"},
		{"5003", "An error occurred while importing the code source ID {1}, version {2}. Detailed error: {3}"}
    };
}
