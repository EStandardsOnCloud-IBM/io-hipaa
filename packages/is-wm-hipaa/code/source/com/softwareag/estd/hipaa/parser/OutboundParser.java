/**
 * @author rago
 * This class represents the Outbound parser implementing the conversion logic for IData to Hipaa. 
 */
package com.softwareag.estd.hipaa.parser;

import java.util.LinkedHashMap;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.envelopes.GE_Segment;
import com.softwareag.estd.hipaa.envelopes.GS_Segment;
import com.softwareag.estd.hipaa.envelopes.IEASegment;
import com.softwareag.estd.hipaa.envelopes.ISASegment;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.ParsingLogger;
import com.wm.data.IData;
import com.wm.data.IDataCursor;
import com.wm.data.ValuesEmulator;

public class OutboundParser {
	
	private HipaaMessageDelimiters delimiters;
	HipaaMessage hipaaMsg = new HipaaMessage();
	HipaaMessage finalHipaaMessage = new HipaaMessage();
	HipaaSegment currentSegment = null;
	String currentDataElement = null;
	IData hipaaData;
	ParsingLogger parsingLogger = ParsingLogger.getInstance();
	
	public OutboundParser(IData hipaaData,HipaaMessageDelimiters delimiters)
	{
		this.hipaaData = hipaaData;
		this.delimiters = delimiters;
	}
	
	/**
	 * Call this API to parse all the children of the IData.
	 * @param rootIData 
	 * @return HipaaMessage object containing all the constructed segments
	 */
	public HipaaMessage parseIData() throws HipaaException
	{
		
		 parsingLogger.logDebug(1000);
		 IData[] isaSegments = (IData[]) ValuesEmulator.get(hipaaData, "ISA");
		 
		 if(isaSegments != null)
		 {
			 for (int j=0;j<isaSegments.length;j++) {
				 finalHipaaMessage.append(createISASegmentData(isaSegments[j]));
				 
				IData[] gs_Segments = (IData[]) ValuesEmulator.get(isaSegments[j], "GS");
				 if(gs_Segments == null)
				 {
					 throw new HipaaException("GS should be present in ISA segment");
				 }
				
				for (int i=0;i<gs_Segments.length;i++) {
					finalHipaaMessage.append(createGSData(gs_Segments[i]));
					IData[] stSegments = (IData[]) ValuesEmulator.get(gs_Segments[i], "ST");
					for (IData stSegment : stSegments) {
						 finalHipaaMessage.append(parseIData(stSegment.getCursor(), null));
					}
					IData geSegment = (IData)ValuesEmulator.get(gs_Segments[i], "GE");
					finalHipaaMessage.append(createGEData(geSegment));
				}
				IData ieaSegment = (IData)ValuesEmulator.get(isaSegments[j], "IEA");
				finalHipaaMessage.append(createIEAData(ieaSegment));
			 }
			 return finalHipaaMessage;
		 }
		 else
		 {
			 return parseIData(hipaaData.getCursor(),null);
		 }
	}
	
	
	private String createISASegmentData(IData isaSegmentIdata)
	{
		ISASegment isaSegment = new ISASegment("ISA",delimiters);
		isaSegment.setAuthInfoQualifierISA01(ValuesEmulator.getString(isaSegmentIdata, "ISA01"));
		isaSegment.setAuthInfoISA02(ValuesEmulator.getString(isaSegmentIdata, "ISA02"));
		isaSegment.setSecurityInfoQualifierISA03(ValuesEmulator.getString(isaSegmentIdata, "ISA03"));
		isaSegment.setSecurityInfoISA04(ValuesEmulator.getString(isaSegmentIdata, "ISA04"));
		isaSegment.setIDQualifierISA05(ValuesEmulator.getString(isaSegmentIdata, "ISA05"));
		isaSegment.setSenderIDISA06(ValuesEmulator.getString(isaSegmentIdata, "ISA06"));
		isaSegment.setIDQualifierISA07(ValuesEmulator.getString(isaSegmentIdata, "ISA07"));
		isaSegment.setReceiverIDISA08(ValuesEmulator.getString(isaSegmentIdata, "ISA08"));
		isaSegment.setDateISA09(ValuesEmulator.getString(isaSegmentIdata, "ISA09"));
		isaSegment.setTimeISA10(ValuesEmulator.getString(isaSegmentIdata, "ISA10"));
		isaSegment.setControlStandardsIDISA11(ValuesEmulator.getString(isaSegmentIdata, "ISA11"));
		isaSegment.setControlVersionNumberISA12(ValuesEmulator.getString(isaSegmentIdata, "ISA12"));
		isaSegment.setControlNumberISA13(ValuesEmulator.getString(isaSegmentIdata, "ISA13"));
		isaSegment.setAckRequestedISA14(ValuesEmulator.getString(isaSegmentIdata, "ISA14"));
		isaSegment.setTestIndicatorISA15(ValuesEmulator.getString(isaSegmentIdata, "ISA15"));
		isaSegment.setComponentSeperatorISA16(ValuesEmulator.getString(isaSegmentIdata, "ISA16"));
		return isaSegment.constructSegment();
	}
	
	private String createGSData(IData gsData)
	{
		
		GS_Segment gsSegment = new GS_Segment("GS",delimiters);
		gsSegment.setFunctionalID_GS01(ValuesEmulator.getString(gsData, "GS01"));
		gsSegment.setSenderID_GS02(ValuesEmulator.getString(gsData, "GS02"));
		gsSegment.setReceiverID_GS03(ValuesEmulator.getString(gsData, "GS03"));
		gsSegment.setDate_GS04(ValuesEmulator.getString(gsData, "GS04"));
		gsSegment.setTime_GS05(ValuesEmulator.getString(gsData, "GS05"));
		gsSegment.setGrpCtrlNum_GS06(ValuesEmulator.getString(gsData, "GS06"));
		gsSegment.setRespAgencyCode_GS07(ValuesEmulator.getString(gsData, "GS07"));
		gsSegment.setVersion_GS08(ValuesEmulator.getString(gsData, "GS08"));
		return gsSegment.constructSegment();
	}
	
	private String createGEData(IData geData)
	{
		
		GE_Segment geSegment = new GE_Segment("GE",delimiters);
		geSegment.setNoOfTxns_GE01(ValuesEmulator.getString(geData, "GE01"));
		geSegment.setGrpCtrlNum_GE02(ValuesEmulator.getString(geData, "GE02"));	
		return geSegment.constructSegment();
	}
	
	
	private String createIEAData(IData ieaData)
	{
		
		IEASegment ieaSegment = new IEASegment("IEA",delimiters);
		ieaSegment.setIEA01(ValuesEmulator.getString(ieaData, "IEA01"));
		ieaSegment.setIEA02ControlNumber(ValuesEmulator.getString(ieaData, "IEA02"));
		return ieaSegment.constructSegment();
		
	}
	
	public HipaaMessage parseIData(IDataCursor currentIData,HipaaSegment segment) throws HipaaException
	{
		return parseIData(currentIData,segment,new HipaaMessage());
	}
	
	/**
	 * Call this API with the current IData Cursor object and the segment object to parse all the child nodes of the segment.
	 * @param currentIData
	 * @param segment
	 * @return
	 */
	public HipaaMessage parseIData(IDataCursor currentIData,HipaaSegment segment,HipaaMessage hipaaMessage) throws HipaaException
	{
		if(currentIData == null)
		{
			throw new HipaaException(parsingLogger.getMessage(2002));
		}
			
		//Parse every child node
		while(currentIData.next())
		{
			String keyName = currentIData.getKey(); 
			Object currentObject = currentIData.getValue();
			
			String segmentName = null;
			String currentElementName = null;
			if(keyName.contains(":"))
			{
				currentElementName =  keyName.split(HIPAAConstants.FIELD_NAME_EXTRACTOR)[0].split(":")[1];
			}
			else
			{
				currentElementName = keyName.split(HIPAAConstants.FIELD_NAME_EXTRACTOR)[0];
			}
			
			 
			if(segment ==null)
			{
				segmentName = currentElementName;
			}
			else
			{
				segmentName = segment.getSegmentName();
				
			}
			
			
			/**
			 * The current object can be an instance of one of the following:
			 * 	IData, IData Array and String
			 * 		If it is a IData, it can be a Loop or a Segment or a Data Element(Feild)
			 * 		If it is a IData Array, it can be a Loop Array or Segment Array
			 * 		It is a String, it is a Data Element
			 * */
			if(currentObject instanceof IData)
			{
				if(segmentName.contains(HIPAAConstants.LOOP))
				{
					((IData)currentObject).getCursor().next();
					this.parseIData(((IData) currentObject).getCursor(),segment,hipaaMessage);
				}
				else
				{
					//Here CuurentElement is a field
					//The currentElement should not be same as the Current segment and the current element should start with the current segment
					//Eg: CLM - current segment ; CLM05 - Data Element
					if(segment != null && !currentElementName.equals(segment.getSegmentName()) && currentElementName.startsWith(segment.getSegmentName()))
					{
						//this is a dataelement with components, get all the components of this data element
						parsingLogger.logDebug(1001,currentElementName);
						
						IDataCursor dataElementCursor = ((IData) currentObject).getCursor();
						LinkedHashMap<String, String> componentList = new LinkedHashMap<String, String>();
						while(dataElementCursor.next())
						{
							//Eg for Componentname :ns:SVC01_01_ProductOrServiceIDQualifier
							String componentName = dataElementCursor.getKey();
							String componentValue = (String)dataElementCursor.getValue();
							parsingLogger.logDebug(1002,componentValue, currentElementName);
							if(componentValue == null) {
								continue;
							}
							//Get the position(Eg:07) of the current data element and check if there are any gaps in the components arriving
							//If so, fill the gaps with empty components
							int positionOfCurrentComponent = 0;
							if(componentName.indexOf('_')==componentName.lastIndexOf('_'))
							{
								//This means that there is only one _ in the component name, this occurs for 'Not used' Components Eg: ns:SVC01_07
								 positionOfCurrentComponent = Integer.valueOf(componentName.substring(componentName.indexOf('_')+1));
							}
							else
							{
								positionOfCurrentComponent = Integer.valueOf(componentName.substring
									(0,componentName.lastIndexOf('_')).substring(componentName.indexOf('_')+1));
							}
							int componentListSize = componentList.size();
							int positionDifference = positionOfCurrentComponent - componentListSize;
							for(int i=0;i<positionDifference-1;i++)
							{
								//Add empty components
								componentList.put("0"+ ++componentListSize,"");
							}
							
							componentList.put(componentName,componentValue);
							
						}
						HipaaDataElement dataElement = new HipaaDataElement(currentElementName,componentList);
						//Setting the Data element in the corresponding segment.
						segment.setDataElement(dataElement);
						parsingLogger.logDebug(1003,segmentName,currentElementName);
						this.parseIData(dataElementCursor,segment,hipaaMessage);        
					}
					else
					{
						//Creating a new segment object and parsing it
						
						currentSegment = new HipaaSegment(segmentName,delimiters);
						parsingLogger.logDebug(1004, segmentName);
						this.parseIData(((IData) currentObject).getCursor(),currentSegment,hipaaMessage);
						
					}
				}
			}
			else if(currentObject instanceof IData[])
			{
				//This is a loop array, parse all the child nodes
				if(segmentName.contains(HIPAAConstants.LOOP))
				{
					IData[] curObjArray = (IData[])currentObject;
					for (IData iData : curObjArray) {
						iData.getCursor().next();
						this.parseIData(((IData) iData).getCursor(),segment,hipaaMessage);
					}
				}
				else
				{
					//This is a segment array, parse all the child nodes
					IData[] curObjArray = (IData[])currentObject;
					for (IData iData : curObjArray) {
						currentSegment = new HipaaSegment(segmentName,delimiters);
						this.parseIData(((IData) iData).getCursor(),currentSegment,hipaaMessage);
					}
				}
			}
			else if(currentObject instanceof String)
			{
				//This is a data element with a value
				HipaaDataElement dataElement = new HipaaDataElement(currentElementName,(String)currentObject);
				if(segment != null)
				{
					segment.setDataElement(dataElement);
				}
				parsingLogger.logDebug(1003,segmentName,currentElementName);
			}
			else if(currentObject instanceof String[])
			{
				//This is a data element with a array of values
				HipaaDataElement dataElement = new HipaaDataElement(currentElementName,(String[])currentObject);
				if(segment != null)
				{
					segment.setDataElement(dataElement);
				}
				parsingLogger.logDebug(1003,segmentName,currentElementName);
			}
			if(!currentIData.hasMoreData() && segment != null)
			{
				//End of the current idata cursor, construct the segment
					String constructedSegment = segment.constructSegment();
					parsingLogger.logDebug(1005, constructedSegment);
					hipaaMessage.append(constructedSegment);
			}
		}
		segment = null;
		currentSegment = null;
		return hipaaMessage;
	}
	
	/**
	 * Set the delimiter object used by this parser
	 * @param delimiters
	 */
	 public void setDelimiters(HipaaMessageDelimiters delimiters)
	 {
		 parsingLogger.logDebug(1006);
		 this.delimiters=delimiters;
	 }
}
