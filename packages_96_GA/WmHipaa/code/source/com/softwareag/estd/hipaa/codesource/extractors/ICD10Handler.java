package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

public class ICD10Handler extends ICodeSetHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5271383577052185515L;
	private static final String DATA_FILE = "icd10cm_order_2015.txt";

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
			int startIndexCode = 6;
			int endIndexCode = 14;
			
			int startIndexDesc = 16;
			int endIndexDesc = 77;
			while((curLine = reader.readLine()) != null) {
				String code = curLine.substring(startIndexCode, endIndexCode);
				String longDesc = curLine.substring(startIndexDesc, endIndexDesc);
				CodeSetData codeData = new CodeSetData();
				codeData.setCodeValue(code);
				codeData.setLongDescription(longDesc.trim());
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
