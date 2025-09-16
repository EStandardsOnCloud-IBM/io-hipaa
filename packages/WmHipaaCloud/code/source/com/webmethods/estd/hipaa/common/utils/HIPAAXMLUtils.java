package com.webmethods.estd.hipaa.common.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import com.webmethods.estd.hipaa.logging.BaseLogger;
import com.webmethods.estd.hipaa.logging.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.webmethods.estd.hipaa.exception.HipaaApplicationException;
import com.webmethods.estd.hipaa.exception.HipaaException;

public class HIPAAXMLUtils {
	private static BaseLogger LOGGER = LoggerFactory.getGeneralLogger();
	private HIPAAXMLUtils() {
		super();
	}

	public static String nodeToString(Node node) {
		StringWriter writer = new StringWriter();
		try {
			TransformerFactory transformerFactory =	TransformerFactory.newInstance();
			transformerFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.transform(new DOMSource(node), new StreamResult(writer));
		}catch(Exception e) {
			throw new HipaaException(e);
		}
		return writer.toString();
	}
	
	public static Document createDocument(String schemaLocation) throws HipaaApplicationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = null;
		try {
			builder = factory.newDocumentBuilder();
		} catch (ParserConfigurationException e1) {
			throw new HipaaApplicationException(e1);
		}
		InputStream readXSDDataAsStream = null;
		Document document = null;
		try {
			// commented the code to make Sonar Compliant to avoid nested Try-Block
			//readXSDDataAsStream = readFileDataAsStream(schemaLocation);
			readXSDDataAsStream = getFileDataAsStream(schemaLocation); 	
			document = builder.parse(readXSDDataAsStream);
		} catch (IOException e) {
			LOGGER.warn(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaApplicationException("Exception occurred during document creation: " + e.getLocalizedMessage());
		} catch (SAXException e) {
			LOGGER.warn(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaApplicationException("Exception occurred closing stream: " + e.getLocalizedMessage());
		}finally {
			closeStreamResources(readXSDDataAsStream);
		}
		return document;
	}
	
	public static void closeStreamResources(InputStream stream) throws HipaaApplicationException {
		if(stream != null) {
			try {
				stream.close();
			} catch (IOException e) {
				LOGGER.warn(HIPAAUtils.getStackTraceMessage(e),e);
				throw new HipaaApplicationException("Exception occurred closing stream: " + e.getLocalizedMessage());
			}
		}
	}

	private static InputStream getFileDataAsStream(String schemaLocation) throws FileNotFoundException {
		return readFileDataAsStream(schemaLocation);
	}

	public static InputStream readFileDataAsStream(String schemaLocation) throws FileNotFoundException {
		File file = new File(schemaLocation);
		InputStream stream;
		if(file.exists()) { 
			stream = new FileInputStream(file);
			return stream;
		}
		
		// lets try and read from the class loader path
		
		stream =  HIPAAXMLUtils.class.getResourceAsStream(schemaLocation);
		
		if(stream == null) {
			stream =  HIPAAXMLUtils.class.getClassLoader().getResourceAsStream(schemaLocation);
		}
		
		if(stream == null) {
			throw new HipaaException("Could not load file from the location  " + schemaLocation);
		}
		
		return stream;
	}
	
	public static Document createDocumentFromXml(String xml) throws HipaaApplicationException  {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder;
		try {
			builder = factory.newDocumentBuilder();
		} catch (ParserConfigurationException e1) {
			throw new HipaaApplicationException(e1);
		}
		ByteArrayInputStream stream = new ByteArrayInputStream(xml.getBytes());
		Document document = null;
		try {
			document = builder.parse(stream);
		} catch (IOException e) {
			LOGGER.warn(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaException("IOException occurred creating docuemnt from XML: " + e.getLocalizedMessage());
		} catch (SAXException e) {
			LOGGER.warn(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaException("SAXException occurred creating docuemnt from XML: " + e.getLocalizedMessage());
		} finally {
			closeStreamResources(stream);
		}
		return document;
	}


	public static Document convertNodeToDocument(Node node) throws HipaaApplicationException {
		String xmlNode = HIPAAXMLUtils.nodeToString(node);
		return createDocumentFromXml(xmlNode);

	}
	
	public static String getAttributeValue(Document document, String elementName, String attributeName) {
		NodeList length = document.getElementsByTagName(elementName);
		if(length.getLength() >1) {
			throw new HipaaException("Something went wrong with our understanding of the schema node. "
					+ "Modify the code to handle more than one" + elementName );
		}
		
		Node dataType = length.item(0);
		NamedNodeMap attributes = dataType.getAttributes();
		Node namedItem = attributes.getNamedItem(attributeName);
		if(namedItem == null) {
			throw new HipaaException("Something went wrong with our understanding of the schema node. "
					+ "Modify the code to handle null values for attribute " + attributeName);			
		}
		return namedItem.getNodeValue();
	}

	public static String readFromFile(String hipaaFile) throws IOException {
		String message;
		InputStream streamData = null;
		try {
		streamData = HIPAAXMLUtils.readFileDataAsStream(hipaaFile); 
		//byte[] data = IOUtils.readFully(streamData, -1, true);
		byte[] data = convertInputStreamToByteArray(streamData);
		message = new String(data);
		}finally {
			if(streamData!=null) {
				streamData.close();
			}
		}
		
		return message;
	}
	
	private static byte[] convertInputStreamToByteArray(InputStream streamData) throws IOException {
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		int nRead;
		byte[] data = new byte[512];
		
		while ((nRead = streamData.read(data, 0, data.length)) != -1) {
			buffer.write(data, 0, nRead);
		}
		buffer.flush();
		
		return buffer.toByteArray();
	}

	public static void main(String[] args) throws HipaaApplicationException {
		//InputStream readXSDDataAsStream = readXSDDataAsStream("276-A1.xsd");
		//byte[] data = new byte[readXSDDataAsStream.available()];
		createDocument("276-A1.xsd");
	}
	
}
