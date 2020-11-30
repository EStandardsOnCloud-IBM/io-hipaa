package com.softwareag.estd.hipaa.core.response;

import com.softwareag.estd.hipaa.core.services.tn.TNServices;
import com.wm.app.tn.doc.BizDocEnvelope;
import com.wm.data.IData;

public class CoreHTTPErrorResponseProcessor extends CoreHTTPResponseProcessor {

	private TNServices tnServices;

	public CoreHTTPErrorResponseProcessor(TNServices tnServices) {
		super(tnServices);
		this.tnServices = tnServices;
	}

	@Override
	public BizDocEnvelope createResponseTransaction(IData pipeline, String senderID, String receiverID, String processingMode) {
		return tnServices
		        .submitMessage((IData) pipeline, receiverID, senderID, getResponseMessage(pipeline), getResponseMesageType(pipeline, null), processingMode, getResponseUserStatus(pipeline), getResponseSystemStatus(pipeline), null);
	}
}
