package com.softwareag.estd.hipaa.report;

import java.io.ByteArrayInputStream;
import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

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
			// Step 2: Configure XMLInputFactory to prevent XXE
			XMLInputFactory xif = XMLInputFactory.newFactory();
			xif.setProperty(XMLInputFactory.SUPPORT_DTD, false);
			xif.setProperty(XMLInputFactory.IS_REPLACING_ENTITY_REFERENCES, false);
			xif.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);

			// Step 3: Create XMLStreamReader
			XMLStreamReader xsr = xif.createXMLStreamReader(stream);


			info = (HIPAAMessageValidationInfo)unmarshaller.unmarshal(xsr);
		} catch (JAXBException e) {
			throw new HipaaApplicationException(e);
		} catch (XMLStreamException e) {
			throw new HipaaApplicationException("Exception occurred reading XML stream for report generation"+e.getMessage());
		}
		HIPAAXMLUtils.closeStreamResources(stream);
		return info;
	}


}
