package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import com.softwareag.estd.hipaa.common.utils.HIPAAXMLUtils;

public class NewLineCodeExtractor {

	private NewLineCodeExtractor() {
		super();
	}

	public static List<CodeSetData> readCodeListFromFile(String filePath) throws IOException {
		ArrayList<CodeSetData> codes = new ArrayList<CodeSetData>();
		BufferedReader reader = null;
		reader = new BufferedReader(new InputStreamReader(HIPAAXMLUtils.readFileDataAsStream(filePath)) );
        String line = reader.readLine();
        while(line != null){
            CodeSetData data = new CodeSetData();
            data.setCodeValue(line);
            line = reader.readLine();
            codes.add(data);
        }    
        return codes;
	}

}
