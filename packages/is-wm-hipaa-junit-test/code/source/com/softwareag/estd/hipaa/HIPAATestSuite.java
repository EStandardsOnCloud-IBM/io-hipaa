package com.softwareag.estd.hipaa;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import com.softwareag.estd.hipaa.acks.TestHipaa277A;
import com.softwareag.estd.hipaa.acks.TestHipaaFunctionalAck;
import com.softwareag.estd.hipaa.acks.TestHipaaImplementationAck;
import com.softwareag.estd.hipaa.acks.TestHipaaTA1;
import com.softwareag.estd.hipaa.cache.TestXSDChacheManager;
import com.softwareag.estd.hipaa.common.TestHipaaService;
import com.softwareag.estd.hipaa.common.TestIDNumberFormatRegex;
import com.softwareag.estd.hipaa.common.TestMessageLevelValidations;
import com.softwareag.estd.hipaa.common.TestRoundOffFormat;
import com.softwareag.estd.hipaa.core.AssertUtilsTest;
import com.softwareag.estd.hipaa.core.doctype.DocTypesRepoTest;
import com.softwareag.estd.hipaa.core.services.TransportServicesTest;
import com.softwareag.estd.hipaa.itrac.TestHipaaITracWMH96;
import com.softwareag.estd.hipaa.itrac.TestHipaaITrac_190To300;
import com.softwareag.estd.hipaa.itrac.TestHipaaITrac_1To50;
import com.softwareag.estd.hipaa.itrac.TestHipaaITrac_300To350;
import com.softwareag.estd.hipaa.itrac.TestHipaaITrac_351To450;
import com.softwareag.estd.hipaa.itrac.TestHipaaITrac_451To550;
import com.softwareag.estd.hipaa.itrac.TestHipaaITrac_51To189;
import com.softwareag.estd.hipaa.parser.TestHipaaDataElement;
import com.softwareag.estd.hipaa.parser.TestHipaaMessage;
import com.softwareag.estd.hipaa.parser.TestHipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.TestHipaaSegment;
import com.softwareag.estd.hipaa.parser.TestInboundParser;
import com.softwareag.estd.hipaa.parser.TestOutboundParser;
import com.softwareag.estd.hipaa.report.generate.TestHIPAASplit;
import com.softwareag.estd.hipaa.report.generate.TestHipaaHTMLReport;
import com.softwareag.estd.hipaa.validation.TestAlphaNumericValidator;
import com.softwareag.estd.hipaa.validation.TestCodeSource;
import com.softwareag.estd.hipaa.validation.TestConditionalSegmentRule;
import com.softwareag.estd.hipaa.validation.TestDateFormatSegmentRule;
import com.softwareag.estd.hipaa.validation.TestDecimalValidator;
import com.softwareag.estd.hipaa.validation.TestHipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.TestNumericValidator;
import com.softwareag.estd.hipaa.validation.TestPairedSegmentRule;
import com.softwareag.estd.hipaa.validation.TestParseValidateFor276Messages;
import com.softwareag.estd.hipaa.validation.TestParseValidateFor277Messages;
import com.softwareag.estd.hipaa.validation.TestParseValidateFor835Messages;
import com.softwareag.estd.hipaa.validation.TestRequiredSegmentRule;
import com.softwareag.estd.hipaa.validation.TestSegmentCodeSource;
import com.softwareag.estd.hipaa.validation.TestSeverityTPAConfiguration;
import com.softwareag.estd.hipaa.validation.error.TestGroupError;
import com.softwareag.estd.hipaa.validation.error.TestInterchangeErrors;
import com.softwareag.estd.hipaa.validation.error.TestMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.error.TestTransactionError;
import com.softwareag.estd.hipaa.validation.validate270.TestValidate270Cases;
import com.softwareag.estd.hipaa.validation.validate271.TestValidate271Cases;
import com.softwareag.estd.hipaa.validation.validate276.TestValidate276Cases;
import com.softwareag.estd.hipaa.validation.validate277.TestValidate277Cases;
import com.softwareag.estd.hipaa.validation.validate278A1.TestValidate278A1Cases;
import com.softwareag.estd.hipaa.validation.validate278A3.TestValidate278A3Cases;
import com.softwareag.estd.hipaa.validation.validate820.TestValidate820Cases;
import com.softwareag.estd.hipaa.validation.validate834.TestValidate834Cases;
import com.softwareag.estd.hipaa.validation.validate837Dental.TestValidate837DentalCases;
import com.softwareag.estd.hipaa.validation.validate837Institutional.TestValidate837InstitutionalCases;
import com.softwareag.estd.hipaa.validation.validate837Professional.TestValidate837ProfessionalCases;

@RunWith(Suite.class)
@SuiteClasses({TestHipaaValidationProcessor.class
	,TestConditionalSegmentRule.class
	,TestPairedSegmentRule.class
	,TestRequiredSegmentRule.class
	,TestHipaaMessageDelimiters.class
	,TestHIPAAMessageWrapper.class
	
	,TestHipaaDataElement.class
	,TestHipaaMessage.class
	,TestHipaaSegment.class
	
	,TestDateFormatSegmentRule.class
	,TestHipaaService.class
	,TestCodeSource.class
	,TestSegmentCodeSource.class
	,TestXSDChacheManager.class	
	,TestHipaaTA1.class
	,TestSeverityTPAConfiguration.class
	,TestInterchangeErrors.class
	,TestGroupError.class
	,TestTransactionError.class
	,TestMessageValidationInfo.class
	,TestHipaaFunctionalAck.class
	,TestHipaaImplementationAck.class
	,TestParseValidateFor276Messages.class
	,TestValidate270Cases.class
	,TestInboundParser.class
	,TestParseValidateFor277Messages.class
	,TestParseValidateFor835Messages.class
	,TestMessageLevelValidations.class
	,TestOutboundParser.class
	,TestAlphaNumericValidator.class
	,TestDecimalValidator.class
	,TestNumericValidator.class
	
	//Itrac issue test classes
	,TestHipaaITrac_1To50.class
	,TestHipaaITrac_51To189.class
	,TestHipaaITrac_190To300.class
	,TestHipaaHTMLReport.class
	,TestValidate837DentalCases.class
	,TestValidate837ProfessionalCases.class
	,TestValidate837InstitutionalCases.class
	,TestValidate820Cases.class
	,TestValidate834Cases.class
	,TestValidate278A1Cases.class
	,TestValidate278A3Cases.class
	,TestHipaaITracWMH96.class
        // Core Service test
        , TransportServicesTest.class, DocTypesRepoTest.class, AssertUtilsTest.class
        //277A response for 837 transactions
        , TestHipaa277A.class, TestHIPAASplit.class, TestHipaaITrac_300To350.class,
        TestHipaaITrac_351To450.class, TestIDNumberFormatRegex.class, TestHipaaITrac_451To550.class,
        TestValidate276Cases.class, TestValidate277Cases.class, TestValidate271Cases.class,
        TestRoundOffFormat.class
})
public class HIPAATestSuite {

}
