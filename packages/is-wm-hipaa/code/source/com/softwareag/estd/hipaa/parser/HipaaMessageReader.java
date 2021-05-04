package com.softwareag.estd.hipaa.parser;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.envelopes.SE_Segment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

/**
 * @author inssin <br>
 * This class would be responsible for reading the incoming message either as a String or Stream <br>
 * And then fetching all the segment to a Queue which parser could use to parse. <br>
 * The reason for using the HipaaSegment Queue is to support the large stream data.
 * 
 */

public class HipaaMessageReader implements HIPAAConstants {

	private List<HipaaSegment> inputSegmentList; // TODO do we need to make it thread safe
	private HipaaMessageDelimiters delimiters;
	private InputStream hipaaMessageStream;
	private String[] segmentList;
	private int segmentNumber = 0;

	public void setDelimiters(HipaaMessageDelimiters delimiters) {
		this.delimiters = delimiters;
	}

	public String[] getSegments() {
		return segmentList;
	}
	
	public int getNumberOfSegments() {
		if(segmentList == null) {
			throw new HipaaException("Message reader not initialized correctly. Segment List is null");
		}
		return segmentList.length;
	}
	
	private HipaaMessageReader(List<HipaaSegment> inputSegmentQueue,
			HipaaMessageDelimiters delimiters, String[] segmentList) {
		this.inputSegmentList = inputSegmentQueue;
		this.delimiters = delimiters;
		this.hipaaMessageStream = null;
		this.segmentList = segmentList;
	}

	private HipaaMessageReader(List<HipaaSegment> hipaaSegmentQueue,
			HipaaMessageDelimiters delimiters, InputStream hipaaMessageStream) {
		this.inputSegmentList = hipaaSegmentQueue;
		this.delimiters = delimiters;
		this.hipaaMessageStream = hipaaMessageStream;
	}

	/**
	 * Returns the HipaaMessageReader with delimiters fetched from hipaaMessage. <br>
	 * The method returns null, if any segments couldn't be fetched from the hipaaMessage. <br>
	 * 
	 * @param hipaaMessage
	 * @return {@link HipaaMessageReader}
	 */
	public static HipaaMessageReader getHipaaMessageReader(String hipaaMessage) {
		return getHipaaMessageReader(hipaaMessage, false);
    }

	/**
	 * 
	 * Returns the HipaaMessageReader with delimiters fetched from hipaaMessage. <br>
	 * The method returns null, if any segments couldn't be fetched from the hipaaMessage <br>
	 * or any error occurs while reading the hipaaMessage stream.
	 * 
	 * @param hipaaMessageStream
	 * @return {@link HipaaMessageReader}
	 */
	public static HipaaMessageReader getHipaaMessageReader(InputStream hipaaMessageStream)
	{
		return getHipaaMessageReader(hipaaMessageStream, false);

	}

	/**
	 * if defaultDelimiters is set to false reader is constructed with
	 * delimiters present in the hipaaMessage.<br>
	 * 
	 * The method returns null, if any segments couldn't be fetched from the hipaaMessage. <br>
	 * 
	 * 
	 * @param hipaaMessage
	 * @param defaultDelimiters
	 * @return {@link HipaaMessageReader}
	 */
	public static HipaaMessageReader getHipaaMessageReader(String hipaaMessage,
			boolean defaultDelimiters) {
		HipaaMessageReader hipaaMessageReader = null;
		HipaaMessageDelimiters delimiters = null;
		List<HipaaSegment> hipaaSegmentQueue = new ArrayList<HipaaSegment>();

		// get the delimiters
		if (defaultDelimiters) {
			delimiters = new HipaaMessageDelimiters();
		} else {
			// WMH-385: Modified delimeter retrieval mechanism
			//delimiters = HipaaMessageDelimiters.getDelimiters(hipaaMessage);
			delimiters = HipaaMessageDelimiters.getDelimitersBySplitting(hipaaMessage);
		}
		
		String[] segmentListLocal = null;

		char segmentDelimiter = delimiters.getSegmentDelimiter();
		segmentListLocal = hipaaMessage.split(Pattern.quote(String.valueOf(segmentDelimiter)));
		fillupHipaaSegmentQueue(delimiters, hipaaSegmentQueue, segmentListLocal);
		

		if (!hipaaSegmentQueue.isEmpty()) {
			hipaaMessageReader = new HipaaMessageReader(hipaaSegmentQueue,
					delimiters,segmentListLocal);
		} 
//		else {
//			throw new HipaaException(LoggerFactory.getGeneralLogger()
//					.getMessage(2003));
//		}

		// return null if hipaaSegmentQueue is empty. 
		return hipaaMessageReader;
	}
	
	
	public static HipaaMessageReader getHipaaMessageReader(String hipaaMessage,
			HipaaMessageDelimiters hipaaDelimiters) {
		HipaaMessageReader hipaaMessageReader = null;
		HipaaMessageDelimiters delimiters = hipaaDelimiters;
		List<HipaaSegment> hipaaSegmentQueue = new ArrayList<HipaaSegment>();
		
		String[] segmentList = null;
		char segmentDelimiter = delimiters.getSegmentDelimiter();
		segmentList = hipaaMessage.split(Pattern.quote(String.valueOf(segmentDelimiter)));
		
		fillupHipaaSegmentQueue(delimiters, hipaaSegmentQueue, segmentList);

		

		if (!hipaaSegmentQueue.isEmpty()) {
			hipaaMessageReader = new HipaaMessageReader(hipaaSegmentQueue,
					delimiters,segmentList);
		} 
//		else {
//			throw new HipaaException(LoggerFactory.getGeneralLogger()
//					.getMessage(2003));	
//		}

		// return null if hipaaSegmentQueue is empty. 
		return hipaaMessageReader;
	}

	/**
	 * if defaultDelimiters is set to false reader is constructed with
	 * delimiters present in the hipaaMessage.<br>
	 * 
	 * The method returns null, if any segments couldn't be fetched from the hipaaMessage <br>
	 * or any error occurs while reading the hipaaMessage stream.
	 * 
	 * @param hipaaMessageStream
	 * @param defaultDelimiters
	 * @return {@link HipaaMessageReader}
	 */
	public static HipaaMessageReader getHipaaMessageReader(
			InputStream hipaaMessageStream, boolean defaultDelimiters) {
	
			HipaaMessageDelimiters delimiters = null;
			List<HipaaSegment> hipaaSegmentQueue = new ArrayList<HipaaSegment>();
			HipaaMessageReader hipaaMessageReader = null;
	
			// read from the stream
			String messagePart = null;
			try{
				messagePart = readFromStream(hipaaMessageStream);
			} catch (HipaaException he){
				// Some exception occured while reading data from the stream, either IO or no data to read or 
				// end of stream, in any case the HipaaMessageReader couldn't be initialized. So return null.
				LoggerFactory.getGeneralLogger().logError(HIPAAUtils.getStackTraceMessage(he),he);
				return hipaaMessageReader;
			}
			
	
			// get the delimiters
			if (defaultDelimiters) {
				delimiters = new HipaaMessageDelimiters();
			} else {
				// WMH-385: Modified delimeter retrieval mechanism
				//delimiters = HipaaMessageDelimiters.getDelimiters(messagePart);
				delimiters = HipaaMessageDelimiters.getDelimitersBySplitting(messagePart);
			}
	
			String[] segmentList = null;

			try{
			// initialize the HipaaSegments Queue.
			char segmentDelimiter = delimiters.getSegmentDelimiter();
			segmentList = messagePart.split(Pattern.quote(String.valueOf(segmentDelimiter)));
			} catch (Exception he){
				throw new HipaaException(LoggerFactory.getParsingLogger().getMessage(2007));
				
			}
			fillupHipaaSegmentQueue(delimiters, hipaaSegmentQueue, segmentList);

	
			if (!hipaaSegmentQueue.isEmpty()) {
				hipaaMessageReader = new HipaaMessageReader(hipaaSegmentQueue,
						delimiters, hipaaMessageStream);
			} 
//			else {
//				throw new HipaaException(LoggerFactory.getGeneralLogger()
//						.getMessage(2003));
//			}
	
			// return null if hipaaSegmentQueue is empty. 
			return hipaaMessageReader;
	}

	/**
	 * @param delimiters
	 * @param hipaaSegmentList
	 * @param segmentList
	 */
	private static void fillupHipaaSegmentQueue(
			HipaaMessageDelimiters delimiters,
			List<HipaaSegment> hipaaSegmentList, String[] segmentList) {

		boolean foundTransactionStart = false;
		for (String segmentData : segmentList) {
			String segmentName = identifySegmentName(segmentData,
					delimiters.getDataElementDelimiter());

			if (segmentName != null) {

				//Adding only ST transctions to the hipaaSegmentQueue
				//If ISA,GS,GE,IEA are encountered, corresponding objects are initialized
				//TODO HAndle arrays of GS and ST segments
				if("ISA".equals(segmentName) || "GS".equals(segmentName) || "GE".equals(segmentName))
				{
					//This is an ISA and GS and GE segment
					continue;
				}
				
				if("IEA".equals(segmentName))
				{
					//This is an IEA segment
					break;
				}
				//TODO handle multiple GS and ST segments.
				
				if (!foundTransactionStart) {
					if (!("ST".equals(segmentName))) {
						// keep ignoring the segments until ST is found
						continue; 
					}
					foundTransactionStart = true;
					// ST segment found
					ST_Segment stSegment = new ST_Segment(segmentData,
							segmentName, delimiters);
					hipaaSegmentList.add(stSegment);
					continue;
				}
				
				if ("SE".equals(segmentName)) {
					foundTransactionStart = false;
					SE_Segment seSegment = new SE_Segment(segmentData, segmentName, delimiters);
					hipaaSegmentList.add(seSegment);
					continue;
					//break; // ignore all the segments after SE
				}
				
				hipaaSegmentList
						.add(new HipaaSegment(segmentData, segmentName, delimiters));

			} else {
				throw new HipaaException(LoggerFactory.getParsingLogger()
						.getMessage(2003, segmentData));
			}
		}
	}

	private static String readFromStream(InputStream hipaaMessageStream) {
		String messagePart = null;
		try {
			byte[] buffer = new byte[BUFFER_READ_SIZE];
			if (hipaaMessageStream.read(buffer) != -1) { // not end of stream
				// at least some data is read
				if (buffer.length > 0) { 
					messagePart = new String(buffer);
				} else {
					// No data read, so throw exception indicating nothing to read. Also close the stream.
					throw new HipaaException(LoggerFactory.getGeneralLogger()
							.getMessage(2002));
				}
			} else {
				// end of stream encountered, throw some exception and discard
				// the stream object. so that no further read is required.
				throw new HipaaException(LoggerFactory.getGeneralLogger()
						.getMessage(2004));
			}
		} catch (IOException e) {
			// some IO exception occured, so close the stream and throw the exception back.
			throw new HipaaException(e);
		} finally {
			if (hipaaMessageStream != null) {
				try {
					hipaaMessageStream.close();
					hipaaMessageStream = null;
				} catch (IOException e) {
					LoggerFactory.getGeneralLogger().logWarning(e);
				}
			}
		}
		
		return messagePart;
	}

	private static String identifySegmentName(String segment, char dataElementDelimiter)
	{

		int firstIndexOfDataElementSeperator = segment.indexOf(dataElementDelimiter);
		if (firstIndexOfDataElementSeperator > 0)
		{
			return segment.substring(0, firstIndexOfDataElementSeperator).trim();
		}
		return segment.trim();
	}

	public HipaaSegment lookupCurrentInputSegment() {
		// if the queue is empty you may have to read more data from the stream

		if (hipaaMessageStream == null) {
			// either this is not a stream input or all the data is read from
			// the stream
			if (hasReachedUpperLimit() && segmentNumber == 0) {
				return null;
			} else
				return inputSegmentList.get((segmentNumber - 1));
		}

		// below code will be executed only if the stream is not null, which
		// means the input type is stream
		if (!hasReachedUpperLimit() && segmentNumber != 0) {
			return inputSegmentList.get((segmentNumber - 1));
		} else { // no data found in queue to read the
			     // stream again
			readMoreFromStream();
			if (!hasReachedUpperLimit() && segmentNumber != 0) {
				return inputSegmentList.get((segmentNumber - 1));
			}
			return null;
		}
	}

	public HipaaSegment lookupNextInputSegment() {
		// if the queue is empty you may have to read more data from the stream

		if (hipaaMessageStream == null) {
			// either this is not a stream input or all the data is read from
			// the stream
			if( hasReachedUpperLimit()){
				return null;
			}else
				return inputSegmentList.get(segmentNumber);
		}

		// below code will be executed only if the stream is not null, which
		// means the input type is stream
		if (!hasReachedUpperLimit()) {
			return inputSegmentList.get(segmentNumber);
		}else { // no data found in queue to read the
										// stream again
				readMoreFromStream();
				if (!hasReachedUpperLimit()) {
					return inputSegmentList.get(segmentNumber);
				}
				return null;
			}
	}
	
	public HipaaSegment getCurrentHipaaSegment() {
		return inputSegmentList.get(segmentNumber);
	}
	
	public boolean isMoreSegmentAvailable() {
		// if the queue is empty you may have to read more data from the stream

		if (hipaaMessageStream == null) {
			// either this is not a stream input or all the data is read from
			// the stream
			//return (inputSegmentQueue.peek());
			
			if (hasReachedUpperLimit()){
				return false;
			}
			return true;
		}

		// below code will be executed only if the stream is not null, which
		// means the input type is stream
		if(!hasReachedUpperLimit()){
			return true;
		}else{
			// no data found in queue to read the stream again
				readMoreFromStream();
				if (hasReachedUpperLimit()){
					return false;
				}
				return true;
		}
	}

	private boolean hasReachedUpperLimit(){
		return (inputSegmentList.size() == segmentNumber);
	}
	
	/*
	 * This API will check and return boolean if the HL segment has any child
	 * segments. Returns true if the child HL segment exists Returns false when the
	 * child HL segment does not exists
	 */
	public boolean isHLChildSegmentExists() {
		int inputSegmentSize = inputSegmentList.size();
		if (segmentNumber < inputSegmentSize) {
			for (int i = segmentNumber + 1; i < inputSegmentSize; i++) {
				HipaaSegment segment = inputSegmentList.get(i);
				if (segment.getSegmentName().startsWith("HL")) {
					return true;
				}
			}
		}
		return false;
	}
	
	private void readMoreFromStream() {
		// fetch some more data from the stream and re-fill the queue.
		String messagePart = null;
		try {
			messagePart = readFromStream(this.hipaaMessageStream);
		} catch (HipaaException he) {
			// some error occured while reading stream so, close the stream
			this.hipaaMessageStream = null;
			throw he;
		}

		String[] segmentListLocal = null;
		if (messagePart != null) {
			char segmentDelimiter = delimiters.getSegmentDelimiter();
			segmentListLocal = messagePart.split(Pattern.quote(String.valueOf(segmentDelimiter)));
		}

		if (segmentListLocal != null && segmentListLocal.length > 0) {
			fillupHipaaSegmentQueue(delimiters, this.inputSegmentList,
					segmentListLocal);
		}
	}
	
	

	public HipaaSegment fetchNextInputSegment() {
		// if the queue is empty you may have to read more data from the stream
		if (hipaaMessageStream == null) {
			// either this is not a stream input or all the data is read from
			// the stream
			if (!hasReachedUpperLimit()) {
				return inputSegmentList.get(segmentNumber++);
			}
			return null;
		}

		// below code will be executed only if the stream is not null, which
		// means the input type is stream

	
		if(!hasReachedUpperLimit()){
			return inputSegmentList.get(segmentNumber++);
		}else{
			// no data found in queue to read the stream again
				readMoreFromStream();
				if (!hasReachedUpperLimit()){
					return inputSegmentList.get(segmentNumber++);
				}
				return null;
		}
	}

	/**
	 * @return the delimiters
	 */
	public HipaaMessageDelimiters getDelimiters() {
		return delimiters;
	}

	public void reset() {
		segmentNumber = 0;
	}

	public void skipSegmentsTillNextHLSegment() {
		int currentSegementNumber = segmentNumber;
		while (lookupNextInputSegment() != null && !lookupNextInputSegment().getSegmentName().startsWith("HL")) {
			fetchNextInputSegment();
		}
		if (lookupNextInputSegment() == null) {
			segmentNumber = currentSegementNumber;
		}
	}

	public boolean containsSegment(String segmentName) {
		boolean isPresent = false;
		for(HipaaSegment segName:inputSegmentList){
			if(segName.getSegmentName().equals(segmentName)){
				isPresent = true;
				break;
			}
		}
		return isPresent;
	}
	
	public String get278ReqRes() {
		String req_res = "";
		String STSegment = segmentList[0];
		String STSegmentArr[] = STSegment.split("\\"+HipaaMessageDelimiters.DEFAULT_DATAELEMENT_DELIMITER);
		if (STSegmentArr.length > 3 && STSegmentArr[3].equals(HIPAAConstants.HIPPA_278_VERSION) && STSegmentArr[1].equals("278")) {
			req_res = "-Req";
			String bhtSegment = segmentList[1];
			String bhtSegmentArr[] =  bhtSegment.split("\\"+HipaaMessageDelimiters.DEFAULT_DATAELEMENT_DELIMITER);
			if (bhtSegmentArr.length > 2 && bhtSegmentArr[2].equals(HIPAAConstants.RESPONSE_CODE_278)) {
				req_res = "-Res";
			}
		}

		return req_res;
	}
}
