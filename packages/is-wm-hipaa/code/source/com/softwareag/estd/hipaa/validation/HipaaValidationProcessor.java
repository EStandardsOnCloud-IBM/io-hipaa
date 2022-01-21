package com.softwareag.estd.hipaa.validation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.w3c.dom.Document;

import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.envelopes.HL_Segment;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaElementType;
import com.softwareag.estd.hipaa.parser.HipaaMessage;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.OutboundParser;
import com.softwareag.estd.hipaa.validation.data.BalanceValidObj;
import com.softwareag.estd.hipaa.validation.data.FieldInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAABalanceValidationInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAErrorListInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAASegmentRules;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.data.LoopLinkInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAABalanceValidationInfoElement;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.softwareag.estd.hipaa.validation.validators.FieldValidator;
import com.softwareag.estd.hipaa.validation.validators.RuleValidator;
import com.softwareag.estd.hipaa.validation.validators.ValidatorFactory;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAACodeSourceValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAHLSegmentValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAImplFieldFormatValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAAMaxUseFieldValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.HIPAASegmentCountValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAAFieldContentValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.segment.HIPAASegmentValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3.HIPAASNIPLevel3ServiceLineValidator;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3.HIPAASNIPLevel3Validator;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

public class HipaaValidationProcessor {

	BaseLogger logger = LoggerFactory.getValidationLogger();
	Document document = null;
	TPATransactionInfo tpaTransaction = null;
	IData hipaaData = null;
	Map<String, HIPAAXSDValidationInfo> schemaValidationMap = null;
	HipaaMessageDelimiters hipaaMsgDelimiters ;
	HIPAATransactionValidationInfo validationInfo;
	Map<Integer, Integer> segmentNumberMap = new LinkedHashMap<Integer, Integer>();
	private static Object lock = new Object();

	private List<String> nodeNameList;

	// This contains all the snip level 3 Validators for the uniquely identified loop
	private HIPAASNIPLevel3Validator snipLevel3Validator;
	//private List<String> ignoredSeverityLevelList;	
	private Map<String, Map<String, List<String>>> ignoredSeverityLevelListMap;

	public void setSegmentNumberMap(Map<Integer, Integer> segmentNumberMap) {
		this.segmentNumberMap = segmentNumberMap;
	}

	public Document getDocument() {
		return document;
	}

	public Set<HipaaError> getErrors() {
		return HIPAAValidationUtils.getErrors(validationInfo);
	}

	public HipaaValidationProcessor(IData hipaaData, String schemaLocation, HIPAATransactionValidationInfo info) {
		this(hipaaData, schemaLocation, null,info, null);
	}

	public HipaaValidationProcessor(IData hipaaData, String schemaLocation, TPATransactionInfo tpaTransaction, HIPAATransactionValidationInfo info, HipaaMessageDelimiters messageDelimiters) {
		if(HipaaStringUtils.isBlank(schemaLocation)) {
			throw new HipaaException("Schema Location is mandatory for validation");
		}
		this.hipaaMsgDelimiters = messageDelimiters;
		this.tpaTransaction = tpaTransaction;
		this.hipaaData = hipaaData; 
		this.validationInfo = info;
		if (tpaTransaction != null && tpaTransaction.getSeverityDefinition() != null) {
			//this.ignoredSeverityLevelList = tpaTransaction.getSeverityDefinition().getIgnoredSeverityLevelSNIPList();
			this.ignoredSeverityLevelListMap = tpaTransaction.getSeverityDefinition().getIgnoredSeverityLevelSNIPMap();
		}
		schemaValidationMap = HIPAAXSDCacheManager.getXsdValidationInfoMap().get(schemaLocation);
		if(schemaValidationMap ==null) {
			logger.logDebug(1000, "Schema validation map is not loaded yet, loading here for schema location " + schemaValidationMap);
			HIPAAXSDCacheManager.loadValidationInfo(schemaLocation);
			schemaValidationMap = HIPAAXSDCacheManager.getXsdValidationInfoMap().get(schemaLocation);
			if(schemaValidationMap ==null) {
				throw new HipaaException("HIPAA schema should be loaded using the HIPAAXSDCacheManager before validation");
			}
		}
		try {
			document = HIPAAXMLUtils.createDocument(schemaLocation);
		} catch (Exception e) {
			throw new HipaaException(e);
		}
	}

	public void validate(Map<Integer, Integer> map) {
		try {
			this.segmentNumberMap = map;
			nodeNameList = new ArrayList<String>();
			validate(null, hipaaData, null);
			// WMH-445: Ignoring validation for SNIP 3 if it is set to ignored in TPA.
			Map<String, List<String>> errorIDMap = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get("3") : null;
			//if (snipLevel3Validator != null && (ignoredSeverityLevelList != null && !ignoredSeverityLevelList.contains("3"))) {
			if (snipLevel3Validator != null &&
					!(null != errorIDMap && errorIDMap.containsKey(HIPAAConstants.SNIP_ERR_SEVERITY_IGNORE) && errorIDMap.size() > 1)) {
				// Currently its implemented as per requirement for 837,it can be extended further for other
				// snip level 3 errors
				snipLevel3Validator.validate();
			}
		} catch (Exception e) {
			throw new HipaaException(e);
		}
		nodeNameList = null;
	}

	private void validate(String parentName, IData data, IData parentSegment) {

		String[] keys = ValuesEmulator.getKeys(data);
		//vhegde WMH-160:if parentName is null we are not initializing segmentValidationInfo object due to which we get nullpointer exception, if we get any validation error down this method.
		//initializing segmentValidationInfo and sending it as param
		//Integer segmentNumber = segmentNumberMap.get(data.hashCode());
		// WMH-372 : Updated the idata hashcode method dependency with System class method.
		Integer segmentNumber = segmentNumberMap.get(System.identityHashCode(data));
		HIPAASegmentValidationInfo segmentValidationInfo = new HIPAASegmentValidationInfo(""+segmentNumber);
		validationInfo.addSegmentInfo(segmentValidationInfo);
		if(parentName!=null) {
			if (parentName.startsWith(HIPAAConstants.NSLOOP))
					validateLoopRules(parentName, data, segmentValidationInfo);
			validateSegmentRules(parentName,data,segmentValidationInfo);
		}
		
		// Update the loopLink information used while validating for snip level 3 errors
		updateLoopLinkBalValidateinfo(parentName, data, segmentValidationInfo);
		for (int i = 0 ; i <  keys.length; i++) {
			// skipping the validation for undefined data.
			if("UnIdentified Data".equalsIgnoreCase(keys[i])) { 
				continue;
			}
			Object value = (Object)ValuesEmulator.get(data, keys[i]);
			if (value instanceof IData) {
				// For three or more level elements segment check (RGHADPESTBL-3572).
				if (!keys[i].startsWith(HIPAAConstants.NSLOOP)) {
					if(!nodeNameList.contains(keys[i]))
						nodeNameList.add(keys[i]);
				}
				validate(keys[i],(IData)value, data);
				nodeNameList.remove(keys[i]);
				// Validate HL Segment
				validateHL_Segment(keys[i], (IData) value, segmentValidationInfo);
			} else if (value instanceof IData[]) {
				IData[] values = (IData[])value;
				validateEnumerationSegment(keys[i],segmentValidationInfo,values);
				//Validate MaxUse case here
				validateMaxUseSegment(keys[i],segmentValidationInfo,values);
				for (int j = 0; j < values.length; j++) {
					// For three or more level elements segment check (RGHADPESTBL-3572).
					if (!keys[i].contains(HIPAAConstants.LOOP)) {
						if(!nodeNameList.contains(keys[i]))
							nodeNameList.add(keys[i]);
					}
					validate(keys[i],values[j],null);	
				}
				nodeNameList.remove(keys[i]);
			} else if (value instanceof String) {
				HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
				segmentValidationInfo.addDataElementInfo(dataElementInfo);
				validateField((String)value, getParentNode()+HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR+keys[i],data,dataElementInfo,parentSegment);
				// Update the snip 3 level validation information
				updateBalValidateinfo(getParentNode() + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + keys[i],
				        segmentValidationInfo, data, (String) value);
			} else if(value instanceof String[]) {
				String[] values = (String[])value;
				HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
				segmentValidationInfo.addDataElementInfo(dataElementInfo);
				validateEnumerationField(values.length, parentName+HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR+keys[i],dataElementInfo,data);
				for (int j = 0; j < values.length; j++) {
					validateField(values[j], parentName+HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR+keys[i],data,dataElementInfo,null);
				}
			}
		}
	}

	/**
	 * This method is used to update the loop related link information for the balance validation in the
	 * message and will be used to check for snip level 3 errors
	 * 
	 * @param data
	 * @param segmentName
	 * @param delimiters
	 * @return The created Hipaa string
	 */
	private boolean updateLoopLinkBalValidateinfo(String parentName, IData data,
	        HIPAASegmentValidationInfo segmentValidationInfo) {
		if (HipaaStringUtils.isEmpty(parentName)) {
			return false;
		}
		String nodeName = HIPAAUtils.processNamePrefix(parentName);
		String namePrefix = HIPAAUtils.getNamePrefix(parentName);
		// Get the validationInfrom the schema path
		HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(nodeName);
		// If it has balance validation info present
		// WMH-445: Ignoring validation for SNIP 3 if it is set to ignored in TPA.
		Map<String, List<String>> errorIDMap = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get("3") : null;
		//if (hipaaValidationInfo != null && hipaaValidationInfo.getHipaaBalanceValidationInfo() != null
		if (hipaaValidationInfo != null && hipaaValidationInfo.getHipaaBalanceValidationInfo() != null
				//&& !(errorIdList !=null)) {
				&& !(null != errorIDMap && errorIDMap.containsKey(HIPAAConstants.SNIP_ERR_SEVERITY_IGNORE) && errorIDMap.size() > 1)) {
			if (snipLevel3Validator == null) {
				snipLevel3Validator = new HIPAASNIPLevel3Validator();
			}
			// Loop Link information
			HashMap<String, LoopLinkInfo> loopLinkInfoMap =
			        hipaaValidationInfo.getHipaaBalanceValidationInfo().getLoopLinkInfoItemMap();
			Collection<LoopLinkInfo> allValues = loopLinkInfoMap.values();
			for (LoopLinkInfo obj : allValues) {
				String secondaryLoopLinkId = obj.getSecondaryLoopId();
				String secondarySegmentLinkName = obj.getSecondarySegmentId();
				String secondaryElementLinkName = obj.getSecondaryElementId();
				String primLoopLinkId = obj.getPrimaryLoopId();
				String primSegmentLinkName = obj.getPrimarySegmentName();
				String primElementLinkName = obj.getPrimaryElementName();
				String uniqueLinkId = obj.getUniqId();
				String formula = obj.getFormula();
				if (!HipaaStringUtils.isEmpty(formula) && formula.equals("SERVICE_LINE_CHARGE")) {
					// Directly validate the values within the loop
					// This formula is validated while parsing itself rather than delaying like other snip
					// level 3 errors it till the end
					HIPAASNIPLevel3ServiceLineValidator serviceLineValidator =
					        new HIPAASNIPLevel3ServiceLineValidator(parentName, data, segmentValidationInfo, obj,
					                hipaaMsgDelimiters, this.tpaTransaction);
					serviceLineValidator.validate();
					continue;
				}
				// Its a loop Link
				if (!HipaaStringUtils.isEmpty(secondaryLoopLinkId) && secondaryLoopLinkId.equals(nodeName)) {
					Object secondarySegmentDataObj =
					        (Object) ValuesEmulator.get(data, namePrefix + secondarySegmentLinkName);
					String[] allSegementValues = new String[500];
					//if (secondarySegmentData != null && secondarySegmentData instanceof IData) {
					if (secondarySegmentDataObj != null) {
						
						IData[] secondarySegmentDataArr = new IData[1];
						
						if (secondarySegmentDataObj instanceof IData[]) {
							secondarySegmentDataArr = (IData[]) secondarySegmentDataObj;
						} else if (secondarySegmentDataObj instanceof IData) {
							secondarySegmentDataArr[0] = (IData) secondarySegmentDataObj;
						}
													
						for (IData secondarySegmentData : secondarySegmentDataArr) {
							
							String segmentData =
							        convertToHipaa((IData) secondarySegmentData, secondarySegmentLinkName,
							                hipaaMsgDelimiters);
							String secondaryElemtData = null;
							if (HipaaStringUtils.isEmpty(secondaryElementLinkName)) {
							segmentData =
							        segmentData
							                .replaceAll(Character.toString(hipaaMsgDelimiters.getSegmentDelimiter()), "");
								allSegementValues =
							        segmentData.split("\\"
							                + Character.toString(hipaaMsgDelimiters.getDataElementDelimiter()));
							} else {
	
								secondaryElemtData =
								        ValuesEmulator.getString((IData) secondarySegmentData, namePrefix
								                + secondaryElementLinkName);
								allSegementValues[0] = secondaryElemtData;
							}
							IData primLoopLinkIdData = (IData) ValuesEmulator.get(data, namePrefix + primLoopLinkId);
							IData primSegmentLinkIdData = primLoopLinkIdData != null
									? (IData) ValuesEmulator.get(primLoopLinkIdData, namePrefix + primSegmentLinkName)
									: (IData) ValuesEmulator.get(data, namePrefix + primSegmentLinkName);

							if (primSegmentLinkIdData != null) {
							/*if (primSegmentLinkIdData != null) {
								IData primSegmentLinkIdData =
								        (IData) ValuesEmulator.get(primLoopLinkIdData, namePrefix + primSegmentLinkName);*/
								String primEementLinkIdDataValue =
								        ValuesEmulator.getString(primSegmentLinkIdData, namePrefix + primElementLinkName);
								snipLevel3Validator.updateLoopLinkDataMap(uniqueLinkId, primEementLinkIdDataValue,
								        allSegementValues);
								if (!HipaaStringUtils.isEmpty(formula)) {
									// If there is a formula, we need to create the HIPAABalanceValidationInfoElement
									// for the segment here itself,as we cannot link the information later
									String elemNodeName = HIPAAUtils.getXSDInfoLookupNodename(secondarySegmentLinkName, secondaryElementLinkName);
									HIPAAXSDValidationInfo hipaaSegmentValidationInfo = schemaValidationMap.get(elemNodeName);
									if (hipaaValidationInfo != null) {
										HIPAABalanceValidationInfo balanceValidInfo =
										        hipaaSegmentValidationInfo.getHipaaBalanceValidationInfo();
										Set<String> allKeys = balanceValidInfo.getSegmentInfoItemMap().keySet();
										for (String key : allKeys) {
											BalanceValidObj balanceValidObj = balanceValidInfo.getSegmentInfoItemMap().get(key);
											if (balanceValidObj.getSegmentInfo().equals(obj.getSecondaryLinkId())) {
												HIPAABalanceValidationInfoElement balanceValidInfoElem =
												        new HIPAABalanceValidationInfoElement(balanceValidObj,
												                secondaryElemtData);
												balanceValidInfoElem.setSegmentValidationInfo(segmentValidationInfo);
												balanceValidInfoElem.setTpaTransactioninfo(this.tpaTransaction);
												balanceValidInfoElem.setElementName(elemNodeName);
												balanceValidInfoElem.setHipaaData(segmentData);
												balanceValidInfoElem.setFormula(formula);
												snipLevel3Validator.addBalValInfo(balanceValidInfoElem);
												snipLevel3Validator.updatFormulaLinkMap(obj.getSecondaryLinkId(),
												        primEementLinkIdDataValue, balanceValidInfoElem);
											}
										}
		
									}
		
									return true;
								}
							}
						}
					}
				} else if (!HipaaStringUtils.isEmpty(primSegmentLinkName) && primSegmentLinkName.equals(nodeName)) {
					// Update the element level link
					if (secondarySegmentLinkName.equals(primSegmentLinkName)) {
						String primElementLinkIdDataValue =
						        ValuesEmulator.getString(data, namePrefix + primElementLinkName);
						String seconElemLinkIdDataValue =
						        ValuesEmulator.getString(data, namePrefix + secondaryElementLinkName);
						snipLevel3Validator.updateSegElemLinkDataMap(uniqueLinkId, primElementLinkIdDataValue,
						        seconElemLinkIdDataValue);

					}
				} else if (!HipaaStringUtils.isEmpty(primLoopLinkId) && !HipaaStringUtils.isEmpty(secondaryLoopLinkId)
				        && secondaryLoopLinkId.equals("ALL")) {
					// In the schema path it is mandatory to have the above condition as the first
					// bal_valid_info segment in order to create a loopValidator
					// This is the identifier for all elements in the loop
					IData primSegmentLinkIdData = (IData) ValuesEmulator.get(data, namePrefix + primSegmentLinkName);
					String primEementLinkIdDataValue =
					        ValuesEmulator.getString(primSegmentLinkIdData, namePrefix + primElementLinkName);
					snipLevel3Validator.setCreateAndSetCurrentLoopIdentifier(primEementLinkIdDataValue);
				}
			}
		}
		return false;
	}

	private void updateBalValidateinfo(String nodeName, HIPAASegmentValidationInfo segmentValidationInfo,
	        IData segmentData, String value) {
		nodeName = HIPAAUtils.processNamePrefix(nodeName);
		HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(nodeName);
		// WMH-445: Ignoring validation for SNIP 3 if it is set to ignored in TPA.
		Map<String, List<String>> errorIDMap = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get("3") : null;
		//if (hipaaValidationInfo != null && (ignoredSeverityLevelList != null && !ignoredSeverityLevelList.contains("3"))) {
		if (hipaaValidationInfo != null
				&& !(null != errorIDMap && errorIDMap.containsKey(HIPAAConstants.SNIP_ERR_SEVERITY_IGNORE) && errorIDMap.size() > 1)) { //&& !(errorIdList !=null)) {

			HIPAABalanceValidationInfo balanceValidInfo = hipaaValidationInfo.getHipaaBalanceValidationInfo();
			if (balanceValidInfo != null) {
				if (snipLevel3Validator == null) {
					snipLevel3Validator = new HIPAASNIPLevel3Validator();
				}
				Set<String> allKeys = balanceValidInfo.getSegmentInfoItemMap().keySet();
				for (String key : allKeys) {
					BalanceValidObj balanceValidObj = balanceValidInfo.getSegmentInfoItemMap().get(key);
					// Only create the HIPAABalanceValidationInfoElement if it is not created earlier
					// We would have created this object if it is a part of loop link information itself
					HashMap<String, HIPAABalanceValidationInfoElement> mapValues =
					        snipLevel3Validator.getForumlaLinkMapValues(balanceValidObj.getSegmentInfo());
					if (mapValues == null) {
						HIPAABalanceValidationInfoElement balanceValidInfoElem =
						        new HIPAABalanceValidationInfoElement(balanceValidObj, value);
						balanceValidInfoElem.setSegmentValidationInfo(segmentValidationInfo);
						balanceValidInfoElem.setTpaTransactioninfo(this.tpaTransaction);
						balanceValidInfoElem.setElementName(nodeName);
						balanceValidInfoElem.setFormula(balanceValidObj.getFormula());
						balanceValidInfoElem.setHipaaData(convertToHipaa(segmentData, nodeName, hipaaMsgDelimiters));
						snipLevel3Validator.addBalValInfo(balanceValidInfoElem);
					}
				}
			}
		}
	}

	private void validateHL_Segment(String segmentName, IData values, HIPAASegmentValidationInfo segmentValidationInfo) {
		String normalisedSegmentName = HIPAAUtils.processNamePrefix(segmentName);
		if (segmentValidationInfo != null && normalisedSegmentName.startsWith("HL_")) {
			String hl_SegmentData = convertToHipaa(values, segmentName, hipaaMsgDelimiters);
			HL_Segment hlSegment = new HL_Segment(hl_SegmentData, segmentName, hipaaMsgDelimiters);
			hlSegment.initialize();
			HIPAAHLSegmentValidator hlSegmentValidator =
			        validationInfo.getTransactionWrapper().getHipaaHLSegmentValidator();
			hlSegmentValidator.validate(hlSegment, segmentValidationInfo, validationInfo);
		}
	}

	private void validateMaxUseSegment(String parentName, HIPAASegmentValidationInfo segmentValidationInfo,
	        IData[] values) {
		// only take the keys from first occurrence and loop it over
		String[] keys = ValuesEmulator.getKeys(values[0]);
		for (int j = 0; j < keys.length; j++) {
			String fieldName = keys[j];
			String nodeName = HIPAAUtils.getXSDInfoLookupNodename(parentName, keys[j]); //parentName + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + keys[j];
			nodeName = HIPAAUtils.processNamePrefix(nodeName);
			HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(nodeName);
			if (hipaaValidationInfo != null) {
				HIPAAMaxUseFieldValidator maxUseValidator = ValidatorFactory.getHIPAAMaxUseFieldValidator();
				HipaaError hipaaError = maxUseValidator.validate(fieldName, values, hipaaValidationInfo);
				if (hipaaError != null) {
					HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
					segmentValidationInfo.addDataElementInfo(dataElementInfo);
					hipaaError.setSegmentName(nodeName);
					String fieldPosition = HIPAAValidationUtils.getFieldPosition(nodeName);
					hipaaError.setPosition(fieldPosition);
					dataElementInfo.setIindetifier(fieldPosition);
					dataElementInfo.getErrors().add(hipaaError);
				}
			}
		}

	}

	private void validateEnumerationField(int count,String nodeName, HIPAAValidationInfo info, IData segmentData) {
		nodeName = HIPAAUtils.processNamePrefix(nodeName);
		HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(nodeName);
		if(hipaaValidationInfo==null) {
			throw new HipaaException("Expected to find validation info for node with name " + nodeName);
		}
		HIPAASegmentCountValidator countValidator = ValidatorFactory.getCountValidator();
		HipaaError hipaaError = countValidator.validate(count, hipaaValidationInfo, HipaaElementType.DATA_ELEMENT);
		if(hipaaError!=null) {
			hipaaError.setSegmentName(nodeName);
			String fieldPosition = HIPAAValidationUtils.getFieldPosition(nodeName);
			hipaaError.setPosition(fieldPosition);
			info.setIindetifier(fieldPosition);
			hipaaError.setHipaaData(convertToHipaa(segmentData,nodeName,hipaaMsgDelimiters));
			info.getErrors().add(hipaaError);
		}
	}

	private void validateEnumerationSegment(String nodeName, HIPAAValidationInfo info,IData[] values) {
		nodeName = HIPAAUtils.processNamePrefix(nodeName);
		HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(nodeName);
		if(hipaaValidationInfo==null) {
			throw new HipaaException("Expected to find validation info for node with name " + nodeName);
		}
		HIPAASegmentCountValidator countValidator = ValidatorFactory.getCountValidator();

		HipaaError hipaaError = countValidator.validate(values.length, hipaaValidationInfo, HipaaElementType.SEGMENT);
		// WMH-372 : Updated the idata hashcode method dependency with System class method.
		Integer segmentNumber = segmentNumberMap.get(System.identityHashCode(values[0]));
		if(hipaaError!=null) {
			if(nodeName.startsWith("Loop")) {
				IData iData = values[0];
				String key  = ValuesEmulator.getKeys(iData)[0];				
				nodeName = HIPAAUtils.getXSDInfoLookupNodename(nodeName, HIPAAUtils.processNamePrefix(key));
			}
			hipaaError.setSegmentName(nodeName);
			hipaaError.setPosition(segmentNumber.toString());
			info.getErrors().add(hipaaError);
		}
	}

	private void validateSegmentRules(String segmentName, IData data, HIPAASegmentValidationInfo segmentInfo) {
		String initalSegmentData = convertToHipaa(data,segmentName,hipaaMsgDelimiters);			
		if(initalSegmentData == null || initalSegmentData.trim().length()==0||data == null) { 
			return;
		}
		
		segmentName = HIPAAUtils.processNamePrefix(segmentName);
		HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(segmentName);		
		  if (hipaaValidationInfo == null) {
			  logger.logDebug(1000,  "Warning- Validation info not found for segmentName " + segmentName+ ", skipping validation."); 
			  return;
		  }
		 
		HIPAASegmentRules segmentRules = hipaaValidationInfo.getSegmentRules();
		
		if(segmentRules == null || (segmentRules.getRules().size()==0 && segmentRules.getFieldInfoRules().size() == 0)) {
			return;
		}

		List<HIPAARuleInfo> rules = segmentRules.getRules();

		for (int i = 0; i < rules.size(); i++) {
			HIPAARuleInfo ruleInfo = rules.get(i);
			String snipLevel = ruleInfo.getSNIPLevel();
			
			//if (!HipaaStringUtils.isEmpty(snipLevel) && ignoredSeverityLevelList!= null && ignoredSeverityLevelList.contains(snipLevel)) {
			Map<String, List<String>> errorIDMap = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get(snipLevel) : null;
			//List<String> errorIdList = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get(snipLevel) : null;
			//if (!HipaaStringUtils.isEmpty(snipLevel) && errorIdList !=null && errorIdList.isEmpty()) {
			if (checkIfSNIPIsIgnored(errorIDMap)) {
				continue;
			}
			String category = ruleInfo.getCategory();
			if(category == null) {
				throw new HipaaException("Catagory is mandatory for rule info for the element " + hipaaValidationInfo.getSchemaNode());
			}
			HIPAASegmentValidator segmentValidator = getRuleValidator(category);
			segmentValidator.setMessageDelimiters(hipaaMsgDelimiters);
			segmentValidator.setHIPAASegmentValidationInfo(segmentInfo);
			segmentValidator.setTpaTransaction(this.tpaTransaction);
			HipaaError error = segmentValidator.validate(data, ruleInfo,hipaaValidationInfo);
			if(error!=null) {
				String convertedHipaaData = convertToHipaa(data,segmentName,hipaaMsgDelimiters);
				//For Segment rules, there is no particular data which is failing, it is the cross segment rules which are failing, so hipaa data and field data are same.
				error.setHipaaData(convertedHipaaData);
				error.setTPAInfo(this.tpaTransaction);
				error.setSnipLevel(getSnipLevelForSegment(hipaaValidationInfo, ruleInfo, error));
				String childName = error.getSegmentName();
				String fullName = HIPAAUtils.getXSDInfoLookupNodename(segmentName, childName);
				error.setSegmentName(fullName);
				String absolutePath = HIPAAUtils.processNamePrefix(getParentNode()) + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + childName;
 				error.setXsdLookupKey(absolutePath);
 				error.setSituationalTriggerElement(HIPAAUtils.processNamePrefix(getParentNode()) + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + error.getSituationalTriggerElement());
				HIPAAXSDValidationInfo hipaaxsdValidationInfo = schemaValidationMap.get(fullName);
				error.setXsdInfo(hipaaxsdValidationInfo);
				HIPAADataElementValidationInfo dataInfo = new HIPAADataElementValidationInfo(error.getPosition());
				if (HIPAAValidationUtils.isSubFieldIData(fullName)) {
					HIPAAComponentValidationInfo compInfo = new HIPAAComponentValidationInfo(error.getPosition());
					compInfo.getErrors().add(error);
					dataInfo.getComponentInfoList().add(compInfo);
					dataInfo.setIindetifier(HIPAAValidationUtils.getFieldPosition(fullName
							.substring(0,fullName.lastIndexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) - 2)));
				} else {
					dataInfo.getErrors().add(error);
				}
				segmentInfo.getDataElementInfoList().add(dataInfo);
			}			
		}
		
		// validate field spcecific rules
		
		validateFieldInfoRules(data, hipaaValidationInfo, segmentInfo, segmentName);
		
	}

	private void validateFieldInfoRules(IData data, HIPAAXSDValidationInfo hipaaValidationInfo, HIPAASegmentValidationInfo segmentInfo, String segmentName) {
		// Validating field specific rules at segment level
		HIPAASegmentRules segmentRules = hipaaValidationInfo.getSegmentRules();
		if (segmentRules == null || segmentRules.getFieldInfoRules().size() == 0) 
			return;
		List<FieldInfo> filedInfoRules = segmentRules.getFieldInfoRules();
		for (int i = 0; i < filedInfoRules.size(); i++) {
			FieldInfo ruleInfo = filedInfoRules.get(i);
			String snipLevel = ruleInfo.getSNIPLevel();
			//if (!HipaaStringUtils.isEmpty(snipLevel) && ignoredSeverityLevelList!= null && ignoredSeverityLevelList.contains(snipLevel)) {
			Map<String, List<String>> errorIDMap = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get(snipLevel) : null;
			// List<String> errorIdList = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get(snipLevel) : null;
			//if (!HipaaStringUtils.isEmpty(snipLevel) && errorIdList !=null && errorIdList.isEmpty()) {
			if (checkIfSNIPIsIgnored(errorIDMap)) {
				continue;
			}
			String category = ruleInfo.getCategory();
			if(category == null) {
				throw new HipaaException("Catagory is mandatory for rule info for the element " + hipaaValidationInfo.getSchemaNode());
			}
			HIPAASegmentValidator segmentValidator = getRuleValidator(category);
			segmentValidator.setMessageDelimiters(hipaaMsgDelimiters);
			segmentValidator.setHIPAASegmentValidationInfo(segmentInfo);
			segmentInfo.setSegmentName(segmentName);
			segmentValidator.setTpaTransaction(this.tpaTransaction);
			segmentValidator.validate(data, ruleInfo,hipaaValidationInfo);
		}
	}

	private void validateLoopRules(String segmentName, IData data, HIPAASegmentValidationInfo segmentInfo) {
		String initalSegmentData = convertToHipaa(data, segmentName, hipaaMsgDelimiters);

		if (initalSegmentData == null || initalSegmentData.trim().length() == 0 || data == null) {
			return;
		}
		segmentName = HIPAAUtils.processNamePrefix(segmentName);
		HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(segmentName);
		if (hipaaValidationInfo != null) {
			HIPAARuleInfo ruleInfo = hipaaValidationInfo.getRuleInfo();
			if (ruleInfo != null) {
				String category = ruleInfo.getCategory();
				String snipLevel = ruleInfo.getSNIPLevel();
				//if (!HipaaStringUtils.isEmpty(snipLevel) && ignoredSeverityLevelList != null && ignoredSeverityLevelList.contains(snipLevel)) {
				Map<String, List<String>> errorIDMap = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get(snipLevel) : null;
				// List<String> errorIdList = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get(snipLevel) : null;
				if (checkIfSNIPIsIgnored(errorIDMap)) { // errorIdList !=null && errorIdList.isEmpty()) {
					return;
				}
				
				if (category == null) {
					throw new HipaaException("Catagory is mandatory for rule info for the element "
							+ hipaaValidationInfo.getSchemaNode());
				}
				// TODO need to remove as this will be handled as part of SNIP level 4 error
				// and handled in trunk already
				if ("LoopRequired".equals(category)) {
					return;
				}
				HIPAASegmentValidator segmentValidator = getRuleValidator(category);
				if (segmentValidator instanceof HIPAAFieldContentValidator) {
					// Since HipaaFieldcontentValidator returns list of hippa error,
					// logging error is handle in that specific rule only
					HIPAAFieldContentValidator fieldContentValidator = (HIPAAFieldContentValidator) segmentValidator;
					fieldContentValidator.setSegmentInfo(validationInfo, segmentNumberMap, this.tpaTransaction);
					fieldContentValidator.setParentNode(HIPAAUtils.processNamePrefix(getParentNode()));
					fieldContentValidator.validate(data, ruleInfo, hipaaValidationInfo);
				} else {
					segmentValidator.validate(data, ruleInfo, hipaaValidationInfo);
					// In future if rule is returning only one error, Handle logging error here
				}
			}
		}

	}
	private static String getSnipLevelForSegment(HIPAAXSDValidationInfo hipaaValidationInfo, HIPAARuleInfo ruleInfo,
	        HipaaError error) {
		HIPAAErrorListInfo errorListInfo = hipaaValidationInfo.gethipaaErrorListInfo();
		String defaultSnipLevel = HIPAAErrorCodes.getErrorCodeCategoey(error.getErrorCode()).getSnipLevel();
		if (errorListInfo != null) {
			if (!HipaaStringUtils.isEmpty(errorListInfo.getSnipLevel(error.getErrorCode()))) {
				defaultSnipLevel = errorListInfo.getSnipLevel(error.getErrorCode());
			}
		}
		// ruleinfo's snip level will over-ride the errorInfo list snip level
		if (ruleInfo != null && ruleInfo.getSNIPLevel() != null && ruleInfo.getSNIPLevel().trim().length() != 0) {
			defaultSnipLevel = ruleInfo.getSNIPLevel();
		}
		return defaultSnipLevel;
	}

	public static String getSnipLevelForField(HIPAAXSDValidationInfo info, HipaaError error) {
		return getSnipLevelForSegment(info, null, error);
	}

	private HIPAASegmentValidator getRuleValidator(String catagory) {
		return (HIPAASegmentValidator)ValidatorFactory.getValidator(catagory);
	}
	
	private void validateField(String data, String nodeName, IData segmentData, HIPAADataElementValidationInfo validationInfo, IData parentSegment) {
		// TODO :- differentiaite between data element and subfields.
		// skipping validation is fields is null, or empty length. Ideally it should not contain such values.
		if(data == null || data.length()==0) {
			return;
		}

		nodeName = HIPAAUtils.processNamePrefix(nodeName);
		HIPAAXSDValidationInfo hipaaValidationInfo = schemaValidationMap.get(nodeName);
		if (hipaaValidationInfo == null) { 
			logger.logDebug(1000,  "Warning- Validation info not found for nodeName " + nodeName+ ", skipping validation."); 
			return;
		}
		 
		HIPAARuleInfo ruleInfo = hipaaValidationInfo.getRuleInfo();
		String snipLevel = ruleInfo != null ? ruleInfo.getSNIPLevel() : null;

		Map<String, RuleValidator> map = ValidatorFactory.getFieldValidatorInstanceMap();
		Set<Entry<String, RuleValidator>> entrySet = map.entrySet();
		String originalNodeName = nodeName;
		for (Entry<String, RuleValidator> entry : entrySet) {			
			RuleValidator ruleValidator = entry.getValue();
			// TODO need to make snip level check for ignored errors generic as off now not checking snip 1 and 2.
			if (ruleValidator instanceof HIPAACodeSourceValidator) {			
				//if (!HipaaStringUtils.isEmpty(snipLevel) && ignoredSeverityLevelList != null && ignoredSeverityLevelList.contains(snipLevel)) {
				Map<String, List<String>> errorIDMap = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get("5") : null;
				// List<String> errorIdList = this.ignoredSeverityLevelListMap!= null ? this.ignoredSeverityLevelListMap.get(snipLevel) : null;
				if (checkIfSNIPIsIgnored(errorIDMap) ) { //errorIdList !=null && errorIdList.isEmpty()) {
					continue;
				}
			}
			if(ruleValidator instanceof FieldValidator) {
				HipaaError error = null;
				if (ruleValidator instanceof HIPAAImplFieldFormatValidator) {
					synchronized (lock) {
						HIPAAImplFieldFormatValidator implFldFormtValidtor = (HIPAAImplFieldFormatValidator) ruleValidator;
						implFldFormtValidtor.setSegmentInfo(originalNodeName, validationInfo, segmentNumberMap,
								this.tpaTransaction, hipaaMsgDelimiters, segmentData, parentSegment);
						error = ((FieldValidator) ruleValidator).validate(data, hipaaValidationInfo);
						ruleValidator = null;
					}
				} else {
					error = ((FieldValidator) ruleValidator).validate(data, hipaaValidationInfo);
				}
				
				if(error!=null) {
					HIPAAComponentValidationInfo compInfo = null;			
					//check weather error occurred for sub fields if subfield then change segment data and node name to parent as current data will have IDATA for subfields
					if(parentSegment != null && HIPAAValidationUtils.isSubFieldIData(nodeName)){
						segmentData = parentSegment; // since segment data is wrong for subfield errors it will display segment wrongly passing parent data for subfield errors
						nodeName = HIPAAValidationUtils.gerParentName(nodeName); // change it to parent as we are constructing parent node to report error
						compInfo = new HIPAAComponentValidationInfo();
						compInfo.setIindetifier(HIPAAValidationUtils.getFieldPosition(originalNodeName));
						validationInfo.setIindetifier(HIPAAValidationUtils.getFieldPosition(originalNodeName.substring(0,
								originalNodeName.lastIndexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR)-1)));
					}
					error.setHipaaData(convertToHipaa(segmentData, nodeName, hipaaMsgDelimiters));
					error.setTPAInfo(this.tpaTransaction);
					error.setSnipLevel(getSnipLevelForField(hipaaValidationInfo, error));
					error.setSegmentName(originalNodeName);
					error.setXsdInfo(hipaaValidationInfo);
					String fieldPosition = HIPAAValidationUtils.getFieldPosition(originalNodeName);
					error.setPosition(fieldPosition);
					
					if (compInfo != null) {
						compInfo.getErrors().add(error);
						validationInfo.getComponentInfoList().add(compInfo);
					} else {
						validationInfo.getErrors().add(error);
						if (validationInfo.getIdentifier() == null)
							validationInfo.setIindetifier(fieldPosition);
					}
					// only used fields are to be validated for all levels of validation.
					if(HIPAAErrorCodes.ERROR_HIPAA_NOT_USED.equals(error.getErrorCode())) {
						return;
					}
				}
			}
			nodeName = originalNodeName;
		}
	}


	/**
	 * This API is used to convert a given idata segment to a properly formatted string with the given delimiters
	 * @param data
	 * @param segmentName
	 * @param delimiters
	 * @return The created Hipaa string
	 */
	public static String convertToHipaa(IData data,String segmentName,HipaaMessageDelimiters delimiters) {

		//Segmentname is of the form parentname_fieldname
		if(segmentName.contains(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR))
		{
			// For three or more level elements segment check (RGHADPESTBL-3572).
			String identifiers[] = segmentName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
			segmentName = identifiers[identifiers.length - 2];
		}
		IData segmentToCreate = IDataFactory.create();
		ValuesEmulator.put(segmentToCreate, segmentName, data);
		OutboundParser parser = new OutboundParser(segmentToCreate,delimiters);
		HipaaMessage msg = parser.parseIData();
		return msg.getHipaaMsg();

	}
	
	private String getParentNode() {
		String parentNodes = "";
		for(String node: nodeNameList) {
			parentNodes = parentNodes + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + node;
		}

		return parentNodes.startsWith(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) ? parentNodes.substring(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR.length()) : parentNodes;
	}

	private boolean checkIfSNIPIsIgnored(Map<String, List<String>> errorIDMap) {
		return ((null != errorIDMap && errorIDMap.containsKey(HIPAAConstants.SNIP_ERR_SEVERITY_IGNORE) && errorIDMap.size() == 1)) ;
	}
}
