package com.softwareag.estd.hipaa.core.doctype;

import java.util.Vector;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.core.CoreConstants;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.app.tn.doc.BizDocType;
import com.wm.app.tn.doc.BizDocTypeException;
import com.wm.app.tn.err.ActivityLogEntry;
import com.wm.app.tn.util.ValuesEmulatorUtil;
import com.wm.data.IData;
import com.wm.data.ValuesEmulator;

public class HipaaDocType extends BizDocType {
	private static final String hippaDocType = "HIPAA";
	private String docType;
	private String docName;
	public HipaaDocType(String name) {
		setType("5");
		setName(name);
		setDocType(hippaDocType);
		setDescription("HIPAA CORE Document Type");
	}

	public HipaaDocType() 
	{
		setType("5");
		setDocType(hippaDocType);
		setDescription("HIPAA CORE Document Type");
	}
	
	/** 
	 * @return new HipaaDocType()
	 */
	public static IData create() 
	{
		return new HipaaDocType();
	}
	
	@Override
	public void compare(BizDocType arg0, BizDocType arg1, Vector<ActivityLogEntry> arg2) {
		// TODO Auto-generated method stub

	}

	@Override
	public BizDocType copy() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BizDocEnvelope createEnvelope(IData iData) throws BizDocTypeException {
		BizDocEnvelope envelope = BizDocEnvelope.newEnvelope(this);
		return envelope;
	}

	@Override
	public IData createPipeline(BizDocEnvelope arg0) throws BizDocTypeException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public byte[] getContentBytes(BizDocEnvelope arg0) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getContentType(BizDocEnvelope arg0) {
		// TODO Auto-generated method stub
		return "text/plain";
	}

	@Override
	public boolean isType(IData arg0) {
		String type = (String) ValuesEmulator.get(arg0,CoreConstants.DOCTYPE);
		if (type != null && type.equals(hippaDocType)) 
			return true;
		return false;
	}

	@Override
	public boolean recognize(IData arg0) throws BizDocTypeException {
		String payloadType = (String) ValuesEmulator.get(arg0,CoreConstants.CORE_PAYLOAD_TYPE);
		if (payloadType != null && payloadType.equals(getDocName()))
			return true;
		return false;
	}

	@Override
	public void setContentBytes(BizDocEnvelope arg0, byte[] arg1) {
		// TODO Auto-generated method stub
	}

	public String getDocType() {
		return docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

	public String getDocName() {
		return docName;
	}

	public void setDocName(String docName) {
		this.docName = docName.substring(0, docName.indexOf(' '));
	}
}
