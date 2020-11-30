package com.softwareag.estd.hipaa.core.doctype;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.softwareag.estd.hipaa.core.CoreConstants;
import com.wm.app.tn.doc.BizDocType;

public class DocTypesRepo
{
	private  Map<String, BizDocType> doctypes;
	
	private  Map<String, String> doctypeNames;
	
	public DocTypesRepo()
	{
		doctypes = new HashMap<String, BizDocType>();
		doctypeNames = new HashMap<String, String>();
		doctypeNames.put("HIPAA 270 Realtime Request", CoreConstants.CORE_270_REQUEST + ' '
		        + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA 271 Realtime Response", CoreConstants.CORE_271_RESPONSE + ' '
		        + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA Core Unknown", "HIPAA_Core_Unknown" + ' ' + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA 999 Realtime Response", CoreConstants.CORE_999_RESPONSE + ' '
		        + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA 997 Realtime Response", CoreConstants.CORE_997_RESPONSE + ' '
		        + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA TA1 Realtime Response", CoreConstants.CORE_TA1_RESPONSE + ' '
		        + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA Core Envelope Error", "CoreEnvelopeError" + ' ' + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA Fault", "fault" + ' ' + CoreConstants.CORE_REAL_TIME);
		doctypeNames.put("HIPAA Dummy Doc Type", "DummyDocType" + ' ' + CoreConstants.CORE_REAL_TIME);
	}
	
	public BizDocType getDocType(String messageType, String processingMode)
	{
		BizDocType bizDocType = doctypes.get(messageType + ' ' + processingMode);
		if (bizDocType == null) {
			return doctypes.get("HIPAA_Core_Unknown" + ' ' + CoreConstants.CORE_REAL_TIME);
		}
		return bizDocType;
	}
	
	public Collection<String> getDocTypeNames()
	{
		return doctypeNames.keySet();
	}

	public void add(String messageType, BizDocType bizDocType)
	{
		doctypes.put(doctypeNames.get(messageType), bizDocType);
	}
	
	public String getDocName(String docTypeName)
	{	
		return doctypeNames.get(docTypeName);
	}
}
