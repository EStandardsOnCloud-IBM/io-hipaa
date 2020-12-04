/**
 * Generates acknowledgment per group in a interchange
 * @author rago 
 */
package com.softwareag.estd.hipaa.acks;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessage;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class HipaaFunctionalAck extends HipaaAckProcessor {
	
	//HipaaMessageDelimiters delimiters;
	char componentDelimiter;
	List<HipaaMessage> generated997Messages = new LinkedList<HipaaMessage>();
	BaseLogger logger =LoggerFactory.getValidationLogger();
	private static final String AK401 = "AK401";
	private static final String AK402 = "AK402";
	private static final String AK403 = "AK403";
	private static final String AK404 = "AK404";
	private static final String AK501 = "AK501";
	
	public HipaaFunctionalAck(HIPAAInterchangeValidationInfo interchangeValidationInfo, HIPAAGroupValidationInfo grpvalidationInfo)
	{
		super(interchangeValidationInfo,grpvalidationInfo);
		logger.logInfo(8009, "997");		
	}
	
	/**
	 * Returns the list of generated 997 messages for each group
	 * @return
	 */
	public String get997Message()
	{
		GS_Segment gsSegment = grpValidationInfo.getGroupWrapper().getGs_Segment();
		HipaaMessage faForEachGroup = generateAckPerGroup(grpValidationInfo,gsSegment);
		HipaaMessage envelopeMessage = new HipaaMessage();
		//Add ISA segment for Ack
		logger.logDebug(8010,"ISA");
		envelopeMessage.append(getISASegmentForAck(isaSegment));
		//Add GS for Ack
		logger.logDebug(8010,"GS");
		envelopeMessage.append(getGS_SegmentForAck(gsSegment));
		logger.logDebug(8010,"ST");
		envelopeMessage.append(getStSegmentForAck("997"));
		//Add the ack segments for each txn
		
		envelopeMessage.append(faForEachGroup);
		//Add GE
		logger.logDebug(8010,"SE");
		//No of Ak* segments plus st and se segments)
		envelopeMessage.append(getSeSegmentForAck(faForEachGroup.getNoOfSegments()+2));
		logger.logDebug(8010,"GE");
		envelopeMessage.append(getGeSegmentForAck());
		IEASegment faIeaSegment = new IEASegment("IEA", delimiters);
		faIeaSegment.setIEA01("1");
		faIeaSegment.setIEA02ControlNumber("000000000");
		logger.logDebug(8010,"IEA");
		envelopeMessage.append(faIeaSegment);
		return envelopeMessage.toString();
	}
	
	
	public HipaaSegment generateSegmentError(HIPAASegmentValidationInfo segmentvalidationInfo,String errorCode,String loopId,String segmentName)
	{
		HipaaSegment ak3Segment = new HipaaSegment("AK3", delimiters);
		ak3Segment.setDataElement(new HipaaDataElement("AK301",segmentName));
		ak3Segment.setDataElement(new HipaaDataElement("AK302",segmentvalidationInfo.getIdentifier()));
		ak3Segment.setDataElement(new HipaaDataElement("AK303",loopId));
		ak3Segment.setDataElement(new HipaaDataElement("AK304",errorCode));
		return ak3Segment;
	}
	
	public  HipaaSegment generateDataElementError(HIPAADataElementValidationInfo dataElementValidationInfo ,HipaaError error)
	{
		HipaaSegment ak4Segment = new HipaaSegment("AK4", delimiters);
		String position = dataElementValidationInfo.getIdentifier();
		if(position == null) {
			position = error.getPosition();
		}
		logger.logDebug(8015,AK401, position);	
		ak4Segment.setDataElement(new HipaaDataElement(AK401,position));
		HIPAAXSDValidationInfo errorInfo = error.getXsdInfo();
		
		if(errorInfo != null )
		{
			HIPAASTDInfo hipaaSTDInfo = errorInfo.getStdInfo();
			if(hipaaSTDInfo == null) {
				logger.logDebug(8016, errorInfo.getElementName() , AK402);
			}
			String dataElementRefNumber = hipaaSTDInfo != null ? hipaaSTDInfo.getNumber() : "";
			logger.logDebug(8015,AK402,dataElementRefNumber);
			ak4Segment.setDataElement(new HipaaDataElement(AK402,dataElementRefNumber));
		}
		ak4Segment.setDataElement(new HipaaDataElement(AK403,HipaaFunctionalAckErrorCodes.getDataElementErrorCode(error)));
		ak4Segment.setDataElement(new HipaaDataElement(AK404,error.getErrorFieldData()));
		return ak4Segment;
	}
	
	public  HipaaSegment generateDataElementErrorWithComponents(HIPAADataElementValidationInfo dataElementValidationInfo,HIPAAComponentValidationInfo componentValidationInfo,HipaaError error)
	{
		HipaaSegment ak4Segment = new HipaaSegment("AK4", delimiters);
		LinkedHashMap<String,String> componentList_AK401 = new LinkedHashMap<String,String>();
		componentList_AK401.put("AK401_01",dataElementValidationInfo.getIdentifier());
		componentList_AK401.put("AK401_02", componentValidationInfo.getIdentifier());
		//TODO To fill AK401-03
		//componentList_AK401.put("AK401_03", "REPEATINGFIELDPOSITION");
		ak4Segment.setDataElement(new HipaaDataElement(AK401, componentList_AK401));
		HIPAAXSDValidationInfo errorInfo = error.getXsdInfo();
		if(errorInfo != null && errorInfo.getStdInfo() != null)
		{
			logger.logDebug(8015,AK402,errorInfo.getStdInfo().getNumber());
			ak4Segment.setDataElement(new HipaaDataElement(AK402,errorInfo.getStdInfo().getNumber()));
		}
		
		ak4Segment.setDataElement(new HipaaDataElement(AK403,HipaaFunctionalAckErrorCodes.getDataElementErrorCode(error)));
		ak4Segment.setDataElement(new HipaaDataElement(AK404,error.getErrorFieldData()));
		return ak4Segment;
	}
	
	public HipaaSegment generateTransactionSetTrailer(Set<HipaaError> txnErrors,boolean segmentErrors ,  HIPAATransactionValidationInfo eachTxnvalidationInfo)
	{
		 HipaaSegment ak5Segment = new HipaaSegment("AK5", delimiters);
		
		if(txnErrors == null || txnErrors.isEmpty() && !segmentErrors)
		{
			ak5Segment.setDataElement(new HipaaDataElement(AK501, "A"));
			return ak5Segment;
		}
			
		else
		{
			Object[] txnErrorArray = (Object[]) txnErrors.toArray();
			ak5Segment.setDataElement(new HipaaDataElement(AK501, "R"));
			//AK5 can report errors from 502-506 (5 errros), so we add only upto 5 errors in this segment
			//The following count variable tracks the number of errors. 
			int count = 2;
			if(segmentErrors)
			{
				//If there are segment errors, they have to indicated by the error code '5' 
				ak5Segment.setDataElement(new HipaaDataElement("AK502", "5"));
				count++;
			}
			
			int txnErrorLength = txnErrors.size();
			int i=0;
			while(i < txnErrorLength && i<4)
			{
				HipaaError error = (HipaaError) txnErrorArray[i];
				String errorCode = HipaaFunctionalAckErrorCodes.getAk5ErrorCode(error.getErrorCode());
				if("0".equals(errorCode))
				{
					i++;
					continue;
				}
				logger.logDebug(8015,"AK50"+count, errorCode);	
				ak5Segment.setDataElement(new HipaaDataElement("AK50"+count, errorCode));
				i++;
				count++;
			}
		}
		return ak5Segment;
	}

	@Override
	public HipaaSegment generateContextSegment(
			HIPAATransactionValidationInfo txnValidationInfo, String loopId, String identifier) {
		return null;
	}

	@Override
	public HipaaSegment generateElementContextSegment(HIPAASegmentValidationInfo hipaaSegmentValidationInfo,
			String loopId, HIPAADataElementValidationInfo hipaaDataElementValidationInfo,
			HIPAAComponentValidationInfo hipaaComponentValidationInfo, HipaaError error, String currentSegmentName) {
		// TODO Auto-generated method stub
		return null;
	}
	
	}
	

