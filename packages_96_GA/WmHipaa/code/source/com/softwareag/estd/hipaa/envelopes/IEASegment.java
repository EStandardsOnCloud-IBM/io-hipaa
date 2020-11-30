/**
 * Class representing the IEA segment in Hipaa data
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


public class IEASegment extends HipaaSegment {
	
	public IEASegment(){
		
	}

	public IEASegment(String segmentData, String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentData, segmentName, delimiters);
	}
	
	public IEASegment(String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentName, delimiters);
	}
	
	private String iea01;
	private String iEA02ControlNumber;
	private HipaaDataElement dataElement;
	private Map<String, HIPAAXSDValidationInfo> validationInfoMap = new HashMap<String,HIPAAXSDValidationInfo>();
	
	public HIPAAXSDValidationInfo getValidationInfo(String position)
	{
		return validationInfoMap.get(position);
	}
	
	public String getIEA01() {
		return iea01;
	}
	public void setIEA01(String iEA01) {
		dataElement = new HipaaDataElement("IEA01",iEA01);
		setDataElement(dataElement);
		this.iea01 = iEA01;
		validationInfoMap.put("01",HIPAAUtils.getXsdValidationInfo("N0", "I16", "1", "5"));
	}
	public String getIEA02ControlNumber() {
		return iEA02ControlNumber;
	}
	public void setIEA02ControlNumber(String iEA02ControlNumber) {
		dataElement = new HipaaDataElement("IEA02",iEA02ControlNumber);
		setDataElement(dataElement);
		this.iEA02ControlNumber = iEA02ControlNumber;
		validationInfoMap.put("02",HIPAAUtils.getXsdValidationInfo("N0", "I12", "9", "9"));
	}
	
	
}
