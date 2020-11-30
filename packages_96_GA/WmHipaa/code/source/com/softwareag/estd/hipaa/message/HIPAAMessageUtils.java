package com.softwareag.estd.hipaa.message;

import com.softwareag.estd.hipaa.envelopes.GE_Segment;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.envelopes.SE_Segment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;

public class HIPAAMessageUtils {
	
	private HIPAAMessageUtils() {
		super();
	}

	public static ISASegment getISASegment(String segmentData, HipaaMessageDelimiters delimiters)
	{
		if(segmentData == null)
		{
			throw new HipaaException("The ISA segment is not initialized properly.");
		}
		ISASegment isaSegment =  new ISASegment(segmentData,"ISA",delimiters);
		String[] isaFields =  isaSegment.getFields(delimiters.getDataElementDelimiter()); 
//		if(isaFields.length!=17)
//		{
//			HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_X12_MAX_LENGTH, "ISA segment does not contain all the required fields", null, segmentData, isaSegment.getSegmentName(), position, validationInfo, interchangeValidationInfo)
//			throw new HipaaException("ISA segment does not contain all the required fields");
//		}
		for(int i=1 ; i<isaFields.length;i++){
			switch(i){
				case 1:
					isaSegment.setAuthInfoQualifierISA01(isaFields[i]);
					break;
				case 2:
					isaSegment.setAuthInfoISA02(isaFields[i]);
					break;
				case 3:
					isaSegment.setSecurityInfoQualifierISA03(isaFields[i]);
					break;
				case 4:
					isaSegment.setSecurityInfoISA04(isaFields[i]);
					break;
				case 5:
					isaSegment.setIDQualifierISA05(isaFields[i]);
					break;
				case 6:
					isaSegment.setSenderIDISA06(isaFields[i]);
					break;
				case 7:
					isaSegment.setIDQualifierISA07(isaFields[i]);
					break;
				case 8:
					isaSegment.setReceiverIDISA08(isaFields[i]);
					break;
				case 9:
					isaSegment.setDateISA09(isaFields[i]);
					break;
				case 10:
					isaSegment.setTimeISA10(isaFields[i]);
					break;
				case 11:
					isaSegment.setControlStandardsIDISA11(isaFields[i]);
					break;
				case 12:
					isaSegment.setControlVersionNumberISA12(isaFields[i]);
					break;
				case 13:
					isaSegment.setControlNumberISA13(isaFields[i]);
					break;
				case 14:
					isaSegment.setAckRequestedISA14(isaFields[i]);
					break;
				case 15:
					isaSegment.setTestIndicatorISA15(isaFields[i]);
					break;
				case 16:
					isaSegment.setComponentSeperatorISA16(isaFields[i]);
					break;
			}
		}
		return isaSegment;
	}
	
	/**
	 * Get the ISA Segment
	 * @return
	 */
	public static GS_Segment getGS_Segment(String segmentData, HipaaMessageDelimiters delimiters)
	{
		GS_Segment gsSegment =  new GS_Segment(segmentData,"GS",delimiters);
		String[] gsSegmentFields = gsSegment.getFields(delimiters.getDataElementDelimiter());
//		if(gsSegmentFields.length!=9)
//		{
//			throw new HipaaException("GS segment does not contain all the required fields");
//		}
		for(int i = 1 ;i<gsSegmentFields.length;i++){
			switch(i){
				case 1:
					gsSegment.setFunctionalID_GS01(gsSegmentFields[i]);
					break;
				case 2:
					gsSegment.setSenderID_GS02(gsSegmentFields[i]);
					break;
				case 3:
					gsSegment.setReceiverID_GS03(gsSegmentFields[i]);
					break;
				case 4:
					gsSegment.setDate_GS04(gsSegmentFields[i]);
					break;
				case 5:
					gsSegment.setTime_GS05(gsSegmentFields[i]);
					break;
				case 6:
					gsSegment.setGrpCtrlNum_GS06(gsSegmentFields[i]);
					break;
				case 7:
					gsSegment.setRespAgencyCode_GS07(gsSegmentFields[i]);
					break;
				case 8:
					gsSegment.setVersion_GS08(gsSegmentFields[i]);
					break;
			}
		}
		return gsSegment;
		
	}
	
	/**
	 * Get the GE Segment
	 * @return
	 */
	public static GE_Segment getGE_Segment(String segmentData, HipaaMessageDelimiters delimiters)
	{
		GE_Segment geSegment = new GE_Segment(segmentData, "GE", delimiters);
		String[] geSegmentFields = geSegment.getFields(delimiters.getDataElementDelimiter());
		for(int i = 1 ;i<geSegmentFields.length;i++){
			switch(i){
				case 1:
					geSegment.setNoOfTxns_GE01(geSegmentFields[i]);
					break;
				case 2:
					geSegment.setGrpCtrlNum_GE02(geSegmentFields[i]);
					break;
			}
		}
		if(geSegmentFields.length!=3)
		{
			throw new HipaaException("GE segment does not contain all the required fields");
		}	
		return geSegment;
		
	}
	
	/**
	 * Get the GE Segment
	 * @return
	 */
	public static  ST_Segment getST_Segment(String segmentData, HipaaMessageDelimiters delimiters)
	{
		
		ST_Segment stSegment = new ST_Segment(segmentData, "ST", delimiters);
		String[] stSegmentFields = stSegment.getFields(delimiters.getDataElementDelimiter());
		for (int i = 1; i < stSegmentFields.length; i++) {
			switch (i) {
				case 1:
					stSegment.setTxnSetIDCode_ST01(stSegmentFields[i]);
					break;
				case 2:
					stSegment.setTxnSetCtrlNum_ST02(stSegmentFields[i]);
					break;
				case 3:
					stSegment.setGetImplConvetionReference_ST03(stSegmentFields[i]);
					break;
			}
		}
		return stSegment;
		
	}
	
	/**
	 * Get the GE Segment
	 * @return
	 */
	public static SE_Segment getSE_Segment(String segmentData, HipaaMessageDelimiters delimiters)
	{
		SE_Segment seSegment = new SE_Segment(segmentData, "SE", delimiters);
		String[] seSegmentFields = seSegment.getFields(delimiters.getDataElementDelimiter());
		for (int i = 1; i < seSegmentFields.length; i++) {
			switch (i) {
				case 1:
					seSegment.setnoOfSegments_SE01(seSegmentFields[i]);
					break;
				case 2:
					seSegment.setTxnSetCtrlNum_SE02(seSegmentFields[i]);
					break;
			}
		}
		return seSegment;
		
	}
	
	/**
	 * Get the ISA Segment
	 * @return
	 */
	public static IEASegment getIEASegment(String segmentData, HipaaMessageDelimiters delimiters)
	{
		if(segmentData == null || segmentData.isEmpty())
		{
			return null;
		}
		IEASegment ieaSegment = new IEASegment(segmentData, "IEA", delimiters);
		String[] ieaSegmentFields = ieaSegment.getFields(delimiters.getDataElementDelimiter());
		if(ieaSegmentFields.length!=3)
		{
			throw new HipaaException("IEA segment does not contain all the required fields");
		}
		ieaSegment.setIEA01(ieaSegmentFields[1]);
		ieaSegment.setIEA02ControlNumber(ieaSegmentFields[2]);
		
		return ieaSegment;
		
	}
	

}
