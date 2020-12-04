package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.softwareag.estd.hipaa.codesource.dbstore.DatabaseStore;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

public class BatchCodeSetHandler extends ICodeSetHandler{
	
	private final int DEFAULT_NUMBER_OF_ROWS_TO_ADD = 100000;

	@Override
	public List<CodeSetData> extractCodes(String codeSourceId, String version) {
		return null;
	}

	public void addCodeBatchWise(String codeSourceId, String version, boolean merge) throws Exception {
		// TODO Auto-generated method stub
		List<CodeSetData> codes = new ArrayList<CodeSetData>();
		
		MetaDataReader metaDataReader = new MetaDataReader(codeSourceId, version);
		String metaDataCodeSourceFile = metaDataReader.getCodeSetFile();
		String directoryPath = metaDataReader.getCodeSetDirectory();
	
		File f = new File(directoryPath + File.separator + metaDataCodeSourceFile);
		BufferedReader reader = null;
		
		try {
			int codeColumnVal = metaDataReader.getCodeColumn();
			int shortDescColumnVal = metaDataReader.getShortDescriptionColumn();
			int longDescColumnVal = metaDataReader.getLongDescriptionColumn();
			reader = new BufferedReader(new FileReader(f));
			String curLine = null;
			int counter = 0;
			deleteFromDb(codeSourceId,version, merge, metaDataReader.getTableName());
			while((curLine = reader.readLine()) != null) {
				String[] split = curLine.split(metaDataReader.getDelimiter());
				if (split != null && HipaaStringUtils.isNotBlank(split[0])) {
					CodeSetData codeData = new CodeSetData();
					codeData.setCodeValue(split[codeColumnVal-1]);
					if (shortDescColumnVal > 0 && split.length > shortDescColumnVal) 
						codeData.setShortDescription(split[shortDescColumnVal-1]);
					if (longDescColumnVal > 0 && split.length > longDescColumnVal) 
						codeData.setLongDescription(split[longDescColumnVal-1]);
					codes.add(codeData);
					counter++;
				}

				if (counter >= DEFAULT_NUMBER_OF_ROWS_TO_ADD) {
					counter = 0;
					importIntoDB(codes, codeSourceId, metaDataReader.getDescription(), version, merge, metaDataReader.getTableName());
					codes.clear();
				}
			}
			if (codes.size() > 0) {
				importIntoDB(codes, codeSourceId, metaDataReader.getDescription(), version, merge, metaDataReader.getTableName());
			}
		} finally {
			if (reader != null) {
				try {
					reader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			codes.clear();
		}
	}
	
	public void importIntoDB(List<CodeSetData> csd, String codeSourceId, String description, String version, boolean merge, String tableName) throws HipaaException {
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			String insertQuery = getInsertQuery(tableName);
			LoggerFactory.getCodeSourceLogger().logInfo(5015, codeSourceId, version, String.valueOf(csd.size()));
			if (!merge) {
				store.insertCodeSource(insertQuery, codeSourceId, description, version, csd);
			} else {
				store.mergeCodeSource(tableName, codeSourceId, description, version, csd);
			}
		} catch (Exception e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5006, codeSourceId, version, e.getMessage());
			throw new HipaaException(errorMsg);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
	}
	
	private void deleteFromDb (String codeSourceId, String version,boolean merge, String tableName) {
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			String deleteQuery = getDeleteQuery(merge,tableName);
			store.deleteCodeSet(deleteQuery);
			LoggerFactory.getCodeSourceLogger().logInfo(5019, codeSourceId, version);
		} catch (Exception e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5006, codeSourceId, version, e.getMessage());
			throw new HipaaException(errorMsg);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
	}
	
	private String getDeleteQuery(boolean forMerge,String tableName) {
		String deleteQuery = null;
		if (forMerge) {
			deleteQuery = "DELETE FROM " + tableName + " WHERE CUSTOM ='N' AND DELETED='N'";
		} else {
			deleteQuery = "DELETE FROM " + tableName;
		}
		return deleteQuery;
	}
	
	private String getInsertQuery(String tableName) {
		return "INSERT INTO " + tableName + " VALUES (?,?,?,?,?)";
	}
}
