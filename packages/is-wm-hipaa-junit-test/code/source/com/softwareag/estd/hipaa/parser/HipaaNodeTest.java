package com.softwareag.estd.hipaa.parser;

import java.util.List;

import junit.framework.TestCase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.wm.data.IData;
import com.wm.data.IDataCursor;
import com.wm.data.IDataFactory;

public class HipaaNodeTest extends TestCase{

	private String hipaaFile  = "hipaaMessage.txt";
	private String nodeFile = "node_276_ISDef.ndf";
	private String rootNode = "services:X12_276_A1";
	HipaaNode hipaaNode = null;
	HipaaMessageReader messageReader = null;
	
	@Before
	public void setUp() throws Exception {
		TestInboundParser.createRecord(nodeFile);
		this.hipaaNode = HipaaNode.getRootRecord(rootNode);
		this.messageReader = HipaaMessageReader.getHipaaMessageReader(HIPAAXMLUtils.readFromFile(hipaaFile));
	}

	@After
	public void tearDown() throws Exception {
	}
	
	@Test
	public final void testNodes(){
		IData messageData = IDataFactory.create();
		IDataCursor recordCursor = messageData.getCursor();
		
		// get the list of all the records/Segments from schema
		//NSField[] segmentsPart = rootRecord.getFields();
		List<HipaaNode> segmentsPart = hipaaNode.getChildNodes();
		
		for (HipaaNode segment : segmentsPart) {
			
			IData segmentData = IDataFactory.create();
			IDataCursor segmentCursor = segmentData.getCursor();
			
			boolean found = false;
			
			if (segment.isLoop()){
				
				found = deserializeLoop(segmentCursor, segment);
				
			}else {
				
				found = deserializeSegment(segmentCursor, segment);
			}
			recordCursor.insertAfter(segment.getfullName(), segmentData);
			
			if (segment.isRequired() && !found) {
				System.out.println("Missing Mandatory segment/Loop: " + segment.getfullName());
			}
		}

		// System.out.println(messageData.toString());;
		
	}

	private boolean deserializeSegment(IDataCursor recordCursor, HipaaNode segment) {

		HipaaMessageDelimiters delimiters = messageReader.getDelimiters();
		boolean segmentFound = false;
	//	NSType segmentType = segment.getNodeTypeObj();
		
		if (!segment.isLeafNode()){
			
//			if (getSegmentName(segment).equals("ST")){
//				return true; // for now skipping the validation for ST, HIPAA has modified the ST field as well.
//			}
			
			// Handle the case for repeating segments- go in loop for number of times segments can repeat.for eg PER
			
			
			// check if next expected segment is found or not
			HipaaSegment nextDataRecord = messageReader.lookupNextInputSegment(); // next record in the input message
			
			if (nextDataRecord != null){
				String nextDataRecordType = nextDataRecord.getSegmentName(); // name of the next record type in the input message.
				String nextExpectedSegment = segment.getSimpleName(); // this is the next expected segment.
				
				if (nextDataRecordType.equals(nextExpectedSegment)){
					// we found the next expected segment in the data record so at end we will return true.
					segmentFound = true;
					
					nextDataRecord = messageReader.fetchNextInputSegment(); // now fetch all the fields from this segment in data
					String[] dataRecordsFields = nextDataRecord.getFields(delimiters.getDataElementDelimiter());
					
					
					// get all the fields in this segment and pass it to dataElement deserializer.
					//NSField[] segmentFieldsExpected = ((NSRecord)segment).getFields(); // list of the fields expected
					List<HipaaNode> segmentFieldsExpected = segment.getChildNodes();
					int i = 1;
					for (HipaaNode segmentFieldExpected : segmentFieldsExpected) {
							boolean dataElementFound;
							try {
								dataElementFound = deserializeDataElement(segmentFieldExpected, dataRecordsFields[i]);
							} catch (ArrayIndexOutOfBoundsException e) {
								// this means the input data has missing fields, so setting the found flag to false.
								dataElementFound = false;
							}
							
							if (dataElementFound){
								recordCursor.insertAfter(segment.getfullName(), dataRecordsFields[i]);
							} else {
								recordCursor.insertAfter(segment.getfullName(), null); // name is unknown
							}
							i++;
							
							if(segmentFieldExpected.isRequired() && !dataElementFound){
								System.out.println("Missing Mandatory DataElement: " + segment.getfullName());
							}		
					} 
					
				} else {

						return false; // it is not a loop and this segment is not found.
				}
			}
		}
		
		return segmentFound;
	}

	private boolean deserializeDataElement(HipaaNode segmentFieldExpected, String dataRecordsFields) {
		
		// I assume that fields cannot repeat, may be wrong.
		boolean segmentFieldFound = false;
		
		// check if this is a leaf node, if yes then we should poll the queue and fetch the fields.			
			if (segmentFieldExpected.isLeafNode()){
				// this is a leaf node
				
				// perform all other validation like min max length, data type, enumeration code here...
			
				if (dataRecordsFields != null){
					segmentFieldFound = true;
				}
		}
		
		return segmentFieldFound;
	}

	private boolean deserializeLoop(IDataCursor loopCursor, HipaaNode loop) {
		// this could be loop, handle loop here.
		/**
		 * A loop may have following things :
		 * Set of one or more segments
		 * Set of Loops again
		 * Mixed set of loops and segments.
		 * Further the segments within loops may repeat n number of times.
		 * 
		 */
		
		// one a loop is encountered fetch the child records and if the child record is segment call deserializeSegment
		// and if the child is loop again, get the children further till a segment is found. 

		
		// first identify if the loop is present and pass this information back to the caller. 
		// if any of the mandatory/optional segment is found means loop is present
		
		boolean loopFound = false;
		//NSType loopType = loop.getNodeTypeObj();
		
		if (!loop.isLeafNode()){
			
			// get the children of this loop
			List<HipaaNode> segmentsPart = loop.getChildNodes(); 
			for (HipaaNode segment : segmentsPart) {
				
				IData segmentData = IDataFactory.create();
				IDataCursor segmentCursor = segmentData.getCursor();
				
				boolean found = false;
				
				if (segment.isLoop()){
					
					found = deserializeLoop(segmentCursor, segment);
					
				}else {
					
					found = deserializeSegment(segmentCursor, segment);
				}
				loopCursor.insertAfter(segment.getfullName(), segmentData);
				
				if (segment.isRequired() && !found) {
					System.out.println("Missing Mandatory segment/Loop: " + segment.getfullName());
				}
				
				if(found){
					loopFound = true;
				}
			}
		}
		
		return loopFound;
	}

//	@Test
//	public final void testGetRootRecord() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testGetChildNodeByName() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testGetParent() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testGetRecordParts() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testHasChildren() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testGetSimpleName() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testGetName() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testGetPath() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testIsRequired() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testIsList() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testGetTypeAsString() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testExtractSegment() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testIsLeafNode() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testIsSegmentNode() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testIsGroupNode() {
//		fail("Not yet implemented"); // TODO
//	}
//
//	@Test
//	public final void testIsFieldNode() {
//		fail("Not yet implemented"); // TODO
//	}

}
