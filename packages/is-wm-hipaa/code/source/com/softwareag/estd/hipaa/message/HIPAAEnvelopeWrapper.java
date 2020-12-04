package com.softwareag.estd.hipaa.message;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;

public class HIPAAEnvelopeWrapper extends IHIPAAWrapper{

	private String isaSegment;
	private String ieaSegment;
	private List<HIPAAGroupWrapper> groupWrappers = new LinkedList<HIPAAGroupWrapper>();
	private ISASegment hipaaISASegment;
	private HIPAAMessageWrapper messageWrapper;
	HipaaMessageDelimiters delimiters;
	
	// WMH-304:
	private boolean isSTControlNumberIncremental;  // Variable to define whether ST segment control number is incremental or not, by default its non incremental.
	private String uniquenessLevel = HIPAAConstants.ST_CONTROL_NUMBER_UNIQUE_LEVEL;  // Variable refers if ST segment control number will be unique across interchange or group, by default its non incremental.
	private List<String> controlNumbersListInterchange = new LinkedList<String>(); // This list maintain ST segment control numbers which should be unique at interchange level.
	private List<String> controlNumbersListGroup = new LinkedList<String>(); // This list maintain ST segment control numbers which should be unique at group level.
	
	public HIPAAEnvelopeWrapper() {
		
	}
	
	public HIPAAEnvelopeWrapper(String ISAData , HIPAAMessageWrapper wrapper) {
		this.messageWrapper = wrapper;
		this.delimiters = wrapper.getDelimiters();
		char segmentDelimiter = delimiters.getSegmentDelimiter();
		char dataElementDelimiter = delimiters.getDataElementDelimiter();
		String[] isaSegments = ISAData.split(Pattern.quote(String.valueOf(segmentDelimiter)));

		StringBuilder dataBuffer = new StringBuilder();
		isaSegment = ISAData.substring(0,105);
		for (int j = 0; j < isaSegments.length; j++) {			
			if(isaSegments[j].trim().startsWith("IEA"+delimiters.getDataElementDelimiter())) {
				String ieaData = isaSegments[j];
				ieaSegment = ieaData;
			} else {
				if(isaSegments[j].trim().length()>0) {
					dataBuffer.append(isaSegments[j]);
					dataBuffer.append(segmentDelimiter);
				}
			}
		}

		List<String> elements = getElementsUsingDelimeter(dataBuffer.toString(), "GS"+dataElementDelimiter, delimiters);
		for (String element: elements) {
			HIPAAGroupWrapper hipaaGroupWrapper = new HIPAAGroupWrapper(element, delimiters,this);
			groupWrappers.add(hipaaGroupWrapper);
		}
	}

	public HIPAAMessageWrapper getMessageWrapper() {
		return messageWrapper;
	}

	public ISASegment getIsaSegment() {
		if (hipaaISASegment == null) {
			hipaaISASegment = HIPAAMessageUtils.getISASegment(isaSegment,
					delimiters);
		}
		return hipaaISASegment;
	}

	public IEASegment getIeaSegment() {
		return HIPAAMessageUtils.getIEASegment(ieaSegment, delimiters);
	}

	public List<HIPAAGroupWrapper> getGroupWrappers() {
		return groupWrappers;
	}

	public List<String> getControlNumbersListInterchange() {
		return controlNumbersListInterchange;
	}

	public List<String> getControlNumbersListGroup() {
		return controlNumbersListGroup;
	}

	public boolean isSTControlNumberIncremental() {
		return isSTControlNumberIncremental;
	}

	public void setSTControlNumberIncremental(boolean isSTControlNumberIncremental) {
		this.isSTControlNumberIncremental = isSTControlNumberIncremental;
	}

	public String getUniquenessLevel() {
		return uniquenessLevel;
	}

	public void setUniquenessLevel(String uniquenessLevel) {
		this.uniquenessLevel = uniquenessLevel;
	}

	public static void main(String[] args) {
		String generatedmsg ="ISA*00*Authorizat*00*Security I*ZZ*Interchange Sen*ZZ*Interchange Rec*061015*1037*^*00501*000031033*0*T*:~\n"
				+ "GS*HR*Sample Sen*Sample Rec*20061015*1037*123456*X*005010X212~\n"
				+ "ST*276*0001*005010X212~\nBHT*0010653645654656*13*ABC276XXX*2005091*1425~\nHL*1**20*1~\nNM1*PR*2*ABC INSURANCE*****PI*12345~\nHL*2*1*21*1~\n"
				+ "NM1*41*2*XYZ SERVICE*****46*X67E~\nHL*3*2*19*1~\nNM1*1P*2*HOME HOSPITAL*****XX*1666666668~\nHL*4*3*22*0~\nDMG*D8*19301210*M~\nNM1*IL*1*SMITH*FRED****MI*123456789A~\n"
				+ "TRN*1*ABCXYZ1~\nREF*BLT*112~\nREF*EJ*SM123456~\nAMT*T3*8513.88~\nDTP*472*RD8*20050831-20050906~\nHL*5*3*22*0~\nDMG*D8*19301115*F~\nNM1*IL*1*JONES*MARY****MI*234567890A~\n"
				+ "TRN*1*ABCXYZ2~\nREF*BLT*111~\nREF*EJ*JO234567~\nAMT*T3*7599~\nDTP*472*RD8*20050731-20050809~\nHL*6*2*19*1~\nNM1*1P*2*HOME HOSPITAL PHYSICIANS*****XX*1666666668~\nHL*7*6*22*1~\n"
				+ "NM1*IL*1*MANN*JOHN****MI*345678901~\nHL*8*7*23~\nDMG*D8*19951101*M~\nNM1*QC*1*MANN*JOSEPH~\nTRN*1*ABCXYZ3~\nREF*EJ*MA345678~\nSVC*HC:99203::::::*150**1234***1~\nDTP*472*D8*20050501~\n"
				+ "HL*9**20*1~\nNM1*PR*2*ABC INSURANCE*****PI*12345~\nHL*10*1*21*1~\nNM1*41*2*XYZ SERVICE*****46*X67E~\nHL*11*2*19*1~\nNM1*1P*2*HOME HOSPITAL*****XX*1666666668~\nHL*12*3*22*0~\n"
				+ "DMG*D8*19301210*M~\nNM1*IL*1*SMITH*FRED****MI*123456789A~\nTRN*1*ABCXYZ1~\nREF*BLT*112~\nREF*EJ*SM123456~\nAMT*T3*8513.88~\nDTP*472*RD8*20050831-20050906~\nHL*13*3*22*0~\n"
				+ "DMG*D8*19301115*F~\nNM1*IL*1*JONES*MARY****MI*234567890A~\nTRN*1*ABCXYZ2~\nREF*BLT*111~\nREF*EJ*JO234567~\nAMT*T3*7599~\nDTP*472*RD8*20050731-20050809~\nHL*14*2*19*1~\n"
				+ "NM1*1P*2*HOME HOSPITAL PHYSICIANS*****XX*1666666668~\nHL*15*6*22*1~\nNM1*IL*1*MANN*JOHN****MI*345678901~\nHL*16*7*23~\nDMG*D8*19951101*M~\nNM1*QC*1*MANN*JOSEPH~\n"
				+ "TRN*1*ABCXYZ3~\nREF*EJ*MA345678~\nSVC*HC:99203::::::*150**1234***1~\nDTP*472*D8*20050502~\nSE*36*0001~\nGE*1*123456~\nIEA*1*000031033~\n";
		//HipaaMessageDelimiters delimiters = HipaaMessageDelimiters.getDelimiters(generatedmsg);
		new HIPAAEnvelopeWrapper(generatedmsg,null);
		//System.out.println("done");
	}
}
