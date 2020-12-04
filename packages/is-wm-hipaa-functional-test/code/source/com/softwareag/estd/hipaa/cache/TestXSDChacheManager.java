package com.softwareag.estd.hipaa.cache;

import java.util.ArrayList;
import java.util.HashMap;

import junit.framework.TestCase;

import com.softwareag.estd.hipaa.caching.HIPAAXSDCacheManager;
import com.softwareag.estd.hipaa.validation.data.HIPAARuleInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAASTDInfo;
import com.softwareag.estd.hipaa.validation.data.HIPAAValidationInfo;

public class TestXSDChacheManager extends TestCase {
	
	String xsdLocation = "276-A1.xsd";

	static {
		try {
			HIPAAXSDCacheManager.loadValidationInfo("276-A1.xsd");
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private HIPAAValidationInfo getValidationInfo(String element) {
		HashMap<String, HashMap<String, HIPAAValidationInfo>> xsdValidationInfoMap = HIPAAXSDCacheManager.getXsdValidationInfoMap();
		HashMap<String, HIPAAValidationInfo> validationMap = xsdValidationInfoMap.get(xsdLocation);
		HIPAAValidationInfo hipaaValidationInfo = validationMap.get(element);
		return hipaaValidationInfo;
	}

	
	public void testST_TransactionSetHeader() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("ST_TransactionSetHeader");
		assertEquals("Expecting no segment rules info ", hipaaValidationInfo.getSegmentRules(),null);
		assertEquals("Expecting no simple type info ", hipaaValidationInfo.getSimpleTypeInfo(),null);
	}

	
	public void testST01__TransactionSetIdentifierCode() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("ST_TransactionSetHeader_ST01__TransactionSetIdentifierCode");
		assertEquals("Expecting no segment rules info ", null,hipaaValidationInfo.getSegmentRules());
		assertEquals("Expecting simple type info ", true,hipaaValidationInfo.getSimpleTypeInfo()!=null);
		assertEquals("Expecting restriction as xs:string but found = " + hipaaValidationInfo.getSimpleTypeInfo().getRestrictionBase(),
				"xs:string", hipaaValidationInfo.getSimpleTypeInfo().getRestrictionBase());
		
		assertEquals("Expecting min length as 3 but found = " + hipaaValidationInfo.getSimpleTypeInfo().getMinLength(),
				3, hipaaValidationInfo.getSimpleTypeInfo().getMaxLength());
		
		assertEquals("Expecting max length as 3 but found = " + hipaaValidationInfo.getSimpleTypeInfo().getMaxLength(),
				3, hipaaValidationInfo.getSimpleTypeInfo().getMaxLength());
		
		assertEquals("Expecting only 1 enumeration value but found = " + hipaaValidationInfo.getSimpleTypeInfo().getEnumeration().size(),
				1, hipaaValidationInfo.getSimpleTypeInfo().getEnumeration().size());
		
		String value = hipaaValidationInfo.getSimpleTypeInfo().getEnumeration().iterator().next();
		assertEquals("Expecting enumeration value as 276 value but found = " + value,
				"276", value);
		

	}
	
	public void testNM1_PayerName_2100A() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("NM1_PayerName_2100A");
		assertEquals("Expecting segment rules info ", true,hipaaValidationInfo.getSegmentRules()!=null);
		assertEquals("Expecting simple type info as null", true,hipaaValidationInfo.getSimpleTypeInfo()==null);
		ArrayList<HIPAARuleInfo> rules = hipaaValidationInfo.getSegmentRules().getRules();
		assertEquals("Expecting 2 rule info for segment rules but found " +  rules.size(),2,rules.size());
		HIPAARuleInfo rule1 = rules.iterator().next();
		assertEquals("Expecting rule info with category as Paired but found" + rule1.getCategory(), "Paired",rule1.getCategory());
		assertEquals("Expecting rule info with Syntax as P0809 but found" + rule1.getSyntax(), "P0809",rule1.getSyntax());
		
		HashMap<String, String> syntaxMap = rule1.getSyntaxFieldMap();
		assertEquals("Expecting syntax map of size 2 but found" + syntaxMap.size(), 2,syntaxMap.size());
		assertEquals("Expecting value as NM108__IdentificationCodeQualifier for key Field_08 but found" + syntaxMap.get("Field_08"), "NM108__IdentificationCodeQualifier",syntaxMap.get("Field_08"));
		assertEquals("Expecting value as NM109__PayerIdentifier for key Field_09 but found" + syntaxMap.get("Field_08"), "NM109__PayerIdentifier",syntaxMap.get("Field_09"));

		HIPAARuleInfo rule2 = rules.get(1);
		HashMap<String, String> codeSourceMap = rule2.getCodeSourceListMap();
		assertEquals("Expecting code source map of size 1 but found " + codeSourceMap.size(), 1,codeSourceMap.size());
		assertEquals("Expecting code source value as 540 for key XV but found " + codeSourceMap.get("XV"), "540",codeSourceMap.get("XV"));
	}
	
	public void testSVC_ServiceLineInformation_2210D() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("SVC01_CompositeMedicalProcedureIdentifier_2210D");

		HIPAARuleInfo rule1 = hipaaValidationInfo.getSegmentRules().getRules().get(0);
		HashMap<String, String> codeSourceMap = rule1.getCodeSourceListMap();
		assertEquals("Expecting code source map of size 8 but found " + codeSourceMap.size(), 8,codeSourceMap.size());
		assertEquals("Expecting code source value as 240 for key N4 but found " + codeSourceMap.get("N4"), "240",codeSourceMap.get("N4"));
	}
	
	public void testSTDInfo() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("ST_TransactionSetHeader_ST01__TransactionSetIdentifierCode");

		HIPAASTDInfo stdInfo = hipaaValidationInfo.getStdInfo();
		assertEquals("Checking the name for STD Info where ", "Transaction Set Identifier Code",stdInfo.getName());
		assertEquals("Checking the number for STD Info where ", "143",stdInfo.getNumber());
		assertEquals("Checking the DataType for STD Info where ", "ID",stdInfo.getDataType());
	}
	
	public void testMaxOccurs() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("Loop_2000B");
		assertEquals("Checking the max Occurs where ", "unbounded",hipaaValidationInfo.getMaxOccurs());
	}
	
	public void testMaxOccurs2() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("Loop_2100C");
		assertEquals("Checking the max Occurs where ", "2",hipaaValidationInfo.getMaxOccurs());
	}
	
	public void testMinOccurs1() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("REF_ClaimIdentificationNumberForClearinghousesAndOtherTransmissionIntermediaries_2200D");
		assertEquals("Checking the min Occurs where ", "0",hipaaValidationInfo.getMinOccurs());
	}
	public void testMinOccurs2() {
		HIPAAValidationInfo hipaaValidationInfo = getValidationInfo("BHT_BeginningOfHierarchicalTransaction_BHT06");
		assertEquals("Checking the min Occurs where ", "0",hipaaValidationInfo.getMinOccurs());
	}

}
