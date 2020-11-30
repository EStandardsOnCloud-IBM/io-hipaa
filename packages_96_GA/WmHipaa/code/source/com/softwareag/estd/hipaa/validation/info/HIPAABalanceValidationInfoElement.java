package com.softwareag.estd.hipaa.validation.info;

import com.softwareag.estd.hipaa.validation.data.BalanceValidObj;
import com.softwareag.estd.hipaa.validation.tpa.TPATransactionInfo;
import com.softwareag.estd.hipaa.validation.validators.HIPAA.snipLevel3.LoopLinkInfoElement;

/**
 * HIPAABalanceValidationInfoElement object will be used to store snip level 3 validation
 * information(hipaadata/value) from the message based on schema information(BalanceValidObj)
 * 
 * @author krna
 */
public class HIPAABalanceValidationInfoElement {

	private BalanceValidObj balanceValidObj;

	public BalanceValidObj getBalanceValidObj() {
		return balanceValidObj;
	}

	public void setBalanceValidObj(BalanceValidObj balanceValidObj) {
		this.balanceValidObj = balanceValidObj;
	}

	private String value;
	private TPATransactionInfo tpaTransactioninfo;
	private HIPAASegmentValidationInfo segmentValidationInfo;
	private String elementName;
	private String formula;
	private String hipaaData;
	private LoopLinkInfoElement loopLinkInfo;

	public HIPAABalanceValidationInfoElement(BalanceValidObj balanceValidObj, String value) {
		// Schema information
		this.balanceValidObj = balanceValidObj;
		this.value = value;
	}

	public void setElementName(String elementName) {
		this.elementName = elementName;
	}

	public void setFormula(String formula) {
		this.formula = formula;
	}

	public String getFormula() {
		return this.formula;
	}

	public TPATransactionInfo getTpaTransactioninfo() {
		return tpaTransactioninfo;
	}

	public void setTpaTransactioninfo(TPATransactionInfo tpaTransactioninfo) {
		this.tpaTransactioninfo = tpaTransactioninfo;
	}

	public HIPAASegmentValidationInfo getSegmentValidationInfo() {
		return segmentValidationInfo;
	}

	public void setSegmentValidationInfo(HIPAASegmentValidationInfo segmentValidationInfo) {
		this.segmentValidationInfo = segmentValidationInfo;
	}

	public String getElementName() {
		return elementName;
	}

	public String getValue() {
		return this.value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public void setHipaaData(String hipaaData) {
		this.hipaaData = hipaaData;
	}

	public String getHipaaData() {
		return hipaaData;
	}

	public void setLoopLinkInfo(LoopLinkInfoElement loopLinkInfo) {
		this.loopLinkInfo = loopLinkInfo;

	}

	public LoopLinkInfoElement getLoopLinkInfo() {
		return loopLinkInfo;
	}

}
