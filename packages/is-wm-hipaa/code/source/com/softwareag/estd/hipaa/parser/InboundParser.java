package com.softwareag.estd.hipaa.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.data.ConditionInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAErrorListInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.data.IfInfo;
import com.softwareag.estd.hipaa.validation.data.LXCounterFormatInfo;
import com.softwareag.estd.hipaa.validation.data.ThenInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.wm.app.tn.util.StringUtil;
import com.wm.data.IData;
import com.wm.data.IDataCursor;
import com.wm.data.IDataFactory;

public class InboundParser {

	private HipaaNode hipaaNode;
	private HipaaMessageReader messageReader;
	HIPAATransactionValidationInfo validationInfo;
    //Making this as Linkedhashset so that the errors are ordered
	private Map<Integer, Integer> segmentNumberMap = new LinkedHashMap<Integer, Integer>();
	
	private int matchedSegmentPos = 0;
	private List<String> alreadyVisitedSegment = new ArrayList<String>();
	private Map<String, HipaaNode> requiredSegmentInLoopMap = new LinkedHashMap<String, HipaaNode>();
		
	// WMH-452 : Adding map to capture the unordered loop information which can occur unordered as per impl guide.
	private Map<String, Map<String, HipaaNode>> missingLoopMap = new LinkedHashMap<String, Map<String, HipaaNode>>();
	
	private Map<String, HIPAAXSDValidationInfo> xsdInfo; 
	
	public Map<Integer, Integer> getSegmentNumberMap() {
		return segmentNumberMap;
	}

	private Integer segmentCounter = Integer.valueOf(0);

	private int HLCounter = 1;
	private int LXCounter = 0;
	
	private String counterFormat = null;
	private String counterResetLoop = null;
	private Set<String> lxUniqueCounterNumberSet = new HashSet<String>();

	public InboundParser(HipaaMessageReader messageReader, HipaaNode hipaaNode, HIPAATransactionValidationInfo info) {
		if(hipaaNode == null) {
			throw new HipaaException("HIPAA node is mandatory ");
		}
		this.hipaaNode = hipaaNode;
		this.messageReader = messageReader;
		this.validationInfo = info;
	}
	
	public InboundParser(HipaaMessageReader resetAndGetMessageReader, HipaaNode hipaaNode2,
	        HIPAATransactionValidationInfo transactionValidationInfo, Map<String, HIPAAXSDValidationInfo> xsdInfo) {
		this(resetAndGetMessageReader, hipaaNode2, transactionValidationInfo);
		this.xsdInfo = xsdInfo;
    }

	public HIPAATransactionValidationInfo getValidationInfo() {
		return validationInfo;
	}



	/**
	 * The method will return the IData representation of
	 * {@link HipaaMessageReader}. <br>
	 * For parsing the hipaaMessage it will make use of ISDoctype represented by
	 * {@link HipaaNode}. <br>
	 * 
	 * This method does the following validations: <br>
	 * - Sequence of Segments <br>
	 * - Field, segment and Loop repeats <br>
	 * - Optional and Mandatory checks(will not validate the Not used fields) <br>
	 * - Validates the HL segments for loops. <br>
	 * - 
	 * 
	 * @param validate
	 * @return
	 * @throws HipaaException
	 */
	public IData deserialize(boolean validate) throws HipaaException {
		IData messageData = createIData();
		IDataCursor recordCursor = messageData.getCursor();


		// get the list of all the records/Segments from schema
		List<HipaaNode> segmentsPart = hipaaNode.getChildNodes();

		
		// Fetch line counter information from xsd validation info
		if (segmentsPart.get(0).getfullName().startsWith("ns:ST")) {
			HIPAAXSDValidationInfo validationInfo = getXSDValidationInfo(segmentsPart.get(0));
			if (validationInfo != null) {
				LXCounterFormatInfo lxCounterFormatInfo = validationInfo.getLXCounterFormatInfo();
				counterFormat = lxCounterFormatInfo !=  null ? lxCounterFormatInfo.getCounterFormat() : null;
				counterResetLoop = lxCounterFormatInfo !=  null ? lxCounterFormatInfo.getCounterResetSegment() : null;
			}
		}
		for (int i = 0; i < segmentsPart.size(); i++) {
			
			boolean found = false;
			HipaaNode segment = segmentsPart.get(i); // segment under consideration

			// handle loop repeat here
			if (segment.isList()){
				// this means the loop is a collection and may repeat.
				
				do {
					if (messageReader.isMoreSegmentAvailable()){
						if (HipaaStringUtils.isNotBlank(messageReader.lookupNextInputSegment().getSegmentData())){ // No need to loop if there are no more segments in the messageReader to process 
							
							boolean loopFoundTemp = processData(recordCursor, segmentsPart, i, segment);
							
							if (!found){
								found = loopFoundTemp; // this means it is the first element to be found for this loop.
							} 
							
							if (loopFoundTemp){
								populateLoopIDataList(recordCursor);
							} else {
								break;
							}
							
						} else {
							
							if (segment.isRequired()) {
								setLoop_SegmentErrors(segment, null); // log error if the expected segment or
																	  // loop was required.
							}
							break;
						}
					}else {
						break;
					}
				}while(repeatDataAvailable(segment));
				
			} else {
				found = processData(recordCursor, segmentsPart, i, segment);
			}

			// log errors if data not found
			if (segment.isRequired() && !found && !segment.isLoop()
			        && !messageReader.containsSegment(segment.getSimpleName())) {
				setLoop_SegmentErrors(segment, "2");
			}
		}
		
		if (messageReader.isMoreSegmentAvailable()){
			String remainingData = getRemainingData();
			recordCursor.insertAfter("UnIdentified Data", remainingData);
			setUnIdentifiedDataError(remainingData);
		}
		
		// Resetting the cache of segments visited already after 
		// deserilizing to release memory.
		alreadyVisitedSegment.clear();
		return messageData;

	}

	private boolean deserializeLoop(IDataCursor loopCursor, HipaaNode loop) {
		// this could be loop, handle loop here.
		/**
		 * A loop may have following things : Set of one or more segments Set of Loops again Mixed set of
		 * loops and segments. Further the segments within loops may repeat n number of times.
		 */

		// one a loop is encountered fetch the child records and if the child
		// record is segment call deserializeSegment
		// and if the child is loop again, get the children further till a
		// segment is found.

		// first identify if the loop is present and pass this information back
		// to the caller.
		// if any of the mandatory/optional segment is found means loop is
		// present

		boolean loopFound = false;

		HipaaNode parent = loop;
		boolean isParentRequired = parent.isRequired();
		String parentLoopId = HipaaStringUtils.fetchLoopNumericCode(parent.getfullName());
		String parentLoopCode = HipaaStringUtils.fetchLoopIdentifier(parent.getfullName());
		
		boolean isFirstElementFound = false;

		if (!loop.isLeafNode()) {

			// get the children of this loop
			List<HipaaNode> segmentsPart = loop.getChildNodes();
			if (!checkIfLoopRequired(loop)) {
				return false;
			}

			for (int i = 0; i < segmentsPart.size(); i++) {
				HipaaNode segment = segmentsPart.get(i);
				boolean loopFoundTemp = false;
				
				// WMH-452: rechecking if loop was not found earlier due to unordered occurrence of the 
				// example loop 2010AB present before 2010AA in Loop 2000A.
				if (missingLoopMap.size() > 0) {
					String parentLoopIdentifier = parentLoopId;
					String segmentLoopCode = HipaaStringUtils.fetchLoopNumericCode(segment.getfullName());
					if (!missingLoopMap.containsKey(parentLoopIdentifier) && segmentLoopCode == null) {
						checkIfMissingLoopIsRequired();
					}
				}

				// Checking if the current segment is LX counter.
				HipaaSegment thisSegment = messageReader.getCurrentHipaaSegment();
				if (counterResetLoop != null && counterResetLoop.equals(thisSegment.getSegmentName())) {
					LXCounter = 1;
					lxUniqueCounterNumberSet.clear();
				}
				
				// check if the HLCode matches, other wise skip processing
				if ("HL".equals(segment.getSimpleName())) {
					if (isHLSegmentFound()) {
						if (!isHLSegmentDataValid(segment)) {
							// This check will make sure that first HL segment doesn't contain any errors
							if (loop.getParent() != null && loop.getParent().getParent() == null) {
								setHL_InvalidSegmentData(loop, segment);
							}
							break;
						}

						if (!isHLChildSegmentExists()) {
							// This check has been added to validate for the last HL segment in a
							// transaction, where the HL04 value is 1 and
							// does not contain the child HL segments
							HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo(
									"" + (segmentCounter + 1));
							HipaaSegment currentSegment = messageReader.getCurrentHipaaSegment();
							String[] allFields = currentSegment
									.getFields(messageReader.getDelimiters().getDataElementDelimiter());

							String errorMsg = LoggerFactory.getValidationLogger().getMessage(5012, allFields[1]);
							HipaaError error = HIPAAErrorUtils.createError(validationInfo,
									HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT, null, errorMsg, allFields[4],
									messageReader.getCurrentHipaaSegment().getSegmentData(), segment.getfullName(),
									"4");
							HIPAADataElementValidationInfo hipaaEleValidationInfo = new HIPAADataElementValidationInfo(
									"4");
							hipaaEleValidationInfo.getErrors().add(error);
							hipaaSegmentValidationInfo.addDataElementInfo(hipaaEleValidationInfo);
							validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);
							}

						HLCounter = HLCounter + 1;
					} else {
						if (loop.isRequired()) {
							setHL_LoopMissingError(loop, segment); // log error if the expected segment or
							                                       // loop was required.
						}
						break;
					}
				}

				if (segment.isList()) {
					// this means the loop is a collection and may repeat.
					do {
						if (messageReader.isMoreSegmentAvailable()) {
							// No need to loop if there are no more segments in the messageReader to process
							if (HipaaStringUtils.isNotBlank(messageReader.lookupNextInputSegment().getSegmentData())) {
								loopFoundTemp = processData(loopCursor, segmentsPart, i, segment);

								if (!loopFound) {
									loopFound = loopFoundTemp; // this means it is the first element to be
									                           // found for this loop.
								}

								if (loopFoundTemp) {
									populateLoopIDataList(loopCursor);
								} else {

									break; // no point in looking for repeat data as the first data itself not
									       // found.
								}

							} else {

								if (segment.isRequired()) {
									setLoop_SegmentErrors(segment, null); // log error if the expected segment
									                                      // or loop was required.
								}
								break;
							}
						} else {
							break;
						}

					} while (repeatDataAvailable(segment));

				} else {
					loopFoundTemp = processData(loopCursor, segmentsPart, i, segment);

					// if at least one element is found for loop, then loopFound should be always set to true.
					if (!loopFound) {
						loopFound = loopFoundTemp; // this means it is the first element to be found for this
						                           // loop.
					}
				}
				
				// WMH-452: Populate missingloopmap if loop is not found due to unordered occurrence of the 
				// example loop 2010AB present before 2010AA in Loop 2000A.
				//if (i == 0 && !loopFound && parentLoopId != null && (!parentLoopId.endsWith("00") || parent.getParent().getSimpleName().startsWith("X12"))) {
				if (i == 0 && !loopFound && parentLoopId != null ) { // && (!parentLoopId.endsWith("00") || parent.getParent().getSimpleName().startsWith("X12"))) {
					if (!(parentLoopCode !=null && parentLoopCode.length() == 4)) {
						String nextSegment = messageReader.lookupNextInputSegment().getSegmentData();
						nextSegment = nextSegment.replaceAll("\r\n", "");
						if (nextSegment.startsWith(segment.getSimpleName())) {
							String[] loopQualifier = findSegmentQualifier(segmentsPart, i);
							if (loopQualifier != null && loopQualifier.length > 0) {
								Map<String, HipaaNode> missingLoop = missingLoopMap.get(parentLoopId);
								if (missingLoop == null) {
									missingLoop = new LinkedHashMap<>();
									missingLoopMap.put(parentLoopId, missingLoop);
								}
								for (String segmentQualifier : loopQualifier) {
									if (missingLoop.get(segmentQualifier) == null) {
										missingLoop.put(segmentQualifier, parent);
									}
								}	
							}
							break;
						}
					}
				}

				if (!isParentRequired) { // if the first element of a optional parent is not present then need
                    // not log the error, just return loopFound as false.
					
					if ((i == 0) && loopFound) { // checks if this is the first element of the loop
						isFirstElementFound = true;
					}
					
					if (!isFirstElementFound) {
						break; // if the first element it self is not found in the loop then no point in
						       // looking for other elements of the loop.
					}
				}
				
				// Generating error for missing loop which is required
				//if (!alreadyVisitedSegment.contains(segment.getPath())) { alreadyVisitedSegment.add(otherSegment.getPath()+"->"+otherSegment.getName());
				if (!alreadyVisitedSegment.contains(segment.getPath()+"->"+segment.getName())) { 
					if (segment.isRequired() && !loopFound) {
						setLoop_SegmentErrors(segment, "2");
						// WMH-452
						String nextSegment = messageReader.lookupNextInputSegment().getSegmentData();
						nextSegment = nextSegment.replaceAll("\r\n", "");
						if (nextSegment.startsWith(segment.getSimpleName())) 
							messageReader.fetchNextInputSegment();
						
						// Generating error for missing segment which is required in loop and loop already found
					} else if (segment.isRequired() && !segment.isLoop() && loopFound && !loopFoundTemp) {
						// if a segment is required and corresponding loop exists with at-least a segment
						
						//if (!segment.getIsNodeVisited()) {
							setLoop_SegmentErrors(segment.getParent(), segment, "2");
						
					}
				}
			}
		}
		
		// WMH-542 Fixed issue related to required segments missing in loop found while fixing customer issue
		if (!requiredSegmentInLoopMap.isEmpty()) {
			Set<String> keys = requiredSegmentInLoopMap.keySet();
			for (String key : keys) {
				HipaaNode node = requiredSegmentInLoopMap.get(key);
				//if (!alreadyVisitedSegment.contains(node.getPath())) 
				if (!alreadyVisitedSegment.contains(node.getPath()+"->"+node.getName()))
					setLoop_SegmentErrors(node.getParent(), node, "2", key);
			}
			requiredSegmentInLoopMap.clear();
		}

		return loopFound;
	}

	// WMH-452: Check the missing loop again if loop was not found earlier due to unordered occurrence of the loop 
	// example loop 2010AB present before 2010AA in Loop 2000A.
	private void checkIfMissingLoopIsRequired() {
		Set<String> missingLoopSet = missingLoopMap.keySet();
		Set<String> foundSegmentQualifierSet = new HashSet<String>();
		for (String missingLoopKey : missingLoopSet) {
			Map<String, HipaaNode> qualifierMap = missingLoopMap.get(missingLoopKey);
			String nextSegment = messageReader.lookupNextInputSegment().getSegmentData().trim();
			if (qualifierMap != null ) {
				while (!qualifierMap.isEmpty()) {
					nextSegment = messageReader.lookupNextInputSegment().getSegmentData().trim();
					String[] segmentFields = nextSegment.split("\\"+messageReader.getDelimiters().getDataElementDelimiter());
					String qualifier = segmentFields.length > 1 ? segmentFields[1] : null;
					HipaaNode segment = qualifierMap.get(qualifier);
					//WMH-496 Adding next segment check with HipaaNode found qualifier map of missing loop.
					if (segment != null && segment.getChildNodes() != null
							&& nextSegment.startsWith(segment.getChildNodes().get(0).getSimpleName())) {
						IData segmentData = createIData();
						IDataCursor segmentCursor = segmentData.getCursor();
						if(deserializeLoop(segmentCursor, segment)) {
							String[] loopQualifier = findSegmentQualifier(segment.getChildNodes(), 0);
							for (String lqualifier : loopQualifier) {
								if (!segment.isList() ) {
									qualifierMap.remove(lqualifier);
								}
								foundSegmentQualifierSet.add(lqualifier);	
							}
						} 
					} else {
						Set<String> loopSetKey = qualifierMap.keySet();
						for (String loopKey : loopSetKey) {
							segment = qualifierMap.get(loopKey);
							if (segment.isRequired() && !foundSegmentQualifierSet.contains(loopKey)) {
								setLoop_SegmentErrors(qualifierMap.get(loopKey), "2");
							}
						}
						qualifierMap.clear();
					}
				}
				missingLoopMap.remove(missingLoopKey);
			} else {
				missingLoopMap.remove(missingLoopKey);
			}
		}
		foundSegmentQualifierSet.clear();
	}

	private boolean checkIfLoopRequired(HipaaNode loop) {
		/*String lookupKey = loop.getfullName();
		lookupKey = lookupKey.substring(lookupKey.indexOf(":") + 1);
		if (xsdInfo != null) {*/
			HIPAAXSDValidationInfo validationInfo = getXSDValidationInfo(loop);
			if (validationInfo != null) {
				HIPAARuleInfo ruleInfo= validationInfo.getRuleInfo();
				if (ruleInfo != null) {
					return checkLoopLevelRuleInfo(ruleInfo, loop.getChildNodes());
				}
			}
/*		}
		*/
		return true;
	}
	
	private HIPAAXSDValidationInfo getXSDValidationInfo(HipaaNode loop) {
		String lookupKey = loop.getfullName();
		lookupKey = lookupKey.substring(lookupKey.indexOf(":") + 1);
		return xsdInfo != null ? xsdInfo.get(lookupKey) : null;
	}

	private boolean checkLoopLevelRuleInfo(HIPAARuleInfo ruleInfo, List<HipaaNode> segmentsPart) {
		// TODO Auto-generated method stub
		ConditionInfo condInfo = ruleInfo.getConditionInfo();
		if (condInfo != null) {
			IfInfo ifInfo = condInfo.getIfInfo();
			ThenInfo thenInfo = condInfo.getThenInfo();
			if (ifInfo != null && thenInfo != null) {
				HipaaSegment nextDataRecord = messageReader.lookupNextInputSegment();
				//int fieldPosition = Integer.parseInt(HIPAAValidationUtils.getFieldPosition(ifInfo.getKey()));
				int fieldPosition = Integer.parseInt(ifInfo.getKey().split("_")[1]);
				String messageFieldVal = nextDataRecord.getFieldAt(HipaaMessageDelimiters.DEFAULT_DATAELEMENT_DELIMITER, fieldPosition +1);
				if (nextDataRecord.getSegmentName().equals(segmentsPart.get(0).getSimpleName()) 
					&& messageFieldVal.equals(ifInfo.getValue())) {
					return thenInfo.getValue() != null ? Boolean.parseBoolean(thenInfo.getValue()) : true;
				}
			}
		}
		return true;
	}

	private boolean deserializeSegment(IDataCursor recordCursor,
			HipaaNode segment, String[] expectedSegmentQualifier, int segmentPos) {
	
		HipaaMessageDelimiters delimiters = messageReader.getDelimiters();
		boolean segmentFound = false;
	
		if (!segment.isLeafNode()) {
				
				// check if next expected segment is found or not
				HipaaSegment nextDataRecord = messageReader.lookupNextInputSegment(); // next record in the input message
	
				if (nextDataRecord != null) {
					String nextDataRecordType = nextDataRecord.getSegmentName(); //name of the next record type  in the input message.
					String nextExpectedSegment = segment.getSimpleName(); // this is the next expected  segment.
	
					if (nextDataRecordType.equals(nextExpectedSegment) && segmentQualifierMatch(expectedSegmentQualifier,nextDataRecord,segment, segmentPos)) {
						
						// we found the next expected segment in the data record so
						// at end we will return true.
						segmentFound = true;
						
						HIPAASegmentValidationInfo info = new HIPAASegmentValidationInfo(""+(segmentCounter + 1));
						validationInfo.addSegmentInfo(info);
	
						nextDataRecord = messageReader.fetchNextInputSegment(); // now fetch the data from the input message
						String[] dataRecordsFields = nextDataRecord.getFields(delimiters.getDataElementDelimiter());						

						// get all the fields in this segment and pass it to dataElement deserializer.
						List<HipaaNode> segmentFieldsExpected = (segmentPos == matchedSegmentPos || matchedSegmentPos == -1)
							? segment.getChildNodes()
							: segment.getParent().getChildNodes().get(matchedSegmentPos).getChildNodes();

						//List<HipaaNode> segmentFieldsExpected = segment.getChildNodes();
								
						String segmentData = nextDataRecord.getSegmentData();
						// Adding extra element in segment error check.
						if (dataRecordsFields.length > segmentFieldsExpected.size() + 1) {					
							
							int expectedSegmentFieldLen = segmentFieldsExpected.size();
							for (int i = expectedSegmentFieldLen +1; i < dataRecordsFields.length; i++) {
								setSegmentFieldsExceededErrors(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_ELEMENTS, dataRecordsFields[i] , segmentData,
										segment.getfullName(), "" + i, info);
							}
						}
						
						// Checking for extra data element delimeters
						if (segmentData.endsWith("" + delimiters.getDataElementDelimiter())) {
							setExtraDataElementSeparatorErrors(""+delimiters.getDataElementDelimiter(), nextDataRecord.getSegmentData(),
								segment.getfullName(), ""+dataRecordsFields.length, info);
						}
						
						int i = 1;
						for (HipaaNode segmentFieldExpected : segmentFieldsExpected) {
							boolean dataElementFound;
									IData fieldData = createIData(); 
									IDataCursor fieldDataCursor = fieldData.getCursor();
									try {
										dataElementFound = deserializeDataElement(
												segmentFieldExpected, dataRecordsFields[i],
												fieldDataCursor,info);
										
										if (segmentFieldExpected.isLeafNode()) {
											String[] componentsData = dataRecordsFields[i].split(Pattern.quote(String.valueOf(messageReader.getDelimiters()
													.getComponentDelimiter())));
											// check if next expected component is found or not
											int fieldComponentlent = segmentFieldExpected.getChildNodes().size();
											if (componentsData.length != 1 && componentsData.length > fieldComponentlent) {
												for (int k = 0; k < componentsData.length; k++) {
													setExtraComponentsInDataElementErrors(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS, componentsData[k], nextDataRecord, segmentFieldExpected,info);
												}
											}
										}
									} catch (ArrayIndexOutOfBoundsException e) {
										// this means the input data has missing fields, so setting the found flag to false.
										dataElementFound = false;
									}

									// create output IData
									if (dataElementFound) {
										// The fields in the data element could be simple string or again a IData, if it has subcomponents.
										fieldDataCursor.first();
										if (fieldDataCursor.hasMoreData()) {
											// Field has subcomponents, so create components IData.
											recordCursor.insertAfter(segmentFieldExpected.getfullName(),fieldData); // field had subcomponents
										} else {
											// Field is a string.
											// handle the case of field repeat. 
											// Even if dataRecordField is not a list, but repitation character is present, parser will parse as list, but validation will give error.
											if (dataRecordsFields[i].contains(String.valueOf(messageReader.getDelimiters().getRepetitionDelimiter()))){
													String[] fieldRepeats = dataRecordsFields[i].split(Pattern.quote(String.valueOf(messageReader.getDelimiters().getRepetitionDelimiter())));
													recordCursor.insertAfter(segmentFieldExpected.getfullName(),fieldRepeats);
											}else {
												recordCursor.insertAfter(segmentFieldExpected.getfullName(),dataRecordsFields[i]); // field is a simple string without any repeat
											}
										}

									} else {
										recordCursor.insertAfter(segmentFieldExpected.getfullName(), null); // even if no data, but IData should have place holder
									}
									i++;

									// collect errors related to missing mandatory data elements
									if (segmentFieldExpected.isRequired()&& !dataElementFound) {

										setDataElementErrors(nextDataRecord, segmentFieldExpected,info);
									}
									
									// Check LX01 value with current counter 
									if (dataElementFound && "LX01".equals(segmentFieldExpected.getSimpleName()) && !checkLXCounterFormat(dataRecordsFields)) {
										// Generate error for LX01 field as its not incremental or doesn't start with 1 within this claim.
										setInvalidLXAssignedNumberError(dataRecordsFields[1], nextDataRecord, segmentFieldExpected,info);
									}
							
						}
					// Check if its not the first element in the loop and is a required segment
				}
				// else if (!segment.isLoop() && segment.isRequired() && segment.getParent().isLoop()
				// && !segment.getParent().isRequired() && !isFirstChild(segment)) {
				// // setLoop_SegmentErrors(segment, "2");
				// return false;
				// }
				else {
						return false; // it is not a loop and this segment is not found.
					}
				}
		}
		return segmentFound;
	}

	private void setInvalidLXAssignedNumberError(String fieldData, HipaaSegment segment,
			HipaaNode segmentFieldExpected,HIPAASegmentValidationInfo hipaaSegmentValidationInfo) {
		
		LoggerFactory.getParsingLogger().logInfo(3011, segmentFieldExpected
				.getfullName());
		String snipLevel =
		        getSNIPLevel(segmentFieldExpected.getfullName(), segmentFieldExpected.getParent().getfullName(),
		                HIPAAErrorCodes.ERROR_INVALID_LX_LINE_COUNTER);
		String errorMsg =
		        LoggerFactory.getParsingLogger().getMessage(3011, segmentFieldExpected.getfullName());
		String fieldPosition = HIPAAValidationUtils.getFieldPosition(segmentFieldExpected.getfullName());
		HipaaError error =
		        HIPAAErrorUtils
		                .createError(validationInfo, HIPAAErrorCodes.ERROR_INVALID_LX_LINE_COUNTER, snipLevel, errorMsg,
		                		fieldData, segment.getSegmentData().trim(), segmentFieldExpected.getParent().getfullName(),
		                        fieldPosition);
		setXsdInfo(segmentFieldExpected.getfullName(), segmentFieldExpected.getParent().getfullName(), error);
		// Modified to avoid appending 1 as suffix while fixing issue for fix11
		HIPAADataElementValidationInfo dataInfo = new HIPAADataElementValidationInfo(fieldPosition);
		dataInfo.getErrors().add(error);
		// todo add count of data element name to the constructor.
		hipaaSegmentValidationInfo.getDataElementInfoList().add(dataInfo);
		
	}

	private boolean checkLXCounterFormat(String[] dataRecordsFields) {
		if (dataRecordsFields != null && dataRecordsFields.length > 1
				&& HipaaStringUtils.isNumeric(dataRecordsFields[1])) {
			if (HIPAAConstants.LX_LINE_COUNTER_FORMAT_INCREMENTAL.equals(counterFormat) && Integer.parseInt(dataRecordsFields[1]) != LXCounter++)
				return false;
			else if (HIPAAConstants.LX_LINE_COUNTER_FORMAT_UNIQUE.equals(counterFormat)){
				return lxUniqueCounterNumberSet.add(dataRecordsFields[1]);
			}
		}
		return true;
	}

	private boolean isFirstChild(HipaaNode segment) {
		if (segment.getParent() != null) {
			List<HipaaNode> allChildren = segment.getParent().getChildNodes();
			if (allChildren != null && allChildren.size() > 0) {
				if (allChildren.get(0).getfullName().equals(segment.getfullName())) {
					return true;
				}
			}
		}
		return false;
	}

	private boolean deserializeDataElement(HipaaNode segmentFieldExpected,
			String dataRecordsFields, IDataCursor fieldDataCursor,HIPAASegmentValidationInfo info) {
	
		boolean segmentFieldFound = false;
		HIPAADataElementValidationInfo dataElement = new HIPAADataElementValidationInfo(HIPAAValidationUtils.getFieldPosition(segmentFieldExpected.getfullName()));
		info.addDataElementInfo(dataElement);

		if (HipaaStringUtils.isNotBlank(dataRecordsFields)) {
	
			segmentFieldFound = true;
	
			// check if this is a leaf node, if yes then we should poll the queue and fetch the fields.
			if (segmentFieldExpected.isLeafNode()) {
				// this is a leaf node, so it doesn't have any components
				fieldDataCursor = null;
			} else {
				String compDelim = String.valueOf(messageReader.getDelimiters()
						.getComponentDelimiter());
	
				// handle the components here...
				String[] componentsData = dataRecordsFields.split(Pattern.quote(String.valueOf(messageReader.getDelimiters()
								.getComponentDelimiter())));
	
				// check if next expected component is found or not
				List<HipaaNode> componentsExpected = segmentFieldExpected
				.getChildNodes();
				int expectedComponentLen = componentsExpected.size();
				if (componentsData.length > expectedComponentLen) {
					for (int i = expectedComponentLen; i < componentsData.length; i++) {
						setComponentExceededErrors(HIPAAErrorCodes.ERROR_HIPAA_EXTRA_SUB_ELEMENTS, componentsData[i],
					        segmentFieldExpected.getfullName(), dataElement, i + 1+ "");
					}
				}
				
				// Checking for extra component delimeters
				if (dataRecordsFields.endsWith(compDelim)) {
					setExtraComponentSeparatorErrors(""+compDelim, dataRecordsFields,
							segmentFieldExpected.getfullName(), ""+componentsData.length, dataElement);
				}
				
				int i = 0;
				for (HipaaNode componentExpected : componentsExpected) {
					boolean componentFound;
					try {
						componentFound = deserializeComponent(
								componentExpected, componentsData[i]);
					} catch (ArrayIndexOutOfBoundsException e) {
						// this means the input data has missing fields, so
						// setting the found flag to false.
						componentFound = false;
					}
	
					// create component IData
					if (componentFound) {
						fieldDataCursor.insertAfter(componentExpected.getfullName(),componentsData[i]);
					} else {
						fieldDataCursor.insertAfter(componentExpected.getfullName(), null);
					}
					i++;
	
					// collect missing mandatory errors
					if (componentExpected.isRequired() && !componentFound) {
						setComponentErrors(dataRecordsFields, componentExpected,dataElement);
					}
				}
			}
		} else {
			return false;
		}
		return segmentFieldFound;
	}


	private boolean deserializeComponent(HipaaNode componentExpected,
			String componentData) {
	
		boolean foundComponent = false;
	
		if (componentExpected.isLeafNode() && HipaaStringUtils.isNotBlank(componentData)) {
				return true; // found the component data
		}
		return foundComponent;
	}

	/**
		 * @param recordCursor
		 * @param segmentsPart
		 * @param i
		 * @param segment
		 * @throws HipaaException
		 */
		private boolean processData(IDataCursor recordCursor,
				List<HipaaNode> segmentsPart, int i, HipaaNode segment)
		throws HipaaException {
	
			IData segmentData = createIData();
			IDataCursor segmentCursor = segmentData.getCursor();
	
			boolean found = false;
	
			if (segment.isLoop()) {
				
				found = deserializeLoop(segmentCursor, segment);
			} else {
				// check if the next segment in schema is also the same name
				// like REF then we need to check the enumeration values to get the
				// segment qualifier.
	
				String[] expectedSegmentQualifier = findSegmentQualifier(segmentsPart,i);
	
				if (segment.isList()){
					int repeatCount = 0;
					do {
						
						IData tempSegmentIData = createIData();
						IDataCursor tempSegmentCursor = tempSegmentIData.getCursor();
						
						boolean tempFound = deserializeSegment(tempSegmentCursor, segment,
								expectedSegmentQualifier, i);
						
						if (!found){
							found = tempFound; 
						}
						
						if (tempFound){
							String segmentName = segment.getfullName();
							if (i != matchedSegmentPos && matchedSegmentPos != -1) {
								HipaaNode otherSegment = segment.getParent().getChildNodes().get(matchedSegmentPos);
								segmentName = otherSegment.getfullName();
								//alreadyVisitedSegment.add(otherSegment.getPath());
								alreadyVisitedSegment.add(otherSegment.getPath()+"->"+otherSegment.getName());
							}
							recordCursor.insertAfter(segmentName, tempSegmentIData);
							matchedSegmentPos = -1;
							addToSegmentNumber();
							repeatCount = repeatCount + 1;
							
							
							tempSegmentCursor.destroy();
							populateLoopIDataList(recordCursor); 
							
						} else {
							break; // no point in looking for repeat data as the first data itself not found.
						}
						
					}while (repeatDataAvailable(segment));
					
				//	populateLoopIDataList(recordCursor); 
					return found;
				
				} else {
					found = deserializeSegment(segmentCursor, segment,
							expectedSegmentQualifier, i);
				}
			}
			
			if (found){
				String segmentName = segment.getfullName();
				if (i != matchedSegmentPos && matchedSegmentPos != -1) {
					HipaaNode otherSegment = segment.getParent().getChildNodes().get(matchedSegmentPos);
					segmentName = otherSegment.getfullName();
					//alreadyVisitedSegment.add(otherSegment.getPath());
					alreadyVisitedSegment.add(otherSegment.getPath()+"->"+otherSegment.getName());
					if (segment.isRequired()) {
						requiredSegmentInLoopMap.put(segmentCounter+1 +"", segment);
					}
				}
				recordCursor.insertAfter(segmentName, segmentData);
				matchedSegmentPos = -1;
				if (!segment.isLoop()) {
					addToSegmentNumber();
				}
			}
	
			return found;
		}

	private IData createIData() {
		IData iData = IDataFactory.create();
		// WMH-372 : Updated the idata hashcode method dependency with System class method.
		segmentNumberMap.put(System.identityHashCode(iData), segmentCounter +1);
		return iData;
	}

	/**
		 * @param recordCursor
		 * @throws HipaaException
		 */
		private void populateLoopIDataList(IDataCursor recordCursor)
				throws HipaaException {
			String currentLoopName = recordCursor.getKey();
			Object currentLoopData = recordCursor.getValue();
			
			recordCursor.delete();
	//	loopCursor.previous();
			
			String prevLoopName = recordCursor.getKey();
			Object prevLoopData = recordCursor.getValue();
			
			if (currentLoopName.equals(prevLoopName)){
				// create the list
				if (prevLoopData instanceof IData){
					// Create the IData list for both prev and current
					IData[] loopListIData = new IData[2];
					loopListIData[0] = (IData)prevLoopData;
					loopListIData[1] = (IData)currentLoopData;
					
					recordCursor.delete();
					recordCursor.insertAfter(currentLoopName, loopListIData);
					
				}else if (prevLoopData instanceof IData[]){
					// re - adjust the IData array to accommodate new Loop cursor Data
					IData[] previousIDataList = (IData[]) prevLoopData;
					IData[] finalLoopIData = new IData[previousIDataList.length + 1];
					
					/*for (int j = 0; j < (finalLoopIData.length - 1); j++){
						finalLoopIData[j] = previousIDataList[j];
					}*/
					System.arraycopy(previousIDataList, 0, finalLoopIData, 0, finalLoopIData.length-1);
					
					finalLoopIData[finalLoopIData.length - 1] = (IData) currentLoopData;
					recordCursor.delete();
					recordCursor.insertAfter(currentLoopName, finalLoopIData);
				} else {
					throw new HipaaException("segment data should be of either of type IData or IData array for segment name = " + currentLoopName);
				}
			}else {
				// no need to create the list,so restore the cursor.
				recordCursor.insertAfter(currentLoopName, currentLoopData);
			}
		}

	/**
	 * The method returns true if the next segment in the data is same as the segment expected by this list. <br>
	 * @param segment
	 * @return
	 */
	private boolean repeatDataAvailable(HipaaNode segment){
		
		if (segment.isLoop()){
			String expectedSegmentForLoopRepeat = segment.getChildNodes().get(0).getSimpleName();
			String expectedSegmentQualifier[] = segment.getSegmentQualifierValueList(); // checking extra condition, since 2 consecutive loops having repeat option can have same segment name so checking qualifier
			HipaaSegment actualNextSegmentInData = messageReader.lookupNextInputSegment();	
			//WMH-162 loop repetition is required or not is checked based on first element of segment along with segment name	
			if (actualNextSegmentInData != null && expectedSegmentForLoopRepeat.equals(actualNextSegmentInData.getSegmentName()) && segmentQualifierMatch(expectedSegmentQualifier,actualNextSegmentInData,segment, -1)) {
					return  true; // break from the loop repeat as the data is not there for repeat.
			}
			
		} else {
			String expectedSegmentRepeat = segment.getSimpleName();
			HipaaSegment actualNextSegmentInData = messageReader.lookupNextInputSegment();
			if (actualNextSegmentInData != null && expectedSegmentRepeat.equals(actualNextSegmentInData.getSegmentName())){
					return true; // break from the loop repeat as the data is not there for repeat.
			}
		}
		
		return false;
	}

	/**
	 * @param segmentsPart
	 * @param i
	 * @return
	 */
	private String[] findSegmentQualifier(List<HipaaNode> segmentsPart, int i) {
		String SegmentQualifier[] = null;
	
		HipaaNode segment = segmentsPart.get(i);
		
		int fieldPosition = getQualifierFieldPosition(segment) - 1;
		
		if ("HL".equals(segment.getSimpleName())){
			return SegmentQualifier; // For HL Segment need not find the qualifier so return null.
		}
		
		if((segment.getParent().isLoop()) && (i == 0) ){ // for a loop's first child the Qualifier is required.
			return segment.getSegmentQualifierValueList(fieldPosition);
		}
		
		if (!(i + 1 >= segmentsPart.size()) && (segment.getSimpleName().equals(segmentsPart.get(i + 1).getSimpleName()))) { // no need to worry about the qualifier if there is no more segment for this loop.
				
			// this means the next segment is also same as this one in schema, so we need to check the identifying enumeration values
				// to map the data correctly. for Eg REF
	
				// get the identifying/Qualifier enumeration value for
				// this segment in schema, which we assume is always the
				// first child.
				SegmentQualifier = segment.getSegmentQualifierValueList(fieldPosition);
		}
		
		if (!requiredSegmentInLoopMap.isEmpty()) {
			Iterator<String> keys = requiredSegmentInLoopMap.keySet().iterator();
			while (keys.hasNext()) {
				HipaaNode node = requiredSegmentInLoopMap.get(keys.next());
				if (node.getSimpleName().equals(segment.getSimpleName()))
					SegmentQualifier = segment.getSegmentQualifierValueList(fieldPosition);
			}
		}
		
		return SegmentQualifier;
	}

	/**
	 * The method returns true if the expectedSegmentQualifier is null or the
	 * expectedSegmentQualifier matched the qualifier in the data. <br>
	 * 
	 * @param expectedSegmentQualifiers
	 * @param nextDataRecord
	 * @param segmentPos 
	 * @return
	 */
	private boolean segmentQualifierMatch(String[] expectedSegmentQualifiers,
			HipaaSegment nextDataRecord, HipaaNode segmentInfo, int segmentPos) {

		if (expectedSegmentQualifiers != null && expectedSegmentQualifiers.length > 0) {
	
			if ("EQ".equalsIgnoreCase(segmentInfo.getSimpleName())){
				return true;  // We won't validate the segment qualifier for EQ Segment, as for EQ either EQ01 or EQ02 is required. And EQ02 is not a enumeration list. This will be handled by validation framework.
			}
			
			// this means we need to consider the segment qualifier to make sure the segment data has correct qualifier
			String[] fields = nextDataRecord.getFields(messageReader
					.getDelimiters().getDataElementDelimiter());
	
			if (fields == null || fields.length < 2){ // this means segment has no fields present in the data, so we can safely assume that qualifier doesn't match
				return false;
			}
			
			if (!segmentInfo.isRequired() && fields[1].isEmpty()) {
				return true; // This will be handled by validation engine.
			}
	
			String[] components = null;
	
			if (!(segmentInfo.getChildNodes().get(0).isLeafNode())){ // if the first field in the segment has subFields
				components = fields[1].split(Pattern.quote(String.valueOf(messageReader.getDelimiters()
								.getComponentDelimiter()))); // fetch the components for this field.
	
				if (components == null || components.length < 1){ // this means the component has no data in the message, so code doesn't match
					return false;
				}
				
				for (String expectedSegmentQualifier : expectedSegmentQualifiers) {
					if (expectedSegmentQualifier.equals(components[0].trim())) { // matching the qualifiers from schema and first component data.
						return true;
					} 
				}
				if (matchQualifierInAllPossibleSegment(segmentPos, components[0], nextDataRecord, segmentInfo)) {
					return true;
				}
				// set the enumeration error for the component.
				boolean ret = setLoopQualifierEnumerationError(segmentInfo, components[0].trim(), nextDataRecord, "component");
				// if it returns true means, an error occurred at the component of the message but the segment
				// is correct and hence can be continued with further processing of the message
				if (ret) {
					return true;
				}
			}
	
			if (components == null){
				
				if (fields[1].contains(String.valueOf(messageReader.getDelimiters().getRepetitionDelimiter())) && 
						segmentInfo.getChildNodes().get(0).isList()) {
					 // check if this field is allowed to repeat, other wise treat it as regular field
						// this means the first fields is repeating field, so we will take the every occurrence of repeat to match the qualifier. 
						String[] fieldRepeats = fields[1].split(Pattern.quote(String.valueOf(messageReader.getDelimiters().getRepetitionDelimiter())));
						for (String fieldRepeat : fieldRepeats) {
							if (fieldQualifierMatch(fieldRepeat.trim(), expectedSegmentQualifiers)){
								continue;
							} else {
								if (matchQualifierInAllPossibleSegment(segmentPos, fieldRepeat, nextDataRecord, segmentInfo)) {
									continue;
								}
								setLoopQualifierEnumerationError(segmentInfo, fieldRepeat.trim(), nextDataRecord, "field");  // set the enumeration error for the component.
								return false; // we will assume the qualifier doesn't match even if a single occurrence of repeat doesn't match the expected qualifier list.
							}
						}
						return true; // return true if all the occurrence of repeat match the qualifier list.
				}
				String qualifierField = fields[getQualifierFieldPosition(segmentInfo)].trim();
				for (String expectedSegmentQualifier : expectedSegmentQualifiers) {
					if (expectedSegmentQualifier.equals(qualifierField)) { // matching the qualifiers from schema and first field data.
						return true;
					} 
				}
				if (matchQualifierInAllPossibleSegment(segmentPos, qualifierField, nextDataRecord, segmentInfo)) {
					return true;
				}
				setLoopQualifierEnumerationError(segmentInfo, qualifierField, nextDataRecord, "field");  // set the enumeration error for the field.
			}
	
			return false;
		} /*else {
			String qualifierField = nextDataRecord.getFields(messageReader
					.getDelimiters().getDataElementDelimiter())[getQualifierFieldPosition(segmentInfo)].trim();
			matchQualifierInAllPossibleSegment(segmentPos, qualifierField, nextDataRecord, segmentInfo);
		}
	*/
		return true; // since expectedSegmentQualifier is null so return true as
		// there is nothing to match
	}
	
	private boolean fieldQualifierMatch(String fieldRepeat,
			String[] expectedSegmentQualifiers) {
		for (String expectedSegmentQualifier : expectedSegmentQualifiers) {
			if (fieldRepeat.equals(expectedSegmentQualifier)){
				return true;
			}
		}
		return false;
	}
	
	private boolean matchQualifierInAllPossibleSegment(int segmentPos, String field, HipaaSegment nextDataRecord, HipaaNode segmentInfo) {
		boolean match = false;
		HipaaNode parentNode = segmentInfo.getParent();
		if (parentNode != null) {
			List<HipaaNode> segments = parentNode.getChildNodes();
			
			// Check qualifier in previous segments if segment name matches		
			for (int cntr = 1; (segmentPos - cntr > 0); cntr++) {
				HipaaNode prevSegment = segments.get(segmentPos -cntr);
				if (prevSegment.getSimpleName().equals(nextDataRecord.getSegmentName())) {
					match = fieldQualifierMatch(field, prevSegment.getSegmentQualifierValueList());
					if (match) {
						matchedSegmentPos = segmentPos -cntr;
						clearRequiredSegmentMap(prevSegment);
						return match;
					}
				} else {
					break;
				}
			}
			
			// Check qualifier in next segments if segment name matches		
			//for (int cntr = 1; cntr < segments.size(); cntr++) {
			for (int cntr = 1; segmentPos + cntr < segments.size(); cntr++) {
				HipaaNode prevSegment = segments.get(segmentPos + cntr);
				if (prevSegment.getSimpleName().equals(nextDataRecord.getSegmentName())) {
					match = fieldQualifierMatch(field, prevSegment.getSegmentQualifierValueList());
					if (match) {
						matchedSegmentPos = segmentPos + cntr;
						clearRequiredSegmentMap(prevSegment);
						return match;
					}
				} else {
					break;
				}
			}
		}

		return match;
	}
	

	private void clearRequiredSegmentMap(HipaaNode prevSegment) {
		Iterator<Entry<String, HipaaNode>> 
        iterator = requiredSegmentInLoopMap.entrySet().iterator(); 
	    while (iterator.hasNext()) { 
	        Entry<String, HipaaNode> entry = iterator.next(); 
	        if (prevSegment.getfullName().equals(entry.getValue().getfullName())) { 
	            iterator.remove(); 
	        } 
	    }
	}

	private int getQualifierFieldPosition(HipaaNode segmentInfo) {
		String lookupKey = segmentInfo.getfullName();
		lookupKey = lookupKey.indexOf(":") != -1 ? lookupKey.substring(lookupKey.indexOf(":") + 1) : lookupKey;
		if (xsdInfo != null) {
			HIPAAXSDValidationInfo valInfo = xsdInfo.get(lookupKey);
			if (valInfo != null) {
				if (valInfo.getHipaaSegmentQualifierInfo() != null) {
				String fieldPos = valInfo.getHipaaSegmentQualifierInfo().getQualifierPosition();
				return HipaaStringUtils.isEmpty(fieldPos) ? 1 : Integer.parseInt(fieldPos);
				}
			}
		}
		
		return 1;
	}

	private String getRemainingData() {
		StringBuilder sb = new StringBuilder();
		do {
			sb.append(messageReader.fetchNextInputSegment().getSegmentData());
			
		}while (messageReader.isMoreSegmentAvailable());
		
		return sb.toString();
	}

	private void addToSegmentNumber() {
		this.segmentCounter = this.segmentCounter + 1;
		
	}
	
	private boolean isHLSegmentDataValid(HipaaNode hipaaNode) {
		// validity means, correct HL sequence no, Matching enumeration value for HL03.

		if (messageReader.isMoreSegmentAvailable()){
			String actualHLIDNumber = messageReader.lookupNextInputSegment().getFieldAt(messageReader.getDelimiters().getDataElementDelimiter(), 2);
			if (actualHLIDNumber.equals(this.getExpectedHLIDNumber())){
				// sequence no is correct
				return isHLCodeValid(hipaaNode);
			} else {
				// sequence number is not valid. 
				setInvalidHLSegmentError(hipaaNode);
				return isHLCodeValid(hipaaNode);
			}
		}
		
		return false;
	}

	private boolean isHLCodeValid(HipaaNode hipaaNode) {
		String expectedHLCode = hipaaNode.getChildNodes().get(2).getEnumerations()[0]; // HL03 represents the HLcode
		String[] allFields =
		        messageReader.lookupNextInputSegment().getFields(
		                messageReader.getDelimiters().getDataElementDelimiter());
		String actualHLCode = "";
		if (allFields.length > 3) {
			actualHLCode = allFields[3];
		}
		return expectedHLCode.equals(actualHLCode) ? true : false;
	}
	
	/*
	 * This API will check and return boolean if the HL segment has any child
	 * segments when the HL04(Hierarchical child code) value is 1. Returns true if
	 * the child HL segment exists when HL04 value is 1. Returns false when the
	 * child HL segment does not exists when HL04 value is 0.
	 */
	private boolean isHLChildSegmentExists() {
		HipaaSegment segment = messageReader.getCurrentHipaaSegment(); // HL segment
		String[] allFields = segment.getFields(messageReader.getDelimiters().getDataElementDelimiter());
		if (allFields != null && allFields.length == 5) { // Total HL data elements
			String hlChildCode = allFields[4]; // Hierarchical Child Code
			if (hlChildCode != null && hlChildCode.equals("1")) {
				// If the HL04 value is 1, check whether this HL segment has the
				// corresponding child HL segments.
				if (messageReader.isHLChildSegmentExists()) {
					return true;
				}
			} else {
				return true;
			}
		} else {
			return true;
		}
		return false;
	}
	 

	private boolean isHLSegmentFound() {
		if (messageReader.isMoreSegmentAvailable()){
			return "HL".equals(messageReader.lookupNextInputSegment().getSegmentName())? true : false;
		}
		
		return false;
	}

	private String getExpectedHLIDNumber(){
		return String.valueOf(this.HLCounter);
	}


	/**
	 * Method takes input the the full segment name like  : ns:NM1_InformationReceiverName_2100B, <br>
	 * If the segment is a list then use pass segment name as : ns:NM1_InformationReceiverName_2100B[0],<br>
	 * for first and ns:NM1_InformationReceiverName_2100B[1] for second and so on.
	 * @param segmentFullName
	 * @return
	 */
	public int getSegmentNumber(String segmentFullName){
		return segmentNumberMap.get(segmentFullName);
	}

	/**
	 * This method will set the enumeration error for the Loop identifier segments. For Example first field/component for the first segment <br>
	 * in the loop doesn't match the expected qualifier list, and the loop is mandatory then the enumeration error is added by the parser. <br>
	 * This is done because in such cases loop won't be placed on IData and hence validator has no way of adding the enumeratipn error. <br>
	 * @param parent
	 * @param actualQualifierCode
	 * @param segmentData 
	 * @param string      : Specifies if the error is at the field or component.
	 */
	private boolean setLoopQualifierEnumerationError(HipaaNode qualifierSegment,
			String actualQualifierCode, HipaaSegment segmentData, String errorLevel) {

		boolean isLoopSituational = (qualifierSegment.isRequired() && !qualifierSegment.getParent().isRequired());

		if ((qualifierSegment.getParent().isRequired() && qualifierSegment.getParent().isLoop()
				 || isLoopSituational) && isQualifyingSegment(qualifierSegment)) { // need to log this error only if parent loop is required and this segment is the first segment in loop. 
			
			// WMH-307 : Multiple occurrence of the same segment is possible in sibling loops. If segment is occurring 
			// in multiple loops and loop is situational then need to check in all the sibling loops for the segment qualifier. 
			// Example: NM1 is occurring in multiple situational sibling loops 2310A/B/C in 2300 Loop of 837 Professional. 

			boolean isSiblingLoopPresent = checkSegmentBelongsToSiblingLoop(qualifierSegment, actualQualifierCode);
			if(isLoopSituational && isSiblingLoopPresent) {
				return false;
			}

			if (HipaaStringUtils.isEmpty(segmentData.getSegmentData())){
				throw new HipaaException("segment data for the segment " + qualifierSegment.getfullName() + " cannot be empty.");
			}
			
			List<HipaaNode> dataElements = qualifierSegment.getChildNodes(); 
			List<HipaaNode> components = null;
			
			String fieldPosition;
			String componentPosition;
			
			HIPAASegmentValidationInfo segmentInfo = new HIPAASegmentValidationInfo(""+(segmentCounter));
			HIPAADataElementValidationInfo dataInfo = null;
			HIPAAComponentValidationInfo componentInfo = null;
			
			if (dataElements != null && !dataElements.isEmpty()){
				components = dataElements.get(0).getChildNodes();
			} else {
				throw new HipaaException("Segment " + qualifierSegment.getfullName() + " has no data elements. Check if it is a valid Segments");
			}
			
			HipaaError error =
			        HIPAAErrorUtils.createError(validationInfo.getTpaTransactionInfo(), HIPAAErrorCodes.ERROR_X12_ENUM,
			                null, null, actualQualifierCode, segmentData.getSegmentData(),
			                qualifierSegment.getfullName());
			String errorMsg; 
			if ("field".equalsIgnoreCase(errorLevel)){
				// Skipping field level qualifier enum error as another loop sibling 
				// contains the enum and loop is not subloop or do not involve hierarchical
				// structure and have same position.
				if (!isSiblingLoopPresent) {
					int position = getQualifierFieldPosition(qualifierSegment);
					errorMsg = "Data Element " + dataElements.get(position - 1).getfullName() + " does not contain a valid identification code: '" + actualQualifierCode + "' " + "is not allowed.";
					error.setErrorMsg(errorMsg);
					error.setSegmentName(dataElements.get(position - 1).getfullName());
					setXsdInfo(dataElements.get(position - 1).getfullName(), qualifierSegment.getfullName(), error);
					error.setSnipLevel(getSNIPLevel(dataElements.get(position - 1).getfullName(), qualifierSegment.getfullName(),
					        error.getErrorCode()));
					fieldPosition = HIPAAValidationUtils.getFieldPosition(dataElements.get(position - 1).getfullName());
					error.setPosition(fieldPosition);
					dataInfo = new HIPAADataElementValidationInfo(fieldPosition);
					dataInfo.getErrors().add(error);
					segmentInfo.addDataElementInfo(dataInfo); // data element error created
					validationInfo.addSegmentInfo(segmentInfo);
				}
			} else if("component".equalsIgnoreCase(errorLevel))  {
				
				if (components == null || components.isEmpty()){
					throw new HipaaException("Data Element " + dataElements.get(0).getfullName() + " has no components. Check if it is a valid data element.");
				}
				
				errorMsg = "Component " + components.get(0).getfullName() + "does not contain a valid identification code: '" + actualQualifierCode + "' " + "is not allowed.";
				error.setErrorMsg(errorMsg);
				error.setSegmentName(dataElements.get(0).getfullName());
				setXsdInfo(components.get(0).getfullName(), dataElements.get(0).getfullName(), error);
				error.setSnipLevel(getSNIPLevel(components.get(0).getfullName(), dataElements.get(0).getfullName(),
				        error.getErrorCode()));
				fieldPosition = HIPAAValidationUtils.getFieldPosition(dataElements.get(0).getfullName());
				dataInfo = new HIPAADataElementValidationInfo(fieldPosition);
				
				componentPosition = HIPAAValidationUtils.getFieldPosition(components.get(0).getfullName());
				componentInfo = new HIPAAComponentValidationInfo(componentPosition);
				
				componentInfo.getErrors().add(error);
				dataInfo.addComponentInfo(componentInfo);
				segmentInfo.addDataElementInfo(dataInfo);  // component level error added.
				validationInfo.addSegmentInfo(segmentInfo);
				return true;
				
			} else {
				throw new HipaaException("For enumeration errors, Field or component expected.");
			}
			
			//validationInfo.addSegmentInfo(segmentInfo);
			if (qualifierSegment.getParent().isLoop() && !isSiblingLoopPresent) {
				messageReader.fetchNextInputSegment();
			}
		}
		return false;
		
	}
	
	/**
	 * This method will return true if the qualifier data matched with any of the segment's parent sibling qualifying segment.
	 * @param qualifierSegment
	 * @param actualQualifierData
	 * @return true/false
	 * @author BKH
	 * @see <a href="WMH-307">https://itrac.eur.ad.sag/browse/WMH-307</a>
	 */
	private boolean checkSegmentBelongsToSiblingLoop(HipaaNode qualifierSegment, String actualQualifierData) {

		// Skipping check of segments till second level node depth as either they are not directly under loop or they are unique segments or else the loop is required.
		/*HipaaNode parentLoopNode =  (qualifierSegment.getParent().getParent() != null
						&& qualifierSegment.getParent().getParent().getfullName().startsWith("ns:Loop"))
								? qualifierSegment.getParent().getParent() : null;*/
								
		HipaaNode parentLoopNode =  (qualifierSegment.getParent().getParent() != null) ? qualifierSegment.getParent().getParent() : null;

		if (parentLoopNode != null) {
			List<HipaaNode> nodeList = parentLoopNode.getChildNodes();
			for (HipaaNode node : nodeList) {
				if (node.isLoop()) {
					HipaaNode childNode = node.getChildNodes().iterator().next();
					int position = getQualifierFieldPosition(qualifierSegment);
					String[] qualifiers = childNode.getSegmentQualifierValueList(position - 1);
					if (qualifiers != null && Arrays.asList(qualifiers).contains(actualQualifierData)) {
						return true;
					}
				}
			}
		}
		return false;
	}

	/**
	 * This method will return true if this segment is the first segment in it's parent Loop.
	 * @param segment
	 * @return
	 */
	private boolean isQualifyingSegment(HipaaNode segment) {
		
		HipaaNode parent = segment.getParent();
		
		if (parent.isLoop() && parent.getChildNodes().get(0).getfullName().equals(segment.getfullName())){ // parent must be a loop and 
			 // this segment should be the first segment of the parent loop.
				return true;
		}
		
		return false;
	}

	private void setUnIdentifiedDataError(String remainingData) {
		if (HipaaStringUtils.isNotBlank(remainingData)){
			HipaaError error =
			        HIPAAErrorUtils.createError(validationInfo.getTpaTransactionInfo(),
			                HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA, null, LoggerFactory.getParsingLogger()
			                        .getMessage(3002), remainingData);
			HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo(""+(segmentCounter + 1));
			hipaaSegmentValidationInfo.getErrors().add(error);
			validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);			
		}
		
	}

	private void setInvalidHLSegmentError(HipaaNode segment) {
		
		if (!((messageReader.lookupNextInputSegment().getFieldAt(messageReader.getDelimiters().getDataElementDelimiter(), 2)).equals(this.getExpectedHLIDNumber()))){
			
			LoggerFactory.getParsingLogger().logInfo(3001, segment.getfullName());
			String errorMsg = LoggerFactory.getParsingLogger().getMessage(3001, segment.getfullName());
			HipaaError error =
			        HIPAAErrorUtils.createError(validationInfo.getTpaTransactionInfo(),
			                HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT, null, errorMsg, messageReader
			                        .lookupNextInputSegment().getSegmentData(), segment.getfullName());
			HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo(""+(segmentCounter + 1));
			hipaaSegmentValidationInfo.getErrors().add(error);
			validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);	
			
		}
	}

	/**
	 * @param dataRecordsFields
	 * @param componentExpected
	 */
	private void setComponentErrors(String dataRecordsFields, HipaaNode componentExpected,HIPAADataElementValidationInfo dataElement) {
		LoggerFactory.getParsingLogger().logInfo(3000, "Component", componentExpected.getfullName());
		String errorCode = HIPAAErrorCodes.ERROR_HIPAA_REQUIRED;
		String snipLevel =
		        getSNIPLevel(componentExpected.getfullName(), componentExpected.getParent().getParent().getfullName() + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + componentExpected.getParent().getfullName(), errorCode);
		String errorMsg =
		        LoggerFactory.getParsingLogger().getMessage(3000, "Component", componentExpected.getfullName());
		String fieldPosition = HIPAAValidationUtils.getFieldPosition(componentExpected.getfullName());
		HipaaError error =
		        HIPAAErrorUtils
		                .createError(validationInfo, HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, snipLevel, errorMsg,
		                       "", messageReader.lookupCurrentInputSegment().getSegmentData().trim()+"~", componentExpected.getParent().getParent().getfullName(),
		                        fieldPosition);
		setXsdInfo(componentExpected.getfullName(), componentExpected.getParent().getfullName(), error);
		// Modified to avoid appending 1 as suffix while fixing issue for fix11
		HIPAAComponentValidationInfo comInfo = new HIPAAComponentValidationInfo(fieldPosition);
		comInfo.getErrors().add(error);
		dataElement.getComponentInfoList().add(comInfo);
		//dataElement.getErrors().add(error);
	}

	private void setComponentExceededErrors(String errorCode, String dataRecordsFields, String segementFullName,
	        HIPAADataElementValidationInfo dataElement, String fieldPosition) {
		//String fieldPosition = HIPAAValidationUtils.getFieldPosition(segementFullName);
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3005, segementFullName);
		HipaaError error =
		        HIPAAErrorUtils.createError(validationInfo, errorCode, null, errorMsg, dataRecordsFields, messageReader.lookupCurrentInputSegment().getSegmentData(),
		                segementFullName, fieldPosition);
		HIPAAComponentValidationInfo comInfo = new HIPAAComponentValidationInfo(fieldPosition);
		comInfo.getErrors().add(error);
		dataElement.getComponentInfoList().add(comInfo);

	}
	
	private void setSegmentFieldsExceededErrors(String errorCode, String errorData, String segmentData, String segementFullName,
	        String fieldPosition, HIPAASegmentValidationInfo segmentInfo) {
		//String fieldPosition = HIPAAValidationUtils.getFieldPosition(segementFullName);
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3007, segementFullName);	
		HipaaError error =
		        HIPAAErrorUtils.createError(validationInfo, errorCode, null, errorMsg, errorData, segmentData,
		                segementFullName, fieldPosition);
		//HIPAASegmentValidationInfo segmentInfo = new HIPAASegmentValidationInfo(""+(segmentCounter + 1));
		HIPAADataElementValidationInfo dataInfo = new HIPAADataElementValidationInfo(fieldPosition);
		dataInfo.getErrors().add(error);
		segmentInfo.getDataElementInfoList().add(dataInfo);
		//validationInfo.getSegmentInfoList().add(segmentInfo);
	}
	
	private void setExtraDataElementSeparatorErrors(String errorData, String segmentData, String segementFullName,
			String fieldPosition, HIPAASegmentValidationInfo segmentInfo) {
		segmentData = segmentData.trim();
		segementFullName = HipaaStringUtils.processNamePrefix(segementFullName);
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3009, segementFullName);
		HipaaError error = HIPAAErrorUtils.createError(validationInfo, HIPAAErrorCodes.EXTRA_DATA_ELEMENT_DELIMETER,
				null, errorMsg, errorData, segmentData, segementFullName, fieldPosition);
		// HIPAASegmentValidationInfo segmentInfo = new
		// HIPAASegmentValidationInfo(""+(segmentCounter + 1));
		HIPAADataElementValidationInfo dataInfo = new HIPAADataElementValidationInfo(fieldPosition);
		dataInfo.getErrors().add(error);
		segmentInfo.getDataElementInfoList().add(dataInfo);
	}
	
	private void setExtraComponentSeparatorErrors(String errorData, String segmentData, String segementFullName,
	        String fieldPosition, HIPAADataElementValidationInfo dataInfo) {
		//String fieldPosition = HIPAAValidationUtils.getFieldPosition(segementFullName);
		segmentData = segmentData.trim();
		segementFullName = HipaaStringUtils.processNamePrefix(segementFullName);
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3010, segementFullName);
		HipaaError error =
		        HIPAAErrorUtils.createError(validationInfo, HIPAAErrorCodes.EXTRA_COMPONENT_DELIMETER, null, errorMsg, errorData, segmentData,
		                segementFullName, fieldPosition);
		HIPAAComponentValidationInfo comInfo = new HIPAAComponentValidationInfo(fieldPosition);
		comInfo.getErrors().add(error);
		dataInfo.getComponentInfoList().add(comInfo);
	}
	
	/**
	 * @param fieldData
	 * @param segmentFieldExpected
	 */
	private void setDataElementErrors(HipaaSegment fieldData,
			HipaaNode segmentFieldExpected,HIPAASegmentValidationInfo hipaaSegmentValidationInfo) {
		
		LoggerFactory.getParsingLogger().logInfo(3000, "DataElement", segmentFieldExpected
				.getfullName());
		String snipLevel =
		        getSNIPLevel(segmentFieldExpected.getfullName(), segmentFieldExpected.getParent().getfullName(),
		                HIPAAErrorCodes.ERROR_HIPAA_REQUIRED);
		String errorMsg =
		        LoggerFactory.getParsingLogger().getMessage(3000, "DataElement", segmentFieldExpected.getfullName());
		String fieldPosition = HIPAAValidationUtils.getFieldPosition(segmentFieldExpected.getfullName());
		HipaaError error =
		        HIPAAErrorUtils
		                .createError(validationInfo, HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, snipLevel, errorMsg,
		                        "", fieldData.getSegmentData().trim(), segmentFieldExpected.getParent().getfullName(),
		                        fieldPosition);
		setXsdInfo(segmentFieldExpected.getfullName(), segmentFieldExpected.getParent().getfullName(), error);
		// Modified to avoid appending 1 as suffix while fixing issue for fix11
		HIPAADataElementValidationInfo dataInfo = new HIPAADataElementValidationInfo(fieldPosition);
		dataInfo.getErrors().add(error);
		// todo add count of data element name to the constructor.
		hipaaSegmentValidationInfo.getDataElementInfoList().add(dataInfo);
		// todo add count of sub field to the constructor.
	}
	
	/**
	 * @param fieldData
	 * @param segmentFieldExpected
	 */
	private void setExtraComponentsInDataElementErrors(String errorCode,String errorData, HipaaSegment fieldData,
			HipaaNode segmentFieldExpected,HIPAASegmentValidationInfo hipaaSegmentValidationInfo) {
		
		LoggerFactory.getParsingLogger().logInfo(3008, segmentFieldExpected
				.getfullName());
		String snipLevel =
		        getSNIPLevel(segmentFieldExpected.getfullName(), segmentFieldExpected.getParent().getfullName(),
		        		errorCode);
		String errorMsg =
		        LoggerFactory.getParsingLogger().getMessage(3008, segmentFieldExpected.getfullName());
		String fieldPosition = HIPAAValidationUtils.getFieldPosition(segmentFieldExpected.getfullName());
		HipaaError error =
		        HIPAAErrorUtils
		                .createError(validationInfo, errorCode, snipLevel, errorMsg,
		                		errorData, fieldData.getSegmentData(), segmentFieldExpected.getParent().getfullName(),
		                        fieldPosition);
		setXsdInfo(segmentFieldExpected.getfullName(), segmentFieldExpected.getParent().getfullName(), error);
		HIPAADataElementValidationInfo dataInfo = new HIPAADataElementValidationInfo(fieldPosition);
		dataInfo.getErrors().add(error);
		// todo add count of data element name to the constructor.
		hipaaSegmentValidationInfo.getDataElementInfoList().add(dataInfo);
		// todo add count of sub field to the constructor.
	}

	private void setXsdInfo(String childName, String parentName, HipaaError error) {
	    if (null != xsdInfo) {
			childName = HipaaStringUtils.processNamePrefix(childName);
			parentName = HipaaStringUtils.processNamePrefix(parentName);
			error.setXsdInfo(xsdInfo.get(HIPAAUtils.getXSDInfoLookupNodename(parentName,childName)));
		}
    }

	private String getSNIPLevel(String childName, String parentName, String errorCode) {
		String defaultSnipLevel = HIPAAErrorCodes.getErrorCodeCategoey(errorCode).getSnipLevel();
	    if (null != xsdInfo) {
			childName = HipaaStringUtils.processNamePrefix(childName);
			parentName = HipaaStringUtils.processNamePrefix(parentName);
			HIPAAXSDValidationInfo hipaaxsdValidationInfo = xsdInfo.get(HIPAAUtils.getXSDInfoLookupNodename(parentName,childName));
			if (hipaaxsdValidationInfo != null) {
				HIPAAErrorListInfo errorListInfo = hipaaxsdValidationInfo.gethipaaErrorListInfo();
				HIPAARuleInfo ruleInfo = hipaaxsdValidationInfo.getRuleInfo();
				if (errorListInfo != null && errorListInfo.getSnipLevel(errorCode) != null) {
					defaultSnipLevel = errorListInfo.getSnipLevel(errorCode);
				}
				 // Commenting this part as it is overriding actual error at parsing level. 
				 // Any error we want to customize should be provided through errorlist.
				 /*else if (ruleInfo != null && !HipaaStringUtils.isEmpty(ruleInfo.getSNIPLevel())) {
					defaultSnipLevel = hipaaxsdValidationInfo.getRuleInfo().getSNIPLevel();
				}*/
			}
		}
		return defaultSnipLevel;
    }

	/**
	 * @param segment
	 * @throws HipaaException
	 */
	private void setLoop_SegmentErrors(HipaaNode segment, String snipLevel) throws HipaaException {
		LoggerFactory.getParsingLogger().logInfo(3000, new String[]{"segment/Loop", segment.getfullName()});
		String errorMsg =
		        LoggerFactory.getParsingLogger().getMessage(3000,
		                new Object[] { "segment/Loop", segment.getfullName() });
		HipaaSegment fieldData = messageReader.lookupNextInputSegment();
		String errorFieldData = null;
		if (fieldData != null) {
			errorFieldData = fieldData.getSegmentData();
		}
		HipaaError error =
		        HIPAAErrorUtils.createError(validationInfo, HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, snipLevel, errorMsg,
		                errorFieldData, null, segment.getfullName(), segmentCounter.toString());
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo(""+(segmentCounter + 1));
		hipaaSegmentValidationInfo.getErrors().add(error);
		validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);
		// todo add count of sub field to the constructor.
		
	}

	private void setLoop_SegmentErrors(HipaaNode parent, HipaaNode segment,String sniplevel) {
		LoggerFactory.getParsingLogger().logInfo(3000, new String[] { "segment/Loop", segment.getfullName() });
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3000, new Object[] { "segment/Loop", segment.getfullName() });
		String errorFieldData = HIPAAUtils.processNamePrefix(parent.getName());
		HipaaError error =
		        HIPAAErrorUtils
		                .createError(validationInfo, HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, sniplevel, errorMsg, errorFieldData, null, segment
		                        .getfullName(), segmentCounter.toString());
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo("" + (segmentCounter + 1));
		hipaaSegmentValidationInfo.getErrors().add(error);
		validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);

	}
	
	private void setLoop_SegmentErrors(HipaaNode parent, HipaaNode segment,String sniplevel , String pos) {
		LoggerFactory.getParsingLogger().logInfo(3000, new String[] { "segment/Loop", segment.getfullName() });
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3000, new Object[] { "segment/Loop", segment.getfullName() });
		String errorFieldData = HIPAAUtils.processNamePrefix(parent.getName());
		HipaaError error =
		        HIPAAErrorUtils
		                .createError(validationInfo, HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, sniplevel, errorMsg, errorFieldData, null, segment
		                        .getfullName(), pos);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo(pos);
		hipaaSegmentValidationInfo.getErrors().add(error);
		validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);

	}

	private void setHL_LoopMissingError(HipaaNode segment, HipaaNode hlSegment) {
		LoggerFactory.getParsingLogger().logInfo(3000, new String[]{"Loop", segment.getfullName()});
		HipaaSegment fieldData = messageReader.lookupCurrentInputSegment();
		String errorFieldData = null;
		if (fieldData != null) {
			errorFieldData = fieldData.getSegmentData();
		}
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3003, new Object[]{"Loop", segment.getfullName(), hlSegment.getfullName(), hlSegment.getChildNodes().get(2).getEnumerations()[0]});
		HipaaError error =
		        HIPAAErrorUtils.createError(validationInfo, HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, errorMsg,
		                errorFieldData, null, hlSegment.getfullName(),
		                segmentCounter.toString());
		// todo add count of sub field to the constructor.
		
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo = new HIPAASegmentValidationInfo(""+(segmentCounter + 1));
		hipaaSegmentValidationInfo.getErrors().add(error);
		validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);

	}

	private void setHL_InvalidSegmentData(HipaaNode loop, HipaaNode segment) {
		String expectedHLCode = segment.getChildNodes().get(2).getEnumerations()[0];
		String[] allFields =
		        messageReader.lookupNextInputSegment().getFields(
		                messageReader.getDelimiters().getDataElementDelimiter());
		String actualHLCode = "";
		if (allFields.length > 3) {
			actualHLCode = allFields[3];
		}
		LoggerFactory.getParsingLogger().logInfo(3006, actualHLCode);
		HIPAASegmentValidationInfo hipaaSegmentValidationInfo =
		        new HIPAASegmentValidationInfo("" + (segmentCounter + 1));
		String errorMsg = LoggerFactory.getParsingLogger().getMessage(3006, expectedHLCode, actualHLCode);
		HipaaError error =
		        HIPAAErrorUtils.createError(validationInfo, HIPAAErrorCodes.ERROR_HIPAA_INVALID_HL_SEGMENT, null,
		                errorMsg,
		                actualHLCode, messageReader.lookupNextInputSegment().getSegmentData(), null, "3");
		hipaaSegmentValidationInfo.getErrors().add(error);
		validationInfo.addSegmentInfo(hipaaSegmentValidationInfo);
	}

	public Set<HipaaError> getErrors() {
		return HIPAAValidationUtils.getErrors(validationInfo);
	}
}
