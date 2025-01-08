package com.softwareag.estd.hipaa.report;

import java.io.*;
import java.nio.charset.StandardCharsets;

import javax.xml.XMLConstants;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.softwareag.estd.hipaa.common.utils.ServerUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;


public class GenerateHTML {

	private static String xslReportFile;

	static {
		File isHome = ServerUtils.getHomeDirectory();
		xslReportFile =
		        isHome.getAbsolutePath() + File.separator + "packages" + File.separator + "WmHipaa" + File.separator
		                + "resources" + File.separator + "xsl" + File.separator + "Report.xsl";
	}

	public void generateHTML(IData validationOutput, String xmlReport) {
		InputStream byteArrayInputStream = null;
		ByteArrayOutputStream byteArrayOutputStream = null;
		try {
			File xslfile = new File(xslReportFile);
			if (xslfile.exists()) {
				TransformerFactory tFactory = TransformerFactory.newInstance();
				try {
					tFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
					tFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, "");
				} catch (Exception exc) {
					// Dropping the expected exception message since this is done as part of fixing SAST issues
				}
				Transformer transformer =
						tFactory.newTransformer(new javax.xml.transform.stream.StreamSource(
								new StringReader(HIPAAXMLUtils.readFromFile(xslReportFile))));
				setSeverityParameters(transformer);
				StreamSource source = new javax.xml.transform.stream.StreamSource();
				byteArrayInputStream = new ByteArrayInputStream(xmlReport.getBytes(StandardCharsets.UTF_8));
				source.setInputStream(byteArrayInputStream);
				byteArrayOutputStream = new ByteArrayOutputStream(100000);
				StreamResult outputResult = new javax.xml.transform.stream.StreamResult(byteArrayOutputStream);
				transformer.transform(source, outputResult);
				ValuesEmulator.put(validationOutput, "HTML_Report", new String(byteArrayOutputStream.toByteArray()));
				byteArrayInputStream.close();
				byteArrayOutputStream.close();
			}
		} catch (Exception e) {
			LoggerFactory.getReportingLogger().logError("Not able to generate HTML report for the xmlReport", e);
		}finally{
			if(byteArrayInputStream !=null){
				try {
	                byteArrayInputStream.close();
                } catch (IOException e) {
                	LoggerFactory.getReportingLogger().logError("Not able to close the stream created for HTML report", e);
                }
			}
			if(byteArrayOutputStream!=null){
				try {
	                byteArrayOutputStream.close();
                } catch (IOException e) {
					LoggerFactory.getReportingLogger().logError("Not able to close the stream created for HTML report",
					        e);
                }
			}
		}
	}

	private void setSeverityParameters(Transformer transformer) {
		if (transformer != null) {
			transformer.setParameter("error", HipaaConfig.getValue(HIPAAConstants.REPORT_SEVERITY_ERROR, "yes"));
			transformer.setParameter("warning", HipaaConfig.getValue(HIPAAConstants.REPORT_SEVERITY_WARNING, "yes"));
			transformer.setParameter("information", HipaaConfig.getValue(HIPAAConstants.REPORT_SEVERITY_INFO, "yes"));
			transformer.setParameter("ignore", HipaaConfig.getValue(HIPAAConstants.REPORT_SEVERITY_IGNORE, "no"));
		}
	}

	// For testing
	public void generateHTML(IData validationOutput, String xmlReport, String xslFile) {
		if (!new File(xslReportFile).exists()) {
			xslReportFile = xslFile;
		}
		System.out.println("XSLFilePath:-    " + xslReportFile);
		generateHTML(validationOutput, xmlReport);
	}

	// public static void main(String[] args) {
	// try {
	//
	// TransformerFactory tFactory = TransformerFactory.newInstance();
	//
	// Transformer transformer =
	// tFactory.newTransformer(new javax.xml.transform.stream.StreamSource(
	// "C:\\Code_base\\HIPAA\\trunk\\packages\\WmHipaa\\resources\\xsl\\Report.xsl"));
	//
	// transformer.transform(new javax.xml.transform.stream.StreamSource("C:\\temp\\error.xml"),
	// new javax.xml.transform.stream.StreamResult(new FileOutputStream("C:\\temp\\error.html")));
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// }

}
