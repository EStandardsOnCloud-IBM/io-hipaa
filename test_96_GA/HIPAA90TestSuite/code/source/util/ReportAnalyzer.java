package util;

import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import com.softwareag.estd.hipaa.report.HIPAAReportProcessor;
import com.softwareag.estd.hipaa.report.xml.AuditReport;
import com.softwareag.estd.hipaa.report.xml.ValidationReport;
import com.softwareag.estd.hipaa.report.xml.TElement;
import com.softwareag.estd.hipaa.report.xml.TElementErrors;
import com.softwareag.estd.hipaa.report.xml.TErrData;
import com.softwareag.estd.hipaa.report.xml.TError;
import com.softwareag.estd.hipaa.report.xml.TErrorDataInfo;
import com.softwareag.estd.hipaa.report.xml.TErrorNode;
import com.softwareag.estd.hipaa.report.xml.TFunctionalGroup;
import com.softwareag.estd.hipaa.report.xml.TInterchange;
import com.softwareag.estd.hipaa.report.xml.TLoop;
import com.softwareag.estd.hipaa.report.xml.TSegment;
import com.softwareag.estd.hipaa.report.xml.TTransaction;
import com.softwareag.estd.hipaa.report.xml.ValidationReport;
import com.softwareag.estd.hipaa.report.xml.ValidationStatus;
import com.softwareag.estd.hipaa.validation.info.HIPAAMessageValidationInfo;
import com.softwareag.estd.hipaa.validation.info.HIPAAValidationInfo;

public class ReportAnalyzer {

	public static boolean compareReports(String XEngineXML, String SAGXML) throws Exception {
		AuditReport XEngineReport = getReportObjectXEngine(XEngineXML);
		boolean result = true;
		if(SAGXML.contains("<HIPAAMessageValidationInfo")) {
			result  = compareReports(XEngineReport, getReportObjectSAGNew(SAGXML));
		} else {
			ValidationReport SAGReport = getReportObjectSAG(SAGXML);
			result  = compareReports(XEngineReport, SAGReport);
		}
		return result;
	}

	private static boolean compareReports(AuditReport XEngineReport,
			ValidationReport SAGReport) {

		System.out.println("Comparing the total errors between the reports");
		if(XEngineReport.getNumberOfErrors()!= SAGReport.getNumberOfErrors()) {
			System.out.println("\n\n @@@@@@@@@@@@ total number of errors of xengine  ( " + XEngineReport.getNumberOfErrors()
					+")and sag report  ("+SAGReport.getNumberOfErrors()+") do not match ");
			return false;
		}

		return true;
	}

	private static boolean compareReports(AuditReport XEngineReport,
			HIPAAMessageValidationInfo SAGReport) {

		System.out.println("Comparing the total errors between the reports");
		if(XEngineReport.getNumberOfErrors()!= SAGReport.getTotalNumberOfErrors()) {
			System.out.println("\n\n @@@@@@@@@@@@ total number of errors of xengine  ( " + XEngineReport.getNumberOfErrors()
					+")and sag report  ("+SAGReport.getTotalNumberOfErrors()+") do not match ");
			return false;
		}

		if(!XEngineReport.getAuditStatus().toString().trim().equalsIgnoreCase(SAGReport.getValidationResult().trim())) {
			System.out.println("\n\n @@@@@@@@@@@@ validation status of xengine  ( " + XEngineReport.getAuditStatus().toString()
					+")and validation status for sag report  ("+SAGReport.getValidationResult()+") do not match ");
			return false;
		}

		return true;
	}

	private static ValidationReport getReportObjectSAG(String SAGXML)
			throws JAXBException {
		JAXBContext context = JAXBContext.newInstance(ValidationReport.class);
		Unmarshaller unmarsheller = context.createUnmarshaller();
		ValidationReport report = (ValidationReport)unmarsheller.unmarshal(new ByteArrayInputStream(SAGXML.getBytes()));
		return report;
	}

	private static HIPAAMessageValidationInfo getReportObjectSAGNew(String SAGXML)
			throws Exception {
		return HIPAAReportProcessor.getValidationInfo(SAGXML);
	}

	private static AuditReport getReportObjectXEngine(String XEngineXML)
			throws JAXBException {
		JAXBContext context = JAXBContext.newInstance(AuditReport.class);
		Unmarshaller unmarsheller = context.createUnmarshaller();
		AuditReport report = (AuditReport)unmarsheller.unmarshal(new ByteArrayInputStream(XEngineXML.getBytes()));
		return report;
	}



}


class TErrorComparator implements Comparator<TError> {

	@Override
	public int compare(TError error1, TError error2) {
		TErrData errData1 = error1.getErrorDataInfo().getErrData();
		TErrData errData2 = error2.getErrorDataInfo().getErrData();
		if(errData1.getValue().equals(errData2.getValue())) {
			String errorLine1 = getSegmentData(error1);
			String errorLine2 = getSegmentData(error2);
			return errorLine1.compareTo(errorLine2);
		} else  {
			return errData1.getValue().compareTo(errData2.getValue());
		}
	}

	public static String getSegmentData(TError error1) {
		StringBuffer error1lineBuffer = new StringBuffer();
		TErrData part1 = error1.getErrorDataInfo().getPart1();
		if(part1!=null) {
			error1lineBuffer.append(part1.getValue());
		}

		TErrData part2 = error1.getErrorDataInfo().getErrData();
		TErrData part3 = error1.getErrorDataInfo().getPart3();

		if(part2!=null && part3!=null) {
			error1lineBuffer.append(part2.getValue());
		}

		if(part3!=null) {
			error1lineBuffer.append(part3.getValue());
		}

		return error1lineBuffer.toString();
	}

}