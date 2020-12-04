package com.softwareag.estd.hipaa.codesource;

import com.softwareag.estd.hipaa.common.HipaaStringUtils;

public class CodeSourceInfo {
	private String codeSourceId;
	private String description;
	private int version;
	
	public String toString() {
		StringBuilder buf = new StringBuilder();
		
		if (HipaaStringUtils.isEmpty(description)) {
			description="";
		}
		buf.append(codeSourceId);
		buf.append(",");
		buf.append(description);
		buf.append(",");
		buf.append(version);
		return buf.toString();
	}

	public String getCodeSourceId() {
		return codeSourceId;
	}

	public void setCodeSourceId(String codeSourceId) {
		this.codeSourceId = codeSourceId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	}
}
