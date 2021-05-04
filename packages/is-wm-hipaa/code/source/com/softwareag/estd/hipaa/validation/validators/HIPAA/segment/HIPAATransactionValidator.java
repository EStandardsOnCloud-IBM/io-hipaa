package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.envelopes.SE_Segment;
import com.softwareag.estd.hipaa.envelopes.ST_Segment;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAMessageWrapper;
import com.softwareag.estd.hipaa.message.HIPAATransactionWrapper;
import com.softwareag.estd.hipaa.parser.HipaaNode;
import com.softwareag.estd.hipaa.parser.InboundParser;
import com.softwareag.estd.hipaa.report.HIPAASplitDataProcessor;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.data.IData;

public class HIPAATransactionValidator {


	public Error validate(HIPAAInterchangeValidationInfo iinterchangeValidationInfo,
		 HIPAAGroupValidationInfo groupValidationInfo,
	        Map<String, String> groupTransactionMap, String documentType, HIPAASplitDataProcessor splitDataProcessor)
	        throws Exception {
		BaseLogger logger = LoggerFactory.getValidationLogger();
		HIPAAMessageWrapper hipaaMessageWrapper =
		        groupValidationInfo.getGroupWrapper().getEnvelopeWrapper().getMessageWrapper();
		HIPAAEnvelopeWrapper envelopeWrapper = iinterchangeValidationInfo.getEnvelopeWrapper();
		String controlVersion =
		        envelopeWrapper.getIsaSegment().getControlVersionNumberISA12();
		String senderQualifierID = envelopeWrapper.getIsaSegment().getIDQualifierISA05(); //IDType value
		String senderID = envelopeWrapper.getIsaSegment().getSenderIDISA06();
		String receiverQualifierID = envelopeWrapper.getIsaSegment().getIDQualifierISA07(); //IDType value
		String receiverID = envelopeWrapper.getIsaSegment().getReceiverIDISA08();
		String senderInternalID = HIPAAUtils.getPartnerInternalID(senderQualifierID, senderID); //InternalID of sender partner
		String receiverInternalID = HIPAAUtils.getPartnerInternalID(receiverQualifierID, receiverID); //InternalID of receiver partner
		String transactionVersion = groupValidationInfo.getGroupWrapper().getGs_Segment().getVersion_GS08();
		String groupId = groupValidationInfo.getGroupWrapper().getGs_Segment().getFunctionalID_GS01();
		String groupIdentifier = groupValidationInfo.getIdentifier();
		String uniquenessLvl = envelopeWrapper.getUniquenessLevel();
		for (HIPAATransactionValidationInfo transactionValidationInfo : groupValidationInfo.getTransactionInfoList()) {
			HIPAATransactionWrapper transactionWrapper = transactionValidationInfo.getTransactionWrapper();
			String txnSetIdentifier = transactionWrapper.getST_Segment().getTxnSetIDCode_ST01();
			String txnSetControlNumber = transactionWrapper.getST_Segment().getTxnSetCtrlNum_ST02();
			String txnImplementationConvRef = transactionWrapper.getST_Segment().getImplConvetionReference_ST03();

			// WMH-304: Modified uniqueness check for transaction set control number.
			if (!isUnique(envelopeWrapper, txnSetControlNumber, uniquenessLvl)) {
				logger.logError(5010, txnSetControlNumber);
				addToTxnErrors(transactionValidationInfo, "ST", "2", "", HIPAAErrorCodes.ERROR_CONTROL_NUMBER, 5010,
				        txnSetControlNumber, groupValidationInfo.getIdentifier());
				splitDataProcessor.addInValidTransactionData(groupIdentifier, HipaaStringUtils
				        .convertArrayToString(transactionWrapper.getMessageReader().getSegments(), transactionWrapper.getMessageReader()
				                .getDelimiters().getSegmentDelimiter(), false));
				continue;
			}
			if (txnSetIdentifier == null || txnSetIdentifier.isEmpty()) {
				logger.logError(5000, groupValidationInfo.getIdentifier());
				addToTxnErrors(transactionValidationInfo, "ST", "1", "",
				        HIPAAErrorCodes.ERROR_TXN_SET_IDENTIFIER_NOTFOUND, 5000, groupValidationInfo.getIdentifier());
				splitDataProcessor.addInValidTransactionData(groupIdentifier, HipaaStringUtils
				        .convertArrayToString(transactionWrapper.getMessageReader().getSegments(), transactionWrapper.getMessageReader()
				                .getDelimiters().getSegmentDelimiter(), false));
				continue;
			}
			if (txnImplementationConvRef != null && !txnImplementationConvRef.isEmpty()
			        && !transactionVersion.isEmpty()
			        && !txnImplementationConvRef.equals(transactionVersion)) {
				logger.logError(5011, groupValidationInfo.getIdentifier());
				addToTxnErrors(transactionValidationInfo, "ST", "3", "",
				        HIPAAErrorCodes.ERROR_MISMATCH_GROUP_ID_CODE_TXN_CONV_REF, 5011, txnImplementationConvRef,
				        txnSetControlNumber,
				        transactionVersion);
				splitDataProcessor.addInValidTransactionData(groupIdentifier, HipaaStringUtils
				        .convertArrayToString(transactionWrapper.getMessageReader().getSegments(), transactionWrapper.getMessageReader()
				                .getDelimiters().getSegmentDelimiter(), false));
				continue;
			}
			if (documentType == null) {
				documentType = getDocType(transactionWrapper);
			}
			if (documentType == null) {
				logger.logError(5001, txnSetIdentifier);
				addToTxnErrors(transactionValidationInfo, "ST", "1", txnSetIdentifier,
				        HIPAAErrorCodes.ERROR_TXN_SET_NOT_SUPPORTED, 5001, txnSetIdentifier, groupId);
				splitDataProcessor.addInValidTransactionData(groupIdentifier, HipaaStringUtils
				        .convertArrayToString(transactionWrapper.getMessageReader().getSegments(), transactionWrapper.getMessageReader()
				                .getDelimiters().getSegmentDelimiter(), false));
				continue;
			}
			if (!groupTransactionMap.get(groupId).equals(txnSetIdentifier)) {
				addToTxnErrors(transactionValidationInfo, "ST", "1", txnSetIdentifier,
				        HIPAAErrorCodes.ERROR_TXN_SET_NOT_SUPPORTED, 5007, groupId, txnSetIdentifier);
				splitDataProcessor.addInValidTransactionData(groupIdentifier, HipaaStringUtils
				        .convertArrayToString(transactionWrapper.getMessageReader().getSegments(), transactionWrapper.getMessageReader()
				                .getDelimiters().getSegmentDelimiter(), false));
				continue;
			}

			HipaaNode hipaaNode = HipaaNode.getRootRecord(documentType);
			if (hipaaNode == null) {
				logger.logError(6000, documentType, txnSetIdentifier);
				continue;
			}
			String transactionID = transactionWrapper.getST_Segment().getTxnSetIDCode_ST01();
			logger.logDebug(1000, "Loading TPA for senderID " + senderInternalID + " receiverInternalID " + receiverInternalID +
								" controlVersion " + controlVersion + " transactionVersion " + transactionVersion + " transactionID " +
								transactionID);
			TPATransactionInfo transaction =
					TPAHandler.getInstance().getTPATransactionInfo(senderInternalID, receiverInternalID, controlVersion,
							transactionVersion, transactionID+transactionWrapper.getMessageReader().get278ReqRes());
			transactionValidationInfo.setTpaTransactionInfo(transaction);
			String schemaPath = transaction.getSchemaPath();
			logger.logDebug(1000, "Sechema path in loaded tpa " + schemaPath);
			HashMap<String, HIPAAXSDValidationInfo> xsdInfo = HIPAAXSDCacheManager.getXsdValidationInfoMap().get(schemaPath);
			if(null == xsdInfo)
			{
				logger.logDebug(1000, "Schema not loaded in startup, loading xsd schema now in transaction validator for schemaPath " + schemaPath + " txnSetControlNumber " + txnSetControlNumber);
				HIPAAXSDCacheManager.loadValidationInfo(schemaPath);
				xsdInfo = HIPAAXSDCacheManager.getXsdValidationInfoMap().get(schemaPath);
			}
			InboundParser parser =
			        new InboundParser(transactionWrapper.resetAndGetMessageReader(), hipaaNode,
			                transactionValidationInfo, xsdInfo);
			logger.logDebug(1000, "Parsing started for txn control " + txnSetControlNumber);
			IData messageData = parser.deserialize(true); // parser needs to validate.
			logger.logDebug(1000, "Parsing completed for txn control " + txnSetControlNumber);
			// Optimizing the IData creation for validate service
			transactionWrapper.setTransactionIData(messageData);
			Map<Integer, Integer> segmentNumberMap = parser.getSegmentNumberMap();

			// Validate the transaction and add the errors
			validateTransaction(transactionWrapper, transactionValidationInfo, transactionWrapper.getMessageReader()
			        .getNumberOfSegments());


			HipaaValidationProcessor proc =
			        new HipaaValidationProcessor(messageData, schemaPath, transaction, transactionValidationInfo,
			                hipaaMessageWrapper.getDelimiters());
			logger.logDebug(1000, "Validation started for txn control " + txnSetControlNumber);
			proc.validate(segmentNumberMap);
			logger.logDebug(1000, "Validation completed for txn control " + txnSetControlNumber);
			// Update split processor for splitting
			splitDataProcessor.updateData(proc, groupIdentifier, transactionWrapper);
		}
		return null;
	}

	/**
	 * Validates the uniqueness of transaction set control number based on
	 * uniqueness level (Interchange | Group) and uniqueness order (Incremental
	 * | NonIncremental) defined in XSD.
	 * 
	 * @param envelopeWrapper
	 * @param txnSetControlNumber
	 * @param uniquenessLvl
	 * @author BKH
	 */
	private boolean isUnique(HIPAAEnvelopeWrapper envelopeWrapper, String txnSetControlNumber, String uniquenessLvl) {

		boolean retVal = false;

		// Fetching control number list based uniqueness level(Interchange |
		// Group) defined in xsd.
		LinkedList<String> allControlNumberList = (LinkedList<String>) (HIPAAConstants.ST_CONTROL_NUMBER_UNIQUE_LEVEL
				.equals(uniquenessLvl) ? envelopeWrapper.getControlNumbersListGroup()
						: envelopeWrapper.getControlNumbersListInterchange());

		// If list is empty adding directly
		if (allControlNumberList.isEmpty()) {
			retVal = true;
			
		// Else verifying if txnSetControlNumber is already available or lesser then the last transaction number present in the list.
		} else {
			if ((envelopeWrapper.isSTControlNumberIncremental()) 
					&& txnSetControlNumber.matches("\\d+") ) {
				retVal = true;
				for(String number : allControlNumberList) {
					if (number.matches("\\d+") && Integer.valueOf(number) >= Integer.valueOf(txnSetControlNumber)) {
						retVal = false;
						break;
					}
				}
			} else if (!allControlNumberList.contains(txnSetControlNumber)) {
				retVal = true;
			}
		}
		
		if (retVal) {
			allControlNumberList.addLast(txnSetControlNumber);
		}
		return retVal;
	}

	private boolean isGreater(List<String> allControlNumbers, String txnSetControlNumber) {
		for (String number : allControlNumbers) {
			// is Integer
			if (txnSetControlNumber.matches("\\d+")) {
				if (Integer.valueOf(number) >= Integer.valueOf(txnSetControlNumber)) {
					return false;
				}
			} else {
				if (number.equals(txnSetControlNumber)) {
					return false;
				}
			}
		}
		return true;
	}

	private void validateTransaction(HIPAATransactionWrapper transactionWrapper, HIPAATransactionValidationInfo txnValidationInfo,
	        int segmentSize) {
		BaseLogger logger = LoggerFactory.getValidationLogger();
		ST_Segment stSegment = transactionWrapper.getST_Segment();
		String txnSetIdentifier = stSegment.getTxnSetIDCode_ST01();
		SE_Segment seSegment = transactionWrapper.getSe_Segment();
		String stCtrlNumber = stSegment.getTxnSetCtrlNum_ST02();
		String seCtrlNumber = null;
		String noOfSeSEgmentsIncluded = "";

		if (stCtrlNumber == null) {
			logger.logError(5003, txnSetIdentifier);
			addToTxnErrors(txnValidationInfo, "ST", "2", "", HIPAAErrorCodes.ERROR_TXN_SET_CONTROLNUMBER_NOT_FOUND, 5003, txnSetIdentifier);
		}
		if (seSegment == null) {
			logger.logError(5002, txnSetIdentifier);
			addToTxnErrors(txnValidationInfo, "SE", "", "", HIPAAErrorCodes.ERROR_TXN_SET_TRAILER_NOT_FOUND, 5002, txnSetIdentifier);
		} else {
			seCtrlNumber = seSegment.getTxnSetCtrlNum_SE02();
			noOfSeSEgmentsIncluded = seSegment.getNoOfSegments_SE01();
			if (!(stCtrlNumber.equals(seCtrlNumber))) {
				logger.logError(5004, txnSetIdentifier);
				addToTxnErrors(txnValidationInfo, "ST", "2", stCtrlNumber, HIPAAErrorCodes.ERROR_TXN_SET_CONTROLNUMBER_MISMATCH, 5004, stCtrlNumber, seCtrlNumber, txnSetIdentifier);
			}

			if (!(String.valueOf(segmentSize).equals(noOfSeSEgmentsIncluded))) {
				logger.logError(5006, txnSetIdentifier);
				addToTxnErrors(txnValidationInfo, "SE", "1", noOfSeSEgmentsIncluded, HIPAAErrorCodes.ERROR_TXN_SET_SEGMENTCOUNT_MISMATCH, 5006, noOfSeSEgmentsIncluded, String
				        .valueOf(segmentSize));
			}
		}
	}

	private void addToTxnErrors(HIPAATransactionValidationInfo txnValidationInfo, String segmentName, String position,
	        String errorData, String errorCode, int minor, Object... args) {
		BaseLogger logger = LoggerFactory.getValidationLogger();
		HipaaError error =
		        HIPAAErrorUtils.createError(txnValidationInfo, errorCode, null, logger.getMessage(minor, args),
		                errorData, null, segmentName, position);
		txnValidationInfo.getErrors().add(error);
	}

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
			String controlVersion = isaSegment.getControlVersionNumberISA12();
			String groupVersion = transactionWrapper.getGroupWrapper().getGs_Segment().getVersion_GS08();
			String transactionID = transactionWrapper.getST_Segment().getTxnSetIDCode_ST01();
			IData transactionData = transactionWrapper.getTransactionIData();
			TPATransactionInfo tpaTransactionInfo =
			        TPAHandler.getInstance().getTPATransactionInfo(senderInternalID, receiverInternalID, controlVersion, groupVersion,
			                transactionID+transactionWrapper.getMessageReader().get278ReqRes());
			documentType = tpaTransactionInfo.getISDocPath();
		} catch (HipaaException hpe) {
			LoggerFactory.getGeneralLogger().logTrace(HIPAAUtils.getStackTraceMessage(hpe));
		}
		return documentType;
	}
}
