package com.softwareag.estd.hipaa.acks;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.SE_Segment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessage;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
/**
 * 
 * @author VIHE
 * Date 04-02-2016
 * class to create 277A response validation messages for 837 transactions if specified in TPA
 */
public class HipaaAck277A extends HipaaAckProcessor implements HIPAAConstants{
	
	BaseLogger logger =LoggerFactory.getValidationLogger();
	private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
	private SimpleDateFormat timeFormat = new SimpleDateFormat("HHMM");
	private HipaaMessage envelopeMessage = new HipaaMessage();
	private int noOfSegment;//st segment number
	private Integer hlCounter = 0;
	private Integer stSegmentNumber = 0;
	private boolean isPatientIsSubcriber = true;
	private boolean errorsFound = false;
	
	public HipaaAck277A(HIPAAInterchangeValidationInfo interchangeValidationInfo, HIPAAGroupValidationInfo grpValidationInfo) 
	{
		super(interchangeValidationInfo, grpValidationInfo);
		timeFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
		logger.logInfo(8050, HIPAA_277A_RESPONSE);
	}
	/**
	 * comparator for sorting service date which is needed to generate 277A response
	 */
	private static final Comparator<Date> dateComparator = new Comparator<Date>() {
	    @Override
	    public int compare(Date d1, Date d2) {
	        return d1.compareTo(d2);
	    }
	};
/**
 * Returns the generated 277A messages for each group
 * @return
 */
	public String generate277AMessage()
	{
		
		try{
			GS_Segment gsSegment = grpValidationInfo.getGroupWrapper().getGs_Segment();
			logger.logDebug(8051,HIPAA_SEGMENT_ISA);
			envelopeMessage.append(getISASegmentForAck(isaSegment));
			
			logger.logDebug(8051,HIPAA_SEGMENT_GS);
			envelopeMessage.append(getGS_SegmentFor277Ack(gsSegment));
			
			generate277AmessageForAllSTsegment();
			
			logger.logDebug(8051,HIPAA_SEGMENT_GE);
			envelopeMessage.append(getGeSegmentForAck());

			logger.logDebug(8051,HIPAA_SEGMENT_IEA);
			IEASegment faIeaSegment = new IEASegment(HIPAA_SEGMENT_IEA, delimiters);
			faIeaSegment.setIEA01(STR_VALUE_ONE);
			faIeaSegment.setIEA02ControlNumber(IEA_CONTROL_NUMBER);
			envelopeMessage.append(faIeaSegment);

		}catch(Exception e){
			LoggerFactory.getGeneralLogger().logError(2007,"HipaaAck277A.generate277AMessage() "+e.getMessage());
			envelopeMessage = new HipaaMessage();// if any exception occurs means any required field to construct 277A response is missing then set response to empty as in XEngine
		}
		return envelopeMessage.toString();
	}
	
	/**
	 * method that handles repetition of ST Segment in Group
	 */
	private void generate277AmessageForAllSTsegment(){
		
		for(int i=0;i<grpValidationInfo.getGroupWrapper().getHipaaTransactionWrappers().size();i++)
		{
			String []transactionSegments = grpValidationInfo.getGroupWrapper().getHipaaTransactionWrappers().get(i).getMessageReader().getSegments();
			
			HipaaAck277AModel hipaaAck277AModel = generateListOfMapSegments(transactionSegments); // preparing list of map for extracting all information from request needed for generating 277A response 
			++stSegmentNumber;
			noOfSegment = 2;//adding st and Se as initial segment hence value is 2 and incrementing on addition of every segment
			
			generateHeader277(); // to generate 277A response header 
	
			generateLoop2000AInfoSrcDetails(hipaaAck277AModel.getNm1_40());
			
			boolean stopResp = generate2000BInfoRecDetails(hipaaAck277AModel);
			
			if(stopResp==false){ //no need to include 2000C and 2000D if STC segment in 2000B has claim rejected
				generate2000CBillProviderDetails(hipaaAck277AModel.getListOf2000CSegmentLoop());// generating all segment list of map here only which is used in generate2000DPatientDetails()
				generate2000DPatientDetails(hipaaAck277AModel.getListOf2000DSegmentLoop());
			}
			logger.logDebug(8051,HIPAA_SEGMENT_SE);
			SE_Segment seSegmentForAck = new SE_Segment(HIPAA_SEGMENT_SE,delimiters);
			seSegmentForAck.setnoOfSegments_SE01(String.valueOf(noOfSegment));
			seSegmentForAck.setTxnSetCtrlNum_SE02(VALUE_00+stSegmentNumber);
			envelopeMessage.append(seSegmentForAck);
		}
	}
	
	/**
	 * generates 277A header
	 */
	private void generateHeader277()
	{
		logger.logDebug(8051,"Header");
		logger.logDebug(8051,HIPAA_SEGMENT_ST);
		
		ST_Segment stSegmentForAck = new ST_Segment(HIPAA_SEGMENT_ST,delimiters);
		stSegmentForAck.setTxnSetIDCode_ST01(TRANSACTION_VALUE_277);
		stSegmentForAck.setTxnSetCtrlNum_ST02(VALUE_00+stSegmentNumber);
		stSegmentForAck.setGetImplConvetionReference_ST03(HIPAA_STC_03);
		envelopeMessage.append(stSegmentForAck);

		HipaaSegment bhtSegment = generateSegment(HIPAA_SEGMENT_BHT, VALUE_0085, VALUE_08, HipaaAck277AUtils.getRandomNumber(), dateFormat.format(new Date()), timeFormat.format(new Date()), VALUE_TH);
		envelopeMessage.append(bhtSegment);
	}
	
	/**
	 * generate Information source detail 2000A Loop for 277A response
	 */
	private void generateLoop2000AInfoSrcDetails(String hipaaFieldnm140)
	{
		
		logger.logDebug(8051,"Information source detail 2000A Loop");
		String hierarachId = (++hlCounter).toString();
		HipaaSegment hlSegment = generateSegment(HIPAA_SEGMENT_HL, hierarachId, EMPTY_STRING, VALUE_20, STR_VALUE_ONE);
		envelopeMessage.append(hlSegment);

		HipaaSegment nm1Sender = generateSegment(HIPAA_SEGMENT_NM1, hipaaFieldnm140.substring(6).replace(HIPAA_VALUE_40, HIPAA_VALUE_PR).split(DATA_SEG_DELIMITER));
		envelopeMessage.append(nm1Sender);

		HipaaSegment trnSegment = generateSegment(HIPAA_SEGMENT_TRN, STR_VALUE_ONE, HipaaAck277AUtils.getRandomNumber());
		envelopeMessage.append(trnSegment);

		HipaaSegment dtp1Segment = generateSegment(HIPAA_SEGMENT_DTP, HIPAA_VALUE_050, HIPAA_SEGMENT_D8, dateFormat.format(new Date()));
		envelopeMessage.append(dtp1Segment);

		HipaaSegment dtp2Segment = generateSegment(HIPAA_SEGMENT_DTP, HIPAA_VALUE_009, HIPAA_SEGMENT_D8, dateFormat.format(new Date()));
		envelopeMessage.append(dtp2Segment);
	}	
	
	/**
	 * generate information receiver detail 2000B loop
	 */
	private boolean generate2000BInfoRecDetails(HipaaAck277AModel hipaaAck277AModel)
	{
		logger.logDebug(8051,"receiver detail 2000B Loop");
		
		String hierarachId = Integer.valueOf(hlCounter+1).toString();
		String parentId = (hlCounter++).toString(); // that is hierarachId of previous HL segment
		
		HipaaSegment hl2Segment = generateSegment(HIPAA_SEGMENT_HL, hierarachId, parentId, VALUE_21, STR_VALUE_ONE);
		envelopeMessage.append(hl2Segment);
		
		HipaaSegment nm1receiverSeg = generateSegment(HIPAA_SEGMENT_NM1, hipaaAck277AModel.getNm1_41().substring(6).split(DATA_SEG_DELIMITER));
		envelopeMessage.append(nm1receiverSeg);

		HipaaSegment trn2Segment = generateSegment(HIPAA_SEGMENT_TRN,VALUE_2, hipaaAck277AModel.getHipaaFieldBht03());
		envelopeMessage.append(trn2Segment);
		String totalClaimStr =  hipaaAck277AModel.getTotalClaimStr();
		String noOfClaimSegment = hipaaAck277AModel.getNoOfClaimSegment();
		boolean stopResp = generateSTCsegmentFor2000B(totalClaimStr);
		
		generateQTYandAMTSegment(stopResp,noOfClaimSegment,totalClaimStr); //generate qty and AMT based on stopResp 
		
		return stopResp;
	}
	/**
	 * generates QTY and AMT based on stopResp
	 * @param stopResp
	 */
	private void generateQTYandAMTSegment(boolean stopResp,String noOfClaimSegment, String totalClaimStr)
	{
		//stopResp is true when claim is rejected at 2000B loop
		if(stopResp == true){	
			HipaaSegment qtySegment = generateSegment(HIPAA_SEGMENT_QTY,VALUE_AA,noOfClaimSegment.toString());
			envelopeMessage.append(qtySegment);
			HipaaSegment amtSegment = generateSegment(HIPAA_SEGMENT_AMT,VALUE_YY,totalClaimStr);
			envelopeMessage.append(amtSegment);
		}
		else{
			HipaaSegment qtySegment = generateSegment(HIPAA_SEGMENT_QTY,VALUE_90,noOfClaimSegment.toString());
			envelopeMessage.append(qtySegment);
			HipaaSegment amtSegment = generateSegment(HIPAA_SEGMENT_AMT,VALUE_YU,totalClaimStr);
			envelopeMessage.append(amtSegment);

		}	
			
	}
	/**
	 * generate billing provider of service datials 2000C loop
	 */
	private void generate2000CBillProviderDetails(ArrayList<String> listOf2000CSegmentLoop)
	{
		Integer hlParent = hlCounter; // parent id is same for all loop 
		for(String nm1Segment : listOf2000CSegmentLoop)
		{
			logger.logDebug(8051,"billing provider of service datials 2000C Loop");
			String hierarachId = Integer.valueOf(++hlCounter).toString();
			HipaaSegment hl2000CSegment = generateSegment(HIPAA_SEGMENT_HL, hierarachId, hlParent.toString(),VALUE_19,STR_VALUE_ONE);
			envelopeMessage.append(hl2000CSegment);
	
			HipaaSegment nm1Subscripber = generateSegment(HIPAA_SEGMENT_NM1,nm1Segment.substring(6).split(DATA_SEG_DELIMITER));
			envelopeMessage.append(nm1Subscripber);
		}
	}		
		
	
	/**
	 * generate patient detail 2000D loop
	 */
	private void generate2000DPatientDetails(ArrayList<HashMap<String,String>> listOf2000DSegmentLoop)
	{
		logger.logDebug(8051,"patient detail 2000D Loop");
		for (HashMap<String,String> segmentMap : listOf2000DSegmentLoop)
		{
			String dtpServiceDateRange = segmentMap.get(HIPAA_SEGMENT_DTP_472);
			String[] fields=segmentMap.get(HIPAA_SEGMENT_NM1_IL).trim().split(DATA_SEG_DELIMITER);
			String hierarachId = Integer.valueOf(hlCounter+1).toString();
			String parentId = (hlCounter++).toString(); // that is hierarachId of previous HL segment
			
			HipaaSegment hl2000DSegment = generateSegment(HIPAA_SEGMENT_HL,hierarachId, parentId, VALUE_19, STR_VALUE_ONE);
			envelopeMessage.append(hl2000DSegment);
			
			if(isPatientIsSubcriber==true){
				HipaaSegment nm1Patient = generateSegment(HIPAA_SEGMENT_NM1,segmentMap.get(HIPAA_SEGMENT_NM1_IL).replace(HIPAA_SEGMENT_NM1_IL, HIPAA_SEGMENT_NM1_QC).substring(6).split(DATA_SEG_DELIMITER));//need to add 08 and 09
				envelopeMessage.append(nm1Patient);
			}
			else
			{
				HipaaSegment nm1Patient = generateSegment(HIPAA_SEGMENT_NM1,segmentMap.get(HIPAA_SEGMENT_NM1_QC).substring(6).split(DATA_SEG_DELIMITER));//need to add 08 and 09
				nm1Patient.setDataElement(new HipaaDataElement(HIPAA_FIELD_NM108, fields.length>7 ? fields[8]:EMPTY_STRING));
				nm1Patient.setDataElement(new HipaaDataElement(HIPAA_CONSTANT_NM109, fields.length>8 ? fields[9]:EMPTY_STRING));
				envelopeMessage.append(nm1Patient);
			}
			String clmSegment= segmentMap.get(HIPAA_SEGMENT_CLM).trim();
			
			HipaaSegment trn3Segment = generateSegment(HIPAA_SEGMENT_TRN,VALUE_2,clmSegment.split(DATA_SEG_DELIMITER)[1]);
			envelopeMessage.append(trn3Segment);
		
			generateSTCsegmentFor2000D(clmSegment.split(DATA_SEG_DELIMITER)[2]);
			String refD9Segment = segmentMap.get(HIPAA_SEGMENT_REF_D9);
			if(refD9Segment!=null){
				HipaaSegment refd9Segment = generateSegment(HIPAA_SEGMENT_REF,refD9Segment.substring(6).split(DATA_SEG_DELIMITER));//need to add 08 and 09
				envelopeMessage.append(refd9Segment);
			}
			HipaaSegment dtpSegment = generateSegment(HIPAA_SEGMENT_DTP,VALUE_472,VALUE_RD8,dtpServiceDateRange);
			envelopeMessage.append(dtpSegment);
		}
	}
	
	/**
	 * preparing list of map for the use of 2000C and 2000D Loop handling, using transactions from request and added 
	 * all required info to model HipaaAck277AModel
	 */
	private HipaaAck277AModel generateListOfMapSegments(String []transactionSegments)
	{
		ArrayList<String> listOf2000CSegmentLoop = new ArrayList<String>();
		ArrayList<HashMap<String,String>> listOf2000DSegmentLoop = new ArrayList<HashMap<String,String>>();
		String nm1_41 = null;
		String nm1_40 = null;
		TreeSet<Date> dtpElems = new TreeSet<Date>(dateComparator);
		Integer noOfClaimSegment = 0;
		String totalClaimStr;
		int otherSubscriber = 0 ;
		String hipaaFieldBht03 = null;
		logger.logDebug(8051,"patient detail 2000D Loop");
		//local variables to store required data for single 2000D loop
		String nm1_IL = null, nm1_QC = null, clm = null, ref_d9 = null, dtp_Service_date_range = null;
		Integer totalClaim = 0 ;
		for (int i = 0; i < transactionSegments.length; i++)
		{	
			if(transactionSegments[i].trim().startsWith(BHTASTRIC)) {
				String[] fields = transactionSegments[i].split(DATA_SEG_DELIMITER);
				hipaaFieldBht03 = fields.length > 2 ?  fields[3] : EMPTY_STRING;
				continue; // skip all other test condition if this condition satisfies for efficiency
			}
			otherSubscriber = transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_OI) ? ++otherSubscriber : otherSubscriber;
			if(transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_NM1_85)){
				listOf2000CSegmentLoop.add(transactionSegments[i]);
				continue;
			}
			if(transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_CLM)) {
				++noOfClaimSegment;
				clm = transactionSegments[i];
				String claimStr = clm.split(DATA_SEG_DELIMITER)[2];
				claimStr = (claimStr != null  && !claimStr.equals(EMPTY_STRING)) ? claimStr : STR_VALUE_ZERO; 
				totalClaim += Integer.valueOf(claimStr);
				continue;
			}
			if(transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_NM1_IL)){
				if(otherSubscriber > 1) continue;
				otherSubscriber = otherSubscriber == 1 ? ++otherSubscriber:0;
				nm1_IL = transactionSegments[i];
				continue;
			}
			nm1_41 = transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_NM1_41) ? transactionSegments[i]:nm1_41;
			nm1_40 = transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_NM1_40) ? transactionSegments[i]:nm1_40;
			nm1_QC = transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_NM1_QC) ? transactionSegments[i]:nm1_QC;
			if(transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_NM1_QC) && dtpElems.size()>0){
				dtp_Service_date_range = dateFormat.format(dtpElems.first()) + SEG_SEPERATOR +dateFormat.format(dtpElems.last());
				listOf2000DSegmentLoop.add(addSegmentToMap(nm1_IL, nm1_QC, clm, ref_d9, dtp_Service_date_range));
				dtpElems = new TreeSet<Date>(dateComparator);
				continue;
			}
			ref_d9 = transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_REF_D9) ? transactionSegments[i]:ref_d9;
			
			if(transactionSegments[i].trim().startsWith(HIPAA_SEGMENT_DTP_472)){
				HipaaAck277AUtils.prepareDTP472Segment(transactionSegments[i].trim(), dtpElems, dateFormat);
			}
				
		}
		
		dtp_Service_date_range = dtpElems.size() > 0 ? dateFormat.format(dtpElems.first()) + SEG_SEPERATOR +dateFormat.format(dtpElems.last()):EMPTY_STRING;
		listOf2000DSegmentLoop.add(addSegmentToMap(nm1_IL, nm1_QC, clm, ref_d9, dtp_Service_date_range));
		totalClaimStr = totalClaim.toString();
		HipaaAck277AModel ack277aModel = new HipaaAck277AModel(listOf2000DSegmentLoop, listOf2000CSegmentLoop, totalClaimStr, nm1_40, nm1_41,
												noOfClaimSegment.toString(),hipaaFieldBht03);//constructing object to store all data
		return ack277aModel;
	}	
	
	/**
	 * initializing map and adding map to class level variable for generating 277A response
	 * @param nm1_IL
	 * @param nm1_QC
	 * @param clm
	 * @param ref_d9
	 * @param dtp_Service_date_range
	 */
	private HashMap<String,String> addSegmentToMap(String nm1_IL,String nm1_QC,String clm,String ref_d9,String dtp_Service_date_range)
	{
		HashMap<String,String> loopSegment = new HashMap<String, String>();
		isPatientIsSubcriber = (nm1_QC == null) ? true:false;
		loopSegment.put(HIPAA_SEGMENT_NM1_IL, nm1_IL);
		loopSegment.put(HIPAA_SEGMENT_NM1_QC, nm1_QC);
		loopSegment.put(HIPAA_SEGMENT_CLM, clm);
		loopSegment.put(HIPAA_SEGMENT_REF_D9, ref_d9);
		loopSegment.put(HIPAA_SEGMENT_DTP_472, dtp_Service_date_range);
		return loopSegment;
	}

	

	
/**
 * generic function to get segment for the response
 * @param segmentName name of segment
 * @param dataElements variable array of data elements for segment
 * @return
 */
	public HipaaSegment generateSegment(String segmentName, String ...dataElements)
	{
		HipaaSegment segment = new HipaaSegment(segmentName, delimiters);
		Integer elementPos = 0;
		for(String dataElement : dataElements)
		{
			// finding field position, for 1 to 9 position we need to append 0 with pos, for 10 and above we don't need to append for segment name
			String FieldPos = segmentName + (++elementPos < 10 ? ( STR_VALUE_ZERO + elementPos ) : elementPos);
			segment.setDataElement(new HipaaDataElement(FieldPos, dataElement));
		}
		++noOfSegment;
		return segment;
	}
	
	/**
	 * Returns the GS segment for Ack (from receiver to sender)
	 * @param gs_segment
	 * @return 277A GS segment response
	 */
	private GS_Segment getGS_SegmentFor277Ack(GS_Segment gs_segment)
	{
		GS_Segment gsSegmentForAck = new GS_Segment(HIPAA_SEGMENT_GS,delimiters);
		gsSegmentForAck.setFunctionalID_GS01(VALUE_HN);
		gsSegmentForAck.setSenderID_GS02(gs_segment.getReceiverID_GS03());
		gsSegmentForAck.setReceiverID_GS03(gs_segment.getSenderID_GS02());
		gsSegmentForAck.setDate_GS04(dateFormat.format(new Date()));
		gsSegmentForAck.setTime_GS05(timeFormat.format( new Date()));
		gsSegmentForAck.setGrpCtrlNum_GS06(STR_VALUE_ONE);
		gsSegmentForAck.setRespAgencyCode_GS07(gs_segment.getRespAgencyCode_GS07());
		gsSegmentForAck.setVersion_GS08(HIPAA_STC_03);
		
		return gsSegmentForAck;
	}

	/**
	 * generates STC segment for 2000D loop handle service line and subscriber level validations appropriate 508 code sources should be added in response based on validation error
	 * @param hipaaValueClm02
	 */
	private void generateSTCsegmentFor2000D(String hipaaValueClm02)
	{
		errorsFound = false;
		List<HIPAASegmentValidationInfo> hipaaSegmentValidationInfos = interchangeValidationInfo.getGroupInfoList().get(0).getTransactionInfoList().get(stSegmentNumber-1).getSegmentInfoList();
		
		for(HIPAASegmentValidationInfo segmentValidationInfo:hipaaSegmentValidationInfos)
		{

			
			List<HIPAADataElementValidationInfo> dataElementValidationInfos = segmentValidationInfo.getDataElementInfoList();
			Set<HipaaError> fieldErrors = dataElementValidationInfos.size() > 0 ? dataElementValidationInfos.get(0).getErrors(): new LinkedHashSet<HipaaError>();
			
			// WMH-318: Removing error duplications in report.
			Set<HipaaError> allErrors = new LinkedHashSet<HipaaError>();
			allErrors.addAll(segmentValidationInfo.getErrors());
			allErrors.addAll(fieldErrors);

			for(HipaaError error:allErrors)
			{
				String stc01 = null;
				switch (error.getErrorCode()) 
				{
					case ERROR_X12_ENUM:  	 				stc01 = HipaaAck277AUtils.generateSTCSegmentForSubscriber(error);
															break;
															
					case ERROR_HIPAA_REQUIRED:  			stc01 = HipaaAck277AUtils.generateSTCForHipaaRequired(error);
															break;
															
					case ERROR_HIPAA_INVALID_HL_SEGMENT: 	generateSTCSegmentForHLError(error,hipaaValueClm02);
															break;
															
					case ERROR_INVALID_HL_PARENT: 			generateSTCSegmentForHLError(error,hipaaValueClm02);
													 		break;
								
					case ERROR_HIPAA_MAX_LENGTH:			stc01=VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO);
															break;
															
					case ERROR_X12_MIN_LENGTH:				stc01=VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO);
															break;
					case ERROR_HIPAA_MAX_COUNT_EXCEEDED:	stc01=VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO);
															break;
					case ERROR_HIPAA_NOT_USED:				stc01=VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO);
															break;
					case ERROR_HIPAA_SITUATIONAL_REQUIRED:	stc01=VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO);
															break;
					case ERROR_HIPAA_UNIDENTIFIEDDATA:		stc01=VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO);
															break;
					case ERROR_HIPAA_PAIRED:				stc01=VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO);
															break;
					default:								stc01=null;
															break;
				}
				if(stc01!=null){
					generateAppropriateSTCsegment(hipaaValueClm02, stc01, CLAIM_837_REJECTED);
				}
			}
			
		}
		//no validation errors means accept claim
		if(errorsFound == false){
			generateAppropriateSTCsegment(hipaaValueClm02, VALUE_A1+HipaaAck277AUtils.codeSource508codeValues.get(ENTITY_ACK)+":PR", HIPAA_SEGMENT_WQ);
		}
	
	}
	
	/**
	 * function to generate STC segment for HL segment errors
	 * @param error
	 */
	private void generateSTCSegmentForHLError(HipaaError error,String hipaaValueClm02)
	{
		if(error.getErrorMsg().contains(VALUE_2000B) || HipaaAck277AUtils.getSegmentNameFromError(error).contains(VALUE_2000B)){
			generateAppropriateSTCsegment(hipaaValueClm02, VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO)+":85", CLAIM_837_REJECTED);
			generateAppropriateSTCsegment(hipaaValueClm02, VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO)+":HK", CLAIM_837_REJECTED);
			generateAppropriateSTCsegment(hipaaValueClm02, VALUE_A3+HipaaAck277AUtils.codeSource508codeValues.get(INVALID_INFO)+":03", CLAIM_837_REJECTED);
		}
	}
	
	
	
	/**
	 * generates STC segment for 2000D loop handle service line and subscriber level validations
	 * @param hipaaValueClm02
	 */
	private boolean generateSTCsegmentFor2000B(String hipaaValuehipaaValueClm02)
	{
		List<HIPAASegmentValidationInfo> hipaaSegmentValidationInfos = interchangeValidationInfo.getGroupInfoList().get(0).getTransactionInfoList().get(stSegmentNumber-1).getSegmentInfoList();
		boolean stopResp = false;
		for(HIPAASegmentValidationInfo segmentValidationInfo:hipaaSegmentValidationInfos)
		{

			List<HIPAADataElementValidationInfo> dataElementValidationInfos = segmentValidationInfo.getDataElementInfoList();
			Set<HipaaError> fieldErrors = dataElementValidationInfos.size() > 0 ? dataElementValidationInfos.get(0).getErrors(): new LinkedHashSet<HipaaError>();
			
			// WMH-318: Removing error duplications in report.
			Set<HipaaError> allErrors = new LinkedHashSet<HipaaError>();
			allErrors.addAll(segmentValidationInfo.getErrors());
			allErrors.addAll(fieldErrors);
			
			for(HipaaError error:allErrors)
			{
				String stc01 = null;
				switch (error.getErrorCode()) 
				{
					case ERROR_HIPAA_REQUIRED: 	stc01= HipaaAck277AUtils.generate2000BSTC(error);
												  	break;
												  	
					case ERROR_X12_ENUM: 			stc01= HipaaAck277AUtils.generate2000BSTC(error);
													break;
													
					default:						stc01=null;
											      	break;
				}
				if(stc01!=null){
					generateAppropriateSTCsegment(hipaaValuehipaaValueClm02, stc01, CLAIM_837_REJECTED);
					stopResp = true;
					break;
				}
			}
			
		}
		if(errorsFound== false){
			generateAppropriateSTCsegment(hipaaValuehipaaValueClm02, VALUE_A1+HipaaAck277AUtils.codeSource508codeValues.get(ENTITY_ACK)+":PR", HIPAA_SEGMENT_WQ);
		}
		
		return stopResp;
	}

	
	
	/**
	 * common function to generate STC segment and append to envelope
	 * @param hipaaValueClm02
	 * @param stc01
	 * @param stc03
	 */
	private void generateAppropriateSTCsegment(String hipaaValueClm02,String stc01,String stc03)
	{
		errorsFound = true;
		HipaaSegment stcSegment = generateSegment(HIPAA_SEGMENT_STC,stc01,dateFormat.format(new Date()),stc03,hipaaValueClm02);
		envelopeMessage.append(stcSegment);
	}
	@Override
	public HipaaSegment generateSegmentError(HIPAASegmentValidationInfo segmentvalidationInfo, String errorCode,String loopId, String segmentName) {
		return null;
	}
	@Override
	public HipaaSegment generateDataElementError(HIPAADataElementValidationInfo dataElementValidationInfo,HipaaError error) {
		return null;
	}
	@Override
	public HipaaSegment generateDataElementErrorWithComponents(HIPAADataElementValidationInfo dataElementValidationInfo,HIPAAComponentValidationInfo componentValidationInfo, HipaaError error) {
		return null;
	}
	@Override
	public HipaaSegment generateTransactionSetTrailer(Set<HipaaError> txnErrors, boolean segmentErrors , HIPAATransactionValidationInfo eachTxnvalidationInfo) {
		return null;
	}
	@Override
	public HipaaSegment generateContextSegment(HIPAATransactionValidationInfo txnValidationInfo, String loopId, String identifier) {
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
