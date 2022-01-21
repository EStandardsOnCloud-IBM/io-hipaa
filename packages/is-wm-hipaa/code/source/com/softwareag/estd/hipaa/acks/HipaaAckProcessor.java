/**
 * This class represents the basic structure for all the Acknowledgements.
 * @author rago
 */
package com.softwareag.estd.hipaa.acks;

import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.envelopes.GE_Segment;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.envelopes.SE_Segment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAGroupWrapper;
import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessage;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAADataTypeValidator;
import com.softwareag.estd.hipaa.validation.validators.X12.X12LengthValidator;



public abstract class HipaaAckProcessor {
	Object hipaaData ;
	public static final String X12_DATE_FORMAT = "yyMMdd";
	public static final String X12_TIME_FORMAT = "hhmm";
	HIPAAMessageValidationInfo messageValidationInfo;
	HIPAAInterchangeValidationInfo interchangeValidationInfo;
	HIPAAGroupValidationInfo grpValidationInfo;
	BaseLogger logger =LoggerFactory.getValidationLogger();
	
	
	private static final String AK901 = "AK901";
	
	// WMH-443 : Flag for checking if error is from impl guide.
	protected boolean isImplGuideErr = false;

	ISASegment isaSegment;
	IEASegment ieaSegment;
	ST_Segment stSegment;
	SE_Segment seSegment;
	GS_Segment gsSegment;
	GE_Segment geSegment;
	HipaaMessageDelimiters delimiters;
	HIPAADataTypeValidator dataTypeValidator = new HIPAADataTypeValidator();
	X12LengthValidator lengthValidator = new X12LengthValidator();
	
	public abstract HipaaSegment generateSegmentError(HIPAASegmentValidationInfo segmentvalidationInfo,String errorCode,String loopId,String segmentName);
	public abstract HipaaSegment generateDataElementError(HIPAADataElementValidationInfo dataElementValidationInfo ,HipaaError error);
	public abstract HipaaSegment generateDataElementErrorWithComponents(HIPAADataElementValidationInfo dataElementValidationInfo,HIPAAComponentValidationInfo componentValidationInfo,HipaaError error);
	public abstract HipaaSegment generateTransactionSetTrailer(Set<HipaaError> txnErrors,boolean segmentErrors, HIPAATransactionValidationInfo eachTxnvalidationInfo)	;
	public abstract HipaaSegment generateContextSegment(HIPAATransactionValidationInfo txnValidationInfo, String loopId, String string);
	public abstract HipaaSegment generateElementContextSegment(HIPAASegmentValidationInfo hipaaSegmentValidationInfo,
			String loopId, HIPAADataElementValidationInfo hipaaDataElementValidationInfo,
			HIPAAComponentValidationInfo hipaaComponentValidationInfo, HipaaError error, String currentSegmentName);

	public HipaaAckProcessor(HIPAAInterchangeValidationInfo interchangeValidationInfo)
	{
		this.interchangeValidationInfo = interchangeValidationInfo;
		HIPAAEnvelopeWrapper envelopeWrapper = interchangeValidationInfo.getEnvelopeWrapper();
		isaSegment = envelopeWrapper.getIsaSegment();
		ieaSegment = envelopeWrapper.getIeaSegment();
		delimiters = envelopeWrapper.getMessageWrapper().getDelimiters();
	}
	
	public HipaaAckProcessor(HIPAAInterchangeValidationInfo interchangeValidationInfo,HIPAAGroupValidationInfo grpValidationInfo)
	{
		this(interchangeValidationInfo);
		this.grpValidationInfo = grpValidationInfo;
		HIPAAGroupWrapper grpWrapper = grpValidationInfo.getGroupWrapper();
		gsSegment = grpWrapper.getGs_Segment();
		geSegment = grpWrapper.getGe_Segment();
	}
	
	/**
	 * Returns the ISA segment for Ack (from receiver to sender)
	 * @param isaSegment
	 * @return
	 */
	public ISASegment getISASegmentForAck(ISASegment isaSegment)
	{
		ISASegment isaSegmentForAck = new ISASegment("ISA", delimiters);
		isaSegmentForAck.setAuthInfoQualifierISA01(isaSegment.getAuthInfoQualifierISA01());
		isaSegmentForAck.setAuthInfoISA02(null);
		isaSegmentForAck.setSecurityInfoQualifierISA03(isaSegment.getSecurityInfoQualifierISA03());
		isaSegmentForAck.setSecurityInfoISA04(null);
		isaSegmentForAck.setIDQualifierISA05(isaSegment.getIDQualifierISA07());
		isaSegmentForAck.setSenderIDISA06(isaSegment.getReceiverIDISA08());
		
		isaSegmentForAck.setIDQualifierISA07(isaSegment.getIDQualifierISA05());
		isaSegmentForAck.setReceiverIDISA08(isaSegment.getSenderIDISA06());

		// WMH-579 : Changing date format for year from 'YY' is WEEK YEAR instead of year as 'yy'
		// https://docs.oracle.com/javase/7/docs/api/java/text/SimpleDateFormat.html
		SimpleDateFormat format = new SimpleDateFormat("yyMMdd");
		isaSegmentForAck.setDateISA09(format.format(new Date()));
		
		format = new SimpleDateFormat("HHmm");
		format.setTimeZone(TimeZone.getTimeZone("GMT"));
		isaSegmentForAck.setTimeISA10(format.format( new Date()));
		
		isaSegmentForAck.setControlStandardsIDISA11(isaSegment.getControlStandardsIDISA11());
		isaSegmentForAck.setControlVersionNumberISA12(isaSegment.getControlVersionNumberISA12());
		
		isaSegmentForAck.setControlNumberISA13(isaSegment.getControlNumberISA13());
		isaSegmentForAck.setAckRequestedISA14("0");
		isaSegmentForAck.setTestIndicatorISA15(isaSegment.getTestIndicatorISA15());
		isaSegmentForAck.setComponentSeperatorISA16(isaSegment.getComponentSeperatorISA16());
		return isaSegmentForAck;
	}
	
	/**
	 * Returns the GS segment for Ack (from receiver to sender)
	 * @param gs_segment
	 * @return
	 */
	public GS_Segment getGS_SegmentForAck(GS_Segment gs_segment)
	{
		GS_Segment gsSegmentForAck = new GS_Segment("GS",delimiters);
		gsSegmentForAck.setFunctionalID_GS01("FA");
		gsSegmentForAck.setSenderID_GS02(gs_segment.getReceiverID_GS03());
		gsSegmentForAck.setReceiverID_GS03(gs_segment.getSenderID_GS02());

		// WMH-579 : Changing date format for year from 'YY' is WEEK YEAR instead of year as 'yy'
		// https://docs.oracle.com/javase/7/docs/api/java/text/SimpleDateFormat.html
		SimpleDateFormat format = new SimpleDateFormat("yyMMdd");
		gsSegmentForAck.setDate_GS04(format.format(new Date()));
		
		format = new SimpleDateFormat("HHmm");
		format.setTimeZone(TimeZone.getTimeZone("GMT"));
		gsSegmentForAck.setTime_GS05(format.format( new Date()));
		
		gsSegmentForAck.setGrpCtrlNum_GS06("1");
		gsSegmentForAck.setRespAgencyCode_GS07(gs_segment.getRespAgencyCode_GS07());
		gsSegmentForAck.setVersion_GS08(gs_segment.getVersion_GS08());
		
		return gsSegmentForAck;
	}
	
	/**
	 * Returns the ST segment for Ack 
	 * @return
	 */
	public ST_Segment getStSegmentForAck(String ackType)
	{
		ST_Segment stSegmentForAck = new ST_Segment("ST",delimiters);
		stSegmentForAck.setTxnSetIDCode_ST01(ackType);
		// WMH-397: Modified Min length error
		stSegmentForAck.setTxnSetCtrlNum_ST02("0001");
		return stSegmentForAck;
	}
	
	/**
	 * Returns the SE segment for ACK
	 * @param noOfSegments
	 * @return
	 */
	public SE_Segment getSeSegmentForAck(int noOfSegments)
	{
		SE_Segment seSegmentForAck = new SE_Segment("SE",delimiters);
		seSegmentForAck.setnoOfSegments_SE01(String.valueOf(noOfSegments));
		// WMH-397: Modified Min length error
		seSegmentForAck.setTxnSetCtrlNum_SE02("0001");
		return seSegmentForAck;
	}
	
	/**
	 * Returns the GE segment for ACk
	 * @return
	 */
	public GE_Segment getGeSegmentForAck()
	{
		GE_Segment geSegmentForAck = new GE_Segment("GE",delimiters);
		geSegmentForAck.setNoOfTxns_GE01("1");
		geSegmentForAck.setGrpCtrlNum_GE02("1");
		return geSegmentForAck;
	}
	
	public HipaaSegment generateAK1(GS_Segment gsSegment)
	{
		HipaaSegment ak1Segment = new HipaaSegment("AK1", delimiters);
		ak1Segment.setDataElement(new HipaaDataElement("AK101",gsSegment.getFunctionalID_GS01()));
		ak1Segment.setDataElement(new HipaaDataElement("AK102",gsSegment.getGrpCtrlNum_GS06()));
		ak1Segment.setDataElement(new HipaaDataElement("AK103",gsSegment.getVersion_GS08()));
		return ak1Segment;
	}
	
	public HipaaSegment generateAK2(ST_Segment stSegment)
	{
		HipaaSegment ak2Segment = new HipaaSegment("AK2", delimiters);
		ak2Segment.setDataElement(new HipaaDataElement("AK201",stSegment.getTxnSetIDCode_ST01()));
		ak2Segment.setDataElement(new HipaaDataElement("AK202",stSegment.getTxnSetCtrlNum_ST02()));
		ak2Segment.setDataElement(new HipaaDataElement("AK203",stSegment.getImplConvetionReference_ST03()));
		return ak2Segment;
	}
	
	private HipaaSegment generateAK9(HIPAAGroupValidationInfo grpValidationInfo,int txnErrorsForCurrentGrp)
	{
		boolean isGrpErrorNull = false;
		
		int allErrorCount = grpValidationInfo.getNoOfAllErrors();
		int warningErrorCount = grpValidationInfo.getNoOfWarningErrors();
		int ignoredErrorCount = grpValidationInfo.getNoOfIgnoredErrors();
		int infoErrorCount = grpValidationInfo.getNoOfInfoErrors();
		
		Set<HipaaError> grpErrors = grpValidationInfo.getErrors();
		HIPAAGroupWrapper grpWrapper = grpValidationInfo.getGroupWrapper();
		String noOfTxnsIncluded = "0";
		int noOfTxnsReceived = 0;
		if(grpWrapper != null && grpWrapper.getGe_Segment() != null )
		{
		    noOfTxnsIncluded = grpValidationInfo.getGroupWrapper().getGe_Segment().getNoOfTxns_GE01();
		}
		
		List<HIPAATransactionValidationInfo> transactionList = grpValidationInfo.getTransactionInfoList();
		if(transactionList != null)
		{
			noOfTxnsReceived =transactionList.size();
		}
		
		int noOfTxnsAccepted = 0;
		
		
		if(grpErrors == null || grpErrors.isEmpty())
		{
			isGrpErrorNull = true;
			if(!"0".equals(noOfTxnsIncluded))
			{
				noOfTxnsAccepted =noOfTxnsReceived-txnErrorsForCurrentGrp;
			}
		}
		
		HipaaSegment ak9Segment = new HipaaSegment("AK9", delimiters);
		if((isGrpErrorNull && txnErrorsForCurrentGrp ==0)
				|| (isGrpErrorNull && txnErrorsForCurrentGrp!=0 && (allErrorCount==ignoredErrorCount || allErrorCount==infoErrorCount
						|| allErrorCount==(infoErrorCount+ignoredErrorCount))))
		{
			ak9Segment.setDataElement(new HipaaDataElement(AK901, "A"));
		}
		else if(isGrpErrorNull && txnErrorsForCurrentGrp!=0 && allErrorCount==warningErrorCount)
		{
			ak9Segment.setDataElement(new HipaaDataElement(AK901, "E"));
		}
		else if (isGrpErrorNull && (txnErrorsForCurrentGrp > 0 && txnErrorsForCurrentGrp < noOfTxnsReceived)) {
			ak9Segment.setDataElement(new HipaaDataElement(AK901, "P"));
		}
		else
		{
			//TODO Get the appropriate error code, for now marking it as R
			ak9Segment.setDataElement(new HipaaDataElement(AK901, "R"));
		}
		ak9Segment.setDataElement(new HipaaDataElement("AK902",noOfTxnsIncluded));
		ak9Segment.setDataElement(new HipaaDataElement("AK903",String.valueOf(noOfTxnsReceived)));
		ak9Segment.setDataElement(new HipaaDataElement("AK904",String.valueOf(noOfTxnsAccepted)));
		
		if(!isGrpErrorNull)
		{
			int count = 5;
			int grpErrorLength=grpErrors.size();
			//The standard suggests only codes from AK905-909, so only 5 codes are added
			Object[] grpErrorArray = (Object[]) grpErrors.toArray();
		
		
			int i=0;
			while(i < grpErrorLength && i<5)
			{
				HipaaError error = (HipaaError) grpErrorArray[i];
				String errorCode = HipaaFunctionalAckErrorCodes.getAk9ErrorCode(error.getErrorCode());
				if("0".equals(errorCode))
				{
					i++;
					continue;
				}
				logger.logTrace(8015,"AK90"+count, errorCode);	
				ak9Segment.setDataElement(new HipaaDataElement("AK90"+count, errorCode));
				i++;
				count++;
			}
		}
		return ak9Segment;
	}

	public HipaaMessage generateAckPerGroup(HIPAAGroupValidationInfo grpValidationInfo,GS_Segment gsSegment)
	{
		HipaaMessage currentGroup = new HipaaMessage();
		logger.logTrace(8010,"AK1");
		currentGroup.append(generateAK1(gsSegment));
		int txnErrorsForCurrentGrp =0;

		if(grpValidationInfo.getErrors() == null || grpValidationInfo.getErrors().size() == 0)
		{
			
			//Loop each Transaction and generate the corresponding segments
			for(HIPAATransactionValidationInfo eachTxnvalidationInfo : grpValidationInfo.getTransactionInfoList())
			{
				// WMH-443 : Resetting flag for next transaction set.
				this.isImplGuideErr = false;
				logger.logTrace(8011,eachTxnvalidationInfo.getIdentifier());
				ST_Segment stSegment = eachTxnvalidationInfo.getTransactionWrapper().getST_Segment();
				logger.logTrace(8010,"AK2");
				currentGroup.append(generateAK2(stSegment));
				Set<HipaaError> txnErrors = eachTxnvalidationInfo.getErrors();
				int segmentErrorsForCurrentTxn = 0; 
				int warningErrorsForCurrentTxn = 0;
				/*if(txnErrors != null && txnErrors.size()>0)
				{*/
					//Loop each Segment and generate the corresponding data elements
					List<HIPAASegmentValidationInfo> segmentValidationInfos = eachTxnvalidationInfo.getSegmentInfoList();
					Collections.sort(segmentValidationInfos); // WMH-443 : sorting the errors in order based on identifier
					
					for (int segidx = 0; segidx < segmentValidationInfos.size(); segidx++) {
						
						// WMH-443 : Grouping the errors occurred in same segment but generated in separate info object.
						int nextSegIdx = segidx + 1;					
						HIPAASegmentValidationInfo hipaaSegmentValidationInfo = segmentValidationInfos.get(segidx);
						if (nextSegIdx < segmentValidationInfos.size()) {
							HIPAASegmentValidationInfo nextHipaaSegmentValidationInfo = segmentValidationInfos.get(nextSegIdx);
							while (nextHipaaSegmentValidationInfo.getIdentifier().equals(hipaaSegmentValidationInfo.getIdentifier()) && nextSegIdx < segmentValidationInfos.size()) {
								hipaaSegmentValidationInfo.getErrors().addAll(nextHipaaSegmentValidationInfo.getErrors());
								hipaaSegmentValidationInfo.getDataElementInfoList().addAll(nextHipaaSegmentValidationInfo.getDataElementInfoList());		
								segmentValidationInfos.remove(nextSegIdx);
								if (nextSegIdx < segmentValidationInfos.size())
									nextHipaaSegmentValidationInfo = segmentValidationInfos.get(nextSegIdx);
							}
						}
						
						logger.logTrace(8012,eachTxnvalidationInfo.getIdentifier());
						String currentSegmentName = hipaaSegmentValidationInfo.getSegmentName();
						String loopId = null;
						
						//generate AK3 and AK4
						int dataElementErrorsForCurrentSegment = 0; 
						int dataElementErrorsCount = 0;
						int dataElementwarningErrors = 0;
						HipaaMessage currentSegmentAck = new HipaaMessage();
						List<HIPAADataElementValidationInfo> dataElementValidationInfoList = hipaaSegmentValidationInfo.getDataElementInfoList();
						Collections.sort(dataElementValidationInfoList); // WMH-443 : sorting the errors in order based on identifier
							if(dataElementValidationInfoList != null && !dataElementValidationInfoList.isEmpty()){
								for (HIPAADataElementValidationInfo hipaaDataElementValidationInfo : dataElementValidationInfoList) {
									logger.logTrace(8013,hipaaDataElementValidationInfo.getIdentifier());
									if(hipaaDataElementValidationInfo != null)
									{	
										List<HIPAAComponentValidationInfo> componentValidationInfoList = hipaaDataElementValidationInfo.getComponentInfoList();
										Collections.sort(componentValidationInfoList); // WMH-443 : sorting the errors in order based on identifier
										if(componentValidationInfoList != null && !componentValidationInfoList.isEmpty())
										{
											//There are components to this dataelement, check for errors
											for (HIPAAComponentValidationInfo hipaaComponentValidationInfo : componentValidationInfoList) {
												logger.logTrace(8014,hipaaComponentValidationInfo.getIdentifier());
												Set<HipaaError> componentErrors =  hipaaComponentValidationInfo.getErrors();
												if(componentErrors != null && !componentErrors.isEmpty())
												{
													dataElementErrorsForCurrentSegment = dataElementErrorsForCurrentSegment+componentErrors.size();
													for (HipaaError componentError : hipaaComponentValidationInfo.getErrors()) {
														// TODO need to correct SNIP3 segment validation info assignement in updateLooplinkInfo method to assign correct segment. this is temp handle
														String segmentName = componentError.getSegmentName();
														if (currentSegmentName == null || (segmentName != null
																&& (!segmentName.startsWith(currentSegmentName) || !segmentName.startsWith("ns:"+currentSegmentName)))) 
		 												{
															// WMH-443 : Updating flag if error is based on implementation guide rule
															if (!this.isImplGuideErr)
																this.isImplGuideErr = !"1".equals(componentError.getSnipLevel()) ? true : false;
															// Segment Name can start with 'ns:' like ns:EQ_SubscriberEligibilityOrBenefitInquiry_2110C
		 													
		 													if(segmentName.contains(":"))
		 													{
		 														segmentName = segmentName.split(":")[1];
		 													}
		 													//Eg for Segmentname:ns:EQ_SubscriberEligibilityOrBenefitInquiry_2110C
		 													
		 													//String identifier = segmentName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR)[0];
		 													// For three or more level elements segment check (RGHADPESTBL-3572).
		 													// Loop_2100D%%HI_HealthCareCodeInformation_2100D%%HI03_HealthCareCodeInformation_2100D,
		 													String identifiers[] = segmentName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
		 													String identifier = null;
		 													
		 													if (identifiers.length > 2)
		 														identifier = identifiers[identifiers.length - 2];
		 													else 
		 														identifier = identifiers[0];

		 													// currentSegmentName is like HI, REF, NM1 not like HI02, REF02, or NM102
		 													currentSegmentName = identifier.substring(0,identifier.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR));
		 													//Sometimes the segment names for data elemetns are in the format 'HI03_HealthCareCodeInformation_2100D'
		 													//To handle this, check if the last two characters of the segment name indicate position
		 													int lengthOfCurrentSegmentName  =currentSegmentName.length();
		 													try{
		 														Integer.valueOf(currentSegmentName.substring(lengthOfCurrentSegmentName-2));
		 														currentSegmentName = currentSegmentName.substring(0,lengthOfCurrentSegmentName-2);
		 													}
		 													catch(NumberFormatException nfe)
		 													{
		 													 // LoggerFactory.getParsingLogger().logError(nfe);
		 													}
		 													
															// For segments in loop, there are two '_', check if the segment has two '_' by comparing the indexes
		 													if(identifier.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR)!=identifier.lastIndexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR))
		 													{
		 														loopId = identifier.substring(identifier.lastIndexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR)+1);
		 													}
		 												}
														logger.logTrace(8010,"IK4");
														// WMH-443 : Added check for the error severity, skipping ignored errors in TPA.
														if (!"Ignore".equals(componentError.getSeverity())) {
															if (!componentError.getErrorCode().equals(HIPAAErrorCodes.EXTRA_COMPONENT_DELIMETER)) {
																currentSegmentAck.append(generateDataElementErrorWithComponents(
																		hipaaDataElementValidationInfo,
																		hipaaComponentValidationInfo, componentError));
																
																// WMH-443 : Adding Element context segment.
																currentSegmentAck.append(
																		generateElementContextSegment(hipaaSegmentValidationInfo,
																				loopId, hipaaDataElementValidationInfo,
																				hipaaComponentValidationInfo, componentError, currentSegmentName));
															}
															if (!"Information".equals(componentError.getSeverity())) {  
																if("Warning".equals(componentError.getSeverity())) {
																	dataElementwarningErrors++;
																}
																dataElementErrorsCount++;
															}
														}
													}
												}
											}
										}
										if (hipaaDataElementValidationInfo.getErrors() != null) {		
											Set<HipaaError> dataElementErrors = hipaaDataElementValidationInfo.getErrors();
	 										if(dataElementErrors != null && !dataElementErrors.isEmpty())
	 										{
	 											dataElementErrorsForCurrentSegment = dataElementErrorsForCurrentSegment + dataElementErrors.size();
	 											for (HipaaError dataElementError : hipaaDataElementValidationInfo.getErrors())
	 											{
	 												// WMH-443 : Updating flag if error is based on implementation guide rule
													if (!this.isImplGuideErr)
														this.isImplGuideErr = !"1".equals(dataElementError.getSnipLevel()) ? true : false;
													
													// TODO need to correct SNIP3 segment validation info assignement in updateLooplinkInfo method to assign correct segment. this is temp handle
																
													String segmentName = dataElementError.getSegmentName();
													if (currentSegmentName == null || (segmentName != null
															&& (!segmentName.startsWith(currentSegmentName) || !segmentName.startsWith("ns:"+currentSegmentName))))
													{
	 													//String segmentName = dataElementError.getSegmentName();
	 													if(segmentName.contains(":"))
	 													{
	 														segmentName = segmentName.split(":")[1];
	 													}
	 													//Eg for Segmentname: BHT_BeginningOfHierarchicalTransaction%%BHT04__TransactionSetCreationDate
	 													//Eg for Segmentname in a loop: ns:NM1_PayerName_2100A
	 													//String identifier = segmentName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR)[0];
	 													// For three or more level elements segment check (RGHADPESTBL-3572).
	 													String identifiers[] = segmentName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
	 													String identifier = null;
	 													
	 													if (identifiers.length > 2)
	 														identifier = identifiers[identifiers.length - 2];
	 													else 
	 														identifier = identifiers[0];
	 													
	 													currentSegmentName = identifier.substring(0,identifier.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR));
	 													//Sometimes the segment names for data elemetns are in the format 'HI03_HealthCareCodeInformation_2100D'
	 													//To handle this, check if the last two characters of the segment name indicate position
	 													int lengthOfCurrentSegmentName  =currentSegmentName.length();
	 													try{
	 													    Integer.valueOf(currentSegmentName.substring(lengthOfCurrentSegmentName-2));
	 														currentSegmentName = currentSegmentName.substring(0,lengthOfCurrentSegmentName-2);
	 													}
	 													catch(NumberFormatException nfe)
	 													{
	 														//LoggerFactory.getParsingLogger().logError(nfe);
	 													}
	 													
														// For segments in loop, there are two '_', check if the segment has two '_' by comparing the indexes
	 													if(identifier.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR)!=identifier.lastIndexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR))
	 													{
	 														loopId = identifier.substring(identifier.lastIndexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR)+1);
	 													}
	 												}
	 												logger.logTrace(8010,"IK4");
	 												
	 												//  WMH-443 : Added check for the error severity, skipping ignored errors in TPA.
	 												if (!"Ignore".equals(dataElementError.getSeverity())) {
	 													if (!dataElementError.getErrorCode().equals(HIPAAErrorCodes.EXTRA_DATA_ELEMENT_DELIMETER)) {
		 													currentSegmentAck.append(generateDataElementError(hipaaDataElementValidationInfo,dataElementError));
		 													
		 													// WMH-443 : Adding Element context segment.
															currentSegmentAck.append(
																	generateElementContextSegment(hipaaSegmentValidationInfo,
																			loopId, hipaaDataElementValidationInfo,
																			null, dataElementError, currentSegmentName));
	 													}
														if (!"Information".equals(dataElementError.getSeverity())) {  
															if("Warning".equals(dataElementError.getSeverity())) {
																dataElementwarningErrors++;
															}
															dataElementErrorsCount++;
														}
	 												}
	 											}
											}
										}
									}
								}
							}
							
							//generate AK3 segment and append the generated AK4 segments to it
							// WMH-443 : modified to check actual data element error count and generate IK3 segment
							//if(dataElementErrorsForCurrentSegment >0)
							if (dataElementErrorsCount > 0) 
							{
								if (dataElementErrorsCount > dataElementwarningErrors)
									segmentErrorsForCurrentTxn++;
								if (dataElementwarningErrors > 0) 
									warningErrorsForCurrentTxn++;
								logger.logTrace(8010,"IK3");
								currentGroup.append(generateSegmentError(hipaaSegmentValidationInfo,"8",loopId,currentSegmentName));
								currentGroup.append(generateContextSegment(eachTxnvalidationInfo, loopId, hipaaSegmentValidationInfo.getIdentifier()));
								currentGroup.append(currentSegmentAck);
							}
							else
							{
								Set<HipaaError> segmentErrors = hipaaSegmentValidationInfo.getErrors(); 
								if(segmentErrors != null && !segmentErrors.isEmpty())
								{
									HipaaError segmentError = segmentErrors.iterator().next();
									String segmentName = segmentError.getSegmentName();
									
									// WMH-443 : Updating flag if error is based on implementation guide rule
									if (!this.isImplGuideErr)
										this.isImplGuideErr = !"1".equals(segmentError.getSnipLevel()) ? true : false;
									if(segmentName != null)
									{
										if(segmentName.contains(":"))
										{
											segmentName = segmentName.split(":")[1];
										}
										if(segmentName.startsWith(HIPAAConstants.LOOP))
										{
											//Eg for Loop: Loop_2100C%%NM1_ProviderName_2100C
											String[] identifiers = segmentName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
											for(int i=0;i<identifiers.length;i++)
											{
												if(i==0)
												{
													loopId = identifiers[i].substring(5);
												}
												if(i==1)
												{
													currentSegmentName = identifiers[i].substring(0,identifiers[i].indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR));
												}
											}
										}
										else
										{
											//There are two '_' , means there is a loop . eg: HL_InformationReceiverLevel_2000B
											if(segmentName.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR)!=segmentName.lastIndexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR))
											{
													loopId = segmentName.substring(segmentName.lastIndexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR)+1);
											}
											currentSegmentName = segmentName.substring(0,segmentName.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR));
										}
									}
									
									
									String segmentErrorCode = HipaaFunctionalAckErrorCodes.getSegmentErrorCode(segmentError.getErrorCode(),false);
									if (!"Information".equals(segmentError.getSeverity()) ) { 
										if ("Warning".equals(segmentError.getSeverity())) 
											warningErrorsForCurrentTxn++;
										segmentErrorsForCurrentTxn++;
									}
									logger.logTrace(8010,"IK3");
									//  WMH-443 : Added check for the error severity, skipping ignored errors in TPA.
									if (!"Ignore".equals(segmentError.getSeverity()) && !"Information".equals(segmentError.getSeverity())) {
										currentGroup.append(generateSegmentError(hipaaSegmentValidationInfo,segmentErrorCode,loopId,currentSegmentName));
										currentGroup.append(generateContextSegment(eachTxnvalidationInfo, loopId, hipaaSegmentValidationInfo.getIdentifier()));
									}
								}
							}
							//}
						
					}
					
				if((txnErrors != null && !txnErrors.isEmpty()) || segmentErrorsForCurrentTxn >0)
				{
					// WMH-482: Adding check to skip, Ignored/Warning/Information errors before generating
					// AK9 segment for the txn level errors. 
					int allErrors = eachTxnvalidationInfo.getNoOfAllErrors();
					if (allErrors != (eachTxnvalidationInfo.getNoOfIgnoredErrors() + eachTxnvalidationInfo.getNoOfInfoErrors() + eachTxnvalidationInfo.getNoOfWarningErrors())) {
						txnErrorsForCurrentGrp++;
					}
				}
				logger.logTrace(8010,"IK5");
				currentGroup.append(generateTransactionSetTrailer(txnErrors,(segmentErrorsForCurrentTxn >0 || warningErrorsForCurrentTxn > 0),eachTxnvalidationInfo));
			}
		}
		currentGroup.append(generateAK9(grpValidationInfo,txnErrorsForCurrentGrp));
		return currentGroup;
	}

}
