package com.softwareag.estd.hipaa.codesource.extractors;

import java.io.Serializable;

public class CodeSetData implements Serializable {
	/**
	 * 
	 */
	public static final String SEPARATOR = "^";
	private static final long serialVersionUID = 5869521377030415297L;
	private String shortDescription;
	private String longDescription;
	private String codeValue;
	
	public String toString() {
		StringBuilder buf = new StringBuilder();

		buf.append(codeValue);
		buf.append(SEPARATOR);
		buf.append(shortDescription);
		buf.append(SEPARATOR);
		buf.append(longDescription);
		return buf.toString();
	}
	
	public String getCodeValue() {
		return codeValue;
	}
	
	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
		
	}

	public int hashCode() {
	    return codeValue.hashCode();
	}
	
	public boolean equals(Object data) {
		if (data instanceof CodeSetData) {
			CodeSetData d = (CodeSetData)data;
			if (d.codeValue.equals(codeValue)) {
				return true;
			}
		}
		return false;
	}

	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}

	public String getLongDescription() {
		return longDescription;
	}

	public void setLongDescription(String longDescription) {
		this.longDescription = longDescription;
	}
}
