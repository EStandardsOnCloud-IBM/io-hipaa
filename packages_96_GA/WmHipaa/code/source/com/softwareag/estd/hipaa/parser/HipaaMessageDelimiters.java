package com.softwareag.estd.hipaa.parser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

/**
 * @author inssin <br>
 *         This class represents the delimiters used in a Hipaa message
 */
public class HipaaMessageDelimiters {

	private char[] delimiters = { DEFAULT_SEGMENT_DELIMITER, // 0
	        DEFAULT_DATAELEMENT_DELIMITER, // 1
	        DEFAULT_COMPONENT_DELIMITER, // 2
	        DEFAULT_REPETITION_DELIMITER, // 3
	};

	private static final int INDEX_SEGMENT = 0;
	private static final int INDEX_DATAELEMENT = 1;
	private static final int INDEX_COMPONENT = 2;
	private static final int INDEX_REPETITION = 3;
	private Map<String, String> uniqueDelimiterMap = new HashMap<String, String>();

	// Default values for Delimiters
	public static final char DEFAULT_SEGMENT_DELIMITER = '~'; // 0
	public static final char DEFAULT_DATAELEMENT_DELIMITER = '*'; // 1
	public static final char DEFAULT_COMPONENT_DELIMITER = ':'; // 2
	public static final char DEFAULT_REPETITION_DELIMITER = '^'; // 3 (version 4020 and later)
	public ArrayList<HipaaError> allErrors = new ArrayList<>();

	/**
	 * Default constructor, initialized with default Hipaa message delimiters.
	 */
	public HipaaMessageDelimiters() {
		this(DEFAULT_SEGMENT_DELIMITER, DEFAULT_DATAELEMENT_DELIMITER, DEFAULT_COMPONENT_DELIMITER,
		        DEFAULT_REPETITION_DELIMITER);
	}

	/**
	 * Constructor, allowing custom Hipaa Message delimiters.
	 * 
	 * @param segmentDelimiter
	 * @param dataElementDelimiter
	 * @param componentDelimiter
	 * @param repetitionDelimiter
	 */
	public HipaaMessageDelimiters(char segmentDelimiter, char dataElementDelimiter, char componentDelimiter,
	        char repetitionDelimiter) {
		this.delimiters[INDEX_SEGMENT] = segmentDelimiter;
		this.delimiters[INDEX_DATAELEMENT] = dataElementDelimiter;
		this.delimiters[INDEX_COMPONENT] = componentDelimiter;
		this.delimiters[INDEX_REPETITION] = repetitionDelimiter;
	}

	/**
	 * Creates a WmHipaaMessageDelimiters from the message data.
	 * 
	 * @param message
	 *            Hipaa message string.
	 * @return WmHipaaMessageDelimiters
	 */
	public static HipaaMessageDelimiters getDelimiters(String message) {
		// Initialize the Delimiters
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters();

		if (message != null) {
			// Get the segment delimiter. CHAR@106
			if (message.length() < 105) {
				throw new HipaaException(
				        "HIPAA Message too small too be processed, unable to find the segment delimiter");
			}
			// Validating the delimiters according to the spec ( Interchange Control Structure.pdf)
			// This ensures that the Interchanges are fetched properly and proper envelopes and
			// validation objects are created.
//			String ISAMessage = message.substring(0, 105); 
			// Get dataElement delimiters. CHAR@4
			char dataDelimeterFromMsg = message.charAt(3);
			if (delimiters.isValidDelimiter("DataElement", dataDelimeterFromMsg, 3)) {
				delimiters.setDataElementDelimiter(String.valueOf(dataDelimeterFromMsg));
			}
//			String[] splitMessage = message.split(Pattern.quote(String.valueOf(dataDelimeterFromMsg)));
//			if(splitMessage.length >17){
//				char segmentDelimeterFromMsg = splitMessage[16].charAt(1);
//				delimiters.setSegmentDelimiter(String.valueOf(segmentDelimeterFromMsg));
//			}
//			if(splitMessage.length >17){
//				char componentDelimeterFromMsg = splitMessage[16].charAt(0);
//				delimiters.setComponentDelimiter(String.valueOf(componentDelimeterFromMsg));
//			}
//			if(splitMessage.length >12){
//			char repetitionDelimeterFromMsg = splitMessage[11].charAt(0);
//			delimiters.setComponentDelimiter(String.valueOf(repetitionDelimeterFromMsg));
//			}
			// char fieldDelimiter = delimiters.getDataElementDelimiter();
			// String[] splitMessage = message.split(Pattern.quote(String.valueOf(fieldDelimiter)));
			
			// get the repetition delimiter. CHAR@83 (ISA 11) TODO: test it
			char repetitionDelimeterFromMsg = message.charAt(82);
			if (delimiters.isValidDelimiter("Repetition", repetitionDelimeterFromMsg, 82)) {
				delimiters.setRepetitionDelimiter(String.valueOf(repetitionDelimeterFromMsg));
			}
			// else{
			// //there may be an issue lets parse it based on field delimiter
			// if(splitMessage.length >12){
			// repetitionDelimeterFromMsg = splitMessage[11].charAt(0);
			// delimiters.setComponentDelimiter(String.valueOf(repetitionDelimeterFromMsg));
			// }
			// }
			
			// Get dataElement delimiters. CHAR@105
			char componentDelimeterFromMsg = message.charAt(104);
			if (delimiters.isValidDelimiter("Component", componentDelimeterFromMsg, 104)) {
				delimiters.setComponentDelimiter(String.valueOf(componentDelimeterFromMsg));
			}
			// else {
			// //there may be an issue lets parse it based on field delimiter
			// if(splitMessage.length >17){
			// componentDelimeterFromMsg = splitMessage[16].charAt(0);
			// delimiters.setComponentDelimiter(String.valueOf(componentDelimeterFromMsg));
			// }
			// }

			// Get component delimiter. CHAR@106
			char segmentDelimeterFromMsg = message.charAt(105);
			if (delimiters.isValidDelimiter("Segment", segmentDelimeterFromMsg, 105)) {
				delimiters.setSegmentDelimiter(String.valueOf(segmentDelimeterFromMsg));
			}
			// else{
			// //there may be an issue lets parse it based on field delimiter
			// if(splitMessage.length >17){
			// segmentDelimeterFromMsg = splitMessage[16].charAt(1);
			// delimiters.setComponentDelimiter(String.valueOf(segmentDelimeterFromMsg));
			// }
			// }
		}
		return delimiters;
	}
	
	/**
	 * Creates a HipaaMessageDelimiters from the message data by splitting ISA
	 * segment using data element delimeter(CHAR@4).
	 * 
	 * @param message
	 *            Hipaa message string.
	 * 
	 * @return HipaaMessageDelimiters
	 */
	public static HipaaMessageDelimiters getDelimitersBySplitting(String message) {
		// Initialize the Delimiters
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters();

		if (message != null) {
			// Get the segment delimiter. CHAR@106
			if (message.length() < 106) {
				throw new HipaaException(
						"HIPAA Message too small too be processed, unable to find the segment delimiter");
			}
			// Validating the delimiters according to the spec ( Interchange Control
			// Structure.pdf)
			// This ensures that the Interchanges are fetched properly and proper envelopes
			// and
			// validation objects are created.
			String ISAMessage = message.substring(0, 106);
			// Get dataElement delimiters. CHAR@4
			char dataDelimeterFromMsg = ISAMessage.charAt(3);
			if (delimiters.isValidDelimiter("DataElement", dataDelimeterFromMsg, 3)) {
				delimiters.setDataElementDelimiter(String.valueOf(dataDelimeterFromMsg));
			}
			String[] splitMessage = ISAMessage.split(Pattern.quote("" + delimiters.getDataElementDelimiter()));
			if (splitMessage == null || splitMessage.length < 17) {
				throw new HipaaException(
						"HIPAA Message doesn't have proper ISA segment or all the data elements in ISA segment or"
						+ " length of ISA segment is more then 106 character, unable to retreive delimiters");
			}
			char repetitionDelimeterFromMsg = !splitMessage[11].isEmpty() ? splitMessage[11].charAt(0)
					: delimiters.getRepetitionDelimiter();
			if (delimiters.isValidDelimiter("Repetition", repetitionDelimeterFromMsg, 82)) {
				delimiters.setRepetitionDelimiter(String.valueOf(repetitionDelimeterFromMsg));
			}
			char componentDelimeterFromMsg = !splitMessage[16].isEmpty() ? splitMessage[16].charAt(0)
					: delimiters.getComponentDelimiter();
			if (delimiters.isValidDelimiter("Component", componentDelimeterFromMsg, 104)) {
				delimiters.setComponentDelimiter(String.valueOf(componentDelimeterFromMsg));
			}
			char segmentDelimeterFromMsg = (!splitMessage[16].isEmpty() && splitMessage[16].length() > 1)
					? splitMessage[16].charAt(1)
					: delimiters.getSegmentDelimiter();
			if (delimiters.isValidDelimiter("Segment", segmentDelimeterFromMsg, 105)) {
				delimiters.setSegmentDelimiter(String.valueOf(segmentDelimeterFromMsg));
			}
		}
		return delimiters;
	}

	public ArrayList<HipaaError> getErrorList() {
		return allErrors;
	}

	public boolean isValidDelimiter(String delimiterElement, char delimiter, int position) {

		if (Character.isDigit(delimiter)) {
			String msg =
			        LoggerFactory.getGeneralLogger().getMessage(2013, delimiterElement, delimiter, position + 1,
			                "Digit");
			HipaaError error =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, msg, delimiterElement,
			                null, "ISA", String.valueOf(position + 1), null);
			allErrors.add(error);
			return false;
		} else if (Character.isLetter(delimiter)) {
			String msg =
			        LoggerFactory.getGeneralLogger().getMessage(2013, delimiterElement, delimiter, position + 1,
			                "Alphabet");
			HipaaError error =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, msg, delimiterElement,
			                null, "ISA", String.valueOf(position + 1), null);
			allErrors.add(error);
			return false;
		} else if (delimiter == ' ' || delimiter == '-') {
			String msg = LoggerFactory.getGeneralLogger().getMessage(2011, delimiterElement, position + 1, delimiter);
			HipaaError error =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, msg, delimiterElement,
			                null, "ISA", String.valueOf(position + 1), null);
			allErrors.add(error);
			return false;
		} else if (uniqueDelimiterMap.containsKey(String.valueOf(delimiter))) {
			String msg =
			        LoggerFactory.getGeneralLogger().getMessage(2012, delimiter, delimiterElement,
			                uniqueDelimiterMap.get(String.valueOf(delimiter)));
			HipaaError error =
			        HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, msg, delimiterElement,
			                null, "ISA", String.valueOf(position + 1), null);
			allErrors.add(error);
			return false;
		} else {
			uniqueDelimiterMap.put(String.valueOf(delimiter), delimiterElement);
		}
		return true;
	}

	/**
	 * Sets the Segment Delimiter
	 * 
	 * @param segmentDelimiter
	 */
	private void setSegmentDelimiter(String segmentDelimiter) {
		if (segmentDelimiter == null || segmentDelimiter.length() != 1) {
			throw new HipaaException(LoggerFactory.getParsingLogger().getMessage(2004, "Segment Delimiter"));
		}
		this.delimiters[INDEX_SEGMENT] = segmentDelimiter.charAt(0);
	}

	/**
	 * Sets the Data Element Delimiter
	 * 
	 * @param dataElementDelimiter
	 */
	private void setDataElementDelimiter(String dataElementDelimiter) {
		if (dataElementDelimiter == null || dataElementDelimiter.length() != 1) {
			throw new HipaaException(LoggerFactory.getParsingLogger().getMessage(2004, "Data element Delimiter"));
		}
		this.delimiters[INDEX_DATAELEMENT] = dataElementDelimiter.charAt(0);
	}

	/**
	 * Sets the component delimiter
	 * 
	 * @param componentDelimiter
	 */
	private void setComponentDelimiter(String componentDelimiter) {
		if (componentDelimiter == null || componentDelimiter.length() != 1) {
			throw new HipaaException(LoggerFactory.getParsingLogger().getMessage(2004, "Component Delimiter"));
		}
		this.delimiters[INDEX_COMPONENT] = componentDelimiter.charAt(0);

	}

	/**
	 * Sets t he Repition Delimiter
	 * 
	 * @param repetitionDelimiter
	 */
	private void setRepetitionDelimiter(String repetitionDelimiter) {
		if (repetitionDelimiter == null || repetitionDelimiter.length() != 1) {
			throw new HipaaException(LoggerFactory.getParsingLogger().getMessage(2004, "Repetition Delimiter"));
		}
		this.delimiters[INDEX_REPETITION] = repetitionDelimiter.charAt(0);
	}

	/**
	 * Get the Segement Delimiter
	 * 
	 * @return
	 */
	public char getSegmentDelimiter() {
		return delimiters[INDEX_SEGMENT];
	}

	/**
	 * Get the Data Element Delimiter
	 * 
	 * @return
	 */
	public char getDataElementDelimiter() {
		return delimiters[INDEX_DATAELEMENT];
	}

	/**
	 * Get the Component Delimiter
	 * 
	 * @return
	 */
	public char getComponentDelimiter() {
		return delimiters[INDEX_COMPONENT];
	}

	/**
	 * Get Repetition Delimiter
	 * 
	 * @return
	 */
	public char getRepetitionDelimiter() {
		return delimiters[INDEX_REPETITION];
	}
}
