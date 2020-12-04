package wm.estd.hipaa;

// -----( IS Java Code Template v1.2
// -----( CREATED: 2014-05-30 14:17:48 IST
// -----( ON-HOST: MCINSTE02.eur.ad.sag

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.ui.codeSource.CodeSourceUI;
import com.wm.app.b2b.server.ServiceException;
import com.wm.data.IData;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---
import com.wm.data.ValuesEmulator;

public final class ui

{
	// ---( internal utility methods )---

	private ui() {
		super();
	}

	final static ui INSTANCE = new ui();

	static ui _newInstance() { return new ui(); }

	static ui _cast(Object o) { return (ui)o; }

	// ---( server methods )---




	public static final void getTobeImportedCodeSourceList (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getTobeImportedCodeSourceList)>> ---
		// @sigtype java 3.5

		String[] codeList = CodeSourceUI.getTobeImportedCodeSourceList();
		ValuesEmulator.put(pipeline, "codeList", codeList);
		// --- <<IS-END>> ---
           
	}
	
	
	public static final void getViewCodeSourceList (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(getViewCodeSourceList)>> ---
			// @sigtype java 3.5

			String[] codeList = CodeSourceUI.getImportedCodeSourceList();
			ValuesEmulator.put(pipeline, "codeList", codeList);
			// --- <<IS-END>> ---
	           
		}
	
	public static final void getCodeList (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(getCodeList)>> ---
			// @sigtype java 3.5
			// [i] field:0:optional codeSourceID
			// [i] field:0:required startIndex
			// [i] field:0:required endIndex


		    String codeSourceID = ValuesEmulator.getString(pipeline, "codeSourceID");
		    int startIndex = ValuesEmulator.getInt(pipeline, "startIndex");
		    int endIndex = ValuesEmulator.getInt(pipeline, "endIndex");
		    
			if (HipaaStringUtils.isBlank(codeSourceID)){
		    	String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5030, "codeSourceID");
		    	throw new ServiceException(errorMsg);
			}

		    if (startIndex < 0 ) {
		    	String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5029, startIndex, "startIndex");
		    	throw new ServiceException(errorMsg);
		    }
		    if (endIndex < 0 ) {
		    	String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5029, endIndex, "endIndex");
		    	throw new ServiceException(errorMsg);

		    }

			String[] codeList;
			try {
				codeList = CodeSourceUI.getCodeList(codeSourceID, startIndex, endIndex);
			} catch (HipaaException | HipaaApplicationException e) {
				// TODO Auto-generated catch block
				throw new ServiceException(e);
			}
			ValuesEmulator.put(pipeline, "codeList", codeList);
			// --- <<IS-END>> ---
	           
		}

	public static final void searchCodeList (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(searchCodeList)>> ---
			// @sigtype java 3.5
			// [i] field:0:optional codeSourceID
			// [i] field:0:required searchString

		    String codeSourceID = ValuesEmulator.getString(pipeline, "codeSourceID");
		    String searchString = ValuesEmulator.getString(pipeline, "searchString");

			String[] codeList = CodeSourceUI.searchQuery(codeSourceID, searchString);
			ValuesEmulator.put(pipeline, "codeList", codeList);
			// --- <<IS-END>> ---
	           
		}

	public static final void importCodeSources (IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(importCodeSources)>> ---
			// @sigtype java 3.5
			// [i] field:0:required codeSourceList
			// [i] field:0:optional merge

			String codeSourceIdList =  ValuesEmulator.getString(pipeline, "codeSourceList");
			if (HipaaStringUtils.isEmpty(codeSourceIdList)){
		    	String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5030, "codeSourceList");
		    	throw new ServiceException(errorMsg);
			}

			boolean merge =  ValuesEmulator.getBoolean(pipeline, "merge");
			String[] codeSourceID = codeSourceIdList.split(",");
		    CodeSourceUI.importCodeSources(codeSourceID,merge, pipeline);
			// --- <<IS-END>> ---
	           
		}

	
	public static final void deleteCodes(IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(deleteCodes)>> ---
			// @sigtype java 3.5
			// [i] field:0:required codeSourceID
			// [i] field:0:required codesToDelete
	
			String codeSourceId =  ValuesEmulator.getString(pipeline, "codeSourceID");
			String codesToDeletebase64Encoded =  ValuesEmulator.getString(pipeline, "codesToDelete");
			CodeSourceUI.customDeleteCodes(codeSourceId, codesToDeletebase64Encoded);
			
			// --- <<IS-END>> ---
	           
		}

	public static final void addCustomCodes(IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(addCustomCodes)>> ---
			// @sigtype java 3.5
			// [i] field:0:required codeSourceID
			// [i] field:0:required customCodes
	
			String codeSourceId =  ValuesEmulator.getString(pipeline, "codeSourceID");
			String codeSourcesBase64Encoded = ValuesEmulator.getString(pipeline, "customCodes");
			CodeSourceUI.addCustomCodes(codeSourceId, codeSourcesBase64Encoded);
			
			// --- <<IS-END>> ---
	           
		}

	public static final void setCodeSetPaginationSize(IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(setCodeSetPaginationSize)>> ---
			// @sigtype java 3.5
			// [i] field:0:required paginationSize

			int paginationSize =  ValuesEmulator.getInt(pipeline, "paginationSize");
		    CodeSourceUI.setCodeSetpaginationSize(paginationSize);
			// --- <<IS-END>> ---
	           
		}
	
	public static final void getCodeSetPaginationSize(IData pipeline)
	        throws HipaaApplicationException
		{
			// --- <<IS-START(getCodeSetPaginationSize)>> ---
			// @sigtype java 3.5
		    int size = CodeSourceUI.getCodeSetpaginationSize();
			ValuesEmulator.put(pipeline, "paginationSize", size);

			// --- <<IS-END>> ---
	           
		}
	
	public static final void getNumberofCodes(IData pipeline)
	        throws ServiceException
		{
			// --- <<IS-START(getNumberofCodes)>> ---
			// @sigtype java 3.5
			// [i] field:0:optional codeSourceID

	    	String codeSourceID = ValuesEmulator.getString(pipeline, "codeSourceID");

		    int size = CodeSourceUI.getNumberOfCodes(codeSourceID);
			ValuesEmulator.put(pipeline, "numberOfCodes", size);

			// --- <<IS-END>> ---
	           
		}

}

