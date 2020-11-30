package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.File;
import java.util.List;

import com.softwareag.estd.hipaa.exception.HipaaApplicationException;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

public class AmericanDentalAssociationHandler extends ICodeSetHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6052182492101271361L;
	private static final String DATA_FILE = "135.txt";

	public List<CodeSetData> extractCodes(String codeSourceId, String version) throws HipaaException {
		List<CodeSetData> data = null;
		MetaDataReader reader = new MetaDataReader(codeSourceId, version);
		try {
			data = readCodes(reader.getCodeSetDirectory());
		} catch (Exception e) {
			String errorMsg = LoggerFactory.getCodeSourceLogger().getMessage(5005, codeSourceId, version, e.getMessage());
			throw new HipaaException(errorMsg);
		}
		return data;
	}

	private List<CodeSetData> readCodes(String path) throws HipaaApplicationException  {
		String dataFile = path + File.separator + DATA_FILE;
		try {
			return NewLineCodeExtractor.readCodeListFromFile(dataFile);
		} catch (Exception e) {
			throw new HipaaApplicationException(e);
		} 
	}

}
