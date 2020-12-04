package com.softwareag.estd.hipaa.report.generate;

import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import junit.framework.TestCase;

import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HipaaError;
import com.softwareag.estd.hipaa.validation.info.HIPAAComponentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAADataElementValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAASegmentValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

public class TestHipaaXmlReport  extends TestCase{

	public void testHipaaXMLReport() throws JAXBException  {
		HIPAAMessageValidationInfo validationInfo = new HIPAAMessageValidationInfo();

		HIPAAInterchangeValidationInfo interchangeInfo = new HIPAAInterchangeValidationInfo("1234");
		validationInfo.getInterchangeInfoList().add(interchangeInfo);
		
		HIPAAGroupValidationInfo grpValidationinfo = new HIPAAGroupValidationInfo("2345");
		interchangeInfo.getGroupInfoList().add(grpValidationinfo);
		
		HIPAATransactionValidationInfo txnvalidationInfo = new HIPAATransactionValidationInfo("NM1");
		grpValidationinfo.getTransactionInfoList().add(txnvalidationInfo);
		
		HIPAASegmentValidationInfo segment = new HIPAASegmentValidationInfo();
		txnvalidationInfo.getSegmentInfoList().add(segment);
		
		HIPAADataElementValidationInfo element = new HIPAADataElementValidationInfo();
		segment.getDataElementInfoList().add(element);
		
		HIPAAComponentValidationInfo component = new HIPAAComponentValidationInfo();
		element.getComponentInfoList().add(component);
		
		HipaaError hipaaError = new HipaaError(HIPAAErrorCodes.ERROR_HIPAA_MAX_USE_EXCEEDED);
		component.getErrors().add(hipaaError);
		
		StringWriter stringWriter = new StringWriter();  
		JAXBContext context;
		context = JAXBContext.newInstance(HIPAAMessageValidationInfo.class);
		Marshaller marshaller = context.createMarshaller();
		validationInfo.prepareReport();
		marshaller.marshal(validationInfo,stringWriter);
		String expectedOutput = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
				+ "<HIPAAMessageValidationInfo NumberOfErrors=\"1\">"
				+ "<ValidationResult>Failed</ValidationResult><Interchange InterchangeErrors=\"1\">"
				+ "<Group GroupErrors=\"1\"><Transaction TransactionErrors=\"1\">"
				+ "<Segment SegmentErrors=\"1\"><DataElement DataElementErrors=\"1\">"
		                + "<Component ComponentErrors=\"1\"><Error><ErrorCode>ERROR_HIPAA_MAX_USE_EXCEEDED</ErrorCode>"
				+ "<SegmentNumber>0</SegmentNumber></Error></Component>"
				+ "</DataElement></Segment></Transaction></Group></Interchange>"
				+ "</HIPAAMessageValidationInfo>";
	  assertEquals(expectedOutput, stringWriter.toString());
	}
	
	public void testReport(){
		
	}

}
