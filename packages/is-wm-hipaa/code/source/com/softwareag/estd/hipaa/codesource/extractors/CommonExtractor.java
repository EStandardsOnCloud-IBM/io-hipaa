package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

public class CommonExtractor extends ICodeSetHandler {
	
	private static final long serialVersionUID = -7296842194585529480L;

	public List<CodeSetData> extractCodes(String codeSourceId, String version) throws HipaaException {
		List<CodeSetData> codes = new ArrayList<CodeSetData>();
		
		MetaDataReader reader = new MetaDataReader(codeSourceId, version);
		String metaDataCodeSourceFile = reader.getCodeSetFile();
		
		if(HipaaStringUtils.isBlank(metaDataCodeSourceFile)) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5037, codeSourceId, version);
			throw new HipaaException(errorMsg);

		}
		
		if (metaDataCodeSourceFile.indexOf("\\") != -1) {
			metaDataCodeSourceFile = metaDataCodeSourceFile.replace("\\", "/");
		}
		
		String delimiter = reader.getDelimiter();
		
		if(HipaaStringUtils.isBlank(delimiter)) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5038, codeSourceId, version);
			throw new HipaaException(errorMsg);

		}
		
		int codeColumn = reader.getCodeColumn();
		
		if(codeColumn == -1) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5038, codeSourceId, version);
			throw new HipaaException(errorMsg);
		}
		int shortDescriptionColumn = reader.getShortDescriptionColumn();
		
		int longDescriptionColumn = reader.getLongDescriptionColumn();
		
		boolean ignoreFirstRow = reader.getIgnoreFirstRow();
		try {
			codes = readCodes(metaDataCodeSourceFile, delimiter, codeColumn, shortDescriptionColumn, longDescriptionColumn, ignoreFirstRow);
		} catch (IOException e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5005, codeSourceId, version, e);
			throw new HipaaException(errorMsg);
		}
		return codes;
	}

	private List<CodeSetData> readCodes(String metaDataCodeSourceFile, String delimiter, int codeValueCol, int shortDescriptionCol, int longDescriptionCol, boolean ignoreFirstRow) throws IOException {
		List<CodeSetData> codes = new ArrayList<CodeSetData>();
		File f = new File(metaDataCodeSourceFile);
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(f));
			String curLine = null;
			//Skip the first line if ignoreFirstRow property is set
			if(ignoreFirstRow) {
				curLine = reader.readLine();
			}
			while((curLine = reader.readLine()) != null) {
				String[] split = null;
				//Split the line into tokens based on the column delimiter
				split = curLine.split(delimiter);
				//Assign the code,shortDescription, longDescription columns to the codesetdata object
				if (split != null && HipaaStringUtils.isNotBlank(split[0]) && split.length >= codeValueCol) {
					CodeSetData codeData = new CodeSetData();
					codeData.setCodeValue(split[codeValueCol -1]);
					
					if (shortDescriptionCol != -1 && split.length >= shortDescriptionCol) {
						codeData.setShortDescription(split[shortDescriptionCol - 1]);
					}
					
					if (longDescriptionCol != -1 && split.length >= longDescriptionCol) {
						codeData.setLongDescription(split[longDescriptionCol - 1]);
					}
					codes.add(codeData);
				}
			}
		} finally {
			if (reader != null) {
				reader.close();
			}
		}
		return codes;
	}
}
