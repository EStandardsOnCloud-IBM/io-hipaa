package utils;

// -----( IS Java Code Template v1.2
// -----( CREATED: 2014-09-02 11:08:46 IST
// -----( ON-HOST: MCROHA01.eur.ad.sag

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;
import util.*;
// --- <<IS-END-IMPORTS>> ---

public final class comparator

{
	// ---( internal utility methods )---

	final static comparator _instance = new comparator();

	static comparator _newInstance() { return new comparator(); }

	static comparator _cast(Object o) { return (comparator)o; }

	// ---( server methods )---




	public static final void CompareReportsUsingFiles (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(CompareReportsUsingFiles)>> ---
		// @sigtype java 3.5
		// [i] field:0:required XEngineReportFilePath
		// [i] field:0:required Hipaa90ReportPath
		// [o] field:0:required result
		String xEngineReportFile = ValuesEmulator.getString(pipeline, "XEngineReportFilePath");
		String hipaa90ReportPath = ValuesEmulator.getString(pipeline, "Hipaa90ReportPath");
		try {
		String xEngineReport = HIPAAXMLUtils.readFromFile(xEngineReportFile);
		String hipaaReport = HIPAAXMLUtils.readFromFile(hipaa90ReportPath);
		boolean result = ReportAnalyzer.compareReports(xEngineReport, hipaaReport);
		ValuesEmulator.put(pipeline, "result", result);
		}catch(Exception ex) {
			throw new ServiceException(ex);
		}
			
		// --- <<IS-END>> ---

                
	}



	public static final void compareXMLReports (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(compareXMLReports)>> ---
		// @sigtype java 3.5
		// [i] field:0:required XEngineReportXML
		// [i] field:0:required HIPAA90ReportXML
		// [o] field:0:required result
		String XEngineReport = ValuesEmulator.getString(pipeline, "XEngineReportXML");
		String hipaa90Report = ValuesEmulator.getString(pipeline, "HIPAA90ReportXML");
		try {
			boolean result = ReportAnalyzer.compareReports(XEngineReport, hipaa90Report);
			ValuesEmulator.put(pipeline, "result", result);
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		
			
		// --- <<IS-END>> ---

                
	}
}

