package com.softwareag.estd.hipaa.validation.info;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.w3c.dom.Node;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.data.IData;

public class HIPAAValidationUtils {
	
	private HIPAAValidationUtils() {
		super();
	}

	public static Set<HipaaError> getErrors(HIPAATransactionValidationInfo info) {
		
		Set<HipaaError> errors = info.getErrors();
		HashSet<HipaaError> hashSet = new HashSet<HipaaError>();
		hashSet.addAll(errors);
		
		List<HIPAASegmentValidationInfo> segmentInfoList = info.getSegmentInfoList();
		for (HIPAASegmentValidationInfo hipaaSegmentValidationInfo : segmentInfoList) {
			hashSet.addAll(hipaaSegmentValidationInfo.getErrors());
			List<HIPAADataElementValidationInfo> dataElemenList = hipaaSegmentValidationInfo.getDataElementInfoList();
			for (HIPAADataElementValidationInfo hipaaDataInfo : dataElemenList) {
				hashSet.addAll(hipaaDataInfo.getErrors());
				List<HIPAAComponentValidationInfo> componentInfoList = hipaaDataInfo.getComponentInfoList();
				for (HIPAAComponentValidationInfo componentValidationInfo : componentInfoList) {
					hashSet.addAll(componentValidationInfo.getErrors());
				}
			}
		}
		hashSet.remove(null);
		return hashSet;
	}
	
	public static String getFieldPosition(String name) {
		// case for field data
		if (name == null || name.length() < 3) {
			return name;
		}

		if (name.indexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) != -1) {
			// For three or more level elements segment check (RGHADPESTBL-3572).
			String identifiers[] = name.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
				
			if (identifiers.length > 2)
				name = identifiers[identifiers.length - 1];
			else 
				name = identifiers[1];
		}

		String position = "-1";
		if (name.indexOf("__") != -1) {
			String[] data = name.split("__");
			position = data[0].substring(data[0].length() - 2, data[0].length());
		} else if (name.startsWith("Field")) {
			String[] data = name.split(HIPAAConstants.FIELD_NAME_EXTRACTOR);
			if (data != null) {
				// e.g Field_01_1 - here field position will be third element in data array.
				//	   Field_03   - here field position will be second element in data array..
				position = data.length > 2 ? data[2] : data[1];
			}
			
		}// case for sub fields
		else if (name.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR) != -1) {
			String[] data = name.split(HIPAAConstants.FIELD_NAME_EXTRACTOR);
			// e.g SV104__ServiceUnitCount - here field position will be computed from first element in data array.
			//     SV101_02_ProcedureCode  - here field postion will be second element in data array.
			//     SV107_CompositeDiagnosisCodePointer_2400 - here field position will be computed from first element in data array.
			String tempPos = data[0].substring(data[0].length() - 2, data[0].length());
			position = data.length > 2 && HipaaStringUtils.isInteger(data[1]) ? data[1] : tempPos;
		} else if (name.matches(".*\\D+.*")) { //For pattern INS12, NM102 etc. where INS and NM1 are segment names
			// Retrieving the element position from the element name.			
			for(String segment : HIPAAConstants.SEGMENT_NAMES) {
				if(name.startsWith(segment) && name.indexOf(segment) ==0) {
					position = name.substring(segment.length());		
					break;
				}
			}
		}
		if (position.isEmpty() || Character.isAlphabetic(position.toCharArray()[0])) {
			position = "-1";
		}

		return position;
		// cannot throw error as the position will be null for not used fields.
		// throw new HipaaException("not able to get the position for the field with name " + name);
	}
/**
 * method to check weather the field is subfield or not
 * @param name is node name to check weather error occurred for subfield or not
 * @return
 */
	public static boolean isSubFieldIData(String name) 
	{
		// case for field data
		if (name == null || name.length() < 3) {
			return false;
		}

		if (name.indexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) != -1) 
		{
			String identifiers[] = name.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
				// nodeName should contain 2 or more %% for Subfields
			if(identifiers.length > 2)
				name = identifiers[identifiers.length - 1];
			else 
				return false;
		
			if(name.indexOf("__") != -1) {
				return false;
			} // case for sub fields if it is subfield must contain _ eg: SLN05_02
			else if( name.indexOf(HIPAAConstants.FIELD_NAME_EXTRACTOR) != -1) {
				return true;
			} 
		}
		
		return false;		
	}
	/**
	 *  get the parent name from node name to construct hipaa node for child node errors
	 * @param nodeName
	 * @return
	 */
	public static String gerParentName(String nodeName) {
		if (nodeName != null && nodeName.indexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) != -1) {
			String identifiers[] = nodeName.split(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR);
			if(identifiers.length > 2){
				return identifiers[0];
			}
		}
		return nodeName;
	}
	
	public static String getKeyValueForBalValidation(String segInfo, Node uniqIdItem) {
		if (uniqIdItem == null) {
			return segInfo;
		}
		return segInfo + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + uniqIdItem.getNodeValue();
	}

	public static String getKeyValueForBalValidation(String segmentInfo, String uniqueId) {
		if (HipaaStringUtils.isEmpty(uniqueId)) {
			return segmentInfo;
		}
		return segmentInfo + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR + uniqueId;
	}
	
	public static void updateDataElementError(HipaaError error, HIPAAXSDValidationInfo hipaaValidationInfo, String nodeName,
			IData parentData, IData segmentData, HIPAADataElementValidationInfo validationInfo, TPATransactionInfo tpaInfo, HipaaMessageDelimiters hipaaMsgDelimiters) {
		nodeName = HIPAAUtils.processNamePrefix(nodeName);
		String originalNodeName = nodeName;
		if (error != null) {
			HIPAAComponentValidationInfo compInfo = null;
			// check weather error occurred for sub fields if subfield then change segment
			// data and node name to parent as current data will have IDATA for subfields
			if (parentData != null && HIPAAValidationUtils.isSubFieldIData(nodeName)) {
				segmentData = parentData; // since segment data is wrong for subfield errors it will display segment
											// wrongly passing parent data for subfield errors
				nodeName = HIPAAValidationUtils.gerParentName(nodeName); // change it to parent as we are constructing
																			// parent node to report error
				compInfo = new HIPAAComponentValidationInfo();
				compInfo.setIindetifier(HIPAAValidationUtils.getFieldPosition(originalNodeName));
				validationInfo.setIindetifier(HIPAAValidationUtils.getFieldPosition(originalNodeName.substring(0,
						originalNodeName.lastIndexOf(HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR) - 1)));
			}
			error.setHipaaData(HipaaValidationProcessor.convertToHipaa(segmentData, nodeName, hipaaMsgDelimiters));
			error.setTPAInfo(tpaInfo);
			error.setSnipLevel(HipaaValidationProcessor.getSnipLevelForField(hipaaValidationInfo, error));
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
		}
	}
}
