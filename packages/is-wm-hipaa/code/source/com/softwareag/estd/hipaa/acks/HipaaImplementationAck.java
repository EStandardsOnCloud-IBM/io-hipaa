package com.softwareag.estd.hipaa.acks;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.message.HIPAATransactionWrapper;
import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessage;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaMessageReader;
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
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;

public class HipaaImplementationAck extends HipaaAckProcessor {
	//HipaaMessageDelimiters delimiters;
	char componentDelimiter;
	List<HipaaMessage> generated999Messages = new LinkedList<HipaaMessage>();
	BaseLogger logger =LoggerFactory.getValidationLogger();
	private static final String IK401 = "IK401";
	private static final String IK402 = "IK402";
	private static final String IK403 = "IK403";
	private static final String IK404 = "IK404";
	private static final String IK501 = "IK501";

	public static HashMap<String, ContextName> contextNameDetails = new HashMap<String, ContextName>(); 
	private HashMap<String, ArrayList<Integer>> buisenessIdentifierSegmentIndex = new HashMap<String, ArrayList<Integer>>(); 

	static {
		contextNameDetails.put("269", new ContextName("TRN", "TRN02", 2, ""));
		contextNameDetails.put("270", new ContextName("TRN", "TRN02", 2, "2000"));
		contextNameDetails.put("271", new ContextName("TRN", "TRN02", 2, "2000"));
		contextNameDetails.put("274", new ContextName("NM1", "NM109", 9, ""));
		contextNameDetails.put("275", new ContextName("NM1", "NM109", 9, ""));
		contextNameDetails.put("276", new ContextName("TRN", "TRN02", 2, "2200"));
		contextNameDetails.put("277", new ContextName("TRN", "TRN02", 2, "2200"));
		contextNameDetails.put("278", new ContextName("NM1", "NM109", 9, "2010"));
		contextNameDetails.put("820", new ContextName("ENT", "ENT01", 1, "2000"));
		contextNameDetails.put("834", new ContextName("REF", "REF02", 2, "2000"));
		contextNameDetails.put("835", new ContextName("TRN", "TRN02", 2, ""));
		contextNameDetails.put("837", new ContextName("CLM", "CLM01", 1, "2300"));

	}

	public HipaaImplementationAck(HIPAAInterchangeValidationInfo interchangeValidationInfo, HIPAAGroupValidationInfo grpvalidationInfo)
	{
		super(interchangeValidationInfo,grpvalidationInfo);
		logger.logInfo(8009, "999");		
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

		// WMH-579 : Changing date format for year from 'YYYY' is WEEK YEAR instead of year as 'yyyy'
		// https://docs.oracle.com/javase/7/docs/api/java/text/SimpleDateFormat.html
		SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
		gsSegmentForAck.setDate_GS04(format.format(new Date()));
		
		format = new SimpleDateFormat("HHmm");
		format.setTimeZone(TimeZone.getTimeZone("GMT"));
		gsSegmentForAck.setTime_GS05(format.format( new Date()));
		
		gsSegmentForAck.setGrpCtrlNum_GS06("1");
		gsSegmentForAck.setRespAgencyCode_GS07(gs_segment.getRespAgencyCode_GS07());
		gsSegmentForAck.setVersion_GS08("005010X231A1");
		
		return gsSegmentForAck;
	}	
	
	/**
	 * Returns the list of generated 999 messages for each group
	 * @return
	 */
	public String get999Message()
	{
		GS_Segment gsSegment = grpValidationInfo.getGroupWrapper().getGs_Segment();
		HipaaMessage faForEachGroup = generateAckPerGroup(grpValidationInfo,gsSegment);
		
			
		HipaaMessage envelopeMessage = new HipaaMessage();
		//Add ISA segment for Ack
		logger.logTrace(8010,"ISA");
		envelopeMessage.append(getISASegmentForAck(isaSegment));
		//Add GS for Ack
		logger.logTrace(8010,"GS");
		envelopeMessage.append(getGS_SegmentForAck(gsSegment));
		logger.logTrace(8010,"ST");
		
		// WMH-397 : Modified ST segment for correct ST03 Field.
		ST_Segment ST_segment = getStSegmentForAck("999");
		ST_segment.setGetImplConvetionReference_ST03("005010X231A1");
		envelopeMessage.append(ST_segment);
		//Add the ack segments for each txn
		
		envelopeMessage.append(faForEachGroup);
		//Add GE
		logger.logTrace(8010,"SE");
		//No of Ak* segments plus st and se segments)
		envelopeMessage.append(getSeSegmentForAck(faForEachGroup.getNoOfSegments()+2));
		logger.logTrace(8010,"GE");
		envelopeMessage.append(getGeSegmentForAck());
		IEASegment faIeaSegment = new IEASegment("IEA", delimiters);
		faIeaSegment.setIEA01("1");
		faIeaSegment.setIEA02ControlNumber(isaSegment.getControlNumberISA13());
		logger.logTrace(8010,"IEA");
		envelopeMessage.append(faIeaSegment);
		buisenessIdentifierSegmentIndex.clear();
		return envelopeMessage.toString();
	}
	
	
	public HipaaSegment generateSegmentError(HIPAASegmentValidationInfo segmentvalidationInfo,String errorCode,String loopId,String segmentName)
	{
		HipaaSegment ik3Segment = new HipaaSegment("IK3", delimiters);
		ik3Segment.setDataElement(new HipaaDataElement("IK301",segmentName));
		ik3Segment.setDataElement(new HipaaDataElement("IK302",segmentvalidationInfo.getIdentifier()));
		// IK303 should be of max length 4.
		if (loopId != null) {
			ik3Segment.setDataElement(new HipaaDataElement("IK303", loopId.length() > 3 ? loopId.substring(0, 4) : loopId));
		}
		ik3Segment.setDataElement(new HipaaDataElement("IK304",errorCode));
		return ik3Segment;
	}
	
	public HipaaSegment generateDataElementError(HIPAADataElementValidationInfo dataElementValidationInfo ,HipaaError error)
	{
		HipaaSegment ik4Segment = new HipaaSegment("IK4", delimiters);
		String position = error.getPosition();		
		if(position == null) {
			position = dataElementValidationInfo.getIdentifier();
		}
		
		logger.logTrace(8015,IK401, position);
		
		// If position is not identified then skip adding IK4 segment.
		if ("0".equals(position)) 
			return null;
		// Updated field value to suppress prefix 0 in postion.
		if (!HipaaStringUtils.isEmpty(position)) 
			ik4Segment.setDataElement(new HipaaDataElement(IK401,""+Integer.parseInt(position)));
		HIPAASTDInfo hipaaSTDInfo = getSTDInfo(error, null);
		String dataElementRefNumber = hipaaSTDInfo != null ? hipaaSTDInfo.getNumber() : "";
		logger.logTrace(8015,IK402,dataElementRefNumber);
		ik4Segment.setDataElement(new HipaaDataElement(IK402,dataElementRefNumber));
		ik4Segment.setDataElement(new HipaaDataElement(IK403,HipaaFunctionalAckErrorCodes.getDataElementErrorCode(error)));
		String errorData = error.getErrorFieldData();
		if (!HipaaStringUtils.isEmpty(errorData) && HipaaStringUtils.isAlphaNumeric(errorData)) {
			ik4Segment.setDataElement(new HipaaDataElement(IK404, errorData));
		}
		return ik4Segment;
	}
	
	public HipaaSegment generateDataElementErrorWithComponents(HIPAADataElementValidationInfo dataElementValidationInfo,HIPAAComponentValidationInfo componentValidationInfo,HipaaError error)
	{
		HipaaSegment ik4Segment = new HipaaSegment("IK4", delimiters);
		
		LinkedHashMap<String,String> componentList_IK401 = new LinkedHashMap<String,String>();
		if (!HipaaStringUtils.isEmpty(dataElementValidationInfo.getIdentifier()))
			componentList_IK401.put("IK401_01",""+Integer.parseInt(dataElementValidationInfo.getIdentifier()));
		if (!HipaaStringUtils.isEmpty(componentValidationInfo.getIdentifier()))
			componentList_IK401.put("IK401_02", ""+Integer.parseInt(componentValidationInfo.getIdentifier())) ;
		//TODO To fill AK401-03
		//componentList_AK401.put("AK401_03", "REPEATINGFIELDPOSITION");
		if (componentList_IK401.size() != 0)
			ik4Segment.setDataElement(new HipaaDataElement(IK401, componentList_IK401));
		HIPAASTDInfo hipaaSTDInfo = getSTDInfo(error, null);
		String dataElementRefNumber = hipaaSTDInfo != null ? hipaaSTDInfo.getNumber() : "";
		logger.logTrace(8015,IK402,dataElementRefNumber);
		ik4Segment.setDataElement(new HipaaDataElement(IK402,dataElementRefNumber));
		
		ik4Segment.setDataElement(new HipaaDataElement(IK403,HipaaFunctionalAckErrorCodes.getDataElementErrorCode(error)));
		String errorData = error.getErrorFieldData();
		if (!HipaaStringUtils.isEmpty(errorData) && HipaaStringUtils.isAlphaNumeric(errorData)) {
			ik4Segment.setDataElement(new HipaaDataElement(IK404,errorData));
		}
		return ik4Segment;
	}
	
	
	
	/* 
	 * Generates IK5 segment for 999. 
	 * 
	 * 
	 * (non-Javadoc)
	 * @see com.softwareag.estd.hipaa.acks.HipaaAckProcessor#generateTransactionSetTrailer(java.util.Set, boolean)
	 */
	public HipaaSegment generateTransactionSetTrailer(Set<HipaaError> txnErrors,boolean segmentErrors,  HIPAATransactionValidationInfo eachTxnvalidationInfo)
	{
		//Supported IK501 codes A, E, R and not supported codes are M, W, and X.
		HipaaSegment ak5Segment = new HipaaSegment("IK5", delimiters);
/*		int actualErrorCount = this.grpValidationInfo.getNoOfActualErrors();
		int allErrorCount = this.grpValidationInfo.getNoOfAllErrors();
		int warningErrorCount = this.grpValidationInfo.getNoOfWarningErrors();
		int ignoredErrorCount = this.grpValidationInfo.getNoOfIgnoredErrors();
		int infoErrorCount = this.grpValidationInfo.getNoOfInfoErrors();*/
		
		int actualErrorCount = eachTxnvalidationInfo.getNoOfActualErrors();
		int allErrorCount = eachTxnvalidationInfo.getNoOfAllErrors();
		int warningErrorCount = eachTxnvalidationInfo.getNoOfWarningErrors();
		int ignoredErrorCount = eachTxnvalidationInfo.getNoOfIgnoredErrors();
		int infoErrorCount = eachTxnvalidationInfo.getNoOfInfoErrors();
		
		if((txnErrors == null || txnErrors.isEmpty() && !segmentErrors)
				|| (segmentErrors && actualErrorCount==0 && (allErrorCount==ignoredErrorCount || allErrorCount==infoErrorCount
				|| allErrorCount==(infoErrorCount+ignoredErrorCount))))
		{
			ak5Segment.setDataElement(new HipaaDataElement(IK501, "A"));
			return ak5Segment;
		}
		else if(segmentErrors && actualErrorCount==0 && (allErrorCount==warningErrorCount))
		{
			Object[] txnErrorArray = (Object[]) txnErrors.toArray();
			ak5Segment.setDataElement(new HipaaDataElement(IK501, "E"));
			calculateAndAddErrorCount(txnErrorArray,txnErrors,segmentErrors,ak5Segment);
			return ak5Segment;
		}
		else
		{
			Object[] txnErrorArray = (Object[]) txnErrors.toArray();
			ak5Segment.setDataElement(new HipaaDataElement(IK501, "R"));
			calculateAndAddErrorCount(txnErrorArray,txnErrors,segmentErrors,ak5Segment);
		}
		return ak5Segment;
	}
	
	private void calculateAndAddErrorCount(Object[] txnErrorArray, Set<HipaaError> txnErrors, boolean segmentErrors, HipaaSegment ak5Segment) 
	{
		//AK5 can report errors from 502-506 (5 errors), so we add only up to 5 errors in this segment
		//The following count variable tracks the number of errors. 
		int count = 2;
		if(segmentErrors)
		{
			// WMH-443 : adding I5 error code based on flag.
			String code = super.isImplGuideErr ? "I5" : "5";
			//If there are segment errors, they have to indicated by the error code '5' 
			ak5Segment.setDataElement(new HipaaDataElement("IK502", code));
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
			logger.logTrace(8015,"IK50"+count, errorCode);	
			ak5Segment.setDataElement(new HipaaDataElement("IK50"+count, errorCode));
			i++;
			count++;
		}
	}

	public HipaaSegment generateContextSegment(
			HIPAATransactionValidationInfo eachTxnvalidationInfo, String loopId, String segmentIdentifier) {
		HIPAATransactionWrapper transactionWrapper = eachTxnvalidationInfo.getTransactionWrapper();
		HipaaSegment ctxSegment = null;
		String msgType = transactionWrapper.getST_Segment().getTxnSetIDCode_ST01();
		String txnCode = transactionWrapper.getST_Segment().getTxnSetCtrlNum_ST02();
		HipaaMessageReader messageReader = transactionWrapper.getMessageReader();
		
		HipaaMessageDelimiters delimiters2 = messageReader.getDelimiters();
		char dataElementDelimiter = delimiters2.getDataElementDelimiter();
		String[] segments = messageReader.getSegments();
		String requiredValue = "";
		
		// Modified to add context segment only after business identifier.
		ContextName expectedSegmentDetails = getContextNameDetails(msgType);
		int contextLoopId = !HipaaStringUtils.isEmpty(expectedSegmentDetails.loopId)
				? Integer.parseInt(expectedSegmentDetails.loopId.substring(0, 4))
				: 0;
		int currentLoopId = !HipaaStringUtils.isEmpty(loopId) && HipaaStringUtils.isInteger(loopId.substring(0, 4))
				? Integer.parseInt(loopId.substring(0, 4))
				: 0;
		if (contextLoopId > currentLoopId) {
			return null;
		}
		
		// Populate buiseness identifier segment index list.
		ArrayList<Integer> indexList = buisenessIdentifierSegmentIndex.get(txnCode);
		if (indexList == null) {
			indexList = new ArrayList<Integer>();
			int index = 0;
			String segName = expectedSegmentDetails.segmentName + Character.toString(dataElementDelimiter);
			for (String segment : segments) {
				segment = segment.replaceAll("\\r\\n", "");
	    		if (segment.startsWith(segName)) {
	    			indexList.add(index);    			
	    		}
	    		index++;
	    	}
			buisenessIdentifierSegmentIndex.put(txnCode, indexList);
		}
		if (!HipaaStringUtils.isEmpty(segmentIdentifier)) {
			int index = indexList.size() == 1 ? indexList.get(0)
					: HIPAAUtils.findClosetMinVal(indexList, segmentIdentifier);
			if (index > 0 && index < segments.length) {
				String segment = segments[index];
				String[] segList = segment.split("\\" + Character.toString(dataElementDelimiter));
				requiredValue = expectedSegmentDetails.dataElementIndex < segList.length ? segList[expectedSegmentDetails.dataElementIndex] : "";
			}
		}
		if (!HipaaStringUtils.isEmpty(requiredValue)) {
			ctxSegment = new HipaaSegment("CTX", delimiters);
			LinkedHashMap<String, String> componentList_CTX01 = new LinkedHashMap<String, String>();
			componentList_CTX01.put("CTX01_01", expectedSegmentDetails.dataElementName);
			componentList_CTX01.put("CTX01_02", requiredValue);
			ctxSegment.setDataElement(new HipaaDataElement("CTX01", componentList_CTX01));
		}
		return ctxSegment;
	}
	


	/* 
	 * Generate element context segment if error generated is due to situational requirement.
	 * 
	 * @see com.softwareag.estd.hipaa.acks.HipaaAckProcessor#generateElementContextSegment(com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo, java.lang.String, com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo, com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo, com.softwareag.estd.hipaa.validation.error.HipaaError)
	 */
	@Override
	public HipaaSegment generateElementContextSegment(HIPAASegmentValidationInfo hipaaSegmentValidationInfo,
			String loopId, HIPAADataElementValidationInfo hipaaDataElementValidationInfo,
			HIPAAComponentValidationInfo hipaaComponentValidationInfo, HipaaError error, String currentSegmentName) {
		HipaaSegment ctxSegment = null;
		if (error != null && !HipaaFunctionalAckErrorCodes.checkIfCTXSegmentRequired(error.getErrorCode())) {
			return ctxSegment;
		}
		ctxSegment = new HipaaSegment("CTX", delimiters);
		ctxSegment.setDataElement(new HipaaDataElement("CTX01", "SITUATIONAL TRIGGER"));
		if (!HipaaStringUtils.isEmpty(currentSegmentName))
			ctxSegment.setDataElement(new HipaaDataElement("CTX02", currentSegmentName));
		if (hipaaSegmentValidationInfo != null && !HipaaStringUtils.isEmpty(hipaaSegmentValidationInfo.getIdentifier()))
			ctxSegment.setDataElement(new HipaaDataElement("CTX03", hipaaSegmentValidationInfo.getIdentifier()));
		if (!HipaaStringUtils.isEmpty(loopId))
			ctxSegment.setDataElement(new HipaaDataElement("CTX04", loopId.length() > 3 ? loopId.substring(0, 4) : loopId));
		
		LinkedHashMap<String,String> componentList_CTX05 = new LinkedHashMap<String,String>();
		boolean isComposite = false;
		String syntax = error.getSyntax();
		if (!HipaaStringUtils.isEmpty(syntax)) {
			// Handling for syntax formats S0909 and EF0204
			String[] fieldsPos = HipaaStringUtils.isInteger("" + syntax.charAt(1)) ? syntax.substring(1).split("_")
					: syntax.substring(2).split("_");
			//S0204
			if (fieldsPos != null && fieldsPos.length == 1)
				componentList_CTX05.put("CTX05_01",""+Integer.parseInt(fieldsPos[0].substring(0,2)));
			// S01_101_2 will be splitted to [01, 101, 2]
			if (fieldsPos != null && fieldsPos.length == 3) {
				componentList_CTX05.put("CTX05_01",""+Integer.parseInt(fieldsPos[0].substring(0,2)));
				componentList_CTX05.put("CTX05_02", ""+Integer.parseInt(fieldsPos[1].substring(0,1))) ;
			//This is for composite element like syntax N02_102_202_7 where 02_1, 02_2 and 02_7 elements
			} if(fieldsPos != null && fieldsPos.length == 4) {
				isComposite = true;
				componentList_CTX05.put("CTX05_01",""+Integer.parseInt(fieldsPos[0]));
				componentList_CTX05.put("CTX05_02", ""+Integer.parseInt(fieldsPos[2].substring(0, 1))) ;
			}
		}
//TODO To fill AK401-03
		//componentList_CTX05.put("CTX05_03", "REPEATINGFIELDPOSITION");
		if (componentList_CTX05.size() != 0)
			ctxSegment.setDataElement(new HipaaDataElement("CTX05", componentList_CTX05));
		
		HIPAASTDInfo hipaaSTDInfo = getSTDInfo(error, error.getSituationalTriggerElement());
		String dataElementRefNumber = hipaaSTDInfo != null ? hipaaSTDInfo.getNumber() : "";
		
		if (!HipaaStringUtils.isEmpty(dataElementRefNumber) && !isComposite)
			ctxSegment.setDataElement(new HipaaDataElement("CTX06", dataElementRefNumber));
		
		return ctxSegment;
	}

	private ContextName getContextNameDetails (String msgType) {
		return contextNameDetails.get(msgType);
	}
	
	private HIPAASTDInfo getSTDInfo(HipaaError error, String lookupKey) {
		
		HIPAASTDInfo hipaaSTDInfo = null;
		HIPAAXSDValidationInfo errorInfo = error.getXsdInfo();
		lookupKey = HipaaStringUtils.isEmpty(lookupKey) ? error.getXsdLookupKey() : lookupKey;
		TPATransactionInfo tpaInfo = error.getTPAInfo();
		if (tpaInfo != null) {
			String schemaPath = tpaInfo.getSchemaPath();
			HashMap<String, HIPAAXSDValidationInfo> validationInfoMap = HIPAAXSDCacheManager
					.getXsdValidationInfoMap().get(schemaPath);
			HIPAAXSDValidationInfo xsdInfo  = validationInfoMap.get(lookupKey);			
			if (xsdInfo == null) {
				String segName = HIPAAUtils.stripLoopInSegmentName(error.getSegmentName());
				if (segName != null) {
					String[] arr = segName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
					String child = arr != null && arr.length > 0 ? arr[arr.length - 1] : arr[0];
					xsdInfo = validationInfoMap.get(segName) != null
							? validationInfoMap.get(segName)
							: validationInfoMap.get(child);
				}
			}	
			hipaaSTDInfo = xsdInfo != null ? xsdInfo.getStdInfo() : hipaaSTDInfo;
		}

		if(errorInfo != null && errorInfo.getStdInfo() !=null && hipaaSTDInfo == null)
		{
			logger.logTrace(8016, errorInfo.getElementName(), IK402);
			hipaaSTDInfo = errorInfo.getStdInfo();		
		}
		return hipaaSTDInfo;
	}

}

class ContextName {
	public String segmentName;
	public String dataElementName;
	public int dataElementIndex;
	public String loopId;
	
	public ContextName(String segmentName, String dataElementName, int dataElementIndex) {
		this.segmentName = segmentName;
		this.dataElementName = dataElementName;
		this.dataElementIndex = dataElementIndex;
	}
	
	public ContextName(String segmentName, String dataElementName, int dataElementIndex, String loopId) {
		this.segmentName = segmentName;
		this.dataElementName = dataElementName;
		this.dataElementIndex = dataElementIndex;
		this.loopId = loopId;
	}
}