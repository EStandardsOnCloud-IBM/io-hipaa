package com.softwareag.estd.hipaa.core.response;

import com.softwareag.estd.hipaa.core.services.CoreServicesFactory;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.InvokeState;
import com.wm.app.b2b.server.ServerThread;
import com.wm.app.tn.doc.BizDocEnvelope;

public class ReceiveResponsePayloadThread implements Runnable {

	private static BaseLogger LOGGER = LoggerFactory.getCoreLogger();
	private Object lock = null;
	private String payloadID = null;
	private BizDocEnvelope requestBizdoc = null;
	private ServerThread serverThread = null;
	private InvokeState invokeState = null;
	private CoreResponsePayloadManager PAYLOAD_MANAGER_INSATANCE = null;

	public ReceiveResponsePayloadThread(String payloadID, Object lock, BizDocEnvelope requestBizdoc) {
		this.lock = lock;
		this.payloadID = payloadID;
		this.requestBizdoc = requestBizdoc;
		serverThread = new ServerThread(this);
		invokeState = InvokeState.getCurrentState();
		PAYLOAD_MANAGER_INSATANCE = CoreResponsePayloadManager.getInstance();
	}

	public ServerThread getServerThread() {
		return serverThread;
	}

	@Override
	public void run() {

		LOGGER.logDebug(1000, "run():- ReceiveResponsePayloadThread started for payloadID -->> " + payloadID);
		try {
			invokeProcessRule();
			String payload = PAYLOAD_MANAGER_INSATANCE.getPayload(payloadID);
			while (payload != null && payload.isEmpty()) {
				synchronized (lock) {
					lock.wait(10);
				}
				payload = PAYLOAD_MANAGER_INSATANCE.getPayload(payloadID);
			}

			LOGGER.logDebug(1000,
					"run():- Response received for payloadID -->> " + payloadID + " notifying caller thread.");
			if (PAYLOAD_MANAGER_INSATANCE.getPayload(payloadID) != null) {
				synchronized (lock) {
					lock.notify();
				}
			}
			LOGGER.logDebug(1000,
					"run():- ReceiveResponsePayloadThread exiting from run after execution for payloadID -->> "
							+ payloadID);
		} catch (Exception e) {
			LOGGER.logDebug(1000, "run():- ReceiveResponsePayloadThread getting exception for payloadID -->> "
					+ payloadID + " root cause -->> " + e);
		}
	}

	/**
	 * Invokes associated processing rule with the bizdoc.
	 */
	private void invokeProcessRule() {

		LOGGER.logDebug(1000, "invokeProcessRule():- invoking process rule for payloadID -->> " + payloadID);
		ServerThread serverThread = (ServerThread) Thread.currentThread();
		serverThread.setInvokeState(invokeState);
		CoreServicesFactory.getTnServices().invokeProcessingRule(requestBizdoc);
	}
}
