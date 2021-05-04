package com.softwareag.estd.hipaa.common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.acks.HipaaAck277A;
import com.softwareag.estd.hipaa.acks.HipaaFunctionalAck;
import com.softwareag.estd.hipaa.acks.HipaaImplementationAck;
import com.softwareag.estd.hipaa.acks.HipaaTA1;
import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.envelopes.GE_Segment;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAGroupWrapper;
import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.message.HIPAATransactionWrapper;
import com.softwareag.estd.hipaa.parser.HipaaMessage;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.HipaaMessageReader;
import com.softwareag.estd.hipaa.parser.HipaaNode;
import com.softwareag.estd.hipaa.parser.HipaaSegment;
import com.softwareag.estd.hipaa.parser.InboundParser;
import com.softwareag.estd.hipaa.parser.OutboundParser;
import com.softwareag.estd.hipaa.report.GenerateHTML;
import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.report.HIPAASplitDataProcessor;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.data.TransactionSetControlNumberInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPAAcknowledgementOptionInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPAGroupInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.softwareag.estd.hipaa.validation.tpa.TPAInterchangeInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.softwareag.estd.hipaa.validation.validators.ValidatorFactory;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAADataTypeValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.DateValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.TimeValidator;
import com.softwareag.estd.hipaa.validation.validators.X12.X12LengthValidator;
import com.wm.app.b2b.server.ServiceException;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public final class HipaaService	implements HIPAAConstants{


	private static final HipaaService INSTANCE = new HipaaService();
	BaseLogger logger =LoggerFactory.getValidationLogger();
	HIPAADataTypeValidator dataTypeValidator = new HIPAADataTypeValidator();
	X12LengthValidator lengthValidator = new X12LengthValidator();
	public static final String ALWAYS_VAR = "always";
	public static final String ERROR_VAR = "error";
	public static final String DATAELEMENT_VAR = "DataElement";

	private HipaaService(){
	}

	static Map<String, String> groupTransactionMap = new HashMap<String,String>();
	static {
		groupTransactionMap.put("HB","271");
		groupTransactionMap.put("HS", "270");
		groupTransactionMap.put("HR", "276");
		groupTransactionMap.put("HN", "277");
		groupTransactionMap.put("HI", "278");
		groupTransactionMap.put("RA", "820");
		groupTransactionMap.put("BE", "834");
		groupTransactionMap.put("HP", "835");
		groupTransactionMap.put("HC", "837");
		groupTransactionMap.put("FA", "997");
	}
	 
	/**
	 * return the singleton instance of HipaaService 
	 * @return
	 */
	public static HipaaService getInstance(){
		return INSTANCE;
	}

	public String convertIDataToHipaa(IData hipaaIData, IData delimiters) {

		//Initializing with the default delimiters
		char segmentSeparator = '~';
		char dataElementSeparator = '*';
		char componentSeparator = ':';
		char repetitionSeparator = '^';
		if(delimiters != null)
		{
			String temp = ValuesEmulator.getString(delimiters, "segment");
			if(temp != null)
			{
				segmentSeparator = temp.charAt(0);
			}
			temp = ValuesEmulator.getString(delimiters, "dataElement");
			if(temp != null)
			{
				dataElementSeparator = temp.charAt(0);
			}	
			temp = ValuesEmulator.getString(delimiters, "componentElement");
			if(temp != null)
			{
				componentSeparator = temp.charAt(0);
			}
			temp = ValuesEmulator.getString(delimiters, "repetition");
			if(temp != null)
			{
				repetitionSeparator = temp.charAt(0);
			}
		}
		HipaaMessageDelimiters hipaaDelimiters = new HipaaMessageDelimiters
				(segmentSeparator,dataElementSeparator,componentSeparator,repetitionSeparator);

		OutboundParser parser = new OutboundParser(hipaaIData, hipaaDelimiters);
		HipaaMessage msg = parser.parseIData();
		if(msg != null) {
			return msg.getHipaaMsg();
		}
		return null;

	}

	public IData convertHipaaToIData(Object hipaaMessage, String docType, String charsetEncoding,HIPAAMessageWrapper hipaaMessageWrappe) throws Exception {

		String hipaaMessageString = getHIPAAMessageAsString(hipaaMessage);

		// lets check if it is an array of ISA segments 


		// just going ahead with split as of now. will optimize it later.
		if(hipaaMessageWrappe == null){
			hipaaMessageWrappe = new HIPAAMessageWrapper(hipaaMessageString);
		}
		List<HIPAAEnvelopeWrapper> envelopeWrappers = hipaaMessageWrappe.getEnvelopeWrappers();

		HipaaMessageDelimiters delimiters = hipaaMessageWrappe.getDelimiters();
		int ISACounter = 0;
		IData[] ISADatas = new IData[envelopeWrappers.size()];

		for (HIPAAEnvelopeWrapper hipaaEnvelopeWrapper : envelopeWrappers) {
			List<HIPAAGroupWrapper> groupWrappers = hipaaEnvelopeWrapper.getGroupWrappers();

			int Gcounter = 0;
			IData[] groupDatas = new IData[groupWrappers.size()];
			IData ISAEnvData = IDataFactory.create();
			putISAData(hipaaEnvelopeWrapper.getIsaSegment(), delimiters, ISAEnvData);

			for (HIPAAGroupWrapper hipaaGroupWrapper : groupWrappers) {
				List<HIPAATransactionWrapper> hipaaTransactionWrappers =
				        hipaaGroupWrapper.getHipaaTransactionWrappers();
				IData groupData = IDataFactory.create();
				putGSData(hipaaGroupWrapper.getGs_Segment(), delimiters, groupData);
				IData[] StData;
				StData = createTransactionIData(docType, hipaaTransactionWrappers);
				ValuesEmulator.put(groupData, "ST", StData);
				putGroupGEData(hipaaGroupWrapper.getGe_Segment(), delimiters, groupData);
				groupDatas[Gcounter++] = groupData;
			}
			ValuesEmulator.put(ISAEnvData, "GS", groupDatas);
			putIEAData(hipaaEnvelopeWrapper.getIeaSegment(), delimiters, ISAEnvData);
			ISADatas[ISACounter++] = ISAEnvData;
		}

		IData HIPAAData = IDataFactory.create();
		ValuesEmulator.put(HIPAAData, "ISA", ISADatas);
		return HIPAAData;

	}

	private IData[] createTransactionIData(String docType, List<HIPAATransactionWrapper> hipaaTransactionWrappers)
	        throws Exception {
		int Stcounter = 0;
		IData[] StData = new IData[hipaaTransactionWrappers.size()];
		for (HIPAATransactionWrapper hipaaTransactionWrapper : hipaaTransactionWrappers) {
			// Optimizing the IData creation for validate service
			if (hipaaTransactionWrapper.getTransactionIData() == null) {
				HipaaMessageReader messageReader = hipaaTransactionWrapper.resetAndGetMessageReader();
				if (HipaaStringUtils.isBlank(docType)) {
					docType = getDocType(hipaaTransactionWrapper);
				}
				if (docType == null) {
					throw new HipaaException("Not able to find doc type mapping for message"
					        + hipaaTransactionWrapper.getST_Segment());
				}
				HipaaNode hipaaNode = HipaaNode.getRootRecord(docType);
				if (hipaaNode == null) {
					throw new HipaaException(LoggerFactory.getParsingLogger().getMessage(2006, docType));
				}
				HIPAATransactionValidationInfo info = new HIPAATransactionValidationInfo();
				InboundParser inboundParser = new InboundParser(messageReader, hipaaNode, info);
				IData stData = inboundParser.deserialize(false);
				StData[Stcounter++] = stData;
			} else {
				StData[Stcounter++] = hipaaTransactionWrapper.getTransactionIData();
			}
		}
		return StData;
	}


	private String getHIPAAMessageAsString(Object hipaaMessage) throws IOException
	{
		String hipaaMessageString;
		if(hipaaMessage instanceof InputStream) {
			byte[] bytes = convertInputStreamToByteArray((InputStream)hipaaMessage);
			hipaaMessageString = new String(bytes);
		} else if(hipaaMessage instanceof String) {
			hipaaMessageString = (String)hipaaMessage;
		} else {
			throw new HipaaException("hipaaMessage must be of type InputStream or String.");
		}

		if(hipaaMessageString == null || hipaaMessageString.trim().length()==0) {			
			throw new HipaaException(LoggerFactory.getParsingLogger().getMessage(2005));
		}
		return hipaaMessageString;
	}

	private byte[] convertInputStreamToByteArray(InputStream hipaaMessage) throws IOException {
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		int nRead;
		byte[] data = new byte[512];
		
		while ((nRead = hipaaMessage.read(data, 0, data.length)) != -1) {
			buffer.write(data, 0, nRead);
		}
		buffer.flush();
		
		return buffer.toByteArray();
	}

	private IData putGSData(GS_Segment gs_Segment,HipaaMessageDelimiters delimiters,IData iData) {
		String[] gsFieldKeys = {"GS01", "GS02", "GS03", "GS04", "GS05", "GS06", "GS07", "GS08"};
		getSegmentIData(gs_Segment, delimiters.getDataElementDelimiter(), gsFieldKeys,iData);
		return iData;
	}

	private IData putISAData(ISASegment ISASegment,HipaaMessageDelimiters delimiters,IData iData) {
		String[] isaFieldKeys = {"ISA01", "ISA02", "ISA03", "ISA04", "ISA05", "ISA06", "ISA07", "ISA08", "ISA09", "ISA10", "ISA11", "ISA12", "ISA13", "ISA14", "ISA15", "ISA16"};
		getSegmentIData(ISASegment, delimiters.getDataElementDelimiter(), isaFieldKeys,iData);
		return iData;
	}

	private IData putIEAData(IEASegment IEASegment,HipaaMessageDelimiters delimiters,IData iData) {
		IData ieaData = IDataFactory.create();
		String[] ieaFieldKeys = {"IEA01", "IEA02"};
		getSegmentIData(IEASegment, delimiters.getDataElementDelimiter(), ieaFieldKeys,ieaData);
		ValuesEmulator.put(iData, "IEA", ieaData);
		return iData;
	}

	private IData putGroupGEData(GE_Segment ge_Segment,HipaaMessageDelimiters delimiters,IData iData) {
		IData geData = IDataFactory.create();
		String[] geFieldKeys = {"GE01", "GE02"};
		getSegmentIData(ge_Segment, delimiters.getDataElementDelimiter(), geFieldKeys,geData);
		ValuesEmulator.put(iData, "GE", geData);
		return iData;
	}


	private void getSegmentIData(HipaaSegment isaSegment,
			char segmentDelimiter, String[] keys, IData segmentIData) {

		if (isaSegment != null) {
			int i = 1; // skip the first data element in fields as it is segment Name.
			String[] fields = isaSegment.getFields(segmentDelimiter);
			for (String key : keys) {
				if(i>=fields.length){
					break;
				}
				ValuesEmulator.put(segmentIData, key, fields[i]);
				i = i + 1;
			}
		}
	}

	/**
	 * @param messageString : The hipaa message in string format. <br>
	 * @param documentType
	 * @param validationOutput
	 * @throws Exception
	 */
	public void validate(String messageString,String documentType,IData validationOutput) throws Exception{

	//	HipaaMessageDelimiters delimiters = HipaaMessageDelimiters.getDelimiters(message);
		LinkedList<String> ta1OutputList = new LinkedList<String>();
		LinkedList<String> faOutputList = new LinkedList<String>();
		LinkedList<String> iaOutputList = new LinkedList<String>();
		LinkedList<String> ack277OutputList = new LinkedList<String>();
		// just going ahead with split as of now. will optimize it later.
		HIPAAMessageWrapper hipaaMessageWrapper =new HIPAAMessageWrapper(messageString);
		
		HIPAAMessageValidationInfo messageValidationInfo = new HIPAAMessageValidationInfo(hipaaMessageWrapper);
		List<HIPAAEnvelopeWrapper> envelopeWrappers = hipaaMessageWrapper.getEnvelopeWrappers();
		HIPAAInterchangeValidationInfo iinterchangeValidationInfo;
		String errorCode ="000" ;
		boolean isSplit = ValuesEmulator.getBoolean(validationOutput, "split");
		for (HIPAAEnvelopeWrapper envelope : envelopeWrappers) {
				iinterchangeValidationInfo = new HIPAAInterchangeValidationInfo(envelope.getIsaSegment().getControlNumberISA13());
				iinterchangeValidationInfo.setVersion(envelope.getIsaSegment().getControlVersionNumberISA12());
				iinterchangeValidationInfo.setEnvelopeWrapper(envelope);
				messageValidationInfo.getInterchangeInfoList().add(iinterchangeValidationInfo);
				//Validating the ISA segment and Group here
				errorCode = validateISAGROUPSegment(iinterchangeValidationInfo);
				LoggerFactory.getValidationLogger().logInfo(1001,envelope.getIsaSegment().getControlNumberISA13());

			// Create a split Data processor
			HIPAASplitDataProcessor splitDataProcessor =
			        HIPAASplitDataProcessor.getSplitDataProcessorInstance(hipaaMessageWrapper.getDelimiters(), isSplit, (envelopeWrappers
			                .size() > 1));

			//Groupvalidation info has to be added to Interchangevalidationinfo before checking for TA1
			List<HIPAAGroupWrapper> groups = envelope.getGroupWrappers();
			for (HIPAAGroupWrapper group : groups) {
				HIPAAGroupValidationInfo groupValidationInfo = new HIPAAGroupValidationInfo(group.getGs_Segment().getGrpCtrlNum_GS06());
				groupValidationInfo.setGroupWrapper(group);
				groupValidationInfo.setVersion(group.getGs_Segment().getVersion_GS08());
				iinterchangeValidationInfo.getGroupInfoList().add(groupValidationInfo);
			}
			/*
			 * HipaaTA1 ta1Ack = new HipaaTA1(iinterchangeValidationInfo,errorCode); String
			 * ta1Message = ta1Ack.getTA1Message();
			 */
			
			String controlVersion = iinterchangeValidationInfo.getEnvelopeWrapper().getIsaSegment().getControlVersionNumberISA12(); 
			String senderQualifierID = iinterchangeValidationInfo.getEnvelopeWrapper().getIsaSegment().getIDQualifierISA05(); //IDType value
			String senderID = iinterchangeValidationInfo.getEnvelopeWrapper().getIsaSegment().getSenderIDISA06(); //Sender externalID
			String receiverQualifierID = iinterchangeValidationInfo.getEnvelopeWrapper().getIsaSegment().getIDQualifierISA07(); //IDType value
			String receiverID = iinterchangeValidationInfo.getEnvelopeWrapper().getIsaSegment().getReceiverIDISA08(); //receiver externalID
			String senderInternalID = HIPAAUtils.getPartnerInternalID(senderQualifierID, senderID); //InternalID of sender partner
			String receiverInternalID = HIPAAUtils.getPartnerInternalID(receiverQualifierID, receiverID); //InternalID of receiver partner
			TPAInterchangeInfo tpaInterchangeInfo = TPAHandler.getInstance().getTPAInterchangeInfo(senderInternalID, receiverInternalID, controlVersion);
			
			//boolean ta1Add = isTA1Required(senderID, receiverID, controlVersion, !"000".equals(errorCode));
			boolean ta1Add = isTA1Required(tpaInterchangeInfo, !"000".equals(errorCode));
			logger.logInfo(1000, "isTA1Required ? " + ta1Add);
			if (ta1Add) {
				HipaaTA1 ta1Ack = new HipaaTA1(iinterchangeValidationInfo,errorCode);
				String ta1Message = ta1Ack.getTA1Message();
				ta1OutputList.add(ta1Message);
				logger.logInfo(1003);
			}			
			if("000".equals(errorCode))
			{
				splitDataProcessor.addISAAndIEASegment(iinterchangeValidationInfo.getEnvelopeWrapper());
				for (HIPAAGroupValidationInfo groupvalidationInfo : iinterchangeValidationInfo.getGroupInfoList()) {
					List<HIPAATransactionWrapper> transactions = groupvalidationInfo.getGroupWrapper().getHipaaTransactionWrappers();
					String transactionVersion = groupvalidationInfo.getGroupWrapper().getGs_Segment().getVersion_GS08();
					TPAGroupInfo tpaGroupInfo = tpaInterchangeInfo.getGroup(transactionVersion);
					// Add the GS and GE segment of the corresponding group to create final split data
					splitDataProcessor.addGSAndGESegment(groupvalidationInfo.getIdentifier(), groupvalidationInfo.getGroupWrapper());

					for (HIPAATransactionWrapper transaction : transactions) {
						HIPAATransactionValidationInfo tranValidationInfo = new HIPAATransactionValidationInfo(transaction.getST_Segment().getTxnSetCtrlNum_ST02());
						tranValidationInfo.setTransactionWrapper(transaction);
						tranValidationInfo.setVersion(transaction.getST_Segment().getImplConvetionReference_ST03());
						groupvalidationInfo.getTransactionInfoList().add(tranValidationInfo);
					}
					validateGroup(groupvalidationInfo);

					if(groupvalidationInfo.getErrors().size() > 0)
					{
						generate997(tpaGroupInfo, iinterchangeValidationInfo,
								groupvalidationInfo, faOutputList);
						generate999(tpaGroupInfo, iinterchangeValidationInfo,
								groupvalidationInfo, iaOutputList);
						splitDataProcessor.addInValidGroupData(groupvalidationInfo.getIdentifier(), groupvalidationInfo
						        .getTransactionInfoList());
						continue;
					}
					
					// WMH-304: Updating ST segment control number xsd info.
					if (!transactions.isEmpty()) { 
						updateSTSegmentXsdInfo(envelope, tpaGroupInfo, transactions.get(0).getST_Segment().getTxnSetIDCode_ST01());
					}
					
					ValidateAllTransactions(iinterchangeValidationInfo, groupvalidationInfo, documentType, splitDataProcessor);
					
					// Looks like bug as we are adding at group level instead of interchange level, also not verifying TPA TA1 field value
					//If TA1 is not already added, and if there are errors in the transactions and if TPA requires it to be added
					//then add the TA1
					/*if (!ta1Add && isTA1Required(senderID, receiverID, controlVersion, areErrorsPresent(groupvalidationInfo))) {
						ta1OutputList.add(ta1Message);
					}*/
					generate997(tpaGroupInfo, iinterchangeValidationInfo,
							groupvalidationInfo, faOutputList);
					generate999(tpaGroupInfo, iinterchangeValidationInfo,
							groupvalidationInfo, iaOutputList);
					generate277A(tpaGroupInfo, iinterchangeValidationInfo,
							groupvalidationInfo, ack277OutputList);
					
					// Clearing control number list created for group level.
					if (ST_CONTROL_NUMBER_UNIQUE_LEVEL.equals(envelope.getUniquenessLevel())) {
						envelope.getControlNumbersListGroup().clear();
					}
				}
				// Create valid and invalid Data of split is enabled
				splitDataProcessor.createSplitData(messageValidationInfo, validationOutput);
			} else {
				StringBuilder finalMessageData = HIPAAUtils.getAppendedValueData(validationOutput, "invalidData", messageString);
				ValuesEmulator.put(validationOutput, "invalidData", finalMessageData.toString());
			}
			
			// Clearing control number list created for interchange level.
			envelope.getControlNumbersListInterchange().clear();
			logger.logInfo(1004,envelope.getIsaSegment().getControlNumberISA13());
		}
		
		String xmlReport = HIPAAReportProcessor.getXMLreport(messageValidationInfo);
		logger.logInfo(1002);
		ValuesEmulator.put(validationOutput, "XML_Report", xmlReport);
		// To update the core message
		if (messageValidationInfo.getValidationResult().equals(HIPAAConstants.AUDIT_STATUS_FAILED)
		        && ValuesEmulator.getBoolean(validationOutput, HIPAAConstants.CORE_SERVICE)) {
			ValuesEmulator.put(validationOutput, HIPAAConstants.ERROR_FOUND, "true");
		}
		String[] ta1Array = new String[ta1OutputList.size()];
		for(int i=0;i<ta1OutputList.size();i++)
		{
			ta1Array[i] = ta1OutputList.get(i);
		}
		ta1OutputList.clear();
		ValuesEmulator.put(validationOutput, HIPAAConstants.TA1, ta1Array);
		
		// just a temperory hack need to optimize the code for convertToIData
		Object hipaaData = null;
		try {
			hipaaData = convertHipaaToIData(messageString, documentType, null,hipaaMessageWrapper);
		} catch (HipaaException ex) {
			hipaaData = logger.getMessage(6004);
		}
		ValuesEmulator.put(validationOutput, "hipaaIData", hipaaData);

		String[] faArray = new String[faOutputList.size()];
		for(int i=0;i<faOutputList.size();i++)
		{
			faArray[i] = faOutputList.get(i);
		}
		faOutputList.clear();		
		ValuesEmulator.put(validationOutput, "997", faArray);	

		String[] iaArray = new String[iaOutputList.size()];
		for(int i=0;i<iaOutputList.size();i++)
		{
			iaArray[i] = iaOutputList.get(i);
		}
		iaOutputList.clear();	
		ValuesEmulator.put(validationOutput, HIPAAConstants.RESPONSE_999, iaArray);

		String[] ack277Array = new String[ack277OutputList.size()];
		for(int i=0;i<ack277OutputList.size();i++)
		{
			ack277Array[i] = ack277OutputList.get(i);
		}
		ack277OutputList.clear();
		ValuesEmulator.put(validationOutput, HIPAA_277A_RESPONSE, ack277Array);

		// HTML report will get generated for the report and put in the pipeline output
		GenerateHTML htmlGnerator = new GenerateHTML();
		htmlGnerator.generateHTML(validationOutput, xmlReport);
		
		logger.logInfo(1002);
		// Clean resources
		messageValidationInfo.getInterchangeInfoList().clear();
	}

	/**
	 * Updates XSD information defined for transaction set control number based on the transaction id.
	 * @param envelope
	 * @param tpaGroupInfo
	 * @param transactionId
	 * @author BKH
	 */
	private void updateSTSegmentXsdInfo(HIPAAEnvelopeWrapper envelope, TPAGroupInfo tpaGroupInfo,
			String transactionId) {

		try {

			// Retrieving root node for the transaction id.
			TPATransactionInfo transactionInfo = tpaGroupInfo.getTransaction(transactionId);
			HipaaNode hipaaNode = HipaaNode.getRootRecord(transactionInfo.getISDocPath());
			if (hipaaNode == null) {
				logger.logInfo(6000, transactionInfo.getISDocPath(), transactionId);
				return;
			}

			// Retrieving ST segment node for the transaction id and creating
			// lookup key for ST segment control number XSD information.
			HipaaNode STSegmentNode = hipaaNode.getChildNodes().get(0);
			String nodeName = HIPAAUtils.getXSDInfoLookupNodename(HIPAAUtils.processNamePrefix(STSegmentNode.getName()),
					HIPAAUtils.processNamePrefix(STSegmentNode.getChildNodes().get(1).getName()));

			String schemaPath = transactionInfo.getSchemaPath();
			HashMap<String, HIPAAXSDValidationInfo> xsdInfo = HIPAAXSDCacheManager.getXsdValidationInfoMap()
					.get(schemaPath);
			if (null == xsdInfo) {
				HIPAAXSDCacheManager.loadValidationInfo(schemaPath);
				xsdInfo = HIPAAXSDCacheManager.getXsdValidationInfoMap().get(schemaPath);
			}

			// Retrieving xsd information and updating envelope wrapper for ST
			// segment information
			HIPAAXSDValidationInfo STControlNumInfo = xsdInfo.get(nodeName);
			TransactionSetControlNumberInfo txnSetControlNumberInfo = STControlNumInfo.getTxnSetCtrlNumInfo();
			if (txnSetControlNumberInfo != null) {
				envelope.setSTControlNumberIncremental(
						ST_CONTROL_NUMBER_UNIQUE_ORDER.equals(txnSetControlNumberInfo.getOrder()));
				envelope.setUniquenessLevel(txnSetControlNumberInfo.getValidationLevel());
			}
		} catch (Exception exc) {
			logger.logInfo(5001, exc.getMessage());
		}
	}

	private void ValidateAllTransactions(HIPAAInterchangeValidationInfo iinterchangeValidationInfo,
	        HIPAAGroupValidationInfo groupvalidationInfo, String documentType, HIPAASplitDataProcessor splitDataProcessor) throws Exception {
		ValidatorFactory.getTransactionValidator()
		        .validate(iinterchangeValidationInfo, groupvalidationInfo, groupTransactionMap, documentType, splitDataProcessor);
	}

	private String validateISAGROUPSegment(HIPAAInterchangeValidationInfo iinterchangeValidationInfo) {
			return ValidatorFactory.getHipaaISAGroupSegmentValidator().validate(iinterchangeValidationInfo);
	}

	private void generate997(
			TPAGroupInfo tpaGroupInfo, HIPAAInterchangeValidationInfo iinterchangeValidationInfo,
			HIPAAGroupValidationInfo groupvalidationInfo,
			List<String> faOutputList) {
		
		if (is997Required(tpaGroupInfo, areErrorsPresent(groupvalidationInfo))) {
			HipaaFunctionalAck functionalAck = new HipaaFunctionalAck(iinterchangeValidationInfo, groupvalidationInfo);
			faOutputList.add(functionalAck.get997Message());
		}
	}


	private void generate999(
			TPAGroupInfo tpaGroupInfo, HIPAAInterchangeValidationInfo iinterchangeValidationInfo,
			HIPAAGroupValidationInfo groupvalidationInfo,
			List<String> iaOutputList) {
		
		if (is999Required(tpaGroupInfo, areErrorsPresent(groupvalidationInfo))) {
			HipaaImplementationAck functionalAck = new HipaaImplementationAck(iinterchangeValidationInfo, groupvalidationInfo);
			iaOutputList.add(functionalAck.get999Message());
		}
	}
	/**
	 * generating 277A response for 837 transactions
	 * @param tpaGroupInfo
	 * @param iinterchangeValidationInfo
	 * @param groupvalidationInfo
	 * @param ack277OutputList
	 */
	private void generate277A(TPAGroupInfo tpaGroupInfo, HIPAAInterchangeValidationInfo iinterchangeValidationInfo,
			                  HIPAAGroupValidationInfo groupvalidationInfo,List<String> ack277OutputList) 
	{
		try{
			List<HIPAATransactionWrapper> hipaaTransactionWrappers = groupvalidationInfo.getGroupWrapper().getHipaaTransactionWrappers();
			TPATransactionInfo transactionInfo = tpaGroupInfo.getTransaction(TRANSACTION_837);
			
			if(is277ARequired(transactionInfo, hipaaTransactionWrappers, areErrorsPresent(groupvalidationInfo)))
			{
				HipaaAck277A ack277a = new HipaaAck277A(iinterchangeValidationInfo, groupvalidationInfo);
				ack277OutputList.add(ack277a.generate277AMessage());
			}
		}
		catch(HipaaException ex){
			//ignore HipaaException which is caused because of 837 transaction does not exist in tpaGroupInfo , that is transaction that is other than 837
		}
		catch(Exception e){
			//Log an error and continue with validation service as we don't generate 277A response if some error occurs
			LoggerFactory.getGeneralLogger().logTrace(4003, e.getMessage());
		}
	}

	/**
	 * method to check weather 277A validation response is required or not. checks are it should be 837 transaction and in TPA for this group 277A value should be set as always
	 * @param groupInfo
	 * @param groupvalidationInfo
	 * @param error
	 * @return
	 */
	private boolean is277ARequired(TPATransactionInfo transactionInfo, List<HIPAATransactionWrapper> hipaaTransactionWrappers, boolean error)
	{
		boolean retVal = false;
		HIPAATransactionWrapper transactionWrapper = hipaaTransactionWrappers.get(0);

		if(transactionWrapper != null && !TRANSACTION_837.equals(transactionWrapper.getST_Segment().getTxnSetIDCode_ST01())){
			return retVal; //returning false if transaction is not 837
		}
		TPAAcknowledgementOptionInfo acknowledgement = transactionInfo.getAcknowledgementOption();
		String is277A = acknowledgement != null ? acknowledgement.get277A():ERROR_VAR;
		if (ALWAYS_VAR.equals(is277A)){
			retVal = true; // checking TPA specification for 277A response
		} 
		
		return retVal;
	}
	
	private boolean areErrorsPresent(HIPAAGroupValidationInfo groupValidationInfo) {
		groupValidationInfo.prepareReport();
		if (groupValidationInfo.getNoOfActualErrors() > 0) {
			return true;
		}
		return false;
	}
	
	private boolean isTA1Required(String senderID, String receiverID,
			String controlVersion, boolean error) {
		boolean retVal = false;
		TPAInterchangeInfo tpaInterchangeInfo = null;
		try {
			tpaInterchangeInfo = TPAHandler.getInstance().getTPAInterchangeInfo(senderID, receiverID, controlVersion);
			String ta1 = tpaInterchangeInfo.getTA1();
			logger.logTrace("TA1 value set in tpa : " + ta1);
			if(ALWAYS_VAR.equals(ta1)) {
				retVal = true;
			} else if (ERROR_VAR.equals(ta1) && error) {
				retVal = true;
			}
		} catch (Exception e) {
			//Log an error and continue assuming TA1 is not required
			LoggerFactory.getGeneralLogger().logError(4003, senderID, receiverID, controlVersion, HIPAAUtils.getStackTraceMessage(e));
		}
		return retVal;
	}

	
	private boolean isTA1Required(TPAInterchangeInfo tpaInterchangeInfo, boolean error) {
		boolean retVal = false;
		try {
			String ta1 = tpaInterchangeInfo.getTA1();
			logger.logTrace("TA1 value set in tpa : " + ta1);
			if(ALWAYS_VAR.equals(ta1)) {
				retVal = true;
			} else if (ERROR_VAR.equals(ta1) && error) {
				retVal = true;
			}
		} catch (Exception e) {
			//Log an error and continue assuming TA1 is not required
			LoggerFactory.getGeneralLogger().logDebug(4003, tpaInterchangeInfo.getSenderID(), tpaInterchangeInfo.getReceiverID(),
					tpaInterchangeInfo.getControlVersion(), e.getMessage());
		}
		return retVal;
	}
	
	private boolean is997Required(TPAGroupInfo groupInfo, boolean error) {
		boolean retVal = false;
		String is997 = groupInfo.get997();
		if (ALWAYS_VAR.equals(is997)) {
			retVal = true;
		} else if (ERROR_VAR.equals(is997) && error) {
			retVal = true;
		}
		return retVal;
	}

	private boolean is999Required(TPAGroupInfo groupInfo, boolean error) {
		boolean retVal = false;
		String is997 = groupInfo.get999();
		if (ALWAYS_VAR.equals(is997)) {
			retVal = true;
		} else if (ERROR_VAR.equals(is997) && error) {
			retVal = true;
		}
		return retVal;
	}

	/**
	 * To Normalize a name based on Eligibility and Benefits 270/271 Normalizing patient last Name rule
	 * 
	 * @param name
	 * @return normalized name
	 */
	
	public String normalizeName(String name) throws ServiceException {
		String normalizedName = name;
		//Check is it a basic char Set
		if(hasBasicCharacterSet(name)){
			//To handle scenarios where there is only one space between two valid suffix
			name=name.replace(" ", "  ");
			//remove all the suffix
			normalizedName = name.replaceAll(HIPAAConstants.REGEX, "");
			//remove all the special chars from the name
			normalizedName = normalizedName.replaceAll(HIPAAConstants.SPECIAL_CHARS, "");
		}else{
			throw new ServiceException(LoggerFactory.getGeneralLogger().getMessage(2015,name,"normalizeName"));
		}
		return normalizedName;
	}

	
	/**
	 * To check if a name has only basic character set or not
	 * 
	 * @param name
	 * @return boolean value
	 */
	
	private boolean hasBasicCharacterSet(String name) {
		//As specified in Eligibility and Benefits 270/271 Normalizing patient last Name rule
		if(name.matches(HIPAAConstants.BASIC_CHARACTER_SET)){
			return true;
		}
		return false;
	}

	public void validateGroup(HIPAAGroupValidationInfo groupvalidationInfo) {
		GS_Segment gsSegment = groupvalidationInfo.getGroupWrapper().getGs_Segment();
		//validate GS segment fields
		for(int i=1;i<=8;i++)
		{
			validateGSFields(groupvalidationInfo,gsSegment, "0"+i);
		}
				
		//validate GE segment fields
		GE_Segment geSegment = groupvalidationInfo.getGroupWrapper().getGe_Segment();
		if(geSegment == null)
		{
			String errorMsg = LoggerFactory.getParsingLogger().getMessage(3000, new Object[]{"segment/Loop", "GE"});
			HIPAAErrorUtils.createGroupError(HIPAAErrorCodes.ERROR_GROUP_TRAILER_MISSING, null, errorMsg, null, null,
			        "GE",
			        null, null, groupvalidationInfo);
			return;
		}
		for(int i=1; i<=2;i++)
		{
			validateGEFields(groupvalidationInfo,geSegment,"0"+i);
		}
		if(!gsSegment.getGrpCtrlNum_GS06().equals(geSegment.getGrpCtrlNum_GE02()))
		{
			String errormsg = logger.getMessage(6006,gsSegment.getGrpCtrlNum_GS06(),geSegment.getGrpCtrlNum_GE02());
			HIPAAErrorUtils
			        .createGroupError(HIPAAErrorCodes.ERROR_GROUP_CRLNUMBER_MISMATCH, null, errormsg,
			                geSegment.getGrpCtrlNum_GE02(), geSegment.constructSegment(), "GE", "02", null,
			                groupvalidationInfo);
		}
		if (!groupvalidationInfo.getGroupWrapper().getGe_Segment().getNoOfTxns_GE01()
		        .equals(String.valueOf(groupvalidationInfo.getTransactionInfoList().size()))) {
			logger.logError(6007);
			String errorMsg = logger.getMessage(6007);
			HIPAAErrorUtils.createGroupError(HIPAAErrorCodes.ERROR_GROUP_INCLUDED_TXNS, null, errorMsg, groupvalidationInfo
			        .getGroupWrapper().getGe_Segment().getNoOfTxns_GE01(), groupvalidationInfo.getGroupWrapper().getGe_Segment()
			        .constructSegment(), "GE", "01", null, groupvalidationInfo);
		}
	}
	


	//validates the GS fields based on position
	private void validateGSFields(HIPAAGroupValidationInfo grpvalidationInfo ,GS_Segment gsSegment,String position)
	{
		String gsField= null;
		String[] codeList = null;
		switch(position)
		{
		case "01": gsField = gsSegment.getFunctionalID_GS01();
		codeList = new String[]{"HB","HS","HR","HN","HI","RA","BE","HP","HC","FA"};
		
		break;
		case "02": gsField = gsSegment.getSenderID_GS02();
		break;
		case "03": gsField = gsSegment.getReceiverID_GS03();
		break;
		case "04": gsField = gsSegment.getDate_GS04();
		break;
		case "05": gsField = gsSegment.getTime_GS05();
		break;
		case "06": gsField = gsSegment.getGrpCtrlNum_GS06();
		break;
		case "07": 
		gsField = gsSegment.getRespAgencyCode_GS07();
		codeList = new String[] {"X"};
		break;
		case "08": gsField = gsSegment.getVersion_GS08();
		break;
		default  :
		break;
		
		}
		String gsSegmentData = gsSegment.constructSegment();
		HIPAAXSDValidationInfo validationinfo = gsSegment.getValidationInfo(position);
		if(gsField == null || gsField.length() == 0)
		{
			HIPAAErrorUtils.createGroupError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, LoggerFactory
			        .getParsingLogger()
			        .
					getMessage(3000, DATAELEMENT_VAR, "GS"+position),gsField,gsSegmentData,"GS",position,validationinfo,grpvalidationInfo);
			return;
		}
		HipaaError error;
		if("04".equals(position))
		{
			error = new DateValidator().validate(gsField, "CCYYMMDD",validationinfo);
		}
		else if("05".equals(position))
		{
			error = new TimeValidator().validate(gsField,"T1",validationinfo);
		}
		else
		{
			error = dataTypeValidator.validate(gsField, validationinfo);
		}
		
		if(error != null)
		{
			HIPAAErrorUtils.createGroupError(error.getErrorCode(), error.getSnipLevel(), error.getErrorMsg(), gsField,
			        gsSegmentData, "GS",
			        position, validationinfo, grpvalidationInfo);
		}
		
		error = lengthValidator.validate(gsField, validationinfo);
		if(error != null)
		{
			HIPAAErrorUtils.createGroupError(error.getErrorCode(), error.getSnipLevel(), error.getErrorMsg(), gsField,
			        gsSegmentData, "GS",
			        position, validationinfo, grpvalidationInfo);
		}
		if(codeList != null)
		{
			boolean matchingCodeList = false;
			for (String string : codeList) {
				if(gsField.equals(string))
				{
					matchingCodeList = true;
					break;
				}
			}
			if(!matchingCodeList){
				String errMsg = LoggerFactory.getParsingLogger().getMessage(3004, "GS"+position, gsField);
				if("01".equals(position)) {
					HIPAAErrorUtils.createGroupError(HIPAAErrorCodes.ERROR_GROUP_NOT_SUPPORTED, null, errMsg, gsField,
					        gsSegmentData, "GS", position, validationinfo, grpvalidationInfo);
				} else {
					HIPAAErrorUtils.createGroupError(HIPAAErrorCodes.ERROR_X12_ENUM, null, errMsg, gsField,
					        gsSegmentData,
					        "GS",
					        position, validationinfo, grpvalidationInfo);
				}
			}
		}

	}
	
	//validates the GE fields based on position
	private void validateGEFields(HIPAAGroupValidationInfo groupvalidationInfo,GE_Segment geSegment,String position)
	{
		String geField = null;
		String geSegmentData = geSegment.constructSegment();
		switch (position) {
		case "01":
			geField = geSegment.getNoOfTxns_GE01();
			break;
		case "02":
			geField = geSegment.getGrpCtrlNum_GE02();
			break;
		default  :
			break;
		}
		HIPAAXSDValidationInfo validationinfo = geSegment.getValidationInfo(position);
		if(geField == null)
		{
			HIPAAErrorUtils.createGroupError(HIPAAErrorCodes.ERROR_HIPAA_REQUIRED, null, LoggerFactory
			        .getParsingLogger()
			        .
					getMessage(3000, DATAELEMENT_VAR, "GS"+position),geField,geSegmentData,"GE",position,validationinfo,groupvalidationInfo);
			return;
		}
		HipaaError error = dataTypeValidator.validate(geField, validationinfo);
		if(error != null)
		{
			HIPAAErrorUtils.createGroupError(error.getErrorCode(), error.getSnipLevel(), error.getErrorMsg(), geField,
			        geSegmentData, "GE",
			        position, validationinfo, groupvalidationInfo);
		}
		
		error = lengthValidator.validate(geField, validationinfo);
		if(error != null)
		{
			HIPAAErrorUtils.createGroupError(error.getErrorCode(), error.getSnipLevel(), error.getErrorMsg(), geField,
			        geSegmentData, "GE",
			        position, validationinfo, groupvalidationInfo);
		}
	}
	
	


//	private String getMessage(String hipaaInputFileName) throws Exception {
//		String message = HIPAAXMLUtils.readFromFile(hipaaInputFileName);
//		if(HipaaStringUtils.isEmpty(message)) {
//			throw new HipaaException("message is mandatory");
//		}
//		return message;
//	}

	private String getDocType(HIPAATransactionWrapper transactionWrapper) throws Exception {
		String documentType = null;
		try {
			ISASegment isaSegment = transactionWrapper.getGroupWrapper().getEnvelopeWrapper().getIsaSegment();
			String senderQualifierID = isaSegment.getIDQualifierISA05(); //IDType value
			String senderID = isaSegment.getSenderIDISA06(); 
			String receiverQualifierID = isaSegment.getIDQualifierISA07(); //IDType value
			String receiverID = isaSegment.getReceiverIDISA08();
			String senderInternalID = HIPAAUtils.getPartnerInternalID(senderQualifierID, senderID); //InternalID of sender partner
			String receiverInternalID = HIPAAUtils.getPartnerInternalID(receiverQualifierID, receiverID); //InternalID of receiver partner
			String controlVersion= isaSegment.getControlVersionNumberISA12();
			String groupVersion = transactionWrapper.getGroupWrapper().getGs_Segment().getVersion_GS08();
			String transactionID = transactionWrapper.getST_Segment().getTxnSetIDCode_ST01();
			TPATransactionInfo tpaTransactionInfo = TPAHandler.getInstance().getTPATransactionInfo(senderInternalID, receiverInternalID, controlVersion, groupVersion, transactionID+transactionWrapper.getMessageReader().get278ReqRes());
			documentType = tpaTransactionInfo .getISDocPath();
		} catch (HipaaException hpe) {
			LoggerFactory.getGeneralLogger().logTrace(HIPAAUtils.getStackTraceMessage(hpe));
		}
		return documentType;
	}

}
