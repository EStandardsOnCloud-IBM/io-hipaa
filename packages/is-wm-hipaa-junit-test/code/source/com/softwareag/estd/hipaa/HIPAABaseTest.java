package com.softwareag.estd.hipaa;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Properties;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import junit.framework.TestCase;
import mockit.Invocation;
import mockit.Mock;
import mockit.MockUp;
import net.sf.ehcache.Cache;
import net.sf.ehcache.CacheManager;

import com.softwareag.estd.hipaa.codesource.CodeSetManager;
import com.softwareag.estd.hipaa.codesource.extractors.MetaDataReader;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaService;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.common.utils.ServerUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.mocks.DatabaseStoreMock;
import com.softwareag.estd.hipaa.mocks.EhCacheImplMock;
import com.softwareag.estd.hipaa.mocks.HipaaConfigMock;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.webmethods.sc.StringUtils;
import com.wm.app.b2b.server.cache.CacheManagerUtil;
import com.wm.app.b2b.server.ns.Namespace;
import com.wm.app.tn.profile.ProfileStore;
import com.wm.app.tn.profile.ProfileStoreException;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSRecord;
import com.wm.util.Values;
import com.wm.util.coder.XMLCoder;

public class HIPAABaseTest extends TestCase {

	private static final String HIPAA_JUNIT_IS_HOME_DIR = "hipaa.junit.ISHomeDir";
	public static String Parser_TestData = "./Parser_TestData/";
	public String WrapperMsgDir = "./wrappermessage/";
	public String TestMessages277 = "./TestMessages277/";
	public String TestMessages835 = "./TestMessages835/";
	public String MessageLevelValidations = "./MessageLevelValidations/";


	public String schemaLocation270 = "270-B1A1.xsd";
	public  String schemaLocation276 = "276-A1.xsd";	
	public String schemaLocation277 = "277-A1.xsd";
	public String schemaLocation835 = "835-W1A1.xsd";


	public String rootNode270 = "HIPAASchema.X12.V5010.HS.X279:T270DT";
	public String rootNode276 = "HIPAASchema.X12.V5010.HR.X212:T276DT";
	public String rootNode277 = "HIPAASchema.X12.V5010.HN.X212:T277DT";
	public String rootNode835 = "HIPAASchema.X12.V5010.HP.X221:T835DT";
	public String rootNode837 = "services:T837Q3A2DT";
	

	
	public static String nodeDef270 = "./com/softwareag/estd/hipaa/validation/validate270/node_270DT.ndf";
	public static String nodeDef271 = "./com/softwareag/estd/hipaa/validation/validate271/271DT.ndf";
	//public static String nodeDef271 = "T271DT.ndf";
	public static String nodeDef276 = "T276DT.ndf";
	public static String nodeDef277 = "T277DT.ndf";
	public static String nodeDef835 = "T835DT.ndf";
	public static String nodeDef837 = "T837Q3A2DT.ndf";
	public static String nodeDef837Q2A2 = "./com/softwareag/estd/hipaa/validation/validate837Dental/node_837Q2A2DT.ndf";
	public static String nodeDef837Q1A1 = "./com/softwareag/estd/hipaa/validation/validate837Professional/node_837Q1A1DT.ndf";
	public static String nodeDef837Q3A2 = "./com/softwareag/estd/hipaa/validation/validate837Institutional/node_837Q3A2DT.ndf";
	public static String nodeDef834 = "./com/softwareag/estd/hipaa/validation/validate834/node.ndf";
	public static String nodeDef820 = "./com/softwareag/estd/hipaa/validation/validate820/node.ndf";
	public static String nodeDef278A1 = "./com/softwareag/estd/hipaa/validation/validate278A1/node.ndf";
	public static String nodeDef278A3 = "./com/softwareag/estd/hipaa/validation/validate278A3/node.ndf";
	
	public static String nodeFiledocType_ns_Loop_2300 = "docType_ns_Loop_2300.ndf";
	public static String nodeFiledocType_dental_ns_Loop_2300 = "./com/softwareag/estd/hipaa/validation/validate837Dental/docType_ns_Loop_2300.ndf";
	public static String nodeFiledocType_professional_ns_Loop_2300 = "./com/softwareag/estd/hipaa/validation/validate837Professional/docType_ns_Loop_2300.ndf";
	public static String nodeFiledocType_institutional_ns_Loop_2300 = "./com/softwareag/estd/hipaa/validation/validate837Institutional/docType_ns_Loop_2300.ndf";
	public static String nodeFiledocType278Req_ns_Loop_2300E = "./com/softwareag/estd/hipaa/validation/validate278A1/docType_ns_Loop_2300E.ndf";
	public static String nodeFiledocType278Res_ns_Loop_2300E = "./com/softwareag/estd/hipaa/validation/validate278A3/docType_ns_Loop_2300E.ndf";
	public static String nodeFiledocType271_ns_Loop_2000D = "./com/softwareag/estd/hipaa/validation/validate271/docType_ns_Loop_2000D.ndf";

	static {
		init();
	}


	private static void init()
	{
		try {
//			singleThreadedInit();
			multiThreadedInit();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private static void multiThreadedInit() {
		CountDownLatch latch = new CountDownLatch(17);
		ExecutorService executor = Executors.newFixedThreadPool(19);
		Runnable worker = new WorkerThread(nodeDef270, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef271, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef276, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef277, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef835, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef837, latch);
		executor.execute(worker);	
		worker = new WorkerThread(nodeFiledocType_ns_Loop_2300, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef837Q2A2, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef837Q1A1, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef837Q3A2, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef834, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef820, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef278A1, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeDef278A3, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeFiledocType_dental_ns_Loop_2300, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeFiledocType_institutional_ns_Loop_2300, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeFiledocType_professional_ns_Loop_2300, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeFiledocType278Req_ns_Loop_2300E, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeFiledocType278Res_ns_Loop_2300E, latch);
		executor.execute(worker);
		worker = new WorkerThread(nodeFiledocType271_ns_Loop_2000D, latch);
		executor.execute(worker);
		executor.shutdown();
		try {
			latch.await();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private static void singleThreadedInit() throws Exception {
		createRecord(nodeDef270);
		createRecord(nodeDef276);
		createRecord(nodeDef277);
		createRecord(nodeDef835);
		createRecord(nodeDef837);
		createRecord(nodeFiledocType_ns_Loop_2300);
	}
	
	public void setUp() throws Exception
	{
		mockServer();
		mockEhCache();
		IData hipaaData = IDataFactory.create();
		String[] codeSourceList =
		        { "4", "5.1", "5.2", "22", "51", "60", "121", "130", "131", "132", "135", "139", "231", "235", "206", "236", "237", "239", "245",
		                "327", "411", "457", "507", "508", "530", "537", "540", "682", "843" };
		CodeSetManager.getInstance().importCodeSources(codeSourceList, false, hipaaData);

	}
	
	public static byte[] convertInputStreamToByteArray(InputStream streamData) throws IOException {
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		int nRead;
		byte[] data = new byte[512];
		
		while ((nRead = streamData.read(data, 0, data.length)) != -1) {
			buffer.write(data, 0, nRead);
		}
		buffer.flush();
		
		return buffer.toByteArray();
	}

	protected void mockEhCache()
	{
		new EhCacheImplMock();
		new DatabaseStoreMock();
		new MockUp<CacheManager>()
		{
			@Mock
			public void $init(){
				
			}
			
			@Mock
			public void $clinit(){
				
			}
			
			@Mock
			public Cache getCache(String name)
			{
				return new net.sf.ehcache.Cache(null);
			}
			
			@Mock
			public void shutdown()
			{
				
			}
			
		};
		
		new MockUp<CacheManagerUtil>()
		{
			@Mock
			public void $clinit(){
				
			}
			
			@Mock
			public String generateCacheManagerName(String productName)
			{
				return StringUtils.EMPTY;
			}
			
			@Mock
			public CacheManager getCacheManager(String name)
			{
				return new CacheManager();
			}
			
			@Mock
			public boolean cacheManagerExists(String name)
			{
				return true;
			}
		};
		new HipaaConfigMock();
	}

	public static void mockServer()
	{
		new MockUp<HIPAAUtils>() {
			
			@Mock
			String getPartnerInternalID(String qualifierID, String externalID)
					throws ProfileStoreException, NumberFormatException { 
				return "Unknown";
			}
		};
		
		new MockUp<ServerUtils>()
		{
			@Mock
			public void $clinit()
			{
				
			}
			
			@Mock
			boolean isServerRunning()
			{
				return false;
			}
			
			@Mock
			boolean isJunitRunning()
			{
				return true;
			}
			
			
			@Mock
			File getHomeDirectory()
			{
				String homeDirLocation = System.getProperty(HIPAA_JUNIT_IS_HOME_DIR);
				 // System.out.println("HomeDirLocation:- " + homeDirLocation);
				if(StringUtils.isNotBlank(homeDirLocation))
				{
					return new File(homeDirLocation);
				}
				String path = this.getClass().getProtectionDomain().getCodeSource().getLocation().getPath();
				// System.out.println("Path =" + path);
				return new File(path);
			}
		};
		
		new MockUp<MetaDataReader>()
		{
			@Mock
			public String getCodeSetFile(Invocation invocation) 
			{
				MetaDataReader instance = invocation.getInvokedInstance();
				try
				{
					Field field = MetaDataReader.class.getDeclaredField("metaDataProps");
					field.setAccessible(true);
					Properties props = (Properties) field.get(instance);
					String codeSetFilePath = (String) props.get(MetaDataReader.METADATA_CODESET_FILE);
					codeSetFilePath = codeSetFilePath.replaceAll("\\\\", "/");
					String homeDirLocation = System.getProperty(HIPAA_JUNIT_IS_HOME_DIR);
					//System.out.println("HomeDir:-" + homeDirLocation);
					if(StringUtils.isNotBlank(homeDirLocation) && codeSetFilePath.contains("/packages"))
					{
						String fullPath =
						        homeDirLocation + codeSetFilePath.substring(codeSetFilePath.indexOf("/packages"));
						 // System.out.println("Complete PAth :- " + fullPath);
						return fullPath;
					} else { // (homeDirLocation == null || codeSetFilePath.contains("\\test")) {
						String currentDirPath = System.getProperty("user.dir");
						 // System.out.println("currentDirPath: " + currentDirPath);
						codeSetFilePath =
						        new File(currentDirPath).getParentFile().getParentFile().getAbsolutePath()
						                + File.separator + codeSetFilePath;
						 //System.out.println("CodesetPath: " + codeSetFilePath);
					}
					return codeSetFilePath;
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
				return "";
			}
		};
	}

	public static void createRecord(String nodeFile) throws Exception {
		XMLCoder xmlCoder = new XMLCoder();
		Values values = xmlCoder.decodeFromBytes(HIPAAXMLUtils.readFromFile(nodeFile).getBytes());
		Values recVal = values.getValues("record");
		NSRecord rec = NSRecord.createRecord(Namespace.current(), recVal);
		Namespace.current().putNode(rec);
	}


	protected static HIPAAMessageValidationInfo validateMessageAndGetValidationInfo(String hipaaFile)
			throws Exception {
		IData validateOutput = IDataFactory.create();
		HipaaService.getInstance().validate(HIPAAUtils.getMessage(hipaaFile), null, validateOutput);
		String xmlReport = ValuesEmulator.getString(validateOutput, "XML_Report");
		System.out.println("xmlReport : " + xmlReport);
		//String _999[] = ValuesEmulator.getStringArray(validateOutput, "999");
		HIPAAMessageValidationInfo validationInfo = HIPAAReportProcessor.getValidationInfo(xmlReport);
		return validationInfo;
	}
	
	protected HIPAATransactionValidationInfo validateHipaaIDataAndGetValidationInfo(
			IData hipaaData, String schemaLocation) {
		HIPAATransactionValidationInfo info = new HIPAATransactionValidationInfo();
		HipaaValidationProcessor processor = new HipaaValidationProcessor(hipaaData, schemaLocation, info);
		processor.validate(new LinkedHashMap());
		info.prepareReport();
		return info;
	}
	
	public String getMessage(String hipaaInputFileName) throws Exception {
		String message = HIPAAXMLUtils.readFromFile(hipaaInputFileName);
		if(HipaaStringUtils.isEmpty(message)) {
			throw new HipaaException("message is mandatory");
		}
		return message;
	}

}

class WorkerThread extends Thread {

	String nodeFile;
	CountDownLatch latch;
	public WorkerThread(String file, CountDownLatch latch) {
		this.nodeFile = file;
		this.latch = latch;
	}
	public void run(){
		try {	
			createRecord(nodeFile);			
			latch.countDown();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	public static void createRecord(String nodeFile) throws Exception {
		XMLCoder xmlCoder = new XMLCoder();
		Values values = xmlCoder.decodeFromBytes(HIPAAXMLUtils.readFromFile(nodeFile).getBytes());
		Values recVal = values.getValues("record");
		NSRecord rec = NSRecord.createRecord(Namespace.current(), recVal);
		Namespace.current().putNode(rec);
	}
}


