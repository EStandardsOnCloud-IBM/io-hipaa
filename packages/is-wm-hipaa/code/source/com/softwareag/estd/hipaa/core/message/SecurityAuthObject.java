package com.softwareag.estd.hipaa.core.message;

public class SecurityAuthObject {
	String messageUserName;
	String messagePassword;

	public SecurityAuthObject(String messageUserName, String password) {
		this.messageUserName = messageUserName;
		this.messagePassword = password;
	}

	public String getMessageUserName() {
		return messageUserName;
	}

	public void setMessageUserName(String messageUserName) {
		this.messageUserName = messageUserName;
	}

	public String getMessagePassword() {
		return messagePassword;
	}

	public void setMessagePassword(String messagePassword) {
		this.messagePassword = messagePassword;
	}

}
