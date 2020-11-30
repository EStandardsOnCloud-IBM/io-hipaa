package com.softwareag.estd.hipaa.validation.validators.HIPAA.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAXSDValidationInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.HIPAASegmentValidationUtils;
import com.wm.data.IData;
import com.wm.data.IDataCursor;
import com.wm.data.IDataFactory;
import com.wm.data.IDataUtil;
import com.wm.data.ValuesEmulator;

public class HIPAAFieldContentValidator extends HIPAASegmentValidator {
	static IData initialData;
	static Map<Integer, Integer> segmentNumberMap;

	private static HIPAATransactionValidationInfo validateInfo;
	private static TPATransactionInfo tpaInfo;
	private static String parentNode;

	@Override
	public HipaaError validate(IData data, HIPAARuleInfo ruleInfo, HIPAAXSDValidationInfo hipaaValidationInfo) {
		initialData = data;
		IData ruleFieldValuesIdata = HIPAASegmentValidationUtils.createRuleFieldsDetailsIdata(data, ruleInfo);
		return validateRuleSyntax(ruleFieldValuesIdata, data, ruleInfo, hipaaValidationInfo);
	}

	private HipaaError validateRuleSyntax(IData ruleFieldValuesIdata, IData data, HIPAARuleInfo ruleInfo,
			HIPAAXSDValidationInfo hipaaValidationInfo) {
		String syntax = ruleInfo.getSyntax();

		if (syntax == null) {
			throw new HipaaException("syntax is mandatory for situational required rule " + ruleInfo.getXsdNode());
		}

		// Validating field value depending on other segment fields count.
		// Example SV107 and SV311 depending on HI_HealthCareDiagnosisCode_2300 fields
		// count.
		String formula = ruleInfo.getFormula();
		if (formula != null && formula.startsWith("Field_Range_Validation")) {
			List<String> ruleFields = HIPAASegmentValidationUtils.getRuleFields(syntax);

			if (ruleFields.isEmpty()) {
				throw new HipaaException("at least one rule info is required " + ruleInfo.getXsdNode());
			}
			if (ruleFieldValuesIdata == null) {
				return null;
			}
			String[] fieldKeys = ValuesEmulator.getKeys(ruleFieldValuesIdata);
			IData field[] = new IData[fieldKeys.length];
			List<IData> listOfFields = new ArrayList<IData>();
			for (int i = 0; i < fieldKeys.length; i++) {
				Object fieldValue = (Object) ValuesEmulator.get(ruleFieldValuesIdata, fieldKeys[i]);
				if (fieldValue != null) {
					if (i ==0 && fieldValue instanceof IData) {
						field[i] = (IData) fieldValue;
						//listOfFields.add(field[i]);
					} else if (i == 1 && fieldValue instanceof IData) {
						//field[i] = (IData) fieldValue;
						listOfFields.add((IData)fieldValue);
					}else if (fieldValue instanceof IData[]) {
						IData[] fieldList = (IData[]) fieldValue;
						for (IData fields : fieldList) {
							listOfFields.add(fields);
						}
					}
				}
			}
			Map<String, String> syntaxFieldMap = ruleInfo.getSyntaxFieldMap();
			field = removeNullValues(field);
			//if (field != null && !listOfFields.isEmpty()) {
			if (!listOfFields.isEmpty()) {
				fieldRangeValidation(field, listOfFields, hipaaValidationInfo, syntaxFieldMap);
			}
		}
		return null;
	}

	private void fieldRangeValidation(IData[] field, List<IData> listOfFields,
			HIPAAXSDValidationInfo hipaaValidationInfo, Map<String, String> syntaxFieldMap) {
		String fieldName = syntaxFieldMap.get("Field_02");
		String segmentName = null;
		if (fieldName.indexOf("%%") != -1) {
			segmentName = fieldName.substring(0, fieldName.lastIndexOf("%%"));
		} else {
			segmentName = fieldName;
		}
		List<IData> data = HIPAASegmentValidationUtils.getSegmentsData(initialData, segmentName);
		IData[] segmentListIdata = new IData[data.size()];
		segmentListIdata = data.toArray(segmentListIdata);
		int fieldCount = field != null ? getFieldCountFromSegment(field[0]) : 0;
		IData[] fieldListIdata = new IData[listOfFields.size()];

		fieldListIdata = listOfFields.toArray(fieldListIdata);
		for (int i = 0; i < fieldListIdata.length; i++) {
			List<Integer> compositeFieldValues = getCompositeFieldValues(fieldListIdata[i]);
			if (compositeFieldValues != null) {
				checkCompositeFieldinValidRange(fieldCount, segmentListIdata[i], compositeFieldValues, hipaaValidationInfo,
					fieldName);
			}
		}

	}

	public static void checkCompositeFieldinValidRange(int fieldCount, IData segmentListIdata,
			List<Integer> compositeFieldVlaues, HIPAAXSDValidationInfo hipaaValidationInfo, String fieldName) {
		int i = 0;
		HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
		for (int compositeFieldValue : compositeFieldVlaues) {
			i++;
			if (compositeFieldValue > fieldCount) {
				updateComponentError(hipaaValidationInfo,dataElementInfo, fieldCount, segmentListIdata, compositeFieldValue, i, fieldName);
			}
		}

	}

	private static void updateComponentError(HIPAAXSDValidationInfo hipaaValidationInfo, HIPAADataElementValidationInfo dataElementInfo, int fieldCount, IData segmentIdata,
			int compositeFieldValue, int compositeFieldPos, String fieldName) {
		HipaaMessageDelimiters hipaaMsgDelimiters = new HipaaMessageDelimiters();
		String errorFieldName = null;
		HIPAARuleInfo ruleInfo = hipaaValidationInfo.getRuleInfo();
		if (fieldName.indexOf("%%") != -1) {
			errorFieldName = fieldName.substring(fieldName.lastIndexOf("%%") + 2);
		} else {
			errorFieldName = fieldName;
		}
		String errorFieldValue = String.valueOf(compositeFieldValue);
		String fieldPosition = HIPAAValidationUtils.getFieldPosition(errorFieldName);
		String segmentData = HipaaValidationProcessor.convertToHipaa(segmentIdata, fieldName, hipaaMsgDelimiters);
		String errMsg = LoggerFactory.getValidationLogger().getMessage(9055, errorFieldName, fieldCount);

		HipaaError hipaaError = HIPAAErrorUtils.createError(HIPAAErrorCodes.ERROR_HIPAA_FIELD_CONTENT,
				ruleInfo.getSNIPLevel(), errMsg, errorFieldValue, segmentData, fieldName, fieldPosition,
				hipaaValidationInfo);
		HIPAAComponentValidationInfo compElementInfo = new HIPAAComponentValidationInfo();
		compElementInfo.setIindetifier(""+ compositeFieldPos);
		hipaaError.setXsdLookupKey(parentNode + HIPAAConstants.PARENT_CHILD_FIELD_NAME_SEPERATOR
				+ HIPAAUtils.stripLoopInSegmentName(fieldName));
		compElementInfo.getErrors().add(hipaaError);
		
		hipaaError.setXsdInfo(hipaaValidationInfo);
		hipaaError.setTPAInfo(tpaInfo);
		dataElementInfo = new HIPAADataElementValidationInfo(hipaaError.getPosition());
		//dataElementInfo.setIindetifier(hipaaError.getPosition());
		dataElementInfo.getComponentInfoList().add(compElementInfo);
		Integer segmentNumber = segmentNumberMap.get(System.identityHashCode(segmentIdata));
		HIPAASegmentValidationInfo segmentValidationInfo = new HIPAASegmentValidationInfo("" + segmentNumber);
		segmentValidationInfo.getDataElementInfoList().add(dataElementInfo);
		validateInfo.addSegmentInfo(segmentValidationInfo);
	}

	public static int getFieldCountFromSegment(IData segmenData) {
		String[] keys = ValuesEmulator.getKeys(segmenData);
		int count = 0;
		for (String key : keys) {
			String keyValue = ValuesEmulator.getString(segmenData, key);
			if (keyValue != null) {
				count++;
			}
		}
		return count;
	}

	public static List<Integer> getCompositeFieldValues(IData fieldData) {
		if (fieldData== null) {
			return null;
		}
		List<Integer> compositeFieldValues = new ArrayList<>();
		String[] compositeFields = ValuesEmulator.getKeys(fieldData);
		for (String compositeField : compositeFields) {
			String keyValue = ValuesEmulator.getString(fieldData, compositeField);
			if (keyValue != null) {
				try {
					compositeFieldValues.add(Integer.parseInt(keyValue));
				} catch (Exception e) {

				}
			}
		}
		return compositeFieldValues;
	}

	public void setSegmentInfo(HIPAATransactionValidationInfo validationInfo, Map<Integer, Integer> segmentNumberMap, TPATransactionInfo tpaInfo) {
		this.validateInfo = validationInfo;
		this.segmentNumberMap = segmentNumberMap;
		this.tpaInfo = tpaInfo;
	}

	private static IData removeNullFields(IData inIData, boolean removeEmpty, boolean trimFields) {
		IData outIData = IDataFactory.create();
		IDataCursor outCursor = outIData.getCursor();
		IDataCursor inCursor = inIData.getCursor();

		while (inCursor.next()) {
			Object obj = inCursor.getValue();
			if (obj == null) {
				continue;
			}

			if (obj instanceof String) {
				String temp = (String) obj;
				if (trimFields) {
					temp = temp.trim();
				}

				if (temp.length() > 0 || !removeEmpty) {
					IDataUtil.put(outCursor, inCursor.getKey(), temp);
				}
			} else if (obj instanceof IData) {
				IData out = removeNullFields((IData) obj, removeEmpty, trimFields);
				if (out != null && out.getCursor().hasMoreData()) {
					IDataUtil.put(outCursor, inCursor.getKey(), out);
				}
			} else if (obj instanceof IData[]) {
				IData[] objArray = (IData[]) obj;
				ArrayList outArrayList = new ArrayList();

				for (int i = 0; i < objArray.length; i++) {
					IData out = removeNullFields(objArray[i], removeEmpty, trimFields);
					if (out != null && out.getCursor().hasMoreData()) {
						outArrayList.add(out);
					}
				}

				IData[] outArray = null;
				if (outArrayList.size() > 0) {
					outArray = new IData[outArrayList.size()];
					outArrayList.toArray(outArray);
					IDataUtil.put(outCursor, inCursor.getKey(), outArray);
				}
			} else {
				IDataUtil.put(outCursor, inCursor.getKey(), obj);
			}
		}
		outCursor.destroy();
		inCursor.destroy();
		return outIData;
	}

	public static IData[] removeNullValues(IData[] idataArray) {
		IData[] outputIdata = null;
		ArrayList<IData> idataList = new ArrayList<>();
		for (IData idata : idataArray) {
			if (idata != null) {
				idataList.add(idata);
			}
		}
		if (!idataList.isEmpty()) {
			outputIdata = new IData[idataList.size()];
			idataList.toArray(outputIdata);
		}
		return outputIdata;

	}

	public void setParentNode(String parentNode) {
		this.parentNode = parentNode;
	}
}
