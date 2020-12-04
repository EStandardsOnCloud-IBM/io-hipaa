package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

public class ICD9Handler extends ICodeSetHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4693759383332714564L;
	private static final String DATA_FILE = "CMS32_DESC_LONG_DX.txt";

	public List<CodeSetData> extractCodes(String codeSourceId, String version) throws HipaaException {
		List<CodeSetData> data = null;
		MetaDataReader reader = new MetaDataReader(codeSourceId, version);
		try {
			data = readCodes(reader.getCodeSetDirectory());
		} catch (IOException e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5005, codeSourceId, version, e.getMessage());
			throw new HipaaException(errorMsg);
		}
		return data;
	}

	private List<CodeSetData> readCodes(String path) throws IOException {
		ArrayList<CodeSetData> codes = new ArrayList<CodeSetData>();
		String dataFile = path + File.separator + DATA_FILE;
		File f = new File(dataFile);
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(f));
			String curLine = null;
			//Skip the first line
			while((curLine = reader.readLine()) != null) {
				int codeEndIndex = curLine.indexOf(' ');
				String code = curLine.substring(0, codeEndIndex);
				String longDesc = curLine.substring(codeEndIndex+1);
				CodeSetData codeData = new CodeSetData();
				codeData.setCodeValue(code);
				codeData.setLongDescription(longDesc);
				codes.add(codeData);
			}
		} finally {
			if (reader != null) {
				reader.close();
			}
		}
		return codes;

	}

}
