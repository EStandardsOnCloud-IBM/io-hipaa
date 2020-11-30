package com.softwareag.estd.hipaa.report;

import java.io.ByteArrayInputStream;
import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;

public class HIPAAReportProcessor {

	private HIPAAReportProcessor() {
		super();
	}

	public static String getXMLreport(HIPAAMessageValidationInfo validationInfo) throws JAXBException {
		validationInfo.prepareReport();
		JAXBContext context = JAXBContext.newInstance(HIPAAMessageValidationInfo.class);
		Marshaller marshaller = context.createMarshaller();
		StringWriter stringWriter = new StringWriter();  
		marshaller.marshal(validationInfo,stringWriter);
		return stringWriter.toString();
	}
	
	public static HIPAAMessageValidationInfo getValidationInfo(String xml) throws HipaaApplicationException {
		JAXBContext context;
		try {
			context = JAXBContext.newInstance(HIPAAMessageValidationInfo.class);
		} catch (JAXBException e) {
			throw new HipaaApplicationException(e);
		}
		Unmarshaller unmarshaller;
		try {
			unmarshaller = context.createUnmarshaller();
		} catch (JAXBException e) {
			throw new HipaaApplicationException(e);
		}
		ByteArrayInputStream stream = new ByteArrayInputStream(xml.getBytes());
		HIPAAMessageValidationInfo info;
		try {
			info = (HIPAAMessageValidationInfo)unmarshaller.unmarshal(stream);
		} catch (JAXBException e) {
			throw new HipaaApplicationException(e);
		}
		HIPAAXMLUtils.closeStreamResources(stream);
		return info;
	}


}
