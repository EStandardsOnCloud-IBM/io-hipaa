/**
 * Class representing the SE segment in Hipaa data
 * @author rago
 */
package com.softwareag.estd.hipaa.envelopes;

import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaSegment;

public class SE_Segment extends HipaaSegment{

	public SE_Segment(String segmentData, String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentData, segmentName, delimiters);
	}
	
	public SE_Segment(String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentName, delimiters);
	}
	
	private String noOfSegments_SE01;
	private String txnSetCtrlNum_SE02;
	private HipaaDataElement dataElement;
		
	public String getNoOfSegments_SE01()
	{
		return this.noOfSegments_SE01;
	}
	
	public SE_Segment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void setnoOfSegments_SE01(String noOfSegments_SE01)
	{
		this.noOfSegments_SE01= noOfSegments_SE01;
		dataElement = new HipaaDataElement("SE01",noOfSegments_SE01);
		setDataElement(dataElement);
	}
	
	public String getTxnSetCtrlNum_SE02()
	{
		return this.txnSetCtrlNum_SE02;
	}
	
	public void setTxnSetCtrlNum_SE02(String txnSetCtrlNum_SE02)
	{
		this.txnSetCtrlNum_SE02= txnSetCtrlNum_SE02;
		dataElement = new HipaaDataElement("SE02",txnSetCtrlNum_SE02);
		setDataElement(dataElement);
	}
	
}
