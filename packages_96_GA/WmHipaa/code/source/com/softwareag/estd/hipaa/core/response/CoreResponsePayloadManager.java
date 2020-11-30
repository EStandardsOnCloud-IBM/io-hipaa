package com.softwareag.estd.hipaa.core.response;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.ServerThread;
import com.wm.app.tn.doc.BizDocEnvelope;

public final class CoreResponsePayloadManager {

	private static BaseLogger LOGGER = LoggerFactory.getCoreLogger();
	private final static CoreResponsePayloadManager INSTANCE = new CoreResponsePayloadManager();
	private Map<String, Thread> responsePayloadThreadMap = new ConcurrentHashMap<String, Thread>();

	private Map<String, String> responsePayloadMap = new ConcurrentHashMap<String, String>();
	private int currentNoOfThreads = 0;
	private final float THREAD_THREASHOLD_FACTOR = .75F;
	private final String THREAD_POOL_PROPERTY = "watt.server.threadPool";

	public static CoreResponsePayloadManager getInstance() {
		return INSTANCE;
	}

	/**
	 * This method creates response payload receiver thread and execute it.
	 * 
	 * @param String
	 *            payloadID
	 * @param BizDocEnvelope
	 *            requestBizDocEnvp
	 * @param Object
	 *            lock
	 */
	public void createAndStartThread(String payloadID, BizDocEnvelope requestBizdoc, Object lock) {
		try {
			LOGGER.logDebug(1000,
					"createAndStartThread():- Creating and staring new thread to receive response payload for payloadID -->> "
							+ payloadID);

			String serverThreadPoolCount = System.getProperty(THREAD_POOL_PROPERTY);
			if (serverThreadPoolCount != null
					? (Integer.parseInt(serverThreadPoolCount) * THREAD_THREASHOLD_FACTOR) > currentNoOfThreads ? true
							: false
					: false) {
				
				ReceiveResponsePayloadThread resPayloadThread = new ReceiveResponsePayloadThread(payloadID, lock,
						requestBizdoc);
				ServerThread thread = resPayloadThread.getServerThread();
				responsePayloadThreadMap.put(payloadID, thread);
				responsePayloadMap.put(payloadID, "");
				thread.start();
				currentNoOfThreads++;
				LOGGER.logDebug(1000, "createAndStartThread():- Started ReceiveResponsePayloadThread thread successfully, Thread ID -->> " + thread.getId());
	 
			} else {
				throw new HipaaException(
						"Number of active threads count " + currentNoOfThreads + " has crossed the server threashold");
			}			

		} catch (HipaaException ex) {
			throw ex;
		} catch (Exception e) {
			LOGGER.logDebug(1000,
					"createAndStartThread():- Error in starting ReceiveResponsePayloadThread thread, error -->> "
							+ e.getMessage());
		}
	}

	/**
	 * This method stops the response payload receiver thread and clears map for the supplied
	 * payloadID  .
	 * 
	 * @param String
	 *            payloadID
	 */
	public void stopThread(String payloadID) {
		try {
			LOGGER.logDebug(1000, "stopThread():- Trying to stop ReceiveResponsePayloadThread created for payloadID -->> "
					+ payloadID);
			if (responsePayloadThreadMap.containsKey(payloadID)) {
				Thread responseThread = responsePayloadThreadMap.get(payloadID);
				LOGGER.logDebug(1000,
						"stopThread():- ReceiveResponsePayloadThread created for payloadID -->> "
								+ payloadID + " is -->> " + responseThread.getState() );
				responseThread.interrupt();
				if (responseThread.isInterrupted()) {

					LOGGER.logDebug(1000,
							"stopThread():- Interrupted thread ReceiveResponsePayloadThread created for payloadID -->> "
									+ payloadID);
				}
				removeThreadFromMap(payloadID);
				removePayloadFromMap(payloadID);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * This method removes the response payload receiver thread from thread map
	 * for the supplied payloadID.
	 * 
	 * @param String
	 *            payloadID
	 */
	public void removeThreadFromMap(String payloadID) {
		LOGGER.logDebug(1000,
				"removeThreadFromMap():- Trying to remove thread ReceiveResponsePayloadThread created for payloadID -->> "
						+ payloadID + " currentNoOfThreads -->> " + currentNoOfThreads
						+ ", size of response payload map -->> " + responsePayloadThreadMap.size());
		if (responsePayloadThreadMap.containsKey(payloadID)) {
			responsePayloadThreadMap.remove(payloadID);
			currentNoOfThreads--;
			LOGGER.logDebug(1000,
					"removeThreadFromMap():- Removed thread ReceiveResponsePayloadThread created for payloadID -->> "
							+ payloadID + " currentNoOfThreads -->> " + currentNoOfThreads
							+ ", size of response payload map -->> " + responsePayloadThreadMap.size());
		}
	}

	/**
	 * This method retrieves the response payload from payload map for the
	 * supplied payloadID.
	 * 
	 * @param String
	 *            payloadID
	 */
	public String getPayload(String payloadID) {
		if (responsePayloadMap.containsKey(payloadID)) {
			return responsePayloadMap.get(payloadID);
		}
		return null;
	}

	/**
	 * This method sets the response payload into payload map for the supplied
	 * payloadID.
	 * 
	 * @param String
	 *            payloadID
	 */
	public void setPayload(String payloadID, String payload) {
		LOGGER.logDebug(1000,
				"setPayload():- Trying to set payload for payloadID -->> " + payloadID + " payload -->> " + payload);
		if (responsePayloadMap.containsKey(payloadID)) {
			responsePayloadMap.put(payloadID, payload);
			LOGGER.logDebug(1000,
					"setPayload():- Inserted payload for payloadID -->> " + payloadID + " payload -->> " + payload);
		}
	}

	/**
	 * This method removes the response payload from payload map for the
	 * supplied payloadID.
	 * 
	 * @param String
	 *            payloadID
	 */
	public boolean removePayloadFromMap(String payloadID) {
		LOGGER.logDebug(1000,
				"removePayloadFromMap():- Trying to remove payload for payloadID -->> " + payloadID + ", responsePayloadMap size -->> " + responsePayloadMap.size());
		return responsePayloadMap.remove(payloadID) != null;
	}

	/**
	 * This method returns the number of active thread in thread map for the
	 * supplied payloadID.
	 * 
	 * @param String
	 *            payloadID
	 */
	public int getCurrentActiveThreadsCount() {
		return currentNoOfThreads;
	}
	
	public Map<String, Thread> getResponsePayloadThreadMap() {
		return responsePayloadThreadMap;
	}

}
