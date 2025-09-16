package pub.estd;

// -----( IS Java Code Template v1.2
// -----( CREATED: 2014-07-24 14:01:55 IST
// -----( ON-HOST: MCINSSIN01.eur.ad.sag

import com.webmethods.estd.hipaa.common.HIPAAConstants;
import com.webmethods.estd.hipaa.common.HipaaService;
import com.webmethods.estd.hipaa.common.HipaaStringUtils;
import com.webmethods.estd.hipaa.common.utils.HIPAAUtils;
import com.webmethods.estd.hipaa.common.utils.HIPAAXMLUtils;
import com.webmethods.estd.hipaa.core.doctype.DocTypeUtils;
import com.webmethods.estd.hipaa.exception.HipaaException;
import com.webmethods.estd.hipaa.logging.BaseLogger;
import com.webmethods.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.ServiceException;
import com.wm.app.tn.doc.BizDocContentPart;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

import java.io.PrintWriter;
import java.io.StringWriter;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class hipaaImpl

{
	// ---( internal utility methods )---

	private hipaaImpl()
	{
		super();
	}

	final static hipaaImpl INSTANCE = new hipaaImpl();
	
	static hipaaImpl _newInstance()
	{
		return new hipaaImpl();
	}

	static hipaaImpl _cast(Object o)
	{
		return (hipaaImpl) o;
	}

	// ---( server methods )---

	public static final void convertHipaaToIData(IData pipeline) throws ServiceException
	{
		// --- <<IS-START(convertHipaaToIData)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required hipaaMessage
		// [i] field:0:optional charsetEncoding
		// [i] field:0:optional documentType
		// [o] record:0:required hipaaIData
		// [o] record:0:required errorMessage

		Object message = ValuesEmulator.get(pipeline, "hipaaMessage"); // mandatory
		String documentType = ValuesEmulator.getString(pipeline, "documentType");
		String charsetEncoding = ValuesEmulator.getString(pipeline, "charsetEncoding"); // optional
		charsetEncoding = charsetEncoding != null ? charsetEncoding
				: HIPAAConstants.DEFAULT_CHARSET_ENCODING;

		if (message == null)
		{
			throw new ServiceException(LoggerFactory.getGeneralLogger().getMessage(2000,
					"hipaaMessage"));
		}

		if (!charsetEncoding.equalsIgnoreCase(HIPAAConstants.DEFAULT_CHARSET_ENCODING)
				&& !HIPAAUtils.isValidCharsetEncoding(charsetEncoding))
		{
			throw new ServiceException(LoggerFactory.getGeneralLogger().getMessage(2001,
					charsetEncoding));
		}

		try {
			// Convert cloud envelope doc type name into namespace
			documentType = DocTypeUtils.getSchemaNSFromEnvDocTypeName(documentType);
			
			IData hipaaIData = HipaaService.getInstance().convertHipaaToIData(message,
					documentType,
					charsetEncoding,
					null);
			
			ValuesEmulator.put(pipeline, "hipaaIData", hipaaIData);
		} catch (Exception he) {
			throw new ServiceException(he);
		}

		// --- <<IS-END>> ---

	}

	public static final void convertIDataToHipaa(IData pipeline) throws ServiceException
	{
		// --- <<IS-START(convertIDataToHipaa)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] record:0:required hipaaIData
		// [i] record:0:optional delimiters
		// [i] - field:0:optional segment
		// [i] - field:0:optional dataElement
		// [i] - field:0:optional componentElement
		// [i] - field:0:optional repetition
		// [o] field:0:required hipaaMessage
		// [o] record:0:required errorMessage

		IData hipaaIData = (IData) ValuesEmulator.get(pipeline, "hipaaIData"); // mandatory
		IData delimiters = (IData) ValuesEmulator.get(pipeline, "delimiters");

		if (hipaaIData == null)
		{
			throw new ServiceException(LoggerFactory.getGeneralLogger().getMessage(2000,
					"hipaaIData"));
		}

		try
		{
			String hipaaMessage = HipaaService.getInstance().convertIDataToHipaa(hipaaIData,
					delimiters);
			ValuesEmulator.put(pipeline, "hipaaMessage", hipaaMessage);

		}
		catch (HipaaException he)
		{
			throw new ServiceException(he);
		}

		// --- <<IS-END>> ---

	}

	public static final void validate(IData pipeline) throws ServiceException
	{
		// --- <<IS-START(validate)>> ---
		// @sigtype java 3.5
		// [i] field:0:optional hipaaDataFile
		// [i] record:0:optional ediDataContentPart
		// [i] field:0:optional split
		// [i] field:0:optional hipaaMessage
		// [o] field:1:required 277A
		// [o] field:1:required 824
		// [o] field:1:required 997
		// [o] field:1:required 999 
		// [o] field:1:required TA1
		// [o] field:0:required HTML_Report
		// [o] field:0:required XML_Report
		// [o] field:0:required invalidData
		// [o] field:0:required validData
		// [o] record:0:required hipaaIData
		// [o] record:0:required errorMessage

		String hipaaInputFileName = ValuesEmulator.getString(pipeline, "hipaaDataFile");
		String hipaaMessage = ValuesEmulator.getString(pipeline, "hipaaMessage");
		Object ediContentPart = ValuesEmulator.get(pipeline, "ediDataContentPart");

		String hipaaString = null;

		//One of hipaaDataFile,ediContentPart,hipaaMessage is mandatory.
		//If multiple of these inputs are specified then they are considered in the following order
		//hipaaDataFile, hipaaMessage, ediContentPart
		if (!HipaaStringUtils.isEmpty(hipaaInputFileName))
		{
			try
			{
				hipaaString = HIPAAXMLUtils.readFromFile(hipaaInputFileName);
			}
			catch (Exception e)
			{
				throw new ServiceException(e);
			}
		}
		else if (!HipaaStringUtils.isEmpty(hipaaMessage))
		{
			hipaaString = hipaaMessage;
		}
		else if (ediContentPart != null)
		{
			hipaaString = new String(((BizDocContentPart) ediContentPart).getBytes());
		}
		else
		{
			throw new ServiceException(LoggerFactory.getGeneralLogger().getMessage(2010,
					"hipaaDataFile or hipaaMessage or ediDataContentPart", "validate"));
		}

		//TODO:  This shouldn't be exposed as a mandatory input. We may have to identofy the 
		// schemafilelocation programatically. If customer plans to use the custom schema they will have to provide the schemafilelcoation explicitly
		//String schemaFileLocation = ValuesEmulator.getString(pipeline, "schemaFileLocation");

		String documentType = ValuesEmulator.getString(pipeline, "documentType");

		try
		{
			HipaaService.getInstance().validate(hipaaString, documentType, pipeline);

		}
		catch (Exception he)
		{
			LoggerFactory.getValidationLogger().logError(HIPAAUtils.getStackTraceMessage(he), he);
			ValuesEmulator.put(pipeline, "errorMessage", he.getLocalizedMessage());
			// throw new ServiceException(he);
		}
		// --- <<IS-END>> ---

	}
	
}
