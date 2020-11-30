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

public class ZipCodeHandler extends ICodeSetHandler {
	
	private static final long serialVersionUID = -6774983044618573216L;
	
	public List<CodeSetData> extractCodes(String codeSourceId, String version) throws HipaaException {
		List<CodeSetData> codes = new ArrayList<CodeSetData>();
		
		MetaDataReader reader = new MetaDataReader(codeSourceId, version);
		String metaDataCodeSourceFile = reader.getCodeSetFile();
		String directoryPath = reader.getCodeSetDirectory();
		try {
			codes = readCodes(directoryPath, metaDataCodeSourceFile);
		} catch (IOException e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5005, codeSourceId, version, e.getMessage());
			throw new HipaaException(errorMsg);
		}
		return codes;
	}
	

	private List<CodeSetData> readCodes(String directoryPath, String metaDataCodeSourceFile) throws IOException {
		ArrayList<CodeSetData> codes = new ArrayList<CodeSetData>();
		// To make sure metaDataCodeSourceFile is not a path
		metaDataCodeSourceFile = new File(metaDataCodeSourceFile).getName();
		File f = new File(directoryPath + File.separator + metaDataCodeSourceFile);
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(f));
			String curLine = null;
			//Skip the first line
			curLine = reader.readLine();
			while((curLine = reader.readLine()) != null) {
				String[] split = curLine.split(",");
				if (split != null && HipaaStringUtils.isNotBlank(split[0]) && split.length >= 7) {
					CodeSetData codeData = new CodeSetData();
					codeData.setCodeValue(removeQuotes(split[0]));
					codeData.setShortDescription(removeQuotes(split[2]));
					codeData.setLongDescription(removeQuotes(split[6]));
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

	private String removeQuotes(String data) {
		if (!HipaaStringUtils.isEmpty(data) && data.length() > 2) {
			return data.substring(1, data.length() - 1);
		}
		return data;
	}
}
