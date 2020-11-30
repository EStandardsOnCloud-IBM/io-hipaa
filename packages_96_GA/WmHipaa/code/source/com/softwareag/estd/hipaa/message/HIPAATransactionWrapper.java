package com.softwareag.estd.hipaa.message;

import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.envelopes.SE_Segment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaMessageReader;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAHLSegmentValidator;
import com.wm.data.IData;

public class HIPAATransactionWrapper extends IHIPAAWrapper{
	
	private String st_segment;
	private String se_Segment;
	private HipaaMessageReader messageReader;
	private HIPAAGroupWrapper groupWrapper;
	private HipaaMessageDelimiters delimiters;
	private HIPAAHLSegmentValidator hipaaHLSegmentValidator = null;
	private IData transactionIData;

	public HIPAATransactionWrapper(){
		
	}
	
	public HIPAAGroupWrapper getGroupWrapper() {
		return groupWrapper;
	}

	public HIPAATransactionWrapper(String transactionData, HipaaMessageDelimiters delimiters,HIPAAGroupWrapper group) {
		this.delimiters = delimiters;
		char segmentDelimiter = delimiters.getSegmentDelimiter();
		String[] transactionSegments = transactionData.split(Pattern.quote(String.valueOf(segmentDelimiter)));
		for (int i = 0; i < transactionSegments.length; i++) {
			if(transactionSegments[i].trim().startsWith("ST"+delimiters.getDataElementDelimiter())) {
				String stSegmentData = transactionSegments[i];
				st_segment = stSegmentData;
			}
			
			if(transactionSegments[i].trim().startsWith("SE"+delimiters.getDataElementDelimiter())) {
				String seData = transactionSegments[i];
				se_Segment = seData.trim();		
			}
		}
		messageReader = HipaaMessageReader.getHipaaMessageReader(transactionData.trim(),delimiters);
		messageReader.setDelimiters(delimiters);
		this.groupWrapper = group;
	}
	
	public ST_Segment getST_Segment() {
		if(st_segment != null) {
			return HIPAAMessageUtils.getST_Segment(st_segment.trim(), delimiters);
		}
		return null;
	}
	public SE_Segment getSe_Segment() {
		if(se_Segment != null) {
			return HIPAAMessageUtils.getSE_Segment(se_Segment, delimiters);
		}
		return null;
	}
	public HipaaMessageReader getMessageReader() {
		return messageReader;
	}
	
	public HipaaMessageReader resetAndGetMessageReader() {
		//Reset the messageReader
		messageReader.reset();
		return messageReader;
	}
	
	public void setMessageReader(HipaaMessageReader messageReader) {
		this.messageReader = messageReader;
	}

	public HIPAAHLSegmentValidator getHipaaHLSegmentValidator() {
		if (hipaaHLSegmentValidator == null) {
			hipaaHLSegmentValidator = new HIPAAHLSegmentValidator();
		}
		return hipaaHLSegmentValidator;
	}

	public IData getTransactionIData() {
		return transactionIData;
	}

	public void setTransactionIData(IData transactionIData) {
		this.transactionIData = transactionIData;
	}

	@Override
	protected void finalize() throws Throwable {
		this.transactionIData = null;
		super.finalize();
	}
}
