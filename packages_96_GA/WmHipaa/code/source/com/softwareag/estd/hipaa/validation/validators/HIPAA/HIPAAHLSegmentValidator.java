package com.softwareag.estd.hipaa.validation.validators.HIPAA;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.envelopes.HL_Segment;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;

public class HIPAAHLSegmentValidator {
	private Map<String, Map<HL_Segment, List<HL_Segment>>> hlIdList = null;

	public HipaaError validate(HL_Segment hlSegment, HIPAASegmentValidationInfo segmentValidationInfo,
	        HIPAATransactionValidationInfo transactionValidationInfo) {
		HipaaError hipaaError = null;
		String hlId = hlSegment.getHierarchIdNb();
		String parentId = hlSegment.getParentId();
		String invalidParentMsg = LoggerFactory.getValidationLogger().getMessage(5008, hlId);
		if (hlIdList == null) {
			if (parentId != null && !parentId.isEmpty()) {
				updateWithError(hlSegment, segmentValidationInfo, transactionValidationInfo, invalidParentMsg,
				        HIPAAErrorCodes.ERROR_INVALID_HL_PARENT);
			}
			hlIdList = new HashMap<>();
			Map<HL_Segment, List<HL_Segment>> hlSegmentMap = new HashMap<>();
			hlSegmentMap.put(hlSegment, new ArrayList<HL_Segment>());
			hlIdList.put(hlId, hlSegmentMap);
		} else {
			//We found another root HL_segment
			if(parentId == null || parentId.isEmpty()){
				if (hlIdList.get(hlId) != null) {
					updateWithError(hlSegment, segmentValidationInfo, transactionValidationInfo, invalidParentMsg,
					        HIPAAErrorCodes.ERROR_INVALID_HL_PARENT);
				}
				Map<HL_Segment, List<HL_Segment>> hlSegmentMap = new HashMap<>();
				hlSegmentMap.put(hlSegment, new ArrayList<HL_Segment>());
				hlIdList.put(hlId, hlSegmentMap);
			} else
			// If parentId is already present
			if (hlIdList.containsKey(parentId)) {
				// check parent's hierarchical child code is "1"
				Map<HL_Segment, List<HL_Segment>> hlSegmentMap = hlIdList.get(parentId);
				Set<HL_Segment> allKeys = hlSegmentMap.keySet();
				HL_Segment parentHLSeg = allKeys.iterator().next();
				List<HL_Segment> childMap = hlSegmentMap.get(parentHLSeg);
				if (HipaaStringUtils.isEmpty(parentHLSeg.getHierarchChildCode())
				        || !parentHLSeg.getHierarchChildCode().equals("1")) {
					// Add it as children
					childMap.add(hlSegment);
					Map<HL_Segment, List<HL_Segment>> hlChildSegmentMap = new HashMap<>();
					hlChildSegmentMap.put(hlSegment, new ArrayList<HL_Segment>());
					hlIdList.put(hlId, hlChildSegmentMap);
					// Lets create an error and update it
					String invalidSubordinateChildMsg =
					        LoggerFactory.getValidationLogger().getMessage(5009, parentId,
					                parentHLSeg.getHierarchChildCode());
					return updateWithError(hlSegment, segmentValidationInfo, transactionValidationInfo,
					        invalidSubordinateChildMsg, HIPAAErrorCodes.ERROR_INVALID_HL_PARENT_CHILD_CODE);
				}
				// Add it as children
				childMap.add(hlSegment);
				Map<HL_Segment, List<HL_Segment>> hlChildSegmentMap = new HashMap<>();
				hlChildSegmentMap.put(hlSegment, new ArrayList<HL_Segment>());
				hlIdList.put(hlId, hlChildSegmentMap);
			} else {
				Map<HL_Segment, List<HL_Segment>> hlChildSegmentMap = new HashMap<>();
				hlChildSegmentMap.put(hlSegment, new ArrayList<HL_Segment>());
				hlIdList.put(hlId, hlChildSegmentMap);
				// At this point either we can throw an error or we can continue updating the list
				return updateWithError(hlSegment, segmentValidationInfo, transactionValidationInfo, invalidParentMsg,
				        HIPAAErrorCodes.ERROR_INVALID_HL_PARENT);
			}
		}
		return hipaaError;
	}

	private HipaaError updateWithError(HL_Segment hlSegment, HIPAASegmentValidationInfo segmentValidationInfo,
	        HIPAATransactionValidationInfo transactionValidationInfo, String msg, String errorCode) {
		HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
		segmentValidationInfo.addDataElementInfo(dataElementInfo);
		String fieldPosition = HIPAAValidationUtils.getFieldPosition("2");
		String snipLevel = HIPAAErrorCodes.getErrorCodeCategoey(HIPAAErrorCodes.ERROR_INVALID_HL_PARENT).getSnipLevel();
		HipaaError hipaaError =
		        HIPAAErrorUtils.createError(transactionValidationInfo, errorCode, snipLevel, msg,
		                hlSegment.getParentId(), hlSegment.getSegmentData(), hlSegment.getSegmentName(), fieldPosition);
		dataElementInfo.setIindetifier(fieldPosition);
		dataElementInfo.getErrors().add(hipaaError);
		return hipaaError;
	}
}
