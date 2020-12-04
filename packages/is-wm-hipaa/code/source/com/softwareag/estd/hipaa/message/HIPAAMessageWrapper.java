package com.softwareag.estd.hipaa.message;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.softwareag.estd.hipaa.parser.HipaaMessageDelimiters;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorCodes;
import com.softwareag.estd.hipaa.validation.error.HIPAAErrorUtils;
import com.softwareag.estd.hipaa.validation.error.HipaaError;

public class HIPAAMessageWrapper extends IHIPAAWrapper {
	
	private List<HIPAAEnvelopeWrapper> envelopeWrappers = new LinkedList<HIPAAEnvelopeWrapper>();
	private String hipaaMessage;
	
	private HipaaMessageDelimiters delimiters;
	private Set<HipaaError> errors = new LinkedHashSet<HipaaError>();
	private static final BaseLogger LOGGER = LoggerFactory.getValidationLogger();
	
	public Set<HipaaError> getErrors() {
		return errors;
	}



	public HIPAAMessageWrapper(){
		
	}
	
	
	
	public HIPAAMessageWrapper(String message) throws HipaaException{
		
		this.hipaaMessage = message;
		if(!message.startsWith("ISA")) {
			
			HipaaError error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA, null,
			                "Not a valid X12 message.", null);
			errors.add(error);
			return;
		}
		try
		{
			// WMH-385: Modified delimeter retrieval mechanism
			//this.delimiters = HipaaMessageDelimiters.getDelimiters(message);
			this.delimiters = HipaaMessageDelimiters.getDelimitersBySplitting(message);
			if(this.delimiters.getErrorList().size() > 0){
				errors.addAll(this.delimiters.getErrorList());
			}
		}
		catch(HipaaException e)
		{
			String errmsg = LOGGER.getMessage(1006);
			LOGGER.error(errmsg, e);
			HipaaError error =
			        HIPAAErrorUtils.createError(null, HIPAAErrorCodes.ERROR_HIPAA_UNIDENTIFIEDDATA, null,
			                e.getMessage(), null);
			errors.add(error);
			return;
		}
		
		char dataElementDelimiter = delimiters.getDataElementDelimiter();
		
		List<String> elements = getElementsUsingDelimeter(message, "ISA"+dataElementDelimiter,delimiters);
		for (String element: elements) {
			HIPAAEnvelopeWrapper wrapper = new HIPAAEnvelopeWrapper(element,this);
			envelopeWrappers.add(wrapper);
		}			
	}
	

	
	public List<HIPAAEnvelopeWrapper> getEnvelopeWrappers() {
		return envelopeWrappers;
	}

	public String getHipaaMessage() {
		return hipaaMessage;
	}

	public HipaaMessageDelimiters getDelimiters() {
		return delimiters;
	}
	

}
