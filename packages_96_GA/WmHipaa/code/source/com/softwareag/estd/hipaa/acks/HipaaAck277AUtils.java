package com.softwareag.estd.hipaa.acks;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class HipaaAck277AUtils implements HIPAAConstants
{
	public static ConcurrentHashMap<String, String> codeSource508codeValues = new ConcurrentHashMap<String, String>();
	static
	{
				codeSource508codeValues.put(HIPAAConstants.ENTITY_CODE, "153");
				codeSource508codeValues.put(INVALID_INFO, VALUE_21);
				codeSource508codeValues.put(ENTITY_CLAIM_INDICATOR, "480");
				codeSource508codeValues.put(INVALID_CLAIM, "481");
				codeSource508codeValues.put(ENTITY_LAST_NAME, "504");
				codeSource508codeValues.put(ENTITY_ACK, VALUE_19);
				codeSource508codeValues.put(SERVICE_DATE, "187");
				codeSource508codeValues.put(SUBMITTED_CHARGES, "178");
	}				
		 
		 
	/**
	 * returns segment name from error by adding null check 
	 * @param error
	 * @return
	 */
	public static String getSegmentNameFromError(HipaaError error)
	{
		return error.getSegmentName() != null ? error.getSegmentName():"";
	}
	
	/**
	 *  finds 508 code source for 2000B loop based on validation error
	 * @param error
	 * @return
	 */
	public static String generate2000BSTC(HipaaError error)
	{
		if(getErrorSegmentFromError(error).startsWith(HIPAA_SEGMENT_NM1_40))
			return VALUE_A3+codeSource508codeValues.get(ENTITY_CODE)+":40";
		else if(getErrorSegmentFromError(error).startsWith(HIPAA_SEGMENT_NM1_41))
			return VALUE_A3+codeSource508codeValues.get(ENTITY_CODE)+":41";
		return null;
	}
	
	/**
	 * method to return segment data from Hipaa Error
	 * @return
	 */
	public static String getErrorSegmentFromError(HipaaError error){
		String errorSegment = error.getHipaaData();
		if(errorSegment != null)
		{
			return errorSegment;
		}
		else
		{
			return error.getFieldDetails() !=null ? error.getFieldDetails() : "";
		}
	}
	
	/**
	 * function to generate STC segment for Hipaa required errors for 2000D
	 * @param error
	 * @return returns error code for rejection
	 */
	public static String generateSTCForHipaaRequired(HipaaError error)
	{
		String rejectedReason = null;
		if(HipaaAck277AUtils.getErrorSegmentFromError(error).startsWith(HIPAA_SEGMENT_DTP_472)){
			rejectedReason = VALUE_A3+codeSource508codeValues.get(SERVICE_DATE);
		}
		else if( HipaaAck277AUtils.getErrorSegmentFromError(error).startsWith(HIPAA_SEGMENT_NM1_QC) && HipaaAck277AUtils.getSegmentNameFromError(error).contains(ERROR_LOOP_837_2010CA)){
			rejectedReason = VALUE_A3+codeSource508codeValues.get(ENTITY_LAST_NAME)+":03" ;
		}
		else if(error.getErrorMsg().contains("CLM02")){
			rejectedReason = VALUE_A3+codeSource508codeValues.get(SUBMITTED_CHARGES);
		}
		else{
			rejectedReason = VALUE_A3+codeSource508codeValues.get(INVALID_INFO);
		}
		
		return rejectedReason;
	}
	
	/**
	 * function to generate STC segment for subscriber or invalid enum errors
	 * @param error
	 * @return error code for rejection
	 */
	public static String generateSTCSegmentForSubscriber(HipaaError error)
	{
		String rejectedReason = null; 
		if(HipaaAck277AUtils.getErrorSegmentFromError(error).startsWith(HIPAA_SEGMENT_SBR)){
			rejectedReason =  VALUE_A3+codeSource508codeValues.get(ENTITY_CLAIM_INDICATOR)+":HK";
		}
		else if( HipaaAck277AUtils.getErrorSegmentFromError(error).startsWith(HIPAA_SEGMENT_NM1_IL) && HipaaAck277AUtils.getSegmentNameFromError(error).contains(HIPAA_FIELD_NM108)){
			rejectedReason = VALUE_A3+codeSource508codeValues.get(ENTITY_CODE)+":HK";
		}
		else{
			rejectedReason = VALUE_A3+codeSource508codeValues.get(INVALID_CLAIM);
		}
		
		return rejectedReason;
	}
	
	/**
	 * to generate transaction id generating random number
	 * @return
	 */
	public static String getRandomNumber()
	{
		String uuid = UUID.randomUUID().toString().replaceAll(SEG_SEPERATOR, EMPTY_STRING);
		return uuid.toUpperCase();
		
	}
	
	/**
	 * preparing dtpElems treeset for generating DTP segment since service date should be in order
	 * @param dtp03RangeSegment
	 * @param dtpElems
	 */
	public static void prepareDTP472Segment(String dtp03RangeSegment,TreeSet<Date> dtpElems, SimpleDateFormat dateFormat)
	{
		try
		{
			String dtp03Range = dtp03RangeSegment.split(DATA_SEG_DELIMITER)[3];
			dateFormat.setLenient(false);
			if(dtp03Range.contains(SEG_SEPERATOR))
			{
				String []range = dtp03Range.split(SEG_SEPERATOR);
				dtpElems.add(dateFormat.parse(range[0]));
				dtpElems.add(dateFormat.parse(range[1]));
			}
			else{
				dtpElems.add(dateFormat.parse(dtp03Range));
			}
		}catch(Exception e){
			LoggerFactory.getGeneralLogger().logError(1000,e.getMessage());// exception while parsing DTP*472 range
		}
	}
}
