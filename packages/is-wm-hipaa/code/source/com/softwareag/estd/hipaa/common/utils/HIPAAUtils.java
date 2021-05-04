package com.softwareag.estd.hipaa.common.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.core.TransportUtils;
import com.softwareag.estd.hipaa.core.doctype.HipaaDocType;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaNode;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.data.SimpleTypeInfo;
import com.softwareag.estd.hipaa.validation.tpa.TPAHandler;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.app.b2b.server.Service;
import com.wm.app.tn.db.BizDocTypeStore;
import com.wm.app.tn.doc.BizDocType;
import com.wm.app.tn.doc.FFDocType;
import com.wm.app.tn.profile.ProfileStore;
import com.wm.app.tn.profile.ProfileStoreException;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;
import com.wm.lang.ns.NSName;

public class HIPAAUtils {
	
	private HIPAAUtils() {
		super();
	}
	

	/**
	 * Returns true, if the specified <code>charsetEncoding</code> represents a supported
	 * charset encoding.
	 * 
	 * @param charsetEncoding	charset encoding identifier
	 * @return true, if the charset is charset name is illegal or the named charset if not
	 * supported in the environment.
	 */
	public static boolean isValidCharsetEncoding(String charsetEncoding) {
    	try {
			//check if encoding found in header is valid java charset encoding or not.
			Charset.forName(charsetEncoding);
			return true;
		} catch (Exception e){
			return false;
		}    	
    }
	
	/**
	 * This services maintains and returns the list of Qualifiers used by the partner profiles.
	 * @return
	 */
	public static Map<String,String> getIDQualifiers()
	{
		HashMap<String, String> idQualifiers = new HashMap<String,String>();
		String[][] map = {
				{"DUNS", "01"},
				{"Duns Plus Suffix", "14"},
				{"HIN", "20"},
				{"Carrier ID by HCFA", "27"},
				{"Fiscal Intermediary ID by HCFA", "28"},
				{"Medicare Provider and Supplier ID by HCFA", "29"},
				{"U.S. Federal Tax Identification Number","30"},
				{"National Association of Insurance Commissioners Company Code (NAIC)","33"},
				{"Mutually Defined", "ZZ"},
				
		};
		for (String[] strings : map) {
			idQualifiers.put(strings[1],strings[0]);
		}
		return idQualifiers;
	}
	
	public static HIPAAXSDValidationInfo getXsdValidationInfo(String dataType,String number,String minLength,String maxLength)
	{
		HIPAASTDInfo stdInfo = new HIPAASTDInfo();
		stdInfo.setDataType(dataType);
		stdInfo.setNumber(number);
		
		HIPAAXSDValidationInfo validationInfo = new HIPAAXSDValidationInfo();
		validationInfo.setStdInfo(stdInfo);
		
		SimpleTypeInfo simpletypeinfo = new SimpleTypeInfo();
		simpletypeinfo.setMaxLength(Integer.valueOf(maxLength));
		simpletypeinfo.setMinLength(Integer.valueOf(minLength));
		validationInfo.setSimpleTypeInfo(simpletypeinfo);
		return validationInfo;
		
	}
	
	public static void closeQuietly(AutoCloseable closeable) {
		try {
			if (null != closeable) {
				closeable.close();
			}
		} catch (Exception e) {
			LoggerFactory.getGeneralLogger().logWarning(2008,e);
		}
	}
	
	public static String getMessage(String hipaaInputFileName) throws IOException {
		String message = HIPAAXMLUtils.readFromFile(hipaaInputFileName);
		if(HipaaStringUtils.isEmpty(message)) {
			throw new HipaaException("message is mandatory");
		}
		return message;
	}

	public static String processNamePrefix(String segmentName) {
		return segmentName.replaceAll("[a-zA-Z]*:", "");
	}

	public static String getNamePrefix(String segmentName) {
		return segmentName.split(":")[0] + ":";
	}


	public static void addTA1DocType() {
		// WMH-321: Modified the logic for creation of X12 TA1 ACK doctype to avoid generating the exception.
		try {
			BizDocType bizDocType = BizDocTypeStore.getByName("X12 TA1 ACK", false, true);
			// WMH-561			
			bizDocType = bizDocType == null ? BizDocTypeStore.get("EDITechnicalAck---------", true, true) : bizDocType;
			IData iData = IDataFactory.create();
			if (bizDocType != null) {
				// WMH-561
				if (bizDocType instanceof FFDocType && !"X12 TA1 ACK".equalsIgnoreCase(bizDocType.getName())) {
					FFDocType ffDoc = (FFDocType) bizDocType;
					ffDoc.setName("X12 TA1 ACK");
				}
				ValuesEmulator.put(iData, "type", bizDocType);
				TransportUtils.executeService("wm.tn.doctype:update", iData);
			} else {
				FFDocType ffDoc = new FFDocType();
				ffDoc.setId("EDITechnicalAck---------");
				ffDoc.setName("X12 TA1 ACK");
				ffDoc.setDescription("EDI X12 Technical Acknowledgement");
				ValuesEmulator.put(iData, "type", ffDoc);
				TransportUtils.executeService("wm.tn.doctype:add", iData);
			}
		} catch(Exception e) {
			LoggerFactory.getGeneralLogger().logInfo(1000, e.getMessage());
		}
	}


	public static void loadXsdSchemaInMemory() {
		String schemaPath = null;
		try {
			// WMH-292: Refresh TPA during startup to update the changes if any into cache.
			TPAHandler.getInstance().reloadTPACache();			
			IData tpa = getDefaultTPA();
			if (tpa != null) {
				IData tpaData = (IData)ValuesEmulator.get(tpa, "tpaData");
				IData interchangeList[] = (IData[])ValuesEmulator.get(tpaData, "Interchange");
				if (interchangeList != null) {
					for (int i = 0; i < interchangeList.length; i++) {
						String interchangeVerNum = (String) ValuesEmulator.get(interchangeList[i], "ControlVersion");;
						IData groupList[] = (IData[])ValuesEmulator.get(interchangeList[i], "Group");
						if (groupList != null) {
							for (int j = 0; j < groupList.length; j++) {
								String groupVerNum = (String) ValuesEmulator.get(groupList[j], "VersionNumber");;
								IData transactionList[] = (IData[])ValuesEmulator.get(groupList[j], "Transaction"); 
								if (transactionList != null) {
									for (int k = 0; k < transactionList.length; k++) {
										TPATransactionInfo transactionInfo = createTPATransactionInfo(transactionList[k], groupVerNum);
										schemaPath = transactionInfo.getSchemaPath();
										if (HipaaStringUtils.isEmpty(schemaPath)) {
											LoggerFactory.getGeneralLogger().logDebug(1000, "schema path is emmpty, skipping schema loading at startup for Interchange: " 
													+ interchangeVerNum + " group: " + groupVerNum + " transaction: " + transactionInfo.getTransactionID());
											continue;
										}	
										HIPAAXSDCacheManager.loadValidationInfo(schemaPath);
									}
									
								}
							}
						}
					}
				}
			}
		} catch (Exception ex) {
			//LoggerFactory.getGeneralLogger().logError(1000, ex.getMessage());
			throw ex;
		}
	}

	public static IData getDefaultTPA() {
		String serviceName = "wm.tn.tpa:getTPA";
		IData idata = IDataFactory.create();
		ValuesEmulator.put(idata, "senderID", "Unknown");
		ValuesEmulator.put(idata, "receiverID", "Unknown");
		ValuesEmulator.put(idata, "agreementID", "HIPAA");
		try {
			Service.doInvoke(NSName.create(serviceName), idata);
		} catch (Exception e) {
			LoggerFactory.getGeneralLogger().logInfo(1000, e.getMessage());
		}
		
		return (IData)ValuesEmulator.get(idata, "tpa");
	}
	
	private static TPATransactionInfo createTPATransactionInfo(IData transaction, String versionNum) {
		TPATransactionInfo retVal = new TPATransactionInfo();
		retVal.setIData(transaction);
		retVal.setTransactionVersionNumber(versionNum);
		return retVal;
	}

	public static StringBuilder getAppendedValueData(IData validationOutput, String iDataKey, String finalIsaIeaSb) {
		StringBuilder allInterchangeDataMessageBuilder = new StringBuilder();
		String dataString = ValuesEmulator.getString(validationOutput, iDataKey);
		if (!HipaaStringUtils.isEmpty(dataString)) {
			allInterchangeDataMessageBuilder.append(dataString);
		}
		allInterchangeDataMessageBuilder.append(finalIsaIeaSb);
		return allInterchangeDataMessageBuilder;
	}
	
	public static String getXSDInfoLookupNodename(String parent, String child) {
		return parent + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + child;
	}
	
	public static String stripLoopInSegmentName(String segmentName) {
		if (segmentName != null && segmentName.indexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) != -1) {
			String[] elementArr = segmentName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
			for (String element : elementArr) {
				if (element.startsWith("Loop_")) {
					segmentName = segmentName.substring(element.length() + 2);
				}
			}
		}
		return segmentName;
	}


	public static int findClosetMinVal(List<Integer> indexList, String segmentIdentifier) {
		try {
			int target = Integer.parseInt(segmentIdentifier);
			int i = 1;
			int size = indexList.size();
			while (i < size) {
				if (indexList.get(i) > target) {
					return indexList.get(i-1);
				} else if ((i + 1 == size && indexList.get(i) < target)) {
					return indexList.get(i);
				}
				i++;
			}
		} catch (Exception e) {
		}
		return 0;
	}
	
	public static int indexOf(List<HipaaNode> nodeList, HipaaNode node) {
		int index = -1;
		if (nodeList == null || node == null) {
			return index;
		}
		for (HipaaNode listNode : nodeList) {
			if (listNode.getfullName().equals(node.getfullName())) {
				return nodeList.indexOf(listNode);
			}
		}
		return index;
	}
	
	/**
	 * Rounds off data as per pattern supplied in input.
	 * 
	 * @param data
	 * @param pattern 
	 * @return
	 */
	public static String roundOffUsingPattern(double data, String pattern) {
		try {
			if (!HipaaStringUtils.isEmpty(pattern)) {
				DecimalFormat df = new DecimalFormat(pattern);
				//df.setRoundingMode(RoundingMode.UP);
				return df.format(data);
			} 
		} catch (Exception e) {	
			LoggerFactory.getGeneralLogger().logTrace(1000, "An exception occured while rounding off using pattern, for data : "
					+ data + " pattern : " + pattern + " error : " + e.getMessage());
		}
		return HIPAAConstants.EMPTY_STRING;
	}
	
	/*
	 * This will return the internalID of the partner given the qualifierID and the
	 * externalID
	 */
	public static String getPartnerInternalID(String qualifierID, String externalID)
			throws ProfileStoreException, NumberFormatException {
		// If the qualifierID value is 'ZZ', then set the qualifierID value to 99
		// as TN sets the qualifierID value to a constant '99' for Mutually Defined type
		if (null != qualifierID && qualifierID.equalsIgnoreCase(HIPAAConstants.IDTYPE_MUTUALLYDEFINED)) {
			qualifierID = HIPAAConstants.IDTYPE_TN_MUTUALLYDEFINED;
		}
		return ProfileStore.getInternalID(externalID!=null? externalID.trim() : externalID, Integer.valueOf(qualifierID));
	}
	
	/**
	 * Rounds off data as per source data, uses the fraction part length of source data.
	 *  
	 * @param data
	 * @param decimalPartLen
	 * @return
	 */
	public static String roundOffUsingSource(double data, int decimalPartLen) {
		try {
			StringBuilder pattern = new StringBuilder();
			pattern.append(HIPAAConstants.CHAR_HASH);
			String srcVal = String.valueOf(data);
			if (srcVal.contains(HIPAAConstants.VALUE_DOT) && decimalPartLen > 0) {
				pattern.append(HIPAAConstants.VALUE_DOT);
				for (int i = 0; i < decimalPartLen ; i++) {
					pattern.append(HIPAAConstants.CHAR_HASH);
				}
			}
			DecimalFormat df = new DecimalFormat(pattern.toString());
			//df.setRoundingMode(RoundingMode.UP);
			return df.format(data);
		} catch (Exception e) {
			LoggerFactory.getGeneralLogger().logTrace(1000, "An exception occured while rounding off using source, for data : "
					+ data + " decimalPartLen : " + decimalPartLen + " error : " + e.getMessage());
		}
		return HIPAAConstants.EMPTY_STRING;
	}
	
	public static boolean validateStartEndDate(String start, String end) {
		boolean isValid = false;
		SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
		format.setLenient(false);
		try {
			//if (format.parse(start).before(format.parse(end))) {
			if (format.parse(start).compareTo(format.parse(end)) <= 0) {	
				isValid = true;
			}
		} catch (ParseException e) {
			isValid = false;
		}
		return isValid;
	}
	
	public static boolean validateD8DateFormat(String data) {
		boolean isValid = false;
		SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
		format.setLenient(false);
		try {
			if (data.length() == 8) {
				format.parse(data);
				Date date = format.parse(data.trim());
				isValid = format.format(date).equals(data.trim());
			}
		} catch (ParseException e) {
			isValid = false;
		}

		return isValid;
	}
	
/*	*//**
	 * Compares the calculated value and source value using either the configuration 'wm.hipaa.pattern.roundOff' if set
	 * or using the source value. It uses default "#.#" pattern if the configuration is set and fraction part length
	 * of source value is greater then fraction part length of calculated value.
	 * 
	 * @param pattern
	 * @param data
	 * @return
	 *//*
	public static boolean isEqual(Double calculatedVal, String srcVal) {
		try {
			// Fetching configuration 'wm.hipaa.pattern.roundOff'
			String pattern =  HipaaConfig
					.getValue(HIPAAConstants.ROUNDOFF_PATTERN_KEY, null);
			if (HipaaStringUtils.isEmpty(srcVal)) {
				return (calculatedVal <= 0);
			}
			// Replacing comma in source value if present. eg. 23,100.94
			srcVal = srcVal.replace(",", "");
			
			// Setting default pattern "#.#" if the configuration is set and fraction part length
			// of source value is greater then fraction part length of calculated value.
			int srcDecPartLen = srcVal.indexOf(HIPAAConstants.VALUE_DOT) != -1 ? srcVal.length() - srcVal.indexOf(HIPAAConstants.VALUE_DOT) - 1 : 0;
			String expectdVal = String.valueOf(calculatedVal);
			if (pattern != null && srcVal.contains(HIPAAConstants.VALUE_DOT) && expectdVal.contains(HIPAAConstants.VALUE_DOT)) {
				int expectedDecPartLen = expectdVal.indexOf(HIPAAConstants.VALUE_DOT) != -1
						? expectdVal.length() - expectdVal.indexOf(HIPAAConstants.VALUE_DOT) - 1
						: 0;
				if (srcDecPartLen > expectedDecPartLen) {
					pattern = HIPAAConstants.ROUNDOFF_PATTERN_DEFAULT;
				}
			}
			
			LoggerFactory.getGeneralLogger().logDebug(1000, "Pattern used for round off is : " + pattern);
			
			Double roundOffSrc = Double.parseDouble(srcVal);
			// Rounding off using the pattern set using configuration and comparing the rounded off value.
			if (!HipaaStringUtils.isEmpty(pattern)) {
				calculatedVal = Double.parseDouble(roundOffUsingPattern(calculatedVal, pattern));
				roundOffSrc = Double.parseDouble(roundOffUsingPattern(roundOffSrc, pattern));
			} 
			// Rounding off using the source value present in input hipaa message and comparing the rounded off value.
			else {
				calculatedVal = Double.parseDouble(roundOffUsingSource(calculatedVal, srcDecPartLen));
				roundOffSrc = Double.parseDouble(roundOffUsingSource(roundOffSrc, srcDecPartLen));
			}
			return roundOffSrc.equals(calculatedVal);
		} catch (Exception e) {
			LoggerFactory.getGeneralLogger().logDebug(1000, "An exception occured while comparing calculatedVal : "
					+ calculatedVal + " soruceValue : " + srcVal + " error : " + e.getMessage());
		}
		return true;
	}*/

	public static String getStackTraceMessage (Throwable exc) {
		if (exc == null)
			return "";
		StringWriter st = new StringWriter();
		exc.printStackTrace(new PrintWriter(st));
		return st.toString();
	}
}
