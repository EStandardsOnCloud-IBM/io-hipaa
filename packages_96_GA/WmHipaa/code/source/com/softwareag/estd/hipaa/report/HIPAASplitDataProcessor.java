package com.softwareag.estd.hipaa.report;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.message.HIPAAEnvelopeWrapper;
import com.softwareag.estd.hipaa.message.HIPAAGroupWrapper;
import com.softwareag.estd.hipaa.message.HIPAATransactionWrapper;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

/**
 * This class is responsible for creating valid and invalid HIPAA message in the pipeline output,if split is
 * enabled. If hipaa message contains multiple groups, then splitting id odne based on entire group is
 * valid/invalid. If hipaa message has single group and multiple transactions, then splitting is done based on
 * each individual transaction is valid/invalid
 * 
 * @author krna
 */
public class HIPAASplitDataProcessor {

	HashMap<String, ArrayList<String>> allTranscationDataList = new HashMap<>();
	HashMap<String, ArrayList<String>> validTranscationDataList = new HashMap<>();
	HashMap<String, ArrayList<String>> invalidTranscationDataList = new HashMap<>();
	LinkedHashMap<String, String> allGroupGSseg = new LinkedHashMap<>();
	LinkedHashMap<String, String> allGroupGEseg = new LinkedHashMap<>();
	String iSASegmentString;
	String iEASegmentString;
	HipaaMessageDelimiters delimiters;
	boolean isSplitEnabled = false;
	private boolean hasMultipleInterchangeSegment;

	HIPAASplitDataProcessor(HipaaMessageDelimiters hipaaMessageDelimiters, boolean isSplit, boolean hasMultipleInterchangeSegment) {
		isSplitEnabled = isSplit;
		this.delimiters = hipaaMessageDelimiters;
		this.hasMultipleInterchangeSegment = hasMultipleInterchangeSegment;
	}

	public static HIPAASplitDataProcessor getSplitDataProcessorInstance(HipaaMessageDelimiters hipaaMessageDelimiters, boolean isSplit,
	        boolean hasMultipleInterchangeSegment) {
		return new HIPAASplitDataProcessor(hipaaMessageDelimiters, isSplit, hasMultipleInterchangeSegment);
	}

	public void addISAAndIEASegment(HIPAAEnvelopeWrapper envelopeWrapper) {
			this.iSASegmentString = envelopeWrapper.getIsaSegment().getSegmentData() + delimiters.getSegmentDelimiter();
			this.iEASegmentString = envelopeWrapper.getIeaSegment().getSegmentData() + delimiters.getSegmentDelimiter();
	}

	public void addGSAndGESegment(String groupId, HIPAAGroupWrapper hipaaGroupWrapper) {
		if (isSplitEnabled) {
			allGroupGSseg.put(groupId, hipaaGroupWrapper.getGs_Segment().getSegmentData() + delimiters.getSegmentDelimiter());
			allGroupGEseg.put(groupId, hipaaGroupWrapper.getGe_Segment().getSegmentData() + delimiters.getSegmentDelimiter());
		}
	}

	private void addAllTransactionData(String groupId, String data) {
		ArrayList<java.lang.String> allDataList = allTranscationDataList.get(groupId);
		if (allDataList == null) {
			allDataList = new ArrayList<>();
		}
		allDataList.add(data);
		this.allTranscationDataList.put(groupId, allDataList);
	}

	private void addValidTransactionData(String groupId, String data) {
		ArrayList<java.lang.String> allvalidDataList = validTranscationDataList.get(groupId);
		if (allvalidDataList == null) {
			allvalidDataList = new ArrayList<>();
		}
		allvalidDataList.add(data);
		this.validTranscationDataList.put(groupId, allvalidDataList);
		addAllTransactionData(groupId, data);
	}

	public void addInValidTransactionData(String groupId, String data) {
		if (!isSplitEnabled) {
			return;
		}
		ArrayList<java.lang.String> allInvalidDataList = invalidTranscationDataList.get(groupId);
		if (allInvalidDataList == null) {
			allInvalidDataList = new ArrayList<>();
		}
		allInvalidDataList.add(data);
		this.invalidTranscationDataList.put(groupId, allInvalidDataList);
		addAllTransactionData(groupId, data);
	}

	private String reconstructGESegement(String gESegmentString, ArrayList<String> allTransactList) {
		if (allTransactList != null && allTransactList.size() > 0) {
			String dataDelimiterString = String.valueOf(delimiters.getDataElementDelimiter());
			String[] allGeSegmentString = gESegmentString.split("\\" + dataDelimiterString);
			allGeSegmentString[1] = String.valueOf(allTransactList.size());
			String reconstructedGESegmentString =
			        HipaaStringUtils.convertArrayToString(allGeSegmentString, delimiters.getDataElementDelimiter(), true);
			return reconstructedGESegmentString;
		}
		return gESegmentString;
	}

	private String reconstructIEASegement(String iEASegmentString, int groupCnt) {
		String dataDelimiterString = String.valueOf(delimiters.getDataElementDelimiter());
		String[] allIEASegmentString = iEASegmentString.split("\\" + dataDelimiterString);
		allIEASegmentString[1] = String.valueOf(groupCnt);
		String reconstructedIEASegmentString =
		        HipaaStringUtils.convertArrayToString(allIEASegmentString, delimiters.getDataElementDelimiter(), true);
		return reconstructedIEASegmentString;
	}

	/**
	 * This method is responsible for updating valid and invalid transactions based on the ouput of the
	 * validate service
	 * 
	 * @param Validation
	 *            processor, group id, transaction wrapper
	 */
	public void updateData(HipaaValidationProcessor proc, String groupIdentifier, HIPAATransactionWrapper transactionWrapper) {
		if (isSplitEnabled) {
			if (proc.getErrors().size() > 0) {
				addInValidTransactionData(groupIdentifier, HipaaStringUtils.convertArrayToString(transactionWrapper.getMessageReader()
				        .getSegments(), transactionWrapper.getMessageReader().getDelimiters().getSegmentDelimiter(), false));
			} else {
				addValidTransactionData(groupIdentifier, HipaaStringUtils.convertArrayToString(transactionWrapper.getMessageReader()
				        .getSegments(), transactionWrapper.getMessageReader().getDelimiters().getSegmentDelimiter(), false));
			}
		}
	}

	private boolean hasInvalidTransactionInGroup(String groupId) {
		if (invalidTranscationDataList.get(groupId) != null && invalidTranscationDataList.get(groupId).size() > 0) {
			return true;
		}
		return false;
	}

	private boolean hasValidTransactionInGroup(String groupId) {
		if (validTranscationDataList.get(groupId) != null && validTranscationDataList.get(groupId).size() > 0) {
			return true;
		}
		return false;
	}

	private String constructGroupMessageFromList(String groupIdentifier) {
		StringBuilder sb = new StringBuilder();
		ArrayList<String> allTransData = allTranscationDataList.get(groupIdentifier);
		if (allTransData != null && allTransData.size() > 0) {
			sb.append(allGroupGSseg.get(groupIdentifier));
			for (int i = 0; i < allTransData.size(); i++) {
				sb.append(allTransData.get(i));
			}
			sb.append(allGroupGEseg.get(groupIdentifier));
		}
		return sb.toString();
	}

	private String constructTransactMessageFromList(ArrayList<String> transactionDataList) {
		StringBuilder sb = new StringBuilder();
		if (transactionDataList != null && transactionDataList.size() > 0) {
			for (int i = 0; i < transactionDataList.size(); i++) {
				sb.append(transactionDataList.get(i));
			}
		}
		return sb.toString();
	}

	/**
	 * This method is responsible for creating final valid and invalid data after processing the message
	 * 
	 * @param HIPAAMessageValidationInfo
	 * @param output
	 *            pipeline
	 */
	public void createSplitData(HIPAAMessageValidationInfo messageValidationInfo, IData validationOutput) {
		if (!isSplitEnabled) {
			return;
		}
		StringBuilder validSb = new StringBuilder();
		StringBuilder inValidSb = new StringBuilder();
		boolean hasValid = false;
		boolean hasInvalid = false;
		int validGroupCnt = 0;
		int invalidGroupCnt = 0;
		validSb = validSb.append(iSASegmentString);
		inValidSb.append(iSASegmentString);
		// In case of message having multiple interchange segments
		if (hasMultipleInterchangeSegment) {
			handleMultipleInterchangeSegmentMessage(messageValidationInfo, validationOutput, validSb, inValidSb);
			return;
		}
		// In case of message having multiple groups
		if (allGroupGSseg.size() > 1) {
			// That means we have many groups and need to create splitdata accordingly
			Set<String> allGrpKey = allGroupGSseg.keySet();
			for (String grpKey : allGrpKey) {
				if (hasInvalidTransactionInGroup(grpKey)) {
					inValidSb = inValidSb.append(constructGroupMessageFromList(grpKey));
					hasInvalid = true;
					invalidGroupCnt++;
				} else {
					validSb = validSb.append(constructGroupMessageFromList(grpKey));
					hasValid = true;
					validGroupCnt++;
				}
			}
		} else if (allGroupGSseg.size() == 1) {
			// There is only one group
			Set<String> allGrpKey = allGroupGSseg.keySet();
			String groupIdentitifer = allGrpKey.iterator().next();
			validSb = validSb.append(allGroupGSseg.get(groupIdentitifer));
			inValidSb = inValidSb.append(allGroupGSseg.get(groupIdentitifer));
			if (hasValidTransactionInGroup(groupIdentitifer)) {
				ArrayList<String> allValidTransactList = validTranscationDataList.get(groupIdentitifer);
				validSb = validSb.append(constructTransactMessageFromList(allValidTransactList));
				validSb = validSb.append(reconstructGESegement(allGroupGEseg.get(groupIdentitifer), allValidTransactList));
				hasValid = true;
				validGroupCnt++;
			}
			if (hasInvalidTransactionInGroup(groupIdentitifer)) {
				ArrayList<String> allInValidTransactList = invalidTranscationDataList.get(groupIdentitifer);
				inValidSb = inValidSb.append(constructTransactMessageFromList(allInValidTransactList));
				inValidSb = inValidSb.append(reconstructGESegement(allGroupGEseg.get(groupIdentitifer), allInValidTransactList));
				hasInvalid = true;
				invalidGroupCnt++;
			}
		}
		validSb = validSb.append(reconstructIEASegement(iEASegmentString, validGroupCnt));
		inValidSb = inValidSb.append(reconstructIEASegement(iEASegmentString, invalidGroupCnt));
		if (hasValid) {
			ValuesEmulator.put(validationOutput, "validData", validSb.toString());
		}
		if (hasInvalid) {
			ValuesEmulator.put(validationOutput, "invalidData", inValidSb.toString());
		}
	}

	private void handleMultipleInterchangeSegmentMessage(HIPAAMessageValidationInfo interchangeValidationInfo, IData validationOutput,
	        StringBuilder validSb, StringBuilder inValidSb) {
		StringBuilder finalIsaIeaSb;
		String iDataKey = "validData";
		if (interchangeValidationInfo.hasError()) {
			finalIsaIeaSb = inValidSb;
			iDataKey = "invalidData";
		} else {
			finalIsaIeaSb = validSb;
		}
		Set<String> allGrpKey = allGroupGSseg.keySet();
		for (String grpKey : allGrpKey) {
			finalIsaIeaSb = finalIsaIeaSb.append(constructGroupMessageFromList(grpKey));
		}
		finalIsaIeaSb = finalIsaIeaSb.append(iEASegmentString);
		finalIsaIeaSb = HIPAAUtils.getAppendedValueData(validationOutput, iDataKey, finalIsaIeaSb.toString());
		ValuesEmulator.put(validationOutput, iDataKey, finalIsaIeaSb.toString());
	}

	public void addInValidGroupData(String groupIdentifier, List<HIPAATransactionValidationInfo> transactionInfoList) {
		if (isSplitEnabled) {
			for (HIPAATransactionValidationInfo transactionValidationInfo : transactionInfoList) {
				HIPAATransactionWrapper transactionWrapper = transactionValidationInfo.getTransactionWrapper();
				addInValidTransactionData(groupIdentifier, HipaaStringUtils.convertArrayToString(transactionWrapper.getMessageReader()
				        .getSegments(), transactionWrapper.getMessageReader().getDelimiters().getSegmentDelimiter(), false));
			}
		}
	}
}
