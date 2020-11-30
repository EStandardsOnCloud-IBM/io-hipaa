/**
 * This class helps to generate TA1 segment
 * @author rago
 */
package com.softwareag.estd.hipaa.acks;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessage;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class HipaaTA1 extends HipaaAckProcessor{
	
	private String intACkCode = "R";
	Set<String> idQualifiers =  HIPAAUtils.getIDQualifiers().keySet();
	BaseLogger logger =LoggerFactory.getValidationLogger();
	private String errorCode = "000";
	//Validate all the ISA fields based on the position
	static Map<String, String> ISAFieldPositionValueMap = new HashMap<String, String>();
	
	
	/**
	 * Returns the collection of hipaa errors identified in the ISA segment
	 * Though TA1 requires only the first encountered error as the error code, the remaining errors are required for the XML Report
	 * @return
	 */
	//No need of this function since same function definition has been given in HIPAAValidationInfo
	/*public Set<HipaaError> getErrors()
	{
		return hipaaErrors;
	}*/
	
	public HipaaTA1(HIPAAInterchangeValidationInfo info,String errorCode) {
		super(info);	
		this.errorCode = errorCode;
		interchangeValidationInfo = info;
		logger.logDebug(8003);
		if("000".equals(this.errorCode)){
			intACkCode = "A";
		}
		isaSegment = info.getEnvelopeWrapper().getIsaSegment();
		ISAFieldPositionValueMap.put("01", isaSegment.getAuthInfoQualifierISA01());
		ISAFieldPositionValueMap.put("02", isaSegment.getAuthInfoISA02());
		ISAFieldPositionValueMap.put("03", isaSegment.getSecurityInfoQualifierISA03());
		ISAFieldPositionValueMap.put("04", isaSegment.getSecurityInfoISA04());
		ISAFieldPositionValueMap.put("05", isaSegment.getIDQualifierISA05());
		ISAFieldPositionValueMap.put("06", isaSegment.getSenderIDISA06());
		ISAFieldPositionValueMap.put("07", isaSegment.getIDQualifierISA07());
		ISAFieldPositionValueMap.put("08", isaSegment.getReceiverIDISA08());
		ISAFieldPositionValueMap.put("09", isaSegment.getDateISA09());
		ISAFieldPositionValueMap.put("10", isaSegment.getTimeISA10());
		ISAFieldPositionValueMap.put("11", isaSegment.getControlStandardsIDISA11());
		ISAFieldPositionValueMap.put("12", isaSegment.getControlVersionNumberISA12());
		ISAFieldPositionValueMap.put("13", isaSegment.getControlNumberISA13());
		ISAFieldPositionValueMap.put("14", isaSegment.getAckRequestedISA14());
		ISAFieldPositionValueMap.put("15", isaSegment.getTestIndicatorISA15());
		ISAFieldPositionValueMap.put("16", isaSegment.getComponentSeperatorISA16());
	}
	
	public String getIntACkCode() {
		return intACkCode;
	}
	/**
	 * Returns the envelope with TA1 segment
	 * @return
	 */
	public String getTA1Message() {
		
		logger.logInfo(8005);
		//First Validate all the fields in the ISA segment
		HipaaSegment ta1Segment = new HipaaSegment("TA1", delimiters);
		HipaaDataElement dataElement = new HipaaDataElement("TA101",isaSegment.getControlNumberISA13());
		ta1Segment.setDataElement(dataElement);
		dataElement = new HipaaDataElement("TA102",isaSegment.getDateISA09());
		ta1Segment.setDataElement(dataElement);
		dataElement = new HipaaDataElement("TA103",isaSegment.getTimeISA10());
		ta1Segment.setDataElement(dataElement);
		dataElement = new HipaaDataElement("TA104",intACkCode);
		ta1Segment.setDataElement(dataElement);
		dataElement = new HipaaDataElement("TA105",errorCode);
		ta1Segment.setDataElement(dataElement);
		
		/***Create a new ISA segment for TA1 message **/
		ISASegment ta1IsaSegment =getISASegmentForAck(isaSegment);
		/***New ISA segment is created for TA1 message **/
		
		/** Create a new IEA segment for TA1 message **/
		IEASegment ta1IeaSegment = new IEASegment("IEA", delimiters);
		//No groups,so 0
		ta1IeaSegment.setIEA01("0");
		ta1IeaSegment.setIEA02ControlNumber(isaSegment.getControlNumberISA13());
		/** IEA segment is created **/
		
		HipaaMessage message = new HipaaMessage();
		message.append(ta1IsaSegment);
		message.append(ta1Segment);
		message.append(ta1IeaSegment);
		
		return message.getHipaaMsg();
	}



	@Override
	public HipaaSegment generateSegmentError(
			HIPAASegmentValidationInfo segmentvalidationInfo, String errorCode,
			String loopId, String segmentName) {
		// TODO Auto-generated method stub
		return null;
	}



	@Override
	public HipaaSegment generateDataElementError(
			HIPAADataElementValidationInfo dataElementValidationInfo,
			HipaaError error) {
		// TODO Auto-generated method stub
		return null;
	}



	@Override
	public HipaaSegment generateDataElementErrorWithComponents(
			HIPAADataElementValidationInfo dataElementValidationInfo,
			HIPAAComponentValidationInfo componentValidationInfo,
			HipaaError error) {
		// TODO Auto-generated method stub
		return null;
	}



	@Override
	public HipaaSegment generateTransactionSetTrailer(
			Set<HipaaError> txnErrors, boolean segmentErrors, HIPAATransactionValidationInfo eachTxnvalidationInfo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public HipaaSegment generateContextSegment(
			HIPAATransactionValidationInfo txnValidationInfo, String loopId, String identifier) {
		// TODO Auto-generated method stub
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
