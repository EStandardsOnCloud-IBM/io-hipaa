package com.softwareag.estd.hipaa;

import junit.framework.Test;
import junit.framework.TestSuite;

import com.softwareag.estd.hipaa.acks.TestGenerateTA1;
import com.softwareag.estd.hipaa.cache.TestXSDChacheManager;
import com.softwareag.estd.hipaa.common.TestHipaaService;
import com.softwareag.estd.hipaa.messageReader.TestMessageReader;
import com.softwareag.estd.hipaa.parser.TestCountRepeat;
import com.softwareag.estd.hipaa.parser.TestHipaaDataElement;
import com.softwareag.estd.hipaa.parser.TestHipaaMessage;
import com.softwareag.estd.hipaa.parser.TestHipaaMessageDelimiters;
import com.softwareag.estd.hipaa.parser.TestHipaaSegment;
import com.softwareag.estd.hipaa.parser.TestInboundParser;
import com.softwareag.estd.hipaa.parser.TestOutboundParser;
import com.softwareag.estd.hipaa.report.generate.TestGenerateXML;
import com.softwareag.estd.hipaa.validation.TestCodeSource;
import com.softwareag.estd.hipaa.validation.TestConditionalSegmentRule;
import com.softwareag.estd.hipaa.validation.TestDateFormatSegmentRule;
import com.softwareag.estd.hipaa.validation.TestHipaaValidationProcessor;
import com.softwareag.estd.hipaa.validation.TestPairedSegmentRule;
import com.softwareag.estd.hipaa.validation.TestParseValidateFor276Messages;
import com.softwareag.estd.hipaa.validation.TestRequiredSegmentRule;
import com.softwareag.estd.hipaa.validation.TestSegmentCodeSource;
import com.softwareag.estd.hipaa.validation.TestSeverityTPAConfiguration;
import com.softwareag.estd.hipaa.validation.error.TestGroupError;
import com.softwareag.estd.hipaa.validation.error.TestInterchangeErrors;
import com.softwareag.estd.hipaa.validation.error.TestMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.error.TestTransactionError;
import com.softwareag.estd.hipaa.validation.validate270.TestValidate270Cases;

public class HIPAATestSuite extends TestSuite {

	static {
		HIPAABaseTest.initCodeSources();
	}

	public static Test suite() {
		TestSuite suite = new TestSuite();
		suite.addTestSuite(TestHipaaValidationProcessor.class);
		suite.addTestSuite(TestConditionalSegmentRule.class);
		suite.addTestSuite(TestPairedSegmentRule.class);
		suite.addTestSuite(TestRequiredSegmentRule.class);
		suite.addTestSuite(TestHipaaMessageDelimiters.class);
		
		suite.addTestSuite(TestInboundParser.class);
		suite.addTestSuite(TestHipaaDataElement.class);
		suite.addTestSuite(TestHipaaMessage.class);
		suite.addTestSuite(TestHipaaSegment.class);
		suite.addTestSuite(TestOutboundParser.class);
		suite.addTestSuite(TestDateFormatSegmentRule.class);
		suite.addTestSuite(TestHipaaService.class);
		suite.addTestSuite(TestCodeSource.class);
		suite.addTestSuite(TestSegmentCodeSource.class);
		suite.addTestSuite(TestGenerateXML.class);
		suite.addTestSuite(TestXSDChacheManager.class);	
		suite.addTestSuite(TestMessageReader.class);
		suite.addTestSuite(TestGenerateTA1.class);
		suite.addTestSuite(TestCountRepeat.class);
		suite.addTestSuite(TestSeverityTPAConfiguration.class);
		suite.addTestSuite(TestParseValidateFor276Messages.class);
		suite.addTestSuite(TestValidate270Cases.class);
		suite.addTestSuite(TestInterchangeErrors.class);
		suite.addTestSuite(TestGroupError.class);
		suite.addTestSuite(TestTransactionError.class);
		suite.addTestSuite(TestMessageValidationInfo.class);
		
		return suite;
	}
}
