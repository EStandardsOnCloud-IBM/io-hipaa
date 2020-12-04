/**
 * @author rago
 * HipaaSegment - This class represents a segment in Hipaa message.
 * It is used by both inbound and outboud parser for reading and framing the segment respectively.
 */

package com.softwareag.estd.hipaa.parser;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import com.softwareag.estd.hipaa.logging.ParsingLogger;


public class HipaaSegment {
	private String segmentName;
	private String segmentData;
	//Assigning with default delimiters
	char segmentDelimiter = HipaaMessageDelimiters.DEFAULT_SEGMENT_DELIMITER;
	char dataElementDelimiter = HipaaMessageDelimiters.DEFAULT_DATAELEMENT_DELIMITER;
	char componentDelimiter = HipaaMessageDelimiters.DEFAULT_COMPONENT_DELIMITER;
	char repetitionDelimiter = HipaaMessageDelimiters.DEFAULT_REPETITION_DELIMITER;
	
	private List<HipaaDataElement> dataElementsArray = new ArrayList<HipaaDataElement>();
	ParsingLogger parsingLogger = ParsingLogger.getInstance();

	public HipaaSegment(){
		
	}

	public HipaaSegment(String segmentData, String segmentName, HipaaMessageDelimiters delimiters) {
		this(segmentName, delimiters);
		this.segmentData = segmentData;
	}
	
	public HipaaSegment(String segmentName, HipaaMessageDelimiters delimiters)
	{
		this.segmentName = segmentName;
		if(delimiters != null)
		{
			this.segmentDelimiter = delimiters.getSegmentDelimiter();
			this.dataElementDelimiter = delimiters.getDataElementDelimiter();
			this.componentDelimiter = delimiters.getComponentDelimiter();
			this.repetitionDelimiter = delimiters.getRepetitionDelimiter();

		}
	}
	
	/**
	 * Sets the data element to the segment 
	 * @param dataElement Data Element to be added to the segment
	 */
	public void setDataElement(HipaaDataElement dataElement)
	{
		if(dataElement == null)
		{
			parsingLogger.logWarning(2002);
			return;
		}
		int indexOfPreviousElement  = 0;
		int indexOfCurrentElement = dataElement.getDataElementIndex();
		
		if(!dataElementsArray.isEmpty())
		{
			HipaaDataElement previousDataElement = dataElementsArray.get(dataElementsArray.size()-1);
			indexOfPreviousElement = previousDataElement.getDataElementIndex();
		}	
		int positionDifference = indexOfCurrentElement - indexOfPreviousElement;
		parsingLogger.logDebug(1007, Integer.toString(positionDifference-1),Integer.toString(indexOfCurrentElement),Integer.toString(indexOfPreviousElement),segmentName);
		
		//If there is a difference in the position of the current data element and the previous data element,
		//create entries for the missing data elements with the name as the two digits of the position and an empty value.
		//For eg: If NM107 appears after NM104, create empty data elements for 04,05,06 with empty values and add it to the 
		//data elements array 

		for(int i=0;i<positionDifference-1;i++)
		{
			//Add empty data elements
			dataElementsArray.add(new HipaaDataElement("0"+ ++indexOfPreviousElement, ""));
		}
		
		//Add the current data element
		dataElementsArray.add(dataElement);
		
	}

	/**
	 * Constructs a segment by processing all the data elements 
	 * @return The constructed Segment
	 */
	public String constructSegment() {
		parsingLogger.logDebug(1008, segmentName);
		StringBuilder completeSegment = new StringBuilder();
		char segmentDelimiterLocal = this.segmentDelimiter;
		char dataElementDelimiterLocal = this.dataElementDelimiter;
		char componentDelimiterLocal = this.componentDelimiter;
		
		
		boolean isLastDataElement = false;
		
		completeSegment.append(segmentName).append(dataElementDelimiterLocal);
		StringBuilder tempDataElement = new StringBuilder();
		
		//Process all the data elements from the array 'dataElementsArray' .
		Object[] allDataElements = dataElementsArray.toArray();
		
		
		for (int j=0;j<allDataElements.length;j++) {
			
			HipaaDataElement eachDataElement = (HipaaDataElement)allDataElements[j];
			
			parsingLogger.logDebug(1009,Integer.toString(j),segmentName);
			//For the last data element do not append the data element separator
			if(j==allDataElements.length-1) // This means this is the last data element
			{
				isLastDataElement = true;
			}
			
			//Check if the data element has components (sub-feilds)
			if(eachDataElement.hasComponents()) 
			{
				parsingLogger.logDebug(1001, eachDataElement.getDataElementName());
				Map<String, String> componentList = eachDataElement.getComponentList();
				Object[] componentValues =  componentList.values().toArray();
				
				for (int i=0; i<componentValues.length;i++)
				{
					//For the last component , do not append the component separator
					if(i==componentValues.length-1) //this means this is the last component
					{
						if(isLastDataElement) //This also happens to be under the last data element
						{
							tempDataElement.append((String)componentValues[i]);
						}
						else
						{
							//For the last component, append it with Field Delimiter
							tempDataElement.append((String)componentValues[i]).append(dataElementDelimiterLocal);
						}
					}
					else
					{
						tempDataElement.append((String)componentValues[i]).append(componentDelimiterLocal);
					}
				}
			}
			else // the data element has a value and it does not have components(sub-fields)
			{
				Object dataElementValue = eachDataElement.getDataElementValue();
				if(dataElementValue instanceof String[])
				{
					//This means that this dataelement has an error of dataelements
					String[] dataElementValueArray = (String[])dataElementValue;
					for (int ii=0;ii<dataElementValueArray.length;ii++) {
						if(ii==dataElementValueArray.length-1 && isLastDataElement)
						{
							tempDataElement = tempDataElement.append(dataElementValueArray[ii]);
						}
						else if(ii==dataElementValueArray.length-1)
						{
							tempDataElement = tempDataElement.append(dataElementValueArray[ii]).append(dataElementDelimiterLocal);
						}
						else
						{
							tempDataElement = tempDataElement.append(dataElementValueArray[ii]).append(repetitionDelimiter);
						}
					}
				}
				else
				{
					if(dataElementValue == null) {
						dataElementValue="";
					}
					if(isLastDataElement)
					{
						//If last element, do not append the data element separator
						tempDataElement = tempDataElement.append(dataElementValue);	
					}
					else
					{
						tempDataElement = tempDataElement.append(dataElementValue).append(dataElementDelimiterLocal);
					}
				}
			}
		}
		completeSegment.append(tempDataElement).append(segmentDelimiterLocal);		
		return completeSegment.toString();
	}
	
	/**
	 * @return the segmentName
	 */
	public String getSegmentName() {
		return segmentName;
	}

	/**
	 * @return the segmentData
	 */
	public String getSegmentData() {
		return segmentData;
	}
	
	public List<HipaaDataElement> getAllDataElements()
	{
		return this.dataElementsArray;
	}
	
	/**
	 * fetches all the fields from this segment
	 * @param delimiters
	 * @return
	 */
	public String[] getFields(char dataElementDelimiter) {
		return segmentData.split(Pattern.quote(String.valueOf(dataElementDelimiter))); 
	}
	
	public String getFieldAt(char dataElementDelimiter, int pos) {
		return segmentData.split(Pattern.quote(String.valueOf(dataElementDelimiter)))[pos-1]; 
	}

	public String toString()
	{
		return constructSegment();
	}

}
