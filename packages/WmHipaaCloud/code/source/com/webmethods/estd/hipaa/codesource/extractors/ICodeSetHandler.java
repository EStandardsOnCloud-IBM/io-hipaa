package com.webmethods.estd.hipaa.codesource.extractors;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.bind.DatatypeConverter;

import com.webmethods.estd.hipaa.codesource.dbstore.DatabaseStore;
import com.webmethods.estd.hipaa.common.HipaaStringUtils;
import com.webmethods.estd.hipaa.common.utils.HIPAAUtils;
import com.webmethods.estd.hipaa.exception.HipaaApplicationException;
import com.webmethods.estd.hipaa.exception.HipaaException;
import com.webmethods.estd.hipaa.logging.LoggerFactory;
//import com.sun.org.apache.xerces.internal.impl.dv.util.Base64;

public abstract class ICodeSetHandler implements Serializable {
	
	private static final long serialVersionUID = 6595939852977359584L;

	/**
	 * The implementation of this Handler class should implement this method to
	 * extract the codes from the code set files
	 * @param version
	 * @return
	 * @throws HipaaException
	 */
	public abstract List<CodeSetData> extractCodes(String codeSourceId, String version);
	
	/**
	 * The implementation class should return the name of the table into which the 
	 * code set data which is extracted needs to be stored.
	 * @return
	 * @throws IOException 
	 */
	//public abstract String getDatbaseTableName();
	
	
	public List<CodeSetData> readCustomCodes(
			String codeSourcesBase64Encoded) throws IOException {
		ArrayList<CodeSetData> codes = new ArrayList<CodeSetData>();

		String customCodes = codeSourcesBase64Encoded.substring(23);
		//byte[] customCodeByteArr = Base64.decode(customCodes);
		byte[] customCodeByteArr = DatatypeConverter.parseBase64Binary(customCodes);
		InputStream is = null;
		BufferedReader reader = null;
		try {
			is = new ByteArrayInputStream(customCodeByteArr);
			reader = new BufferedReader(new InputStreamReader(is));
			String curLine = null;
			while ((curLine = reader.readLine()) != null) {
				String[] split = curLine.split("\\" + CodeSetData.SEPARATOR);
				if (split != null && HipaaStringUtils.isNotBlank(split[0])) {
					CodeSetData codeData = new CodeSetData();
					for (int i = 0; i < split.length; i++) {
						if (i == 0) {
							codeData.setCodeValue(split[0]);
						} else if ( i == 1) {
							codeData.setShortDescription(split[1]);

						} else if ( i == 2) {
							codeData.setLongDescription(split[2]);

						}
					}
					codes.add(codeData);
				}
			}
		} finally {
			if (reader != null) {
				reader.close();
			}
			if (is != null) {
				is.close();
			}
		}
		return codes;
	}
	
	/**
	 * Inserts the codeset data into the database table.
	 * @param csd
	 * @param version
	 * @param overwrite
	 * @throws HipaaException
	 */
	public void importIntoDB(List<CodeSetData> csd, String codeSourceId, String description, String version, boolean merge, String tableName) throws HipaaException {
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			String deleteQuery = getDeleteQuery(merge,tableName);
			store.deleteCodeSet(deleteQuery);
			LoggerFactory.getCodeSourceLogger().logInfo(5019, codeSourceId, version);
			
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

	public void addCodes(List<CodeSetData> csd, String codeSourceId, String version,String tableName) throws HipaaException {
		DatabaseStore store = null;
		try {
			store = new DatabaseStore();
			
			String insertQuery = getInsertQuery(tableName);
			LoggerFactory.getCodeSourceLogger().logInfo(5026, codeSourceId, version, String.valueOf(csd.size()));
			store.addCodes(insertQuery, getCustomAddDeleteQuery(tableName), codeSourceId, version, csd);
		} catch (Exception e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5006, codeSourceId, version, e.getMessage());
			throw new HipaaException(errorMsg,e);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
	}

	public CodeSetData[] searchFromDB(String codeSourceId, String searchString, String tableName) throws HipaaApplicationException {
		Set<CodeSetData> codeSet = null;
		DatabaseStore store = null;

		try {
			store = new DatabaseStore();
			codeSet = store.readCodeSet(codeSourceId, getSearchQuery(searchString, tableName));

		} catch (SQLException e) {
			LoggerFactory.getCodeSourceLogger().error(HIPAAUtils.getStackTraceMessage(e),e);
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5007, codeSourceId, e.getMessage());
			throw new HipaaApplicationException(errorMsg);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		CodeSetData[] ret = new CodeSetData[codeSet.size()];
		ret = codeSet.toArray(ret);
		return ret;

	}
	
	public int getNumberOfRecords(String codeSourceId, String tableName) {
		DatabaseStore store = null;
		int noOfRecords = -1;
		try {
			store = new DatabaseStore();
			noOfRecords = store.getNumberOfRecords(getCountQuery(tableName));

		} catch (Exception e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5007, codeSourceId, e.getMessage());
			throw new HipaaException(errorMsg,e);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		return noOfRecords;

	}
	/**
	 * Reads the code set data from the database and returns the code set list.
	 * @return
	 * @throws SQLException 
	 * @throws HipaaApplicationException 
	 * @throws Exception
	 */
	public Set<CodeSetData> readFromDB(String codeSourceId, String tableName) throws HipaaApplicationException {
		Set<CodeSetData> codeSet = null;
		DatabaseStore store = null;

		try {
			store = new DatabaseStore();
			codeSet = store.readCodeSet(codeSourceId, getSelectQuery(tableName));
        } catch (SQLException e) {
			LoggerFactory.getCodeSourceLogger().error(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaApplicationException("Exception occurred: " + e.getLocalizedMessage());
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		return codeSet;
	}
	
	/**
	 * Reads the code set data in range from the database and returns the code set list.
	 * @return
	 * @throws SQLException 
	 * @throws HipaaApplicationException 
	 * @throws Exception
	 */
	public Set<CodeSetData> readFromDB(String codeSourceId, String tableName, int startIdx, int endIdx) throws HipaaApplicationException {
		Set<CodeSetData> codeSet = null;
		DatabaseStore store = null;

		try {
			store = new DatabaseStore();
			codeSet = store.readCodeSet(codeSourceId, getSelectQuery(tableName), startIdx, endIdx);
        } catch (SQLException e) {
			LoggerFactory.getCodeSourceLogger().error(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaApplicationException("Exception occurred: " + e.getLocalizedMessage());
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		return codeSet;
	}


	/**
	 * Reads the code set data from the database and returns the code set map.
	 * @return
	 * @throws SQLException 
	 * @throws HipaaApplicationException 
	 * @throws Exception
	 */
	public Map<String, String> readCodesFromDB(String codeSourceId, String tableName) throws HipaaApplicationException {
		Map<String, String> codeSetMap = null;
		DatabaseStore store = null;

		try {
			store = new DatabaseStore();
			codeSetMap = store.readCodeSetMap(codeSourceId, getSelectQuery(tableName));
        } catch (SQLException e) {
			LoggerFactory.getCodeSourceLogger().error(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaApplicationException("Exception occurred: " + e.getLocalizedMessage());
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		return codeSetMap;
	}
	
	/**
	 * This will return the long description of the code given
	 * 
	 * @param code
	 * @param codeSourceId
	 * @param tableName
	 * @return
	 */
	public String getCodeDescription(String code, String tableName) throws HipaaApplicationException {
		String description = null;
		DatabaseStore store = null;
		CodeSetData codeSetData = null;
		try {
			store = new DatabaseStore();
			codeSetData = store.readCodeSetData(code, getCodeSetDataQuery(tableName));
			if (codeSetData != null) {
				return codeSetData.getLongDescription();
			}
		} catch (SQLException e) {
			LoggerFactory.getCodeSourceLogger().error(HIPAAUtils.getStackTraceMessage(e),e);
			throw new HipaaApplicationException("Exception occurred: " + e.getLocalizedMessage());
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		return description;
	}
	
	public void customDeleteCodes(String codeSourceId, String codesToDeletebase64Encoded, String tableName) {
		DatabaseStore store = null;

		try {
			List<String> codeList = readCodesForCustomDelete(codesToDeletebase64Encoded);
			store = new DatabaseStore();
			LoggerFactory.getCodeSourceLogger().logInfo(5034, codeSourceId, String.valueOf(codeList.size()));
			store.customDeleteCodes(codeSourceId, codeList, getcustomDeleteQuery(tableName));

		} catch (Exception e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5007, codeSourceId, e.getMessage());
			throw new HipaaException(errorMsg,e);
		} finally {
			if (store != null) {
				store.shutdown();
			}
		}
		
	}
	
	private List<String> readCodesForCustomDelete(String codesToDeletebase64Encoded) throws IOException {
		List<String> codes = new ArrayList<String>();
		String codesToDelete =  codesToDeletebase64Encoded.substring(23);
		
		//byte[] codesToDeleteByteArr = Base64.decode(codesToDelete);
		byte[] codesToDeleteByteArr = DatatypeConverter.parseBase64Binary(codesToDelete);
		//System.out.println(new String(codesToDeleteByteArr));
		InputStream is = null;
		BufferedReader reader = null;
	    try {
	            is = new ByteArrayInputStream(codesToDeleteByteArr);
	            reader = new BufferedReader(new InputStreamReader(is));
				String curLine = null;
				while((curLine = reader.readLine()) != null) {
					String[] split = curLine.split("\\"+CodeSetData.SEPARATOR);
					if (split == null || split.length == 0) {
						codes.add(curLine);
					} else {
						codes.add(split[0]);
					}
				}
		
		} finally {
			if (reader != null) {
				reader.close();
			}
		}
		return codes;
	}
	
	
	private String getCustomAddDeleteQuery(String tableName) { 
		return "DELETE FROM " + tableName + " WHERE CODE = ? AND DELETED = 'Y'";
	}
	
	private String getcustomDeleteQuery(String tableName) {
		return "UPDATE " + tableName + " SET DELETED = 'Y' WHERE CODE = ?";
	}
	
	private String getInsertQuery(String tableName) {
		return "INSERT INTO " + tableName + " VALUES (?,?,?,?,?)";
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
	
	private String getSelectQuery(String tableName) {
		return "SELECT * FROM " + tableName + " WHERE DELETED = 'N'";
	}
	
	private String getSearchQuery(String searchString,String tableName) {
		String searchQuery = "SELECT * FROM " + tableName + " WHERE (UPPER(CODE) LIKE upper('%" + searchString
				+ "%') OR upper(SHORT_DESCRIPTION) LIKE upper('%" + searchString + "%') OR upper(LONG_DESCRIPTION) LIKE upper('%" +
				searchString + "%')) AND DELETED = 'N'";
		return searchQuery;
	}
	
	private String getCountQuery(String tableName) {
		return "SELECT COUNT(*) FROM " + tableName + " WHERE DELETED = 'N'";
	}
	
	/*
	 * This will return the query for getting the code set data
	 * of the given table.
	 */
	private String getCodeSetDataQuery(String tableName) {
		return "SELECT * FROM " + tableName + " WHERE DELETED = 'N' AND CODE= ? ";
	}
}
