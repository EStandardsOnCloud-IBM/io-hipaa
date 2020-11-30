/**
 * @author rago
 * This class represents the Hipaa message which is outputted in the Outbound parser
 */
package com.softwareag.estd.hipaa.parser;

public class HipaaMessage {
	
	private StringBuilder hipaamsg = new StringBuilder();
	
	/**
	 * This method appends each segment to the hipaamsg 
	 * @param segment
	 */
	public void append(String segment)
	{
		noOfSegments++;
		hipaamsg.append(segment);
		//hipaamsg.append("\n");
	}
	
	private int noOfSegments=0;
	
	public int getNoOfSegments() {
		return noOfSegments;
	}

	

	/**
	 * This method appends each segment to the hipaamsg 
	 * @param segment
	 */
	public void append(HipaaSegment segment)
	{
		if (segment != null) {
			noOfSegments++;
			hipaamsg.append(segment.constructSegment());
			//hipaamsg.append("\n");
		}
	}
	
	/**
	 * This method appends a hipaamessage object to to the hipaamsg 
	 * @param segment
	 */
	public void append(HipaaMessage hipaaMessage)
	{
		noOfSegments= noOfSegments + hipaaMessage.noOfSegments;
		hipaamsg.append(hipaaMessage.getHipaaMsg());
	}
	
	/**
	 * This method returns the complete Hipaa message
	 * @return
	 */
	public String getHipaaMsg()
	{
		return hipaamsg.toString();
	}
	
	public String toString() {
		return hipaamsg.toString();
	}
}
