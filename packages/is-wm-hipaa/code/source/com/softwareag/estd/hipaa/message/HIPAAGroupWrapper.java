package com.softwareag.estd.hipaa.message;

import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.envelopes.GE_Segment;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;

public class HIPAAGroupWrapper extends IHIPAAWrapper{

	private String ge_Segment;
	private String gs_Segment;
	private HIPAAEnvelopeWrapper envelopeWrapper;
	private HipaaMessageDelimiters delimiters;
	
	public HIPAAGroupWrapper() {
		
	}
	
	
	private List<HIPAATransactionWrapper> hipaaTransactionWrappers = new LinkedList<HIPAATransactionWrapper>();
	
	public HIPAAGroupWrapper(String GEData, HipaaMessageDelimiters delimiters, HIPAAEnvelopeWrapper wrapper) {
		this.delimiters = delimiters;
		char segmentDelimiter = delimiters.getSegmentDelimiter();
		char dataElementDelimiter = delimiters.getDataElementDelimiter();
		this.envelopeWrapper = wrapper;
		StringBuilder dataBuffer = new StringBuilder();
		String[] groupSegments = GEData.split(Pattern.quote(String.valueOf(segmentDelimiter)));
		for (int j = 0; j < groupSegments.length; j++) {
			if(groupSegments[j].trim().startsWith("GS"+delimiters.getDataElementDelimiter())) {
				String geData = groupSegments[j];
				gs_Segment = geData;		
			} else 	if(groupSegments[j].trim().startsWith("GE"+delimiters.getDataElementDelimiter())) {
				String gsData = groupSegments[j];
				ge_Segment = gsData;	
			} else {
				if(groupSegments[j].trim().length()>0) {
					dataBuffer.append(groupSegments[j]);
					dataBuffer.append(segmentDelimiter);
				}
			}
			
		}
		
		List<String> elements = getElementsUsingDelimeter(dataBuffer.toString(), "ST"+dataElementDelimiter,delimiters);
		for (String element: elements) {
			HIPAATransactionWrapper hipaaTransactionWrapper = new HIPAATransactionWrapper(element, delimiters,this);
			hipaaTransactionWrappers.add(hipaaTransactionWrapper);
		}
		
	}
	
	
	public HIPAAEnvelopeWrapper getEnvelopeWrapper() {
		return envelopeWrapper;
	}

	public GE_Segment getGe_Segment() {
		if(ge_Segment != null) {
			return HIPAAMessageUtils.getGE_Segment(ge_Segment, delimiters);
		}
		return null;
	}

	public GS_Segment getGs_Segment() {
		return HIPAAMessageUtils.getGS_Segment(gs_Segment, delimiters);
	}
	public List<HIPAATransactionWrapper> getHipaaTransactionWrappers() {
		return hipaaTransactionWrappers;
	}
	
}
