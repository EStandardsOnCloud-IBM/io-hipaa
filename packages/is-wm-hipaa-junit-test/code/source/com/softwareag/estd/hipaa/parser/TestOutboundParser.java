package com.softwareag.estd.hipaa.parser;

import junit.framework.TestCase;

import org.junit.Test;

import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class TestOutboundParser extends TestCase {

	@Test
	public void testParseChildrenIDataCursor() {
		IData docsToCreate = IDataFactory.create();
		
		
		IData stSegment = IDataFactory.create();
		ValuesEmulator.put(stSegment, "ns:ST01__TransactionSetIdentifierCode", "837");
		ValuesEmulator.put(stSegment, "ns:ST02__TransactionSetControlNumber", "987654");
		ValuesEmulator.put(stSegment, "ns:ST03__ImplementationGuideVersionName", "005010X222A1");
		
		ValuesEmulator.put(docsToCreate, "ns:ST_TransactionSetHeader", stSegment);
		
		IData loop1000A = IDataFactory.create();
		
		IData nm1Segment = IDataFactory.create();
		ValuesEmulator.put(nm1Segment, "ns:NM101__EntityIdentifierCode", "41");
		ValuesEmulator.put(nm1Segment, "ns:NM102__EntityTypeQualifier", "2");
		ValuesEmulator.put(nm1Segment, "ns:NM103__SubmitterLastOrOrganizationName", "ABC SUBMITTER");
		ValuesEmulator.put(nm1Segment, "ns:NM108__IdentificationCodeQualifier", "46");
		ValuesEmulator.put(nm1Segment, "ns:NM109__SubmitterIdentifier", "999999999");
		
		IData perSegment1 = IDataFactory.create();
		ValuesEmulator.put(perSegment1, "ns:PER01__ContactFunctionCode", "IC");
		ValuesEmulator.put(perSegment1, "ns:PER02__SubmitterContactName", "JOHN SMITH");
		ValuesEmulator.put(perSegment1, "ns:PER03__CommunicationNumberQualifier", "TE");
		ValuesEmulator.put(perSegment1, "ns:PER04__CommunicationNumber", "5555551234");
		ValuesEmulator.put(perSegment1, "ns:PER05__CommunicationNumberQualifier", "EX");
		ValuesEmulator.put(perSegment1, "ns:PER06__CommunicationNumber", "123");
		
		IData[] perSegmentArray = {perSegment1};
		
		
		ValuesEmulator.put(loop1000A, "ns:NM1_SubmitterName_1000A", nm1Segment);
		ValuesEmulator.put(loop1000A, "ns:PER_SubmitterEDIContactInformation_1000A", perSegmentArray);
		
		ValuesEmulator.put(docsToCreate, "ns:Loop_1000A", loop1000A);
		
		
		
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*',':','^');
		OutboundParser parser = new OutboundParser(docsToCreate,delimiters);
		
		HipaaMessage msg = parser.parseIData();
		
		String expectedMEssage = "ST*837*987654*005010X222A1~"
				+ "NM1*41*2*ABC SUBMITTER*****46*999999999~"
				+ "PER*IC*JOHN SMITH*TE*5555551234*EX*123~";
		assertEquals(expectedMEssage,msg.getHipaaMsg());
		
		
	}

	
	@Test
	public void testParseChildrenIDataCursorWithEmptyComponents() {
		IData docsToCreate = IDataFactory.create();
		
		
		IData loop2300 = IDataFactory.create();
		
		IData clmSegment = IDataFactory.create();
		ValuesEmulator.put(clmSegment,"ns:CLM01__PatientControlNumber", "A37YH556");
		ValuesEmulator.put(clmSegment,"ns:CLM02__TotalClaimChargeAmount", "500");
		IData clm05Field = IDataFactory.create();
		ValuesEmulator.put(clm05Field,"ns:CLM05_01_PlaceOfServiceCode", "11");
		ValuesEmulator.put(clm05Field,"ns:CLM05_02_FacilityCodeQualifier", null);
		ValuesEmulator.put(clm05Field,"ns:CLM05_03_ClaimFrequencyCode", "1");
		
		
		ValuesEmulator.put(clmSegment, "ns:CLM05_HealthCareServiceLocationInformation_2300", clm05Field);
		
		ValuesEmulator.put(loop2300, "ns:CLM_ClaimInformation_2300", clmSegment);
		
		ValuesEmulator.put(docsToCreate, "ns:Loop_2300", loop2300);
		
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*',':','^');
		OutboundParser parser = new OutboundParser(docsToCreate,delimiters);
		
		HipaaMessage msg = parser.parseIData();
				
		String expectedMEssage = "CLM*A37YH556*500***11::1~";
		assertEquals("Message not matching",expectedMEssage,msg.getHipaaMsg());
		
		
	}
	
	@Test
	public void testParseChildrenIDataCursorWithNotUsedComponents() {
		IData docsToCreate = IDataFactory.create();
		IData svcSegment = IDataFactory.create();
		IData svc01Field = IDataFactory.create();
		ValuesEmulator.put(svc01Field,"ns:SVC01_01_ProductOrServiceIDQualifier", "11");
		ValuesEmulator.put(svc01Field,"ns:SVC01_02_ProcedureCode", null);
		ValuesEmulator.put(svc01Field,"ns:SVC01_03_ProcedureModifier", "1");
		ValuesEmulator.put(svc01Field,"ns:SVC01_07", "1");
		ValuesEmulator.put(svc01Field,"ns:SVC01_08", "1");
		ValuesEmulator.put(svcSegment, "ns:SVC01_CompositeMedicalProcedureIdentifier_2210D", svc01Field);
		ValuesEmulator.put(docsToCreate, "ns:SVC_ServiceLineInformation_2210D", svcSegment);
		
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*',':','^');
		OutboundParser parser = new OutboundParser(docsToCreate,delimiters);
		
		HipaaMessage msg = parser.parseIData();
				
		String expectedMEssage = "SVC*11::1::::1:1~";
		assertEquals("Message not matching",expectedMEssage,msg.getHipaaMsg());
			
	}
	
	@Test
	public void testParseChildrenIDataCursorWithEmptyComponentsInTheEnd() {
		IData docsToCreate = IDataFactory.create();
		IData svcSegment = IDataFactory.create();
			
		IData svc01Field = IDataFactory.create();
		ValuesEmulator.put(svc01Field,"ns:SVC01_01_ProductOrServiceIDQualifier", "11");
		ValuesEmulator.put(svc01Field,"ns:SVC01_02_ProcedureCode", "99203");
		ValuesEmulator.put(svc01Field,"ns:SVC01_03_ProcedureModifier", null);
		ValuesEmulator.put(svc01Field,"ns:SVC01_07", null);
		ValuesEmulator.put(svc01Field,"ns:SVC01_08", null);
		
		
		
		ValuesEmulator.put(svcSegment, "ns:SVC01_CompositeMedicalProcedureIdentifier_2210D", svc01Field);
		ValuesEmulator.put(svcSegment, "ns:SVC02__LineItemChargeAmount", "1234");
		
		ValuesEmulator.put(docsToCreate, "ns:SVC_ServiceLineInformation_2210D", svcSegment);
		
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*',':','^');
		OutboundParser parser = new OutboundParser(docsToCreate,delimiters);
		
		HipaaMessage msg = parser.parseIData();
				
		String expectedMEssage = "SVC*11:99203*1234~";
		assertEquals("Message not matching",expectedMEssage,msg.getHipaaMsg());
		
		
	}

	
	@Test
	public void testRepeatFieldSeparator_FieldRepeatAtEndOfSegment() {
		IData docsToCreate = IDataFactory.create();
		IData eqSegment = IDataFactory.create();
		String[] eqo1Fields = {"30","AD","DM"};
		ValuesEmulator.put(eqSegment, "ns:EQ01__ServiceTypeCode", eqo1Fields);
		IData loop2110C = IDataFactory.create();
		ValuesEmulator.put(loop2110C, "ns:EQ_SubscriberEligibilityOrBenefitInquiry_2110C", eqSegment);
		ValuesEmulator.put(docsToCreate, "ns:Loop_2110C", loop2110C);
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*',':','^');
		OutboundParser parser = new OutboundParser(docsToCreate,delimiters);
		HipaaMessage msg = parser.parseIData();
		// System.out.println(msg);
		
		assertEquals("Message not matching","EQ*30^AD^DM~",msg.getHipaaMsg());
		
		
	}
	
	@Test
	public void testRepeatFieldSeparator() {
		IData docsToCreate = IDataFactory.create();
		IData eqSegment = IDataFactory.create();
		String[] eqo1Fields = {"30","AD","DM"};
		ValuesEmulator.put(eqSegment, "ns:EQ01__ServiceTypeCode", eqo1Fields);
		ValuesEmulator.put(eqSegment,"ns:EQ02_CompositeMedicalProcedureIdentifier_2110C", "1234");
		IData loop2110C = IDataFactory.create();
		ValuesEmulator.put(loop2110C, "ns:EQ_SubscriberEligibilityOrBenefitInquiry_2110C", eqSegment);
		ValuesEmulator.put(docsToCreate, "ns:Loop_2110C", loop2110C);
		HipaaMessageDelimiters delimiters = new HipaaMessageDelimiters('~','*',':','^');
		OutboundParser parser = new OutboundParser(docsToCreate,delimiters);
		HipaaMessage msg = parser.parseIData();
		// System.out.println(msg);
		
		assertEquals("Message not matching","EQ*30^AD^DM*1234~",msg.getHipaaMsg());
		
		
	}

	
}
