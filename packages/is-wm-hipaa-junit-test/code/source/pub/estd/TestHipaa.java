package pub.estd;

import java.io.IOException;

import junit.framework.TestCase;

import org.junit.Before;
import org.junit.Test;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.wm.app.b2b.server.ServiceException;
import com.wm.app.b2b.server.ns.Namespace;
import com.wm.data.IData;
import com.wm.data.IDataCursor;
import com.wm.data.IDataFactory;
import com.wm.data.IDataUtil;
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSRecord;
import com.wm.util.Values;
import com.wm.util.coder.IDataXMLCoder;
import com.wm.util.coder.XMLCoder;

public class TestHipaa extends TestCase{

	private String nodeFile276 = "node_276_ISDef.ndf";
	private String rootNode276 = "services:X12_276_A1";
	
	private String Parser_TestData = ".\\Parser_TestData\\";
	
	@Before
	public void setUp() throws Exception {
		createRecord(nodeFile276);
	}

	@Test
	public void testMissingEnvelop() throws IOException, Exception {
		
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "MissingEnvelops.txt");
		
		IData pipeline = IDataFactory.create();
		ValuesEmulator.put(pipeline, "hipaaMessage", message);
		ValuesEmulator.put(pipeline, "documentType", rootNode276);

		
		try {
			hipaaImpl.convertHipaaToIData(pipeline);
			fail("Expected Service exception");
		} catch (ServiceException se){

			assertEquals("com.softwareag.estd.hipaa.exception.HipaaException: Not a valid X12 message",se.getMessage());
		}
	}
	
	@Test
	public void testValidEnvelops() throws IOException, Exception {
		
		String message = null;
		message = HIPAAXMLUtils.readFromFile(Parser_TestData + "InboundParserData.txt");
		
		IData pipeline = IDataFactory.create();
		ValuesEmulator.put(pipeline, "hipaaMessage", message);
		ValuesEmulator.put(pipeline, "documentType", rootNode276);

		hipaaImpl.convertHipaaToIData(pipeline);
		
		// actual output
		IDataCursor pipelineCursor = pipeline.getCursor();
		pipelineCursor.last();
		IData actualIDataOutput = IDataUtil.getIData(pipelineCursor, "hipaaIData");
		
		IDataXMLCoder coder = new IDataXMLCoder();
		
		IData expectedIData = coder.decode(HIPAAXMLUtils.readFileDataAsStream(Parser_TestData + "InboundParserEnvelopData_Gold.txt"));
		assertEquals(expectedIData.toString(),actualIDataOutput.toString());
		
//		FileOutputStream os = new FileOutputStream(new File("C:\\svndae\\sag\\eStandards\\HIPAA\\trunk\\test\\junits\\Parser_TestData\\InboundParserEnvelopData_Gold.txt"));
//		coder.encode(os, actualIDataOutput);
		
	}

	public static void createRecord(String nodeFile) throws Exception {
		XMLCoder xmlCoder = new XMLCoder();
        Values values = xmlCoder.decodeFromBytes(HIPAAXMLUtils.readFromFile(nodeFile).getBytes());
        Values recVal = values.getValues("record");
		// System.out.println(recVal);

		NSRecord rec = NSRecord.createRecord(Namespace.current(), recVal);
		Namespace.current().putNode(rec);
	}
}
