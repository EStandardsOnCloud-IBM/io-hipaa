/**
 * Class representing the GE segment in Hipaa data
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

public class GE_Segment extends HipaaSegment{

	private Map<String, HIPAAXSDValidationInfo> validationInfoMap = new HashMap<String,HIPAAXSDValidationInfo>();
	
	public GE_Segment() {
		super();
	}
	
	public GE_Segment(String segmentData, String segmentName,HipaaMessageDelimiters delimiters) {
		super(segmentData, segmentName, delimiters);
	}
	
	public GE_Segment(String segmentName,HipaaMessageDelimiters delimiters)
	{
		super(segmentName, delimiters);
	}
	
	private String noOfTxns_GE01;
	private String grpCtrlNum_GE02;
	private HipaaDataElement dataElement;
	
	public HIPAAXSDValidationInfo getValidationInfo(String position)
	{
		return validationInfoMap.get(position);
	}
	
	public String getNoOfTxns_GE01()
	{
		return this.noOfTxns_GE01;
	}
	
	public void setNoOfTxns_GE01(String noOfTxns_GE01)
	{
		dataElement = new HipaaDataElement("GE01",noOfTxns_GE01);
		setDataElement(dataElement);
		this.noOfTxns_GE01= noOfTxns_GE01;
		validationInfoMap.put("01",HIPAAUtils.getXsdValidationInfo("N0","97", "1", "6"));
	}
	
	
	public String getGrpCtrlNum_GE02()
	{
		return this.grpCtrlNum_GE02;
	}
	
	public void setGrpCtrlNum_GE02(String grpCtrlNum_GE02)
	{
		dataElement = new HipaaDataElement("GE02",grpCtrlNum_GE02);
		setDataElement(dataElement);
		this.grpCtrlNum_GE02= grpCtrlNum_GE02;
		validationInfoMap.put("02",HIPAAUtils.getXsdValidationInfo("N0","28", "1", "9"));
	}
	
	
	
}
