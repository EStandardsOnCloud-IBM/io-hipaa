package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.common.utils.HIPAAUtils;
import com.softwareag.estd.hipaa.common.utils.ServerUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

/**
 * This class is used to handle the reading of properties from the metadata file bundled along with
 * the code sources. There are 2 properties in the metadata file
 * CodeSetHandler : The implementation of the abstract class ICodeSetHandler
 * CodeSetFile : The comma separated list of all the files which contain the
 *               code set data. This property is used by the CodeSetHandler 
 *               implementation class to decide on which files to extract
 *               the code set data from.
 *
 */
public class MetaDataReader {
	
	public static final String METADATA_CODESET_FILE = "CodeSetFile";
	public static final String METADATA_HANDLER_CLASS = "CodeSetHandler";
	public static final String METADATA_DESCRIPTION = "Description";
	public static final String TABLENAME = "TableName";
	private static final String DELIMITER = "Delimiter";
	private static final String CODE_COLUMN = "CodeColumnNumber";
	private static final String SHORTDESCRIPTION_COLUMN = "ShortDescriptionColumnNumber";
	private static final String LONGDESCRIPTOIN_COLUMN = "LongDescriptionColumnNumber";
	private static final String IGNORE_FIRSTROW = "IgnoreFirstRow";
	
	String codeSourceId = null;
	String version = null;
	Properties metaDataProps = null;
	static String codeSourcesDirectory = null;
	String codesetDirectory = null;
	
	static {
		File isHome = ServerUtils.getHomeDirectory();
		codeSourcesDirectory =
		        isHome.getAbsolutePath() + File.separator + "packages" + File.separator + "WmHipaaCodeSource"
		                + File.separator + "resources" + File.separator
		+ "codesources";
	}
	
	public static String getCodeSourcesDirectory() {
		return codeSourcesDirectory;
	}
	public MetaDataReader(String codeSourceId, String version) throws HipaaException {
		this.codeSourceId = codeSourceId;
		this.version = version;
		
		String versionDir = "version" + version;
		String codeSourceDir = "codesource_" + codeSourceId;
		
		
		codesetDirectory =  codeSourcesDirectory + File.separator + versionDir + File.separator + codeSourceDir;
		
		String metadataFile = codesetDirectory + File.separator + "metadata.txt";
		File f = new File(metadataFile);
		if (f.exists()) {
			InputStream input = null;
			metaDataProps = new Properties();
			try {
				input = new FileInputStream(f);
				metaDataProps .load(input);
			} catch (IOException ioe) {
				String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5001, codeSourceId, version, ioe.getMessage());
				throw new HipaaException(errorMsg);
			} finally {
				if (input != null) {
					try {
						input.close();
					} catch (IOException e) {
						LoggerFactory.getCodeSourceLogger().getMessage(5002, codeSourceId, version, e.getMessage());
					}
				}
			}
		} else {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5000, codeSourceId, version);
			throw new HipaaException(errorMsg);
		}
	}

	public String getCodeSourceId() {
		return codeSourceId;
	}

	public String getVersion() {
		return version;
	}

	/**
	 * Returns the root directory of codesets. The codeset directory is
	 * Packages/WmHIPAA/resources/codesets
	 * @return The path to the codeset directory
	 */
	public String getCodeSetDirectory() {
		return codesetDirectory;
	}
	
	/**
	 * The value of CodeSetFile property specified in the metadata file.
	 * @return
	 */
	public String getCodeSetFile() {
		String metaDataCodeSourceFile = null;
		if (metaDataProps != null) {
			metaDataCodeSourceFile = metaDataProps.getProperty(METADATA_CODESET_FILE);
		}
		return metaDataCodeSourceFile;

	}
	
	/**
	 * Returns the value of the Handler class specified in the meta data file.
	 * @return
	 */
	public String getDescription() {
		String metaDataExtractorService = null;
		if (metaDataProps != null) {
			metaDataExtractorService = metaDataProps.getProperty(METADATA_DESCRIPTION);
		}
		return metaDataExtractorService;

	}
	/**
	 * Returns the value of the Handler class specified in the meta data file.
	 * @return
	 */
	public String getHandlerClass() {
		String metaDataExtractorService = null;
		if (metaDataProps != null) {
			metaDataExtractorService = metaDataProps.getProperty(METADATA_HANDLER_CLASS);
		}
		return metaDataExtractorService;

	}
	
	public String getTableName() throws HipaaException{
		String tableName = null;
		if (metaDataProps != null) {
			tableName = metaDataProps.getProperty(TABLENAME);
		}
		if (HipaaStringUtils.isBlank(tableName)) {
			throw new HipaaException("The tableName property is mandatory in the metadata.txt file. Specify a value for this and try again.");
		}
		return tableName;
	}
	
	public String getDelimiter() {
		String retVal = null;
		String delimiter = null;
		if (metaDataProps != null) {
			delimiter  = metaDataProps.getProperty(DELIMITER);
		}
		if(!HipaaStringUtils.isBlank(delimiter)) {
			retVal = delimiter;
		}
		return retVal;
	}
	
	public int getCodeColumn() {
		String codeColumn = null;
		if (metaDataProps != null) {
			codeColumn  = metaDataProps.getProperty(CODE_COLUMN);
		}
		return convertStringToInt(codeColumn);
	}

	public int getShortDescriptionColumn() {
		String shortDescriptionCol = null;
		if (metaDataProps != null) {
			shortDescriptionCol  = metaDataProps.getProperty(SHORTDESCRIPTION_COLUMN);
		}
		return convertStringToInt(shortDescriptionCol);
	}

	public int getLongDescriptionColumn() {
		String longDescriptionCol = null;
		if (metaDataProps != null) {
			longDescriptionCol  = metaDataProps.getProperty(LONGDESCRIPTOIN_COLUMN);
		}
		return convertStringToInt(longDescriptionCol);
	}
	
	public boolean getIgnoreFirstRow() {
		boolean ignoreFirstRow = false;
		if (metaDataProps != null) {
			String ignore = metaDataProps.getProperty(IGNORE_FIRSTROW);
			if("true".equalsIgnoreCase(ignore)) {
				ignoreFirstRow = true;
			}
		}
		return ignoreFirstRow;
	}
	
	private int convertStringToInt(String val) {
		int retVal = -1;
		if (!HipaaStringUtils.isBlank(val)) {
			try {
				retVal = Integer.valueOf(val).intValue();
			} catch (NumberFormatException nfe) {
				LoggerFactory.getCodeSourceLogger().logTrace("Input Value cannot be converted to number"+ HIPAAUtils.getStackTraceMessage(nfe));
				retVal = -1;
			}
		}
		return retVal;
	}
}
