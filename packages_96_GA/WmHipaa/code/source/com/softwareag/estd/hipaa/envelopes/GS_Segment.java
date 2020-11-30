/**
 * Class representing the GS segment in Hipaa data
 * @author rago
 */
package com.softwareag.estd.hipaa.envelopes;

import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;

public class GS_Segment extends HipaaSegment{

	public GS_Segment(String segmentData, String segmentName,HipaaMessageDelimiters delimiters) {
		super(segmentData, segmentName, delimiters);
	}
	
	public GS_Segment(String segmentName,HipaaMessageDelimiters delimiters) {
		super(segmentName, delimiters);
	}
	
	public GS_Segment() {
		super();
		// TODO Auto-generated constructor stub
	}

	private String functionalID_GS01;
	private String senderID_GS02;
	private String receiverID_GS03;
	private String date_GS04;
	private String time_GS05;
	private String grpCtrlNum_GS06;
	private String respAgencyCode_GS07;
	private String version_GS08;
	private HipaaDataElement dataElement;
	
	private Map<String, HIPAAXSDValidationInfo> validationInfoMap = new HashMap<String,HIPAAXSDValidationInfo>();
		
	public String getFunctionalID_GS01()
	{
		return this.functionalID_GS01;
	}
	
	public HIPAAXSDValidationInfo getValidationInfo(String position)
	{
		return validationInfoMap.get(position);
	}
	
	public void setFunctionalID_GS01(String functioanlID)
	{
		dataElement = new HipaaDataElement("GS01", functioanlID);
		setDataElement(dataElement);
		this.functionalID_GS01= functioanlID;
		validationInfoMap.put("01",HIPAAUtils.getXsdValidationInfo("ID","479", "2", "2"));
		
	}
	
	public String getSenderID_GS02()
	{
		return this.senderID_GS02;
	}
	
	public void setSenderID_GS02(String senderID_GS02)
	{
		dataElement = new HipaaDataElement("GS02", senderID_GS02);
		setDataElement(dataElement);
		this.senderID_GS02= senderID_GS02;
		validationInfoMap.put("02", HIPAAUtils.getXsdValidationInfo("AN","142", "2", "15"));
	}
	
	public String getReceiverID_GS03()
	{
		return this.receiverID_GS03;
	}
		
	public void setReceiverID_GS03(String receiverID_GS03)
	{
		dataElement = new HipaaDataElement("GS03", receiverID_GS03);
		setDataElement(dataElement);
		this.receiverID_GS03= receiverID_GS03;
		validationInfoMap.put("03",HIPAAUtils.getXsdValidationInfo("AN","124", "2", "15"));
	}

	
	public String getDate_GS04()
	{
		return this.date_GS04;
	}
	
	
	public void setDate_GS04(String date_GS04)
	{
		dataElement = new HipaaDataElement("GS04", date_GS04);
		setDataElement(dataElement);
		this.date_GS04= date_GS04;
		validationInfoMap.put("04",HIPAAUtils.getXsdValidationInfo("DT","373", "8", "8"));
	}
	
	
	public String getTime_GS05()
	{
		return this.time_GS05;
	}
	
	public void setTime_GS05(String time_GS05)
	{
		dataElement = new HipaaDataElement("GS05", time_GS05);
		setDataElement(dataElement);
		this.time_GS05= time_GS05;
		validationInfoMap.put("05",HIPAAUtils.getXsdValidationInfo("TM","337", "4", "8"));
	}
	
	public String getGrpCtrlNum_GS06()
	{
		return this.grpCtrlNum_GS06;
	}
	
	public void setGrpCtrlNum_GS06(String grpCtrlNum_GS06)
	{
		dataElement = new HipaaDataElement("GS06", grpCtrlNum_GS06);
		setDataElement(dataElement);
		this.grpCtrlNum_GS06= grpCtrlNum_GS06;
		validationInfoMap.put("06",HIPAAUtils.getXsdValidationInfo("N0","28", "1", "9"));
	}
	
	public String getRespAgencyCode_GS07()
	{
		return this.respAgencyCode_GS07;
	}
	
	public void setRespAgencyCode_GS07(String respAgencyCode_GS07)
	{
		dataElement = new HipaaDataElement("GS07", respAgencyCode_GS07);
		setDataElement(dataElement);
		this.respAgencyCode_GS07= respAgencyCode_GS07;
		validationInfoMap.put("07",HIPAAUtils.getXsdValidationInfo("ID","455", "1", "2"));
		
	}
	
	public String getVersion_GS08()
	{
		return this.version_GS08;
	}
	
	public void setVersion_GS08(String version_GS08)
	{
		dataElement = new HipaaDataElement("GS08", version_GS08);
		setDataElement(dataElement);
		this.version_GS08= version_GS08;
		validationInfoMap.put("08",HIPAAUtils.getXsdValidationInfo("AN","480", "1", "12"));
		
	}
}
