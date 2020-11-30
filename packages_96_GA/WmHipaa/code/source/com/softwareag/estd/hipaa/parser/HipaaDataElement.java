/**
 * @author rago	
 * This class represents the data elements and its values and components.
 */
package com.softwareag.estd.hipaa.parser;

import java.util.LinkedHashMap;
import java.util.Map;

public class HipaaDataElement {

	private String dataElementName;
	private String dataElementValue;
	private String[] arrayofDataElementValues;
	private Map<String,String> componentList;
	boolean hasComponents = false;
	private int dataElementIndex;

	/**
	 * Call this constructor when the DataElement has a value
	 * @param dataElementName
	 * @param dataElementValue
	 */
	public HipaaDataElement(String dataElementName,String dataElementValue)
	{
		this.dataElementName = dataElementName;
		//For eg: in the field NM101, the last two characters '01' indicate the index
		this.dataElementIndex = Integer.valueOf(dataElementName.substring(dataElementName.length()-2));
		this.dataElementValue = dataElementValue;
		this.hasComponents = false;
	}
	
	/**
	 * Call this constructor when the DataElement has a array of values(with field repeats)
	 * @param dataElementName
	 * @param dataElementValue
	 */
	public HipaaDataElement(String dataElementName,String[] dataElementValues)
	{
		this.dataElementName = dataElementName;
		//For eg: in the field NM101, the last two characters '01' indicate the index
		this.dataElementIndex = Integer.valueOf(dataElementName.substring(dataElementName.length()-2));
		this.arrayofDataElementValues = dataElementValues;
		this.hasComponents = false;
	}
	
	/**
	 * Call this constructor when the Data Element has a component.
	 * @param dataElementName
	 * @param componentList
	 */
	public HipaaDataElement(String dataElementName,Map<String , String> componentList)
	{
		this.dataElementName = dataElementName;
		//For eg: in the field NM101, the last two characters '01' indicate the index
		this.dataElementIndex = Integer.valueOf(dataElementName.substring(dataElementName.length()-2));
		this.componentList = componentList;
		this.hasComponents= true;
	}
	
	/**
	 * Determines whether the data element has components
	 * @return
	 */
	public boolean hasComponents()
	{
		return hasComponents;
	}
	
	
	/**
	 * Get the component list for the data element
	 * @return
	 */
	public Map<String, String> getComponentList()
	{
		return this.componentList;
	}
	
	/**
	 * Get the value of the data element
	 * @return
	 */
	public Object getDataElementValue()
	{
		if(arrayofDataElementValues != null) {
			return this.arrayofDataElementValues;
		} else {
			return this.dataElementValue;
		}
			
	}
	
	/**
	 * Get the name of the data element
	 * @return
	 */
	public String getDataElementName()
	{
		return this.dataElementName;
	}
	
	/**
	 * Get the index of the data element
	 * @return
	 */
	public int getDataElementIndex()
	{
		return this.dataElementIndex;
	}
	
}
