package com.softwareag.estd.hipaa.mocks;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import com.softwareag.estd.hipaa.codesource.CodeSourceInfo;
import com.softwareag.estd.hipaa.codesource.dbstore.DatabaseStore;
import com.softwareag.estd.hipaa.codesource.extractors.CodeSetData;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

import mockit.Mock;
import mockit.MockUp;

public class DatabaseStoreMock extends MockUp<DatabaseStore> {
	
	public static HashMap<String, List<CodeSetData>> codeSetData = new HashMap<String, List<CodeSetData>>();
	public static Map<String, HashMap<String, String>> codeSetDataMap = new HashMap<String, HashMap<String, String>>();
	public static Map<String, String> hippaProperties = new HashMap<String, String>();

	
	@Mock
	public void $init(){
		
	}
	
	@Mock
	public String getCodeSetVersion(String codeSourceId) throws Exception
	{
		if (codeSetData.get(codeSourceId) != null) {
			return "1";
		} else {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5042);
			throw new HipaaException(errorMsg);
		}
	}
	
	@Mock
	public void shutdown() {		
	}
	
	@Mock
	public void insertCodeSource(String insertQuery, String codeSourceId, String description, String version, List<CodeSetData> codeSourceData)  throws SQLException {
		codeSetData.put(codeSourceId, codeSourceData);
		HashMap<String, String> codeSetMap = new HashMap<String, String>();
		for (CodeSetData codeSet : codeSourceData) 
			codeSetMap.put(codeSet.getCodeValue().trim(), "");
		codeSetDataMap.put(codeSourceId, codeSetMap);
	}
	
	@Mock
	public void mergeCodeSource(String insertQuery, String codeSourceId, String description, String version, List<CodeSetData> codeSourceData)  throws SQLException {
		mergeCodes(codeSourceId, codeSourceData);
	}
	
	@Mock
	public void addCodes(String insertQuery, String deleteQuery, String codeSourceId, String version, List<CodeSetData> codeSourceData) throws SQLException {
		mergeCodes(codeSourceId, codeSourceData);
	}

	@Mock
	public void deleteCodeSet(String deleteQuery) throws SQLException {
	}
	
	@Mock
	public int getNumberOfRecords(String countQuery) {
		int retVal = -1;
		String codeSourceId = extractCodeSourceId(countQuery, null);
		String searchString = extractSearchString(countQuery);
		
		if(searchString!=null && codeSetData.get(codeSourceId) != null)
		{
			retVal = returnSearchCount(codeSetData.get(codeSourceId),searchString);
		}
		else if (codeSetData.get(codeSourceId) != null) 
		{
			retVal = codeSetData.get(codeSourceId).size();
		} else {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5042);
			throw new HipaaException(errorMsg);
		}

		return retVal;
	}
	
	private int returnSearchCount(List<CodeSetData> list, String searchString) 
	{
		int count = 0;
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i).toString().contains(searchString))
			{
				count++;
			}
		}
		return count;
	}

	private String extractSearchString(String countQuery) 
	{
		return countQuery.contains("LIKE") ? countQuery.substring(countQuery.indexOf("LIKE"), countQuery.indexOf(" OR")).split("%")[1] : null;
	}

	@Mock
	public Set<CodeSetData> readCodeSet(String codeSourceId, String selectQuery) throws SQLException {
		Set<CodeSetData> codeDataSet = new HashSet<CodeSetData>();
		List data = codeSetData.get(codeSourceId);
		String searchString = extractSearchString(selectQuery);
		if (data != null && data.size() > 0 && searchString!=null) 
		{
			for(int i = 0; i < data.size(); i++) 
			{
				if(data.get(i).toString().contains(searchString))
				{
					codeDataSet.add((CodeSetData)data.get(i));
				}
			}
		}
		else if(data != null && data.size() > 0 )
		{
			for(int i = 0; i < data.size(); i++) 
			{
				codeDataSet.add((CodeSetData)data.get(i));
			}
		}
		
		return codeDataSet;
	}
	
	@Mock
	public Set<CodeSetData> readCodeSet(String codeSourceId, String selectQuery, int start, int end) throws SQLException {
		Set<CodeSetData> codeDataSet = new HashSet<CodeSetData>();
		List data = codeSetData.get(codeSourceId);
		int len = end < data.size() ? end : end > data.size() ? data.size() : end;
		if (data != null && data.size() > 0) {
			for(int i = 0; i < len; i++) {
				codeDataSet.add((CodeSetData)data.get(i));
			}
		}
		return codeDataSet;
	}
	
	@Mock
	public Map<String, String> readCodeSetMap(String codeSourceId, String selectQuery) throws SQLException {
		Map<String, String> codeSetMap = codeSetDataMap.get(codeSourceId);
		return codeSetMap;
	}
	
	@Mock
	public void setPropertyValue(String property, String value) {
		hippaProperties.put(property, value);
	}
	
	@Mock
	public String getPropertyValue(String property) {
		return hippaProperties.get(property);
	}
	
	@Mock
	public List<CodeSourceInfo> getImportedCodeSetList() {
		List<CodeSourceInfo> codeSetList = new ArrayList<CodeSourceInfo>();
		Set<Entry<String, List<CodeSetData>>> entrySet = codeSetData.entrySet();
		
		for (Entry entry : entrySet) {
			ArrayList<CodeSetData> list = (ArrayList<CodeSetData>) entry.getValue();
			CodeSourceInfo info = new CodeSourceInfo();
			info.setCodeSourceId(entry.getKey().toString());
			try {
				info.setVersion(Integer.parseInt(getCodeSetVersion(entry.getKey().toString())));
			} catch (Exception e) {
			}
			info.setDescription(list.get(0).getShortDescription());
			codeSetList.add(info);
		} 
		
		return codeSetList;
	}


	private void mergeCodes(String codeSourceId,List<CodeSetData> codeSourceData) {
		HashMap<String, String> codeSetMap = codeSetDataMap.get(codeSourceId);
		List<CodeSetData> oldCodeSet  = codeSetData.get(codeSourceId);
		for (CodeSetData codeSet : codeSourceData)  {
			if (!oldCodeSet.contains(codeSet)) {
				oldCodeSet.add(codeSet);
			}
			if (!codeSetMap.containsKey(codeSet.getCodeValue().trim())) 
				codeSetMap.put(codeSet.getCodeValue().trim(), "");
		}
		codeSetData.put(codeSourceId, oldCodeSet);
		codeSetDataMap.put(codeSourceId, codeSetMap);
	}
	
	private String extractCodeSourceId (String query, String input) {
		return query.contains("WMHIPAA_CODE_SET_") ? query.substring(query.indexOf("WMHIPAA_CODE_SET_"), query.indexOf(" WHERE")).split("_")[3] : null;
		
	}
}
