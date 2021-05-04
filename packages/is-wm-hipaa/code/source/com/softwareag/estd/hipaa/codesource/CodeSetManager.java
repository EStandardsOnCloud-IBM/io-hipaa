package com.softwareag.estd.hipaa.codesource;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.caching.HipaaCacheManager;
import com.softwareag.estd.hipaa.codesource.dbstore.DatabaseStore;
import com.softwareag.estd.hipaa.codesource.extractors.BatchCodeSetHandler;
import com.softwareag.estd.hipaa.codesource.extractors.CodeSetData;
import com.softwareag.estd.hipaa.codesource.extractors.ICodeSetHandler;
import com.softwareag.estd.hipaa.codesource.extractors.MetaDataReader;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.webmethods.sc.StringUtils;
import com.wm.data.IData;
import com.wm.data.IDataFactory;
import com.wm.data.ValuesEmulator;

/**
 * This is a Singleton class to handle the code set import into database, caching of code set
 * and the searching of code set 
 * @author inste
 *
 */
/**
 * @author BKH
 *
 */
public class CodeSetManager {
	
	private static CodeSetManager manager = null;
	public static final String PROPERTY_PAGINATION_SIZE = "CODESET_PAGINATION_SIZE";
	private int DEFAULT_CODESET_PAGINATION_SIZE = 35;
	private static final String VERSION = "version";
	private static final String STATUS = "status";
	private static final String CODESOURCE = "CODESOURCE_";
	private static final String CACHED = "_CACHED";
	
	private CodeSetManager() {
	}
	
	public static synchronized CodeSetManager getInstance() {
		if (manager == null) {
			manager = new CodeSetManager();
		}
		return manager;
	}
	
	public void setCodeSetPaginationSize(int paginationSize) {
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			String size = String.valueOf(paginationSize);
			store.setPropertyValue(PROPERTY_PAGINATION_SIZE, size);
		}  catch (Exception e) {
			throw new HipaaException(e);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
	}
	
	public int getCodeSetPaginationSize() throws HipaaApplicationException {
		int retVal = DEFAULT_CODESET_PAGINATION_SIZE;
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			String size = store.getPropertyValue(PROPERTY_PAGINATION_SIZE);
			if (!HipaaStringUtils.isBlank(size)) {
				retVal = StringUtils.toInt(size,retVal);
			}
		} catch (Exception e) {
			throw new HipaaApplicationException(e);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		return retVal;
	}
	/**
	 * This method gets the list of all the imported code sets from the database.
	 * @return
	 * @throws HipaaException
	 */
	public List<CodeSourceInfo> getImportedCodeSetList() {
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			return store.getImportedCodeSetList();
		} catch(Exception e) {
			throw new HipaaException(e);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
	}
	
	/**
	 * Gets the latest installed version of the code set. All the directories in the /WmHIPAA/resources/codesources
	 * are looped over and the highest version numbered directory is the latest version.
	 * @return
	 */
	public int getLatestInstalledVersion() {
		int latestVersion = 0;
		String codeSourcesDir = MetaDataReader.getCodeSourcesDirectory();
		File f = new File(codeSourcesDir);
		File[] fileList = f.listFiles();
		//Loop of all the directories. The directory names are in the format
		//version<version_number> like version1, version2 etc.
		//The directory which has the highest number is the latest version.
		for(int i = 0; i < fileList.length; i++) {
			if (fileList[i].isDirectory()) {
				String name = fileList[i].getName();
				//The directory name is in the format "version1"
				//The version number is at index 7
				int iVersion = getVersionNumber(name);
				if (iVersion > latestVersion) {
					latestVersion = iVersion;
				} else if (iVersion == -1) {
					LoggerFactory.getCodeSourceLogger().logTrace(5036, name);
				}
			}
		}
		return latestVersion;
	}
	
	private int getVersionNumber(String directoryName) {
		int iVersion = -1;
		if (directoryName.length() >= 8 && directoryName.startsWith(VERSION)) {
			String versionNumber = directoryName.substring(7);
			if (HipaaStringUtils.isInteger(versionNumber)) {
				iVersion = Integer.valueOf(versionNumber);
			}
		}
		return iVersion;
	}
	/**
	 * Returns the list of code sets which are not yet imported.
	 * This method gets the list of all the available code sets
	 * and also the list of all the imported codesets.
	 * If there is any code set in the available list which is not
	 * yet imported, then this method returns that code source.
	 * @return
	 * @throws HipaaException
	 */
	public List<CodeSourceInfo> getToBeImportedCodeSetList() {
		ArrayList<CodeSourceInfo> toBImportedList = new ArrayList<CodeSourceInfo>();
		
		//Get the list of the latest available code sets which can be imported
		List<CodeSourceInfo> latestInstalledList = getLatestInstalledCodeSetList();
		
		//Get the list of the imported code set list
		List<CodeSourceInfo> importedList = getImportedCodeSetList();
		
		//Check if the latest available code sets are already imported. If not
		//add it to the ToBe imported list
		for (int i = 0; i < latestInstalledList.size(); i++) {
			CodeSourceInfo info = latestInstalledList.get(i);
			boolean added = false;
			for (int j = 0; j < importedList.size(); j++) {
				//The code set is imported. Now check if the version is the latest.
				//If it is not latest, add it to the ToBe imported list.
				CodeSourceInfo importedInfo = importedList.get(j);
				if (importedInfo.getCodeSourceId().equals(info.getCodeSourceId())) {
					added = true;
					if (importedInfo.getVersion() < info.getVersion()) {
						toBImportedList.add(info);
						break;
					}
				}
			}
			//If the codeset is not imported yet, add it to the ToBe imported list
			if (!added) {
				toBImportedList.add(info);
			}
		}
		return toBImportedList;
	}
	/**
	 * Returns the list of the latest code sets which are available. These might or might not have been imported.
	 * @return
	 */
	public List<CodeSourceInfo> getLatestInstalledCodeSetList() {
		ArrayList<CodeSourceInfo> retList = new ArrayList<CodeSourceInfo>();
		String codeSourcesDir = MetaDataReader.getCodeSourcesDirectory();
		int latestVersion = getLatestInstalledVersion();
		
		String latestCodeSetDirectory = codeSourcesDir + File.separator + VERSION + latestVersion;
		File latestCodes = new File(latestCodeSetDirectory);
		if (latestCodes.exists()) {
			File[] codeSets = latestCodes.listFiles();
			for (int i = 0; i < codeSets.length; i++) {
				String name = codeSets[i].getName();
				//The directory name is in the format codesource_1
				//The code source id is at location 11
				String codeSourceId = name.substring(11);
				MetaDataReader reader = new MetaDataReader(codeSourceId, String.valueOf(latestVersion));
				String desc = reader.getDescription();
				CodeSourceInfo info = new CodeSourceInfo();
				info.setCodeSourceId(codeSourceId);
				info.setVersion(latestVersion);
				info.setDescription(desc);
				retList.add(info);
			}
		}
		return retList;

	}

	public void customDeleteCodes(String codeSourceId, String codesToDeletebase64Encoded) {
		
		int latestInstalledVersion = getLatestInstalledVersion();
		String version = String.valueOf(latestInstalledVersion);
		try {
			MetaDataReader reader = new MetaDataReader(codeSourceId, version);
			//Get the implementation of the CodeSetHandler class
			ICodeSetHandler handler = getCodeSetHandlerInstance(reader);
			//Read the custom codes
			handler.customDeleteCodes(codeSourceId, codesToDeletebase64Encoded, reader.getTableName());
			//If the data is cached, remove it from the cache, so that the new imported data gets cached when the
			//next access happens.
			removeFromCache(codeSourceId);
		} catch (Exception e) {
			LoggerFactory.getCodeSourceLogger().logError(5025, codeSourceId, version, HIPAAUtils.getStackTraceMessage(e));
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5041, "deleting custom");
			throw new HipaaException(errorMsg);
		}
	}

	public void addCustomCodes(String codeSourceId, String codeSourcesBase64Encoded) {
		
		int latestInstalledVersion = getLatestInstalledVersion();
		String version = String.valueOf(latestInstalledVersion);
		try {
			MetaDataReader reader = new MetaDataReader(codeSourceId, version);
			//Get the implementation of the CodeSetHandler class
			ICodeSetHandler handler = getCodeSetHandlerInstance(reader);
			//Read the custom codes
			List<CodeSetData> codeList = handler.readCustomCodes(codeSourcesBase64Encoded);
			LoggerFactory.getCodeSourceLogger().logInfo(5028, codeSourceId, version, String.valueOf(codeList.size()));
			//Insert the codeset data into the database
			handler.addCodes(codeList, codeSourceId, version,reader.getTableName());
			
			//If the data is cached, remove it from the cache, so that the new imported data gets cached when the
			//next access happens.
			removeFromCache(codeSourceId);
		} catch (Exception e) {
			LoggerFactory.getCodeSourceLogger().logError(5025, codeSourceId, version,HIPAAUtils.getStackTraceMessage(e));
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5041, "adding custom");
			throw new HipaaException(errorMsg);
		}
	}
	


	/**
	 * This method extracts the codes from the codeset files and inserts them into the database
	 * table
	 * @param version The version of the code source list to import
	 * @param codeSourceList  The list of code source Ids to import
	 * @param pipeline  The input pipeline 
	 */
	
	public void importCodeSources(String[] codeSourceList, boolean merge, IData pipeline) {
		
		ArrayList<IData> result = new ArrayList<IData>();
		int latestInstalledVersion = getLatestInstalledVersion();
		String version = String.valueOf(latestInstalledVersion);
		for (int i = 0; i < codeSourceList.length; i++) {

			String codeSource = codeSourceList[i];
			IData resultData = IDataFactory.create();
			ValuesEmulator.put(resultData , "codeSourceId", codeSource);

			String  handlerClass = null;
			try {
				MetaDataReader reader = new MetaDataReader(codeSource, version);
				//Get the implementation of the CodeSetHandler class
				ICodeSetHandler handler = getCodeSetHandlerInstance(reader);
				if (handler instanceof BatchCodeSetHandler) {
					BatchCodeSetHandler batchHandler = (BatchCodeSetHandler) handler;
					batchHandler.addCodeBatchWise(codeSource, version, merge);
				} else {
					//Extract the codes fromt the code set files
					List<CodeSetData> codeList = handler.extractCodes(codeSource, version);
					LoggerFactory.getCodeSourceLogger().logInfo(5018, codeSource, version, String.valueOf(codeList.size()));
					//Insert the codeset data into the database
					
					handler.importIntoDB(codeList, codeSource, reader.getDescription(), version, merge, reader.getTableName());
					}
				//If the data is cached, remove it from the cache, so that the new imported data gets cached when the
				//next access happens.
				removeFromCache(codeSource);
				ValuesEmulator.put(resultData , STATUS, "Success");
				result.add(resultData);
			} catch (Exception e) {
				LoggerFactory.getCodeSourceLogger().logError(5003, handlerClass, codeSource, version, HIPAAUtils.getStackTraceMessage(e));
				String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5041, "importing");
				ValuesEmulator.put(resultData , STATUS, "Error");
				ValuesEmulator.put(resultData , "errorMsg", errorMsg);
				result.add(resultData);
			}
		}
		IData[] resultList = new IData[result.size()];
		resultList = result.toArray(resultList);
		ValuesEmulator.put(pipeline, "result", resultList);

	}

	public CodeSetData[] queryCodes(String codeSourceId, String searchString) {
		CodeSetData[] codeSet = null;
		String version = null;

		try {
			version = getCurrentVersion(codeSourceId);
			MetaDataReader reader = new MetaDataReader(codeSourceId, version);
			ICodeSetHandler codeSetHandler = getCodeSetHandlerInstance(reader);
			codeSet = codeSetHandler.searchFromDB(codeSourceId, searchString, reader.getTableName());
		} catch(Exception e) {
			LoggerFactory.getCodeSourceLogger().logTrace(5014, codeSourceId, version,e.getMessage());
		}
		return codeSet;
	}

	
	// WMH-270 : Modified method signature from Set<CodeSteData> to Map<String, String>
	// for optimizing cache storage memory.
	public Map<String, String> getCodes(String codeSourceId, String version) {

		Map<String, String> codeSetMap;
		try {
			//Check if the codes are cached. If not cache the codes.
			String lookupKey = CODESOURCE + codeSourceId;
			HipaaCacheManager cachemanager = HipaaCacheManager.getInstance();
			String cached = (String)cachemanager.get(codeSourceId + CACHED);
			if (HipaaStringUtils.isBlank(cached) || "false".equals(cached)) {
				//The codes are not cached. Read the codes from DB and cache them
				//in ehCache
				cacheListFromDatabase(codeSourceId, version);
			} 
			
			//Get the code set from the cache.
			codeSetMap = (Map<String, String>) cachemanager.get(HipaaCacheManager.CACHE_KEY_CODESOURCE , lookupKey);
			
		} catch (Exception e) {
			String errMsg = LoggerFactory.getCodeSourceLogger().getMessage(5007, codeSourceId, e);
			LoggerFactory.getCodeSourceLogger().logTrace(5007, codeSourceId, e.getMessage());
			return null;
			//throw new HipaaException(errMsg);
		}
		return codeSetMap;
	}

	public int getNumberOfCodes(String codeSourceId) {
		String version = getCurrentVersion(codeSourceId);
		MetaDataReader reader = new MetaDataReader(codeSourceId, version);
		ICodeSetHandler codeSetHandler = getCodeSetHandlerInstance(reader);
		return codeSetHandler.getNumberOfRecords(codeSourceId, reader.getTableName());

	}
	
	/**
	 * This method checks if the given code is present in the imported code set.
	 * The search happens on the cached code sets. When the first time the 
	 * search is triggered for a code source, the data is fetched from the
	 * database and then cached in ehcache.
	 * @param code
	 * @param codeSource
	 * @return
	 */
	public boolean isCodePresent(String code, String codeSource) {
		boolean isPresent = false;
		
		if (!HipaaStringUtils.isEmpty(code) && !HipaaStringUtils.isEmpty(codeSource)) {
			//LoggerFactory.getCodeSourceLogger().logDebug(5009, codeSource);
			String installedVersion = getCurrentVersion(codeSource);
			// WMH-270 : getCodes returns Map<String, String> object instead of Set<CodeSetData>.
			Map<String, String> csm = null;
			csm = getCodes(codeSource, installedVersion);
			if (csm != null && csm.containsKey(code.trim())) {
				isPresent = true;
			}
		}
		
		return isPresent;
	}

	public String[] getCodes(String codeSourceId, int startIndex, int endIndex) throws HipaaApplicationException {
		String version = getCurrentVersion(codeSourceId);
		return getCodes(codeSourceId, version, startIndex, endIndex);
	}
	
	/**
	 * Get the codes from a given start index to the endindex
	 * @param codeSourceId
	 * @param version
	 * @param startIndex
	 * @param endIndex
	 * @return
	 * @throws HipaaApplicationException 
	 */
	public String[] getCodes(String codeSourceId, String version,
			int startIndex, int endIndex) throws HipaaApplicationException {
		
		// WMH-270 : Modified as UI codesource view query will be done directly into memory based on pagination size.
		version = getCurrentVersion(codeSourceId);
		MetaDataReader reader = new MetaDataReader(codeSourceId, version);
		ICodeSetHandler codeSetHandler = getCodeSetHandlerInstance(reader);
		Set<CodeSetData> codeSet;
		try {
			codeSet = codeSetHandler.readFromDB(codeSourceId, reader.getTableName(), startIndex, (endIndex - startIndex + 1));
		} catch (Exception e) {
			LoggerFactory.getCodeSourceLogger().logTrace(5014, codeSourceId, version,e.getMessage());
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5041, "retreiving");
			//throw new HipaaApplicationException(errorMsg);
			return null;
		} 

		CodeSetData[] ret = new CodeSetData[codeSet.size()];
		ret = codeSet.toArray(ret);

		//If startIndex and endIndex are 0, then return all the codes
		if (startIndex == 0 && endIndex == 0) {
			startIndex = 1;
			endIndex = ret.length;
		}
		
		if(startIndex > endIndex || startIndex > ret.length) {
			startIndex = 1;
		}
		
		//If endIndex is greater than the number of codes, then set 
		//the endIndex to the number of codes.
		if (endIndex > ret.length) {
			endIndex = ret.length;
		}
		String[] retData = new String[endIndex - startIndex + 1];
		int j = 0;
		for (int i = startIndex - 1; i < endIndex; i++) {
			retData[j++] = ret[i].toString();
		}

		return retData;
	}
	
	
	private void removeFromCache(String codeSourceId) {
		String lookupKey = CODESOURCE + codeSourceId;
		HipaaCacheManager cachemanager = HipaaCacheManager.getInstance();
		cachemanager.remove(HipaaCacheManager.CACHE_KEY_CODESOURCE , lookupKey);
		cachemanager.remove(codeSourceId + CACHED);
	}
	
	private boolean cacheListFromDatabase(String codeSourceId, String version) {
		boolean retVal = false;
		try {
			Map<String, String> codeSetMap = null;
			MetaDataReader reader = new MetaDataReader(codeSourceId, version);

			ICodeSetHandler codeSetHandler = getCodeSetHandlerInstance(reader);
			codeSetMap = codeSetHandler.readCodesFromDB(codeSourceId, reader.getTableName());
			HipaaCacheManager cachemanager = HipaaCacheManager.getInstance();
			String lookupKey = CODESOURCE + codeSourceId;
			LoggerFactory.getCodeSourceLogger().logTrace(5017, codeSourceId);
			// WMH-270 : Modified cache value from Set<CodeSetValue> to Map<String, String>.
			cachemanager.put(HipaaCacheManager.CACHE_KEY_CODESOURCE , lookupKey, codeSetMap);
			cachemanager.put(codeSourceId + CACHED, "true");
			retVal = true;
		} catch(Exception e) {
			LoggerFactory.getCodeSourceLogger().logTrace(5014, codeSourceId, version,e.getMessage());
		}
		return retVal;
	}
	
	private String getCurrentVersion(String codeSourceId) {
		String installedVersion = null;
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			installedVersion = store.getCodeSetVersion(codeSourceId);
			if (HipaaStringUtils.isBlank(installedVersion)) {
				String msg = LoggerFactory.getCodeSourceLogger().getMessage(5023, codeSourceId);
				throw new HipaaException(msg);
			}
		} catch (HipaaException e) {
			LoggerFactory.getGeneralLogger().logTrace(1000, e.getLocalizedMessage());
			throw e;
		} catch (Exception e) {
			LoggerFactory.getGeneralLogger().logTrace(1000, e.getLocalizedMessage());
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5042);
			throw new HipaaException(errorMsg);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		return installedVersion;
	}
	
	private ICodeSetHandler getCodeSetHandlerInstance(MetaDataReader reader) {
		ICodeSetHandler handler = null;
		String handlerClass = reader.getHandlerClass();
		if (HipaaStringUtils.isBlank(handlerClass)) {
			handlerClass = "com.softwareag.estd.hipaa.codesource.extractors.CommonExtractor";
		}
		
		try {
			Class service = Class.forName(handlerClass);
			handler = (ICodeSetHandler) service.newInstance();
		} catch(Exception e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5001, reader.getCodeSourceId(), reader.getVersion(), e);
			throw new HipaaException(errorMsg);
		}
		return handler;
	}

	
	/*
	 * This will return the code long description given the code and codeSourceId
	 */
	public String getCodeDescription(String code, String codeSourceId) {
		String description = null;
		try {
			String version = getCurrentVersion(codeSourceId);
			MetaDataReader reader = new MetaDataReader(codeSourceId, version);
			ICodeSetHandler codeSetHandler = getCodeSetHandlerInstance(reader);
			description = codeSetHandler.getCodeDescription(code, reader.getTableName());
		} catch (Exception e) {
			LoggerFactory.getCodeSourceLogger().logTrace(5007, codeSourceId, e.getMessage());
			return null;
		}
		return description;
	}	
}
