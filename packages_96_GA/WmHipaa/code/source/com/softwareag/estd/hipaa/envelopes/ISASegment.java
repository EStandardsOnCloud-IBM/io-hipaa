/**
 * Class representing the ISA segment in Hipaa data
 * @author rago
 */

package com.softwareag.estd.hipaa.envelopes;


import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;


//		ISA Segment
//		ISA01 Authorization Information Qualifier
//		ISA02 Authorization Information
//		ISA03 Security Information Qualifier
//		ISA04 Security Information
//		ISA05 Interchange ID Qualifier
//		ISA06 Interchange Sender ID
//		ISA07 Interchange ID Qualifier
//		ISA08 Interchange Receiver ID
//		ISA09 Interchange Date
//		ISA10 Interchange Time
//		ISA11 Interchange Control Standards ID
//		ISA12 Interchange Control Version Number
//		ISA13 Interchange Control Number
//		ISA14 Acknowledgement Requested
//		ISA15 Test Indicator
//		ISA16 Subelement Separator

public class ISASegment extends HipaaSegment {
	

	private Map<String, HIPAAXSDValidationInfo> validationInfoMap = new HashMap<String,HIPAAXSDValidationInfo>();



	public ISASegment(String segmentData, String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentData, segmentName, delimiters);
	}
	
	public HIPAAXSDValidationInfo getValidationInfo(String position)
	{
		return validationInfoMap.get(position);
	}
	
	public ISASegment(String segmentName,HipaaMessageDelimiters delimiters) {
		super(segmentName,delimiters);
	}
	
	@envelopKeys(key = "ISA01")
	private String authInfoQualifierISA01;
	
	@envelopKeys(key = "ISA02")
	private String authInfoISA02;
	
	@envelopKeys(key = "ISA03")
	private String securityInfoQualifierISA03;
	
	@envelopKeys(key = "ISA04")
	private String securityInfoISA04;
	
	@envelopKeys(key = "ISA05")
	private String iDQualifierISA05;
	
	@envelopKeys(key = "ISA06")
	private String senderIDISA06;
	
	@envelopKeys(key = "ISA07")
	private String iDQualifierISA07;
	
	@envelopKeys(key = "ISA08")
	private String receiverIDISA08;
	
	@envelopKeys(key = "ISA09")
	private String dateISA09;
	
	@envelopKeys(key = "ISA10")
	private String timeISA10;
	
	@envelopKeys(key = "ISA11")
	private String controlStandardsIDISA11;
	
	@envelopKeys(key = "ISA12")
	private String controlVersionNumberISA12;
	
	@envelopKeys(key = "ISA13")
	private String controlNumberISA13;
	
	@envelopKeys(key = "ISA14")
	private String AckRequestedISA14;
	
	@envelopKeys(key = "ISA15")
	private String testIndicatorISA15;
	
	@envelopKeys(key = "ISA16")
	private String componentSeperatorISA16;
	
	private HipaaDataElement dataElement;
	public String getAuthInfoQualifierISA01() {
		return authInfoQualifierISA01;
	}
	public void setAuthInfoQualifierISA01(String authInfoQualifierISA01) {
		this.authInfoQualifierISA01 = authInfoQualifierISA01;
		dataElement = new HipaaDataElement("ISA01",authInfoQualifierISA01);
		setDataElement(dataElement);
		validationInfoMap.put("01",HIPAAUtils.getXsdValidationInfo("ID", "I01", "2", "2"));
		
	}
	public String getAuthInfoISA02() {
		return authInfoISA02;
	}
	public void setAuthInfoISA02(String authInfoISA02) {
		if(authInfoISA02 == null || "".equals(authInfoISA02)) {
			authInfoISA02 = "          "; //Create an  empty string of 10 characters
		}
		dataElement = new HipaaDataElement("ISA02",authInfoISA02);
		setDataElement(dataElement);
		this.authInfoISA02 = authInfoISA02;
		validationInfoMap.put("02",HIPAAUtils.getXsdValidationInfo("AN", "I02", "10", "10"));
	}
	public String getSecurityInfoQualifierISA03() {
		return securityInfoQualifierISA03;
	}
	public void setSecurityInfoQualifierISA03(String securityInfoQualifierISA03) {
		dataElement = new HipaaDataElement("ISA03",securityInfoQualifierISA03);
		setDataElement(dataElement);
		this.securityInfoQualifierISA03 = securityInfoQualifierISA03;
		validationInfoMap.put("03",HIPAAUtils.getXsdValidationInfo("ID", "I03", "2", "2"));
	}
	public String getSecurityInfoISA04() {
		return securityInfoISA04;
	}
	public void setSecurityInfoISA04(String securityInfoISA04) {
		if(securityInfoISA04 == null || "".equals(securityInfoISA04)){
			securityInfoISA04 = "          "; //Create an  empty string of 10 characters
		}
		dataElement = new HipaaDataElement("ISA04",securityInfoISA04);
		setDataElement(dataElement);
		this.securityInfoISA04 = securityInfoISA04;
		validationInfoMap.put("04",HIPAAUtils.getXsdValidationInfo("AN", "I04", "10", "10"));
	}
	public String getIDQualifierISA05() {
		return iDQualifierISA05;
	}
	public void setIDQualifierISA05(String iDQualifierISA05) {
		dataElement = new HipaaDataElement("ISA05",iDQualifierISA05);
		setDataElement(dataElement);
		this.iDQualifierISA05 = iDQualifierISA05;
		validationInfoMap.put("05",HIPAAUtils.getXsdValidationInfo("ID", "I05", "2", "2"));
	}
	public String getSenderIDISA06() {
		return senderIDISA06;
	}
	public void setSenderIDISA06(String senderIDISA06) {
		dataElement = new HipaaDataElement("ISA06",senderIDISA06);
		setDataElement(dataElement);
		this.senderIDISA06 = senderIDISA06;
		validationInfoMap.put("06",HIPAAUtils.getXsdValidationInfo("AN", "I06", "15", "15"));
	}
	public String getIDQualifierISA07() {
		return iDQualifierISA07;
	}
	public void setIDQualifierISA07(String iDQualifierISA07) {
		dataElement = new HipaaDataElement("ISA07",iDQualifierISA07);
		setDataElement(dataElement);
		this.iDQualifierISA07 = iDQualifierISA07;
		validationInfoMap.put("07",HIPAAUtils.getXsdValidationInfo("ID", "I07", "2", "2"));
	}
	public String getReceiverIDISA08() {
		return receiverIDISA08;
	}
	public void setReceiverIDISA08(String receiverIDISA08) {
		dataElement = new HipaaDataElement("ISA08",receiverIDISA08);
		setDataElement(dataElement);
		this.receiverIDISA08 = receiverIDISA08;
		validationInfoMap.put("08",HIPAAUtils.getXsdValidationInfo("AN", "I08", "15", "15"));
	}
	public String getDateISA09() {
		return dateISA09;
	}
	public void setDateISA09(String dateISA09) {
		dataElement = new HipaaDataElement("ISA09",dateISA09);
		setDataElement(dataElement);
		this.dateISA09 = dateISA09;
		validationInfoMap.put("09",HIPAAUtils.getXsdValidationInfo("DT", "I09", "6", "6"));
	}
	public String getTimeISA10() {
		return timeISA10;
	}
	public void setTimeISA10(String timeISA10) {
		dataElement = new HipaaDataElement("ISA10",timeISA10);
		setDataElement(dataElement);
		this.timeISA10 = timeISA10;
		validationInfoMap.put("10",HIPAAUtils.getXsdValidationInfo("TM", "I10", "4", "4"));
	}
	public String getControlStandardsIDISA11() {
		return controlStandardsIDISA11;
	}
	public void setControlStandardsIDISA11(String controlStandardsIDISA11) {
		dataElement = new HipaaDataElement("ISA11",controlStandardsIDISA11);
		setDataElement(dataElement);
		this.controlStandardsIDISA11 = controlStandardsIDISA11;
		validationInfoMap.put("11",HIPAAUtils.getXsdValidationInfo(null, "I65", "1", "1"));
	}
	public String getControlVersionNumberISA12() {
		return controlVersionNumberISA12;
	}
	public void setControlVersionNumberISA12(String controlVersionNumberISA12) {
		dataElement = new HipaaDataElement("ISA12",controlVersionNumberISA12);
		setDataElement(dataElement);
		this.controlVersionNumberISA12 = controlVersionNumberISA12;
		validationInfoMap.put("12",HIPAAUtils.getXsdValidationInfo("ID","I11", "5", "5"));
	}
	public String getControlNumberISA13() {
		return controlNumberISA13;
	}
	public void setControlNumberISA13(String controlNumberISA13) {
		dataElement = new HipaaDataElement("ISA13",controlNumberISA13);
		setDataElement(dataElement);
		this.controlNumberISA13 = controlNumberISA13;
		validationInfoMap.put("13",HIPAAUtils.getXsdValidationInfo("N0","I12", "9", "9"));
	}
	public String getAckRequestedISA14() {
		return AckRequestedISA14;
	}
	public void setAckRequestedISA14(String ackRequestedISA14) {
		dataElement = new HipaaDataElement("ISA14",ackRequestedISA14);
		setDataElement(dataElement);
		AckRequestedISA14 = ackRequestedISA14;
		validationInfoMap.put("14",HIPAAUtils.getXsdValidationInfo("ID","I13", "1", "1"));
	}
	public String getTestIndicatorISA15() {
		return testIndicatorISA15;
	}
	public void setTestIndicatorISA15(String testIndicatorISA15) {
		dataElement = new HipaaDataElement("ISA15",testIndicatorISA15);
		setDataElement(dataElement);
		this.testIndicatorISA15 = testIndicatorISA15;
		validationInfoMap.put("15",HIPAAUtils.getXsdValidationInfo("ID","I14", "1", "1"));
	}
	public String getComponentSeperatorISA16() {
		return componentSeperatorISA16;
	}
	public void setComponentSeperatorISA16(String componentSeperatorISA16) {
		dataElement = new HipaaDataElement("ISA16",componentSeperatorISA16);
		setDataElement(dataElement);
		this.componentSeperatorISA16 = componentSeperatorISA16;
		validationInfoMap.put("16",HIPAAUtils.getXsdValidationInfo("ID","I14", "1", "1"));
	}
}
