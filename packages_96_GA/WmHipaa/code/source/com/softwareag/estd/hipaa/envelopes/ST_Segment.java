/**
 * Class representing the ST segment in Hipaa data
 * @author rago
 */
package com.softwareag.estd.hipaa.envelopes;

import com.softwareag.estd.hipaa.parser.HipaaDataElement;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaSegment;

public class ST_Segment extends HipaaSegment{

	public ST_Segment() {
		super();
	}

	public ST_Segment(String segmentData, String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentData, segmentName, delimiters);
	}
	
	public ST_Segment(String segmentName, HipaaMessageDelimiters delimiters) {
		super(segmentName, delimiters);
	}
	
	private String txnSetIDCode_ST01;
	private String txnSetCtrlNum_ST02;
	private String implConvRef_ST03;
	private HipaaDataElement dataElement;
		
	public String getTxnSetIDCode_ST01()
	{
		return this.txnSetIDCode_ST01;
	}
	
	public void setTxnSetIDCode_ST01(String txnSetIDCode_ST01)
	{
		dataElement = new HipaaDataElement("ST01",txnSetIDCode_ST01);
		setDataElement(dataElement);
		this.txnSetIDCode_ST01= txnSetIDCode_ST01;
	}
	
	public String getTxnSetCtrlNum_ST02()
	{
		return this.txnSetCtrlNum_ST02;
	}
	
	public void setTxnSetCtrlNum_ST02(String txnSetCtrlNum_ST02)
	{
		dataElement = new HipaaDataElement("ST02",txnSetCtrlNum_ST02);
		setDataElement(dataElement);
		this.txnSetCtrlNum_ST02= txnSetCtrlNum_ST02;
	}
	
	public String getImplConvetionReference_ST03()
	{
		return this.implConvRef_ST03;
	}
	
	public void setGetImplConvetionReference_ST03(String implConvRef_ST03)
	{
		dataElement = new HipaaDataElement("ST03",implConvRef_ST03);
		setDataElement(dataElement);
		this.implConvRef_ST03= implConvRef_ST03;
	}
}
