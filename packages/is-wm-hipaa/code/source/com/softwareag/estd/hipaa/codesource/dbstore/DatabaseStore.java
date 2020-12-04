/*
 * DatabaseStore.java
 *
 * Copyright 2009 Software AG, Darmstadt, Germany and/or 
 * Software AG USA, Inc., Reston, VA, United States of America, and/or 
 * their suppliers. 
 * 
 * All rights reserved.
 */
package com.softwareag.estd.hipaa.codesource.dbstore;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.softwareag.estd.hipaa.codesource.CodeSourceInfo;
import com.softwareag.estd.hipaa.codesource.extractors.CodeSetData;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.JDBCConnectionManager;
import com.wm.jdbc.IJDBCConnPool;

public class DatabaseStore {
	
	public static final String CONNECTION_POOL_ALIAS = "TN";
	private java.sql.Connection con = null;
	private IJDBCConnPool connPool = null;
	private boolean connectionAutoCommit = false;
	private static final String INSERTQUERY_INSTALLEDCODESOURCEVERSION = "INSERT INTO INSTALLED_CODE_SET_VERSION VALUES (?,?,?)";
	private static final String SELECTQUERY_INSTALLEDCODESOURCEVERSION = "SELECT VERSION FROM INSTALLED_CODE_SET_VERSION WHERE CODE_SOURCE_ID = ?";
	private static final String DELETEQUERY_INSTALLEDCODESOURCEVERSION = " DELETE FROM INSTALLED_CODE_SET_VERSION WHERE CODE_SOURCE_ID = ?";
	
	
	public DatabaseStore() throws SQLException, HipaaApplicationException {
		try {
			connPool = JDBCConnectionManager.getConnPool(CONNECTION_POOL_ALIAS);
		} catch (Exception e) {
			throw new HipaaApplicationException(e);
		}
		if (connPool != null) {
			con = connPool.getConnection();
			connectionAutoCommit = con.getAutoCommit();
			con.setAutoCommit(false);

			DatabaseStore.checkForHIPAATable(con);
		} else {
			throw new HipaaApplicationException("Not able to connect to database.Check database configuration.");
		}
	}

	public static void checkForHIPAATable(java.sql.Connection con ) throws HipaaApplicationException, SQLException{
		String selectQuery = "SELECT * FROM HIPAA_PROPERTIES";
		PreparedStatement stmt1 = null;
		try {
			stmt1 = con.prepareStatement(selectQuery);
			stmt1.executeQuery();
		} catch (Exception e) {
			throw new HipaaApplicationException("Database tables required for HIPAA Code sets are not created. Refer to the HIPAA IUG for" +
					" for information on creation of the tables. Create the tables and try again", e);
		} finally {
			if (stmt1 != null) {
				stmt1.close();
			}
		}
		
	}
	public String getPropertyValue(String propertyName) throws SQLException {
		String retVal = null;
		String selectQuery = "SELECT PROPERTY_VALUE FROM HIPAA_PROPERTIES WHERE PROPERTY_NAME = ?";
		ResultSet rs = null;
		PreparedStatement stmt1 = null;
		try {
			stmt1 = con.prepareStatement(selectQuery);
			stmt1.setString(1, propertyName);
			rs = stmt1.executeQuery();
			if (rs.next()) {
				retVal = rs.getString(1);
			}
		} finally {
			if (stmt1 != null) {
				stmt1.close();
			}
			if (rs != null) {
				rs.close();
			}
		}
		return retVal;
	}

	public void setPropertyValue(String propertyName, String propertyValue) throws SQLException {
		String insertQuery = "UPDATE HIPAA_PROPERTIES SET PROPERTY_VALUE = ? WHERE PROPERTY_NAME = ?";
		PreparedStatement stmt1 = null;
		try {
			stmt1 = con.prepareStatement(insertQuery);
			stmt1.setString(1, propertyValue);
			stmt1.setString(2, propertyName);
			stmt1.executeUpdate();
			con.commit();
		} finally {
			close(stmt1);
		}
	}

	public List<CodeSourceInfo> getImportedCodeSetList() throws SQLException {
		List <CodeSourceInfo> codeSetList = new ArrayList<CodeSourceInfo>();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String selectQuery = "SELECT * FROM INSTALLED_CODE_SET_VERSION";
		try {
			stmt = con.prepareStatement(selectQuery);
			rs = stmt.executeQuery();
			
			while(rs.next()) {
				CodeSourceInfo info = new CodeSourceInfo();
				info.setCodeSourceId(rs.getString(1));
				info.setVersion(Integer.valueOf(rs.getString(2)));
				info.setDescription(rs.getString(3));
				codeSetList.add(info);
			} 

		} finally {
			if (stmt != null) {
				stmt.close();
			}
			
			if (rs != null) {
				rs.close();
			}
		}
		return codeSetList;
	}
	public void deleteCodeSet(String deleteQuery) throws SQLException {
		PreparedStatement stmt = null;

		try {
			stmt = con.prepareStatement(deleteQuery);
			stmt.executeUpdate();
			con.commit();
		} finally {
			close(stmt);
		}
    }
	

	public String getCodeSetVersion(String codeSourceId) throws SQLException {
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String version= null; 
		try {
			stmt = con.prepareStatement(SELECTQUERY_INSTALLEDCODESOURCEVERSION);
			stmt.setString(1, codeSourceId);
			rs = stmt.executeQuery();
			while(rs.next()) {
				version = rs.getString(1);
			}

		} finally {
			close(stmt);
			close(rs);
		}
		return version;
		
	}
	
	public Set<CodeSetData> readCodeSet(String codeSourceId, String selectQuery) throws SQLException {
		Set<CodeSetData> codeData = new HashSet<CodeSetData>();
		
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			stmt = con.prepareStatement(selectQuery);
			rs = stmt.executeQuery();
			while(rs.next()) {
				CodeSetData data = new CodeSetData();
				data.setCodeValue(rs.getString(1).trim());
				data.setShortDescription(rs.getString(2));
				data.setLongDescription(rs.getString(3));
				codeData.add(data);
			}
		}finally {
			close(stmt);
			close(rs);
		}
		return codeData;
	}
	
	public Set<CodeSetData> readCodeSet(String codeSourceId, String selectQuery, int rowNum, int numberOfRecords) throws SQLException {
		Set<CodeSetData> codeData = new HashSet<CodeSetData>();
		
		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			rs = stmt.executeQuery(selectQuery);
			rs.absolute(rowNum);
			int recordCount = 0;
			while(rs.next() && recordCount < numberOfRecords) {
				CodeSetData data = new CodeSetData();
				data.setCodeValue(rs.getString(1).trim());
				data.setShortDescription(rs.getString(2));
				data.setLongDescription(rs.getString(3));
				codeData.add(data);
				recordCount++;
			}

		} finally {
			close(stmt);
			close(rs);
		}
		return codeData;
	}
	
	public Map<String, String> readCodeSetMap(String codeSourceId, String selectQuery) throws SQLException {
		HashMap<String, String> codeData = new HashMap<String, String>(100, 0.5f);
		
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement(selectQuery);
			rs = stmt.executeQuery();
			while(rs.next()) {
				codeData.put(rs.getString(1).trim(), null);
			}
		} finally {
			close(stmt);
			close(rs);
		}
		return codeData;
	}

	public void addCodes(String insertQuery, String deleteQuery, String codeSourceId, String version, List<CodeSetData> codeSourceData) throws SQLException {
		PreparedStatement stmt1 = null;
		PreparedStatement stmt2 = null;
			stmt1 = con.prepareStatement(insertQuery);
		    stmt2 = con.prepareStatement(deleteQuery);
		try {

			for (int i = 0; i < codeSourceData.size(); i++) {
				
				//Check if the code being added is deleted. If it is deleted, then remove it physicall from the database
				//before trying to insert.
				if (stmt1 != null && stmt2 != null ) {
					stmt2.setString(1,codeSourceData.get(i).getCodeValue());
					stmt2.executeUpdate();
					con.commit();
					
					stmt1.setString(1, codeSourceData.get(i).getCodeValue());
					stmt1.setString(2, codeSourceData.get(i).getShortDescription());
					stmt1.setString(3, codeSourceData.get(i).getLongDescription());
					
					//These are custom codes so set custom flag to true.
					stmt1.setString(4,"Y");
					stmt1.setString(5,"N");
					stmt1.addBatch();
				}
			} 			
			if (stmt1 != null) {
				stmt1.executeBatch();
			}
			con.commit();
			
		} finally {
			close(stmt1);
			close(stmt2);
		}
		
		LoggerFactory.getCodeSourceLogger().logInfo(5027, codeSourceId, version);
	}
	
	public static final void close(Statement stmt) {
		if (stmt != null)
			try {
				stmt.close();
			} catch (Exception e) {
			}
	}

	public static final void close(ResultSet set) {
		if (set != null)
			try {
				set.close();
			} catch (Exception e) {
			}
	}
	

	/**
	 * Stores the specified key and value in the database store
	 * @throws SQLException 
	 */
	public void insertCodeSource(String insertQuery, String codeSourceId, String description, String version, List<CodeSetData> codeSourceData)  throws SQLException {
		long startTime = System.currentTimeMillis();
		PreparedStatement stmt1 = null;
			stmt1 = con.prepareStatement(insertQuery);
		
		try {
			for (int i = 0; i < codeSourceData.size(); i++) {
				if (stmt1 != null) {
					//stmt1.clearParameters();
					stmt1.setString(1, codeSourceData.get(i).getCodeValue());
					stmt1.setString(2, codeSourceData.get(i).getShortDescription());
					stmt1.setString(3, codeSourceData.get(i).getLongDescription());
					stmt1.setString(4,"N");
					stmt1.setString(5,"N");
					stmt1.addBatch();
				}
			}
			if (stmt1 != null) {
				stmt1.executeBatch();
			}
			con.commit();

		} finally {
			close(stmt1);
		}
		updateVersionTable(codeSourceId, description, version);
		
		
		long endTime = System.currentTimeMillis() - startTime;
		LoggerFactory.getCodeSourceLogger().logInfo(5016, codeSourceId, version, String.valueOf(endTime));
	}
	
	private void updateVersionTable(String codeSourceId, String description, String version) throws SQLException {
		PreparedStatement stmt1 = null;
		PreparedStatement stmt2 = null;
		try {
			stmt1 = con.prepareStatement(DELETEQUERY_INSTALLEDCODESOURCEVERSION);
			stmt1.setString(1, codeSourceId);
			stmt1.executeUpdate();
		
			//Update the version table
			stmt2 = con.prepareStatement(INSERTQUERY_INSTALLEDCODESOURCEVERSION);
			stmt2.setString(1, codeSourceId);
			stmt2.setString(2, version);
			stmt2.setString(3, description);
			stmt2.executeUpdate();
			con.commit();
		} finally {
			close(stmt1);
			close(stmt2);
		}
	}

	/**
	 * cleansup the database store
	 */
	public void shutdown() {
		try {
			con.setAutoCommit(connectionAutoCommit); 
			if (connPool != null) {
				connPool.releaseConnection(con);
				connPool = null;
			}
		} catch (SQLException e) {
			LoggerFactory.getGeneralLogger().logWarning(2009,e);
		}
	}

	public int getNumberOfRecords(String countQuery) throws SQLException {
		
		int noOfRecords = -1;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			stmt = con.prepareStatement(countQuery);
			rs = stmt.executeQuery();
			 while (rs.next()){
				 noOfRecords = rs.getInt(1);
			}
		} finally {
			close(rs);
			close(stmt);
		}
		return noOfRecords;
	}

	public void customDeleteCodes(String sourceId, List<String> codeList, String customDeleteQuery) {
		PreparedStatement stmt = null;

		try {
			stmt = con.prepareStatement(customDeleteQuery);
			for (int i = 0; i < codeList.size(); i++) {
				stmt.setString(1, codeList.get(i));
				stmt.executeUpdate();
			}
			con.commit();
		}  catch(SQLException e) {
			throw new HipaaException(e);
		} finally {
			HIPAAUtils.closeQuietly(stmt);
		}

		LoggerFactory.getCodeSourceLogger().logInfo(5035, sourceId);

	}

	public void mergeCodeSource(String datbaseTableName, String sourceId,
			String description, String version, List<CodeSetData> csd) throws SQLException {
		
		PreparedStatement stmt = null;
		String mergeQuery1 = "MERGE INTO " + datbaseTableName + " mt USING ( SELECT ? as CODE FROM dual) t on (mt.CODE = t.CODE) WHEN NOT MATCHED THEN INSERT (CODE, SHORT_DESCRIPTION, LONG_DESCRIPTION, CUSTOM, DELETED) VALUES (?,?,?,?,?)" ;
			stmt = con.prepareStatement(mergeQuery1);
		try {
			for (int i = 0; i < csd.size(); i++) {
				stmt.setString(1,  csd.get(i).getCodeValue() );
				stmt.setString(2,  csd.get(i).getCodeValue() );
				stmt.setString(3,  csd.get(i).getShortDescription());
				stmt.setString(4,  csd.get(i).getLongDescription());
				stmt.setString(5,  "N");
				stmt.setString(6,  "N");
				stmt.executeUpdate();
			} 
		} finally {
			close(stmt);
		}
		con.commit();

		updateVersionTable(sourceId, description, version);
	}
	
	/*
	 * This will return the code set data for the given code and 
	 * the select sql statement
	 */
	public CodeSetData readCodeSetData(String code, String query) throws SQLException {
		CodeSetData codeData = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {			
			stmt = con.prepareStatement(query);
			stmt.setString(1, code);
			rs = stmt.executeQuery();
			while (rs.next()) {
				codeData = new CodeSetData();
				codeData.setCodeValue(rs.getString(1).trim());
				codeData.setShortDescription(rs.getString(2));
				codeData.setLongDescription(rs.getString(3));
			}
		} finally {
			close(stmt);
			close(rs);
		}
		return codeData;
	}
}
