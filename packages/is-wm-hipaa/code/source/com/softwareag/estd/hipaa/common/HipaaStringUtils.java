package com.softwareag.estd.hipaa.common;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

/**
 * @author inssin
 * A generic string handling utility. 
 *
 */
public class HipaaStringUtils {

	private HipaaStringUtils() {
		super();
	}

	private static final BaseLogger GENERAL_LOGGER = LoggerFactory.getGeneralLogger();

	/**
	 * Returns true, if the specified value is "yes" or "true".
	 * @param s	 a string value
	 * @return true, if the specified value is "true" or "yes" (ignoring case); false otherwise
	 */
	public static boolean getBooleanValue(String s) {
		return !isBlank(s) && ("yes".equalsIgnoreCase(s) || Boolean.parseBoolean(s)); 
	}
	
	/**
	 * Returns true, if the <code>searchString</code> is present in the specified string <code>s</code>.
	 * 
	 * @param s				the string within which the search should be performed
	 * @param searchString	the search string
	 * @return true, if the <code>searchString</code> is present in the string <code>s</code>, irrespective of the case
	 */
	public static boolean contains(String s, String searchString) {
		if (s != null && searchString != null) {
			return s.indexOf(searchString) >= 0;
		}
		
		return false;
	}

	/**
	 * Returns true, if the <code>searchString</code> is present in the specified string <code>s</code>,
	 * irrespective of the case of both.
	 * 
	 * @param s				the string within which the search should be performed
	 * @param searchString	the search string
	 * @return true, if the <code>searchString</code> is present in the string <code>s</code>, irrespective of the case; false otherwise
	 */
	public static boolean containsIgnoreCase(String s, String searchString) {
		if (s != null && searchString != null) {
			return HipaaStringUtils.contains(s.toLowerCase(), searchString.toLowerCase());
		}
		
		return false;
	}

	/**
	 * Returns true, if the specified string represents a null or empty string or contains 
	 * whitespace characters.
	 * 
	 * @param s		any string
	 * @return true, if the specified string represents a null or empty string or contains whitespace characters; false, otherwise	
	 */
	public static boolean isBlank(String s) {
	    if (HipaaStringUtils.isEmpty(s)) {
	        return true;
	    }	   
	    return false;
	}

	/**
	 * Returns true, if the specified collection contains non-null and not empty array.
	 * @param o		object array
	 * @return true, if the specified collection contains non-null and not empty array; false otherwise
	 */
	public static boolean isEmpty(Object[] o) {
		return o == null || o.length == 0;
	}
	public static boolean isEmpty(Object o) {
		return o == null ;
	}

	/**
	 * Returns true, if the specified string represents a null or empty string.
	 * @param s		any string
	 * @return true, if the specified string represents a null or empty string; false, otherwise	
	 */
	public static boolean isEmpty(String s) {
		return s == null || s.trim().length() == 0;
	}

	/**
	 * Returns true, if the specified string represents a non-null, non-empty and no white-space characters.
	 * @param s		any string
	 * @return true, if the specified string represents a non-null, non-empty and no white-space characters; false otherwise
	 */
	public static boolean isNotBlank(String s) {
		return !HipaaStringUtils.isBlank(s);
	}
	

	/**
	 * Returns a formatted string representation of the specified array.
	 * 
	 * @param list a string array
	 * @return a formatted string representation of the string array.
	 */
	public static String toString(String[] list) {
		StringBuilder buffer = new StringBuilder();
		if (list != null && list.length > 0) {
			int i = 0;
			for (; i < list.length - 1; i++) {
				buffer.append(list[i]);
				buffer.append(",");
			}
			buffer.append(list[i]);
		}
		
		return buffer.toString();
	}

	/**
	 * Trims the specified <code>value</code>, by removing any extra characters 
	 * beyond the specified <code>maxLength</code>.
	 * 
	 * @param value		data to be trimmed
	 * @param maxLength	maximum length allowed, beyond which the data would be trimmed.
	 * 
	 * @return the trimmed data.
	 */
	public static String trim(String value, int maxLength) {
		if (value.length() > maxLength) {
			value = value.substring(0, maxLength);
		}
	
		return value;
	}
	
	public static boolean isInteger(String s) {
	    try { 
	        Integer.parseInt(s); 
	    } catch(NumberFormatException e) { 
	    	//String message = GENERAL_LOGGER.getMessage(2014, s);
	    	//GENERAL_LOGGER.logTrace(2014, message);
	        return false; 
	    }
	    // only got here if we didn't return false
	    return true;
	}

	/**
	 * removes all the name-space prefix along with the separator
	 * 
	 * @param element
	 *            name with name-space prefixed
	 * @return elementName after removing the name-space
	 */

	public static String processNamePrefix(String elementName) {
		if (elementName != null && elementName.length() > 0) {
			return elementName.replaceAll("[a-zA-Z]*:", "");
		}
		return elementName;
	}

	/**
	 * Converts a map of string keys to a string with , separated.
	 * 
	 * @param Map
	 *            of string keys
	 * @return a string representation of the Map keys.
	 */
	public static String convertMapToString(Map<String, String> map) {
		StringBuffer listString = new StringBuffer();

		for (String s : map.keySet()) {
			listString.append(s).append(',');
		}
		listString.deleteCharAt(listString.length() - 1);
		return listString.toString();
	}

	/**
	 * Converts a List of string keys to a string with '/' separated.
	 * 
	 * @param List
	 *            of string keys
	 * @return a string representation of the Map keys.
	 */
	public static String convertListToString(List<String> list) {
		StringBuffer listString = new StringBuffer();
		for (int i = 0; i < list.size(); i++) {
			listString.append(list.get(i)).append("/");
		}
		listString.deleteCharAt(listString.length() - 1);
		return listString.toString();
	}

	/**
	 * Matches the input string with the supplied regular expression and return match result.
	 * 
	 * @param String input : Input String to be matched
	 * @param String regex : Regular expression to be used for matching.
	 * @return boolean true/false: Result of the match.
	 */
	public static boolean matchStringPattern(String input, String regex) {
		if (isEmpty(input) || isEmpty(regex)){
			return false;
		}
		
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(input.trim());
		return matcher.matches();
	}

	/**
	 *  Convert segment array into a string.
	 * 
	 * @param segments
	 * @param segmentDelimiter
	 * @param trim
	 * @return
	 */
	public static String convertArrayToString(String[] segments, char segmentDelimiter, boolean trim) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < segments.length; i++) {
			sb.append(segments[i]).append(segmentDelimiter);
		}
		if (trim) {
			sb.deleteCharAt(sb.length() - 1);
		}
		return sb.toString();
	}

	/**
	 * Convert segment array into a string.
	 * 
	 * @param segments
	 * @return
	 */
	public static String convertArrayToString(String[] segments) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < segments.length; i++) {
			sb.append(segments[i]);
		}
		return sb.toString();
	}
	
	/**
	 * Verifies whether string is alphanumeric or not
	 * 
	 * @param data
	 * @return
	 */
	public static boolean isAlphaNumeric(String data) {	
		//x20 is space
		//x24 is $
		//x5c is \
		//x60 is `
		//x22 is "
		
		//TODO: Add the rest of the non ascii characters to this list.
		String HIPAA_AN_CHARACTERSET = "[A-Za-z0-9!*&'()+,-./:;?\\x20=%@_{}|<\\x5c>\\x24#\\x60\\x22~^\\[\\]]+";
		if (data.matches(HIPAA_AN_CHARACTERSET)) {
			return true;
		}
		return false;
	}
	
	/**
	 * Verifies whether string is numeric or not
	 * 
	 * @param data
	 * @return
	 */
	public static boolean isNumeric(String data) {	
		if (data.matches(HIPAAConstants.REGEX_DIGITS_ONLY)) {
			return true;
		}
		return false;
	}
	
	/**
	 * Return loop numeric code 2010 from the nsName e.g. ns:Loop_2010AA
	 * 
	 * @param nsName
	 * @return
	 */
	public static String fetchLoopNumericCode(String nsName) {
		String loopId = null;
		if (isEmpty(nsName) || !nsName.startsWith(HIPAAConstants.NSLOOP)) {
			return loopId;
		}
		loopId = nsName.substring(HIPAAConstants.NSLOOP.length()+1, HIPAAConstants.NSLOOP.length()+ 5);
		try {
			Integer.parseInt(loopId);
		} catch (Exception e) {
			loopId = null;
		}
		return loopId;
	}
	
	/**
	 * Return loop identifier 2010AA from the nsName e.g. ns:Loop_2010AA
	 * 
	 * @param nsName
	 * @return
	 */
	public static String fetchLoopIdentifier(String nsName) {
		String loopId = null;
		if (isEmpty(nsName) || !nsName.startsWith(HIPAAConstants.NSLOOP)) {
			return loopId;
		}
		return nsName.substring(HIPAAConstants.NSLOOP.length()+1);
	}
}
