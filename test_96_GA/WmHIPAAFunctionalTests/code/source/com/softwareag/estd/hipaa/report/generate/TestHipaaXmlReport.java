package com.softwareag.estd.hipaa.report.generate;

import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import com.softwareag.estd.hipaa.validation.info.HIPAAGroupValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAInterchangeValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAATransactionValidationInfo;

import junit.framework.TestCase;

public class TestHipaaXmlReport  extends TestCase{

	public void testHipaaXMLReport()  {
		HIPAAMessageValidationInfo validationInfo = new HIPAAMessageValidationInfo();
		validationInfo.setTotalNumberOfErrors(3);
		validationInfo.setValidationResult("Paassed");
		
		HIPAAInterchangeValidationInfo interchangeInfo = new HIPAAInterchangeValidationInfo("1234");
		HIPAAGroupValidationInfo grpValidationinfo = new HIPAAGroupValidationInfo("2345");
		HIPAATransactionValidationInfo txnvalidationInfo = new HIPAATransactionValidationInfo("NM1");
		grpValidationinfo.addTransactionValidationInfo(txnvalidationInfo);
		interchangeInfo.addGroupInfo(grpValidationinfo);
		validationInfo.getInterchangeInfoList().add(interchangeInfo);
		
		StringWriter stringWriter = new StringWriter();  
		JAXBContext context;
		try {
			context = JAXBContext.newInstance(HIPAAMessageValidationInfo.class);
			Marshaller marshaller = context.createMarshaller();
	          marshaller.marshal(validationInfo,stringWriter);
		} catch (JAXBException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
          
      
       
	}

}
