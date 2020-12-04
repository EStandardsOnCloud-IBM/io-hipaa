package com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.HipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.data.LoopLinkInfo;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationUtils;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class HIPAASNIPLevel3ServiceLineValidator {
	String loopName;
	IData data;
	HIPAASegmentValidationInfo segmentValidationInfo;
	LoopLinkInfo obj;
	HipaaMessageDelimiters hipaaMsgDelimiters;
	private TPATransactionInfo tpaTransaction;

	public HIPAASNIPLevel3ServiceLineValidator(String loopName, IData data,
	        HIPAASegmentValidationInfo segmentValidationInfo, LoopLinkInfo obj,
	        HipaaMessageDelimiters hipaaMsgDelimiters, TPATransactionInfo tpaTransaction) {
		this.loopName = loopName;
		this.data = data;
		this.segmentValidationInfo = segmentValidationInfo;
		this.obj = obj;
		this.hipaaMsgDelimiters = hipaaMsgDelimiters;
		this.tpaTransaction = tpaTransaction;
	}

	public void validate() {
		// This function is more specific to 837 Message type balance validation calculation
		String namePrefix = HIPAAUtils.getNamePrefix(loopName);
		String secondarySegmentLinkName = obj.getSecondarySegmentId();
		String secondaryElementLinkName = obj.getSecondaryElementId();
		String primSegmentLinkName = obj.getPrimarySegmentName();
		String primElementLinkName = obj.getPrimaryElementName();
		IData primSegmentLinkIdData = (IData) ValuesEmulator.get(data, namePrefix + primSegmentLinkName);
		String primEementLinkIdDataValue=null;
		if(primSegmentLinkIdData!=null) {
		primEementLinkIdDataValue = ValuesEmulator.getString(primSegmentLinkIdData, namePrefix + primElementLinkName);
		}
		IData secondarySegmentData = (IData) ValuesEmulator.get(data, namePrefix + secondarySegmentLinkName);
		if (secondarySegmentData == null) {
			return;
		}
		String secondaryElemtDataValue = ValuesEmulator.getString((IData) secondarySegmentData, namePrefix + secondaryElementLinkName);
		Object loop2430DataArrayObject = ValuesEmulator.get(data, namePrefix + "Loop_2430");
		if (loop2430DataArrayObject == null) {
			return;
		}
		IData[] loop2430DataArray = getArrayforData(loop2430DataArrayObject);
		HashMap<String, LineAdjudicationInfo> errorInfoMap = new HashMap<String, LineAdjudicationInfo> ();
		for (int i = 0; i < loop2430DataArray.length; i++) {
			IData loop2430Data = loop2430DataArray[i];
			IData lineAdjData = (IData) ValuesEmulator.get(loop2430Data, namePrefix + "SVD_LineAdjudicationInformation_2430");
			if (lineAdjData != null) {
				String lineAdjudicationInfo =
				        HipaaValidationProcessor
				                .convertToHipaa((IData) lineAdjData, "SVD_LineAdjudicationInformation_2430", hipaaMsgDelimiters);
				lineAdjudicationInfo = lineAdjudicationInfo.replaceAll(Character.toString(hipaaMsgDelimiters.getSegmentDelimiter()), "");
				String payerIdentifier = ValuesEmulator.getString(lineAdjData, namePrefix + "SVD01__OtherPayerPrimaryIdentifier");
				String serviceLinePaidAmount = ValuesEmulator.getString(lineAdjData, namePrefix + "SVD02__ServiceLinePaidAmount");

				Object loop2430CASDataObject = ValuesEmulator.get(loop2430Data, namePrefix + "CAS_LineAdjustment_2430");
				double finalCalculatedCASValue = (double) 0;
				if (loop2430CASDataObject != null) {
					IData[] loop2430CASDataArray = getArrayforData(loop2430CASDataObject);

					for (int j = 0; j < loop2430CASDataArray.length; j++) {
						double sumCAS = (double) 0;
						IData loop2430CASData = loop2430CASDataArray[j];
						String segmentData =
						        HipaaValidationProcessor
						                .convertToHipaa((IData) loop2430CASData, "CAS_LineAdjustment_2430", hipaaMsgDelimiters);
						segmentData = segmentData.replaceAll(Character.toString(hipaaMsgDelimiters.getSegmentDelimiter()), "");
						String[] allSegementValues =
						        segmentData.split("\\" + Character.toString(hipaaMsgDelimiters.getDataElementDelimiter()));

						if (allSegementValues != null) {
							Object[] values = new String[20];
							Arrays.fill(values, "0");
							System.arraycopy(allSegementValues, 0, values, 0, allSegementValues.length);
							try {
								sumCAS = Double.parseDouble((String) values[3]) + Double.parseDouble((String) values[6])
										+ Double.parseDouble((String) values[9]) + Double.parseDouble((String) values[12])
										+ Double.parseDouble((String) values[15]) + Double.parseDouble((String) values[18]);
							} catch (NumberFormatException e) {

							}
						}
						finalCalculatedCASValue = finalCalculatedCASValue + sumCAS;
					}
				}
				double serviceLineAmount = 0;
				try {
					serviceLineAmount = Double.parseDouble(serviceLinePaidAmount);
				} catch (NumberFormatException e) {

				}
				
				//rhsValue = rhsValue + (serviceLineAmount + finalCalculatedCASValue);
				double rhsValue = (serviceLineAmount + finalCalculatedCASValue);
				LineAdjudicationInfo lineAdjinfo = errorInfoMap.get(payerIdentifier);
				if (lineAdjinfo == null) {
					lineAdjinfo = new LineAdjudicationInfo();
					errorInfoMap.put(payerIdentifier, lineAdjinfo);
				}
				
				lineAdjinfo.setLineAdjudicationInfo(lineAdjudicationInfo);
				lineAdjinfo.setAdjustedAmount(lineAdjinfo.getAdjustedAmount() + rhsValue);
				
/*				String errorMsg = HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(rhsValue, secondaryElemtDataValue, 9029,
						obj.getSecondaryLinkId(), payerIdentifier, primEementLinkIdDataValue);
				if (errorMsg != null) {
				if (!HIPAAUtils.isEqual(rhsValue,secondaryElemtDataValue)) {
					String errorMsg = LoggerFactory.getValidationLogger().getMessage(9029, obj.getSecondaryLinkId(),
						secondaryElemtDataValue, rhsValue, payerIdentifier, primEementLinkIdDataValue);
					HipaaError hipaaError = updateError(errorMsg, secondaryElemtDataValue, lineAdjudicationInfo);
					//hipaaError.setErrorFieldData(serviceLinePaidAmount);
				}*/
			}
		}
		
		if (!errorInfoMap.isEmpty()) {
			Iterator<String> itr = errorInfoMap.keySet().iterator();
			while (itr.hasNext()) {
				String payerIdentifer = itr.next();
				LineAdjudicationInfo lineAdjudicationInfo = errorInfoMap.get(payerIdentifer);
					String errorMsg = HIPAASNIPLevel3LoopValidator.generateErrMsgIfNotEqual(lineAdjudicationInfo.getAdjustedAmount(), secondaryElemtDataValue, 9029,
							obj.getSecondaryLinkId(), payerIdentifer, primEementLinkIdDataValue);
					if (errorMsg != null) {
						HipaaError hipaaError = updateError(errorMsg, secondaryElemtDataValue, lineAdjudicationInfo.getLineAdjudicationInfo());
						//hipaaError.setErrorFieldData(serviceLinePaidAmount);
					}
				
			}
		}
	}

	private HipaaError updateError(String errorMsg, String value, String segmentData) {
		HipaaError hipaaError =
		        HIPAAErrorUtils.createError(this.tpaTransaction, HIPAAErrorCodes.ERROR_HIPAA_MISMATCH, null, errorMsg,
		                value, segmentData, obj.getSecondaryLinkId());
		String fieldPosition = HIPAAValidationUtils.getFieldPosition(obj.getSecondaryLinkId());
		hipaaError.setPosition(fieldPosition);
		HIPAADataElementValidationInfo dataElementInfo = new HIPAADataElementValidationInfo();
		dataElementInfo.getErrors().add(hipaaError);
		this.segmentValidationInfo.addDataElementInfo(dataElementInfo);
		return hipaaError;
	}

	private IData[] getArrayforData(Object dataObject) {
		IData[] iDataArray = null;
		if (dataObject instanceof IData) {
			iDataArray = new IData[1];
			iDataArray[0] = (IData) dataObject;
		} else if (dataObject instanceof IData[]) {
			iDataArray = (IData[]) dataObject;
		}
		return iDataArray;
	}
	
	private class LineAdjudicationInfo {
		private double adjustedAmount;
		private String lineAdjudicationInfo;
		public double getAdjustedAmount() {
			return adjustedAmount;
		}
		public void setAdjustedAmount(double adjustedAmount) {
			this.adjustedAmount = adjustedAmount;
		}
		public String getLineAdjudicationInfo() {
			return lineAdjudicationInfo;
		}
		public void setLineAdjudicationInfo(String lineAdjudicationInfo) {
			this.lineAdjudicationInfo = lineAdjudicationInfo;
		}
	}
}
