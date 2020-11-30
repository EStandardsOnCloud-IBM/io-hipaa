package com.softwareag.estd.hipaa.parser;

public enum HipaaElementType
{
	DATA_ELEMENT("data element"), SEGMENT("segment");
	
	String value;
	
	private HipaaElementType(String value)
	{
		this.value = value;
	}
	
	@Override
	public String toString()
	{
		return value;
	}
}
