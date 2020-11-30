package com.softwareag.estd.hipaa.message;

import java.util.LinkedList;
import java.util.List;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;

public abstract class IHIPAAWrapper {
	
	public List<String> getElements(String hipaaMessageString,String segmentIdentifier) {
		if(hipaaMessageString == null) {
			throw new HipaaException("HIPAA messages is mandatory.");
		}
		
		segmentIdentifier = processISASegmentIndetifier(hipaaMessageString,
				segmentIdentifier);
		
		int startIndex;
		int endIndex;
		
		LinkedList<String> elementList = new LinkedList<String>();
		while(hipaaMessageString.length()>0) {
			startIndex = hipaaMessageString.indexOf(segmentIdentifier);
			if(startIndex==-1) {
				return elementList;
			}
			endIndex = hipaaMessageString.indexOf(segmentIdentifier,startIndex+segmentIdentifier.length());
			
			//WMH-111:This check being done to check that there is no ST and GS within the segment field data. If there is ST or GS found
			//within data it should be ignored.
			if (endIndex != -1  && "ST*".equals(segmentIdentifier)) {
				String ST01 = hipaaMessageString.substring(endIndex + segmentIdentifier.length(), endIndex + segmentIdentifier.length() + 4);
				if (!ST01.endsWith("*")) {
					endIndex = -1;
				}
			}

			if (endIndex != -1  && "GS*".equals(segmentIdentifier)) {
				String GS01 = hipaaMessageString.substring(endIndex + segmentIdentifier.length(), endIndex + segmentIdentifier.length() + 3);
				if (!GS01.endsWith("*")) {
					endIndex = -1;
				}
			}

			if(endIndex==-1) {
				String segment = hipaaMessageString.substring(startIndex);
				elementList.add(segment.trim());
				return elementList;
			} else {
				String segment = hipaaMessageString.substring(startIndex, endIndex);
				elementList.add(segment.trim());
				hipaaMessageString = hipaaMessageString.substring(endIndex);
			}
			segmentIdentifier = processISASegmentIndetifier(hipaaMessageString,
					segmentIdentifier);
			
		}
		return elementList;
	}
	
	
	/**
	 * Generates element list for ISA, GS and ST wrapper from hipaa message string using delimeters.
	 * 
	 * {@link https://iTrac.eur.ad.sag/browse/WMH-385}
	 * 
	 * @param hipaaMessageString
	 * @param segmentIdentifier
	 * @param delimeter
	 * @return
	 */
	public List<String> getElementsUsingDelimeter(String hipaaMessageString,String segmentIdentifier, HipaaMessageDelimiters delimeter) {
				
		if(hipaaMessageString == null) {
			throw new HipaaException("HIPAA messages is mandatory.");
		}
		
		segmentIdentifier = processISASegmentIndetifier(hipaaMessageString,
				segmentIdentifier);

		int startIndex;
		int endIndex;
		
		LinkedList<String> elementList = new LinkedList<String>();
		while(hipaaMessageString.length()>0) {
			
			// Fetching start index position for first occurrence of segmentIdentifier.
			startIndex = hipaaMessageString.indexOf(segmentIdentifier);
			if(startIndex==-1) {
				return elementList;
			}
			
			// Fetching next index position for next occurrence of segmentIdentifier.
			endIndex = hipaaMessageString.indexOf(segmentIdentifier,startIndex+segmentIdentifier.length());
			
			// If endIdex for the Control Segment Block is not -1 and found another control segment.
			if (endIndex != -1) {
				// Loop until end index is not -1 and actual control block has not started.
				while (!(endIndex == -1)
						&& !checkIfControlBlockStarted(segmentIdentifier, endIndex, hipaaMessageString, delimeter)
						&& endIndex + segmentIdentifier.length() < hipaaMessageString.length()) {
					endIndex = hipaaMessageString.indexOf(segmentIdentifier, endIndex + segmentIdentifier.length());
				}
			}

			// Fetching full message and adding to element list.
			if(endIndex==-1) {
				String segment = hipaaMessageString.substring(startIndex);
				elementList.add(segment.trim());
				return elementList;
			
				// 1- Fetching message till end index and adding to element list.
				// 2- Creating substring from hippaMessageString starting endIndex. 
			} else {
				String segment = hipaaMessageString.substring(startIndex, endIndex);
				elementList.add(segment.trim());
				hipaaMessageString = hipaaMessageString.substring(endIndex);
			}
			segmentIdentifier = processISASegmentIndetifier(hipaaMessageString,
					segmentIdentifier);
		}
		return elementList;
	}

	
	private boolean checkIfControlBlockStarted(String segmentIdentifier, int endIndex, String hipaaMessageString, HipaaMessageDelimiters delimeter) {
		boolean retVal = false;

		// Possible scenarios for ISA, GS and ST start:
		// ISA - ~ISA*, ~\rISA*, ~\nISA*, ~\r\nISA*, ~\r\n..ISA*
		// GS - ~GS*, ~\rGS*, ~\nGS*, ~\r\nGS*, ~\r\n..GS*
		// ST - ~ST*, ~\rST*, ~\nST*, ~\r\n~ST*, ~\r\n..ST*
	
		// Control string should not have any value other
		// then CR, LF if its a proper Control segment and not a data field.
		String controlString = hipaaMessageString.substring(0, endIndex);
		int segmentDelimeterIndex = controlString.lastIndexOf(delimeter.getSegmentDelimiter());
		// Control string should not have any value other
		// then CR, LF if its a proper Control segment and not a data field.
		if (segmentDelimeterIndex > 0) {
			
			controlString = controlString.substring(segmentDelimeterIndex+1);
			
			// Checking if control string has only CR, LF, eg. 
			// ~\rISA*, ~\nISA*, ~\r\nISA*, ~\r\n..ISA*
			if (controlString != null && !controlString.isEmpty()) {
				retVal = controlString.matches(HIPAAConstants.REGEX_CRLF);
				
			// Control Segment starts with segment delimeter eg. ~ISA*
			} else {
				retVal = true;
			}
		}
		return retVal;
	}

	private String processISASegmentIndetifier(String hipaaMessageString,
			String segmentIdentifier) {
		if(segmentIdentifier.startsWith("ISA")) {
			// WMH-385: Modified delimeter retrieval mechanism
			//HipaaMessageDelimiters delimiters = HipaaMessageDelimiters.getDelimiters(hipaaMessageString);
			HipaaMessageDelimiters delimiters = HipaaMessageDelimiters.getDelimitersBySplitting(hipaaMessageString);
			segmentIdentifier = "ISA"+delimiters.getDataElementDelimiter();
		}
		return segmentIdentifier;
	}
}
