package com.softwareag.estd.hipaa.validation.data;



public class HIPAAXSDValidationInfo {

	private HIPAASegmentRules segmentRules;
	private HIPAASTDInfo stdInfo;
	private SimpleTypeInfo simpleTypeInfo;
	private String schemaNode;
	private String elementName;
	private HIPAARuleInfo ruleInfo;
	private HIPAATR3Info hipaatr3Info;
	private HIPAAMaxUseInfo hipaaMaxUseInfo;
	private HIPAAErrorListInfo hipaaErrorListInfo;
	private HIPAABalanceValidationInfo hipaaBalanceValidationInfo;
	private HIPAASegmentQualifierInfo hipaaSegmentQualifierInfo;
	private TransactionSetControlNumberInfo txnSetCtrlNumInfo; // WMH-304
	private HIPAAImplElementFormatInfo hipaaImplElementFormatInfo;
	private LXCounterFormatInfo lxCounterFormatInfo;
	
	private String minOccurs = "1";
	private String maxOccurs = "1";

	public HIPAASegmentRules getSegmentRules() {
		return segmentRules;
	}
	public void setSegmentRules(HIPAASegmentRules segmentRules) {
		this.segmentRules = segmentRules;
	}

	public HIPAASTDInfo getStdInfo() {
		return stdInfo;
	}
	public void setStdInfo(HIPAASTDInfo stdInfo) {
		this.stdInfo = stdInfo;
	}
	public SimpleTypeInfo getSimpleTypeInfo() {
		return simpleTypeInfo;
	}
	public void setSimpleTypeInfo(SimpleTypeInfo simpleTypeInfo) {
		this.simpleTypeInfo = simpleTypeInfo;
	}

	public String getSchemaNode() {
		return schemaNode;
	}
	public void setSchemaNode(String schemaNode) {
		this.schemaNode = schemaNode;
	}
	
	public HIPAARuleInfo getRuleInfo() {
		return ruleInfo;
	}
	public void setRuleInfo(HIPAARuleInfo ruleInfo) {
		this.ruleInfo = ruleInfo;
	}
	
	public HIPAATR3Info getHipaatr3Info() {
		return hipaatr3Info;
	}
	public void setHipaatr3Info(HIPAATR3Info hipaatr3Info) {
		this.hipaatr3Info = hipaatr3Info;
	}
	
	
	public String getMinOccurs() {
		return minOccurs;
	}
	public void setMinOccurs(String minOccurs) {
		this.minOccurs = minOccurs;
	}
	public String getMaxOccurs() {
		return maxOccurs;
	}
	public void setMaxOccurs(String maxOccurs) {
		this.maxOccurs = maxOccurs;
	}
	public String toString() {
		StringBuilder stringBuffer = new StringBuilder();
		if(segmentRules!=null) {
			stringBuffer.append("segment rules \n");
			stringBuffer.append(segmentRules.getRules());
		}

		if(stdInfo !=null) {
			stringBuffer.append("STD Info \n");
			stringBuffer.append(stdInfo);
		}

		if(simpleTypeInfo!=null) {
			stringBuffer.append("Simple Type Info \n");
			stringBuffer.append(simpleTypeInfo);
		}
		return stringBuffer.toString();
	}
	public String getElementName() {
		return elementName;
	}
	
	public void setElementName(String elementName) {
		this.elementName = elementName;
	}
	
	public HIPAAMaxUseInfo getHipaaMaxUseInfo() {
		return hipaaMaxUseInfo;
	}
	
	public void setHipaaMaxUseInfo(HIPAAMaxUseInfo hipaaMaxUseInfo) {
	   this.hipaaMaxUseInfo = hipaaMaxUseInfo;
    }
	
	public void setHipaaErrorListInfo(HIPAAErrorListInfo hipaaErrorListInfo) {
		this.hipaaErrorListInfo = hipaaErrorListInfo;
	}

	public HIPAAErrorListInfo gethipaaErrorListInfo() {
		return this.hipaaErrorListInfo;
	}

	public HIPAABalanceValidationInfo getHipaaBalanceValidationInfo() {
		return hipaaBalanceValidationInfo;
	}

	public void setHipaaBalanceValidationInfo(HIPAABalanceValidationInfo hipaaBalanceValidationInfo) {
		this.hipaaBalanceValidationInfo = hipaaBalanceValidationInfo;
	}
	
	public HIPAASegmentQualifierInfo getHipaaSegmentQualifierInfo() {
		return hipaaSegmentQualifierInfo;
	}
	public void setHipaaSegmentQualifierInfo(HIPAASegmentQualifierInfo hipaaSegmentQualifierInfo) {
		this.hipaaSegmentQualifierInfo = hipaaSegmentQualifierInfo;
	}
	public TransactionSetControlNumberInfo getTxnSetCtrlNumInfo() {
		return txnSetCtrlNumInfo;
	}
	public void setTxnSetCtrlNumInfo(TransactionSetControlNumberInfo txnSetCtrlNumInfo) {
		this.txnSetCtrlNumInfo = txnSetCtrlNumInfo;
	}
	public HIPAAErrorListInfo getHipaaErrorListInfo() {
		return hipaaErrorListInfo;
	}
	public HIPAAImplElementFormatInfo getHipaaImplElementFormatInfo() {
		return hipaaImplElementFormatInfo;
	}
	public void setHipaaImplElementFormatInfo(HIPAAImplElementFormatInfo hipaaImplElementFormatInfo) {
		this.hipaaImplElementFormatInfo = hipaaImplElementFormatInfo;
	}
	public LXCounterFormatInfo getLXCounterFormatInfo() {
		return lxCounterFormatInfo;
	}
	public void setLXCounterFormatInfo(LXCounterFormatInfo lxCounterFormatInfo) {
		this.lxCounterFormatInfo = lxCounterFormatInfo;
	}
}
