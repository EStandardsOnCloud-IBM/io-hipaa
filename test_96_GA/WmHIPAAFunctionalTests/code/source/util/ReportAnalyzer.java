package utils;

import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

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

public class ReportAnalyzer {

	public static boolean compareReports(String XEngineXML, String SAGXML) throws Exception {
		AuditReport XEngineReport = getReportObjectXEngine(XEngineXML);
		ValidationReport SAGReport = getReportObjectSAG(SAGXML);
		if(false ==  compareTopElements(XEngineReport, SAGReport)){
			return false;
		}


//		compareOtherDetails(XEngineReport, SAGReport);

		return true;
	}

	private static boolean compareOtherDetails(AuditReport XEngineReport,
			ValidationReport SAGReport) {
		// just added the code to compare a single transaction in a iterchange.
		List XEngineerrorList = getTransactionErrors(XEngineReport);
		List SAGErrorList = getTransactionErrorsSAG(SAGReport);
		Collections.sort(XEngineerrorList,new TErrorComparator());
		Collections.sort(SAGErrorList,new TErrorComparator());

		if(XEngineerrorList.size()!=SAGErrorList.size()) {
			return false;
		}

		for (int i = 0; i < XEngineerrorList.size(); i++) {
			TError XEngineError = (TError)XEngineerrorList.get(i);
			TError SAGError = (TError)SAGErrorList.get(i);

			TErrorDataInfo XEngineDataInfo = XEngineError.getErrorDataInfo();
			TErrorDataInfo SAGDataInfo = SAGError.getErrorDataInfo();
			System.out.println("Comparing the XEngine error Data ( "+XEngineDataInfo.getErrData().getValue()+" ) "
					+ "with SAG error Data ( "+SAGDataInfo.getErrData().getValue()+" ) ");

			if(!XEngineDataInfo.getErrData().getValue().
					equals(SAGDataInfo.getErrData().getValue())) {
				return false;
			}

			String segmentData = TErrorComparator.getSegmentData(XEngineError);
			String SAGSegmentData = TErrorComparator.getSegmentData(SAGError);

			System.out.println("Comparing the XEngine segment Data ( "+segmentData+" ) "
					+ "with SAG segment Data ( "+SAGSegmentData+" ) ");

			if(!segmentData.equals(SAGSegmentData)) {
				return false;
			}

		}
		
		return true;
	}

	private static List getTransactionErrors(AuditReport report) {
		TInterchange interChange = (TInterchange)report.getUnrecognizedOrInterchangeOrTransaction().get(0);
		TFunctionalGroup functionalGroup = (TFunctionalGroup)interChange.getFunctionalGroupOrTransaction().get(0);
		List<TTransaction> transactions = functionalGroup.getTransaction();
		TTransaction transaction = transactions.get(0);
		TErrorNode errors = transaction.getTransactionErrors();
		TLoop errorLoop = (TLoop)errors.getErrorOrLoopOrSegment().get(0);
		TSegment segment = (TSegment)errorLoop.getLoopErrors().getErrorOrLoopOrSegment().get(0);
		TElement element = (TElement)segment.getSegmentErrors().getErrorOrCompositeOrElement().get(0);
		TElementErrors elementErrors = element.getElementErrors();
		List errorList = elementErrors.getErrorOrElementOrAttribute();
		return errorList;
	}
	
	private static List getTransactionErrorsSAG(ValidationReport report) {
		TInterchange interChange = (TInterchange)report.getUnrecognizedOrInterchangeOrTransaction().get(0);
		TFunctionalGroup functionalGroup = (TFunctionalGroup)interChange.getFunctionalGroupOrTransaction().get(0);
		List<TTransaction> transactions = functionalGroup.getTransaction();
		TTransaction transaction = transactions.get(0);
		TErrorNode errors = transaction.getTransactionErrors();
		TLoop errorLoop = (TLoop)errors.getErrorOrLoopOrSegment().get(0);
		TSegment segment = (TSegment)errorLoop.getLoopErrors().getErrorOrLoopOrSegment().get(0);
		TElement element = (TElement)segment.getSegmentErrors().getErrorOrCompositeOrElement().get(0);
		TElementErrors elementErrors = element.getElementErrors();
		List errorList = elementErrors.getErrorOrElementOrAttribute();
		return errorList;
	}

	private static boolean compareTopElements(AuditReport XEngineReport,
			ValidationReport SAGReport) {

		System.out.println("Comparing the total errors between the reports");
		if(XEngineReport.getNumberOfErrors()!= SAGReport.getNumberOfErrors()) {
			System.out.println("\n\n @@@@@@@@@@@@ total number of errors of xengine  ( " + XEngineReport.getNumberOfErrors()
					+")and sag report  ("+SAGReport.getNumberOfErrors()+") do not match ");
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