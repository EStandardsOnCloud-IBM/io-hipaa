package com.softwareag.estd.hipaa.ui.codeSource;

import java.util.ArrayList;
import java.util.List;

import com.softwareag.estd.hipaa.codesource.CodeSetManager;
import com.softwareag.estd.hipaa.codesource.CodeSourceInfo;
import com.softwareag.estd.hipaa.codesource.extractors.CodeSetData;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.wm.data.IData;


public class CodeSourceUI {

	private CodeSourceUI() {
		super();
	}


	/**
	 * Will return the list of code sources installed by the user in the format as <br>
	 * "CodeSourceID, Description, version" <br>
	 * @return
	 */
	public static String[] getImportedCodeSourceList() throws HipaaException {
		
		
		List<String> retVal = new ArrayList<String>();
		List<CodeSourceInfo> importedCodeSetList = CodeSetManager.getInstance().getImportedCodeSetList();
		for (int i = 0; i < importedCodeSetList.size(); i++) {
			retVal.add(importedCodeSetList.get(i).toString());
		}
		String[] ret = new String[retVal.size()];
		ret = retVal.toArray(ret);
		return ret;
	}


	public static void setCodeSetpaginationSize(int size) throws HipaaException{
		CodeSetManager.getInstance().setCodeSetPaginationSize(size);
	}
	
	public static int getCodeSetpaginationSize() throws HipaaApplicationException {
		return CodeSetManager.getInstance().getCodeSetPaginationSize();
	}
	public static String[] searchQuery(String codeSourceID, String searchString) throws HipaaException {
		
		String[] retVal = null;
		CodeSetData[] codeSet = CodeSetManager.getInstance().queryCodes(codeSourceID, searchString);
		retVal = new String[codeSet.length];
		for (int i = 0; i < codeSet.length; i++) {
			retVal[i] = codeSet[i].toString();
		}
		return retVal;
	}
	
	public static int getNumberOfCodes(String codeSourceId) {
		return CodeSetManager.getInstance().getNumberOfCodes(codeSourceId);
	}
	
	/**
	 * Will return the code list in format as "code,shortDescription,longDescription" <br>
	 * @param codeSourceID
	 * @return
	 * @throws HipaaApplicationException 
	 */
	public static String[] getCodeList(String codeSourceID, int startIndex, int endIndex) throws HipaaException, HipaaApplicationException{
		
		return CodeSetManager.getInstance().getCodes(codeSourceID, startIndex, endIndex);
	
	}


	/**
	 * Will return the list of code sources which are available for import in the format as <br>
	 * "CodeSourceID, Description,version" <br>
	 * Only those codeSources should be returned for which the available version is greater than the installed version <br>
	 * @return
	 */
	public static String[] getTobeImportedCodeSourceList() throws HipaaException{
		
		ArrayList<String> retVal = new ArrayList<String>();
		List<CodeSourceInfo> importedCodeSetList = CodeSetManager.getInstance().getToBeImportedCodeSetList();
		for (int i = 0; i < importedCodeSetList.size(); i++) {
			retVal.add(importedCodeSetList.get(i).toString());
		}
		String[] ret = new String[retVal.size()];
		ret = retVal.toArray(ret);
		return ret;
	}
	
	
	/**
	 * Will import the latest code lists from file to DB and will return the result. If there is an error then <br>
	 * the returned string array will have the error message as well.
	 * @param codeSources
	 * @return
	 */
	public static void importCodeSources(String[] codeSourceList, boolean merge, IData importResult) throws HipaaException{
        CodeSetManager.getInstance().importCodeSources(codeSourceList, merge, importResult); 
	}

	public static void addCustomCodes(String codeSourceId, String codeSourcesBase64Encoded) throws HipaaException{
        CodeSetManager.getInstance().addCustomCodes(codeSourceId, codeSourcesBase64Encoded); 
	}


	public static void customDeleteCodes(String codeSourceId, String codesToDeletebase64Encoded) {
        CodeSetManager.getInstance().customDeleteCodes(codeSourceId, codesToDeletebase64Encoded); 
	}
}
