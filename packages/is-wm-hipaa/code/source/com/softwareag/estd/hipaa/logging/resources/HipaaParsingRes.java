/* 
* Auto-generated text file from Localization Framework 7.7.5.4 Version=trunk Locale=
*/
package com.softwareag.estd.hipaa.logging.resources;
import java.util.ListResourceBundle;

public class HipaaParsingRes extends ListResourceBundle {
	public Object[][] getContents() {
        return contents;
    }
    static final Object[][] contents = {
		{"1003", "Added the data element {1} to the segment {0}"},
		{"1004", "Created the segment '{0}'"},
		{"2006", "Couldn't load the Document Type: {0}"},
		{"1001", "The dataelement '{0}' has components"},
		{"2007", "Error occured while identifying delimiters. Please check the envelope."},
		{"1002", "Parsing the component '{0}' for the data element '{1}' "},
		{"2004", "Error occured while identifying the delimiter: illegal {1} delimiter."},
		{"1007", "There are {0} fields missing between the indexes {1} and {2} for the segment: {3}"},
		{"2005", "Couldn't parse the message. Please check the envelope."},
		{"1008", "Constructing the segment: {0}"},
		{"2002", "The cursor of the IData Object to be parsed is null"},
		{"1005", "The generated segment :: {0}"},
		{"2003", "Error occured while identifying the segment name for segment data: {0}"},
		{"1006", "Setting the Delimiters"},
		{"3005", "The segment {0} contains additional sub-elements."},
		{"3008", "The data element {0} contains additional sub-elements."},
		{"3007", "The segment {0} contains additional elements."},
		{"3009", "The segment {0} contains extra trailing data element delimiter."},
		{"3010", "The data elment {0} contains extra trailing component delimiter."},
		{"3006", "Incorrect data. Valid codes for this element are [20, 21, 19, 22, 23].Expected code for this segment is [{0}] and we got [{1}]."},
		{"3003", "Missing Mandatory {0}: {1}. Expected a {2} Segement with Hierarchical Level Code as {3}."},
		{"1009", "Constructing the {0}th data element of the segment {1}"},
		{"3004", "Data Element {0} does not contain a valid identification code: \"{1}\" is not allowed."},
		{"3000", "Missing Mandatory {0}: {1}"},
		{"3002", "Unidentified data found"},
		{"3001", "Incorrect HierarchicalIDNumber for: {0}. HL Segment HierarchicalIDNumber should be sequential."},
		{"1000", "Parsing the root node"},
		{"2001", "The data element cannot be empty"},
		{"2000", "Name of the root element cannot be empty"},
		{"3011", "Incorrect Transaction Set Line Number. LX segment AssignedNumber must be unique or begin with 1 and incremented by one for each additional line."},
    };
}
