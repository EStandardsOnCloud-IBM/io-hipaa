/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.logging;

import java.text.DecimalFormat;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import com.softwareag.estd.hipaa.core.logging.CoreLogger;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.resources.HipaaFacilitiesBundle;
import com.wm.app.b2b.server.JournalLog;
import com.wm.app.b2b.server.ServerAPI;
import com.wm.app.log.JournalLogEntry;
import com.wm.app.log.JournalLogHandler;
import com.wm.app.log.JournalLogProducer;
import com.wm.util.JournalLogger;

/**
 * Interface to HIPAA logging. Provides a wrapper around externalized message descriptions in
 * com.softwareag.estd.hipaa.logging.resources package, as well as methods for writing to the server log.
 * Log messages are written with a "priority", 1-9, with 1 being the highest (critical) and 9
 * being the lowest (debug * only).
 */
public class HipaaLogger {
	
	private HipaaLogger() {
		super();
	}

	/**
	 * Code used to specify the severity level when logging a message.
	 */
	public static final int CRITICAL = JournalLogEntry.LEVEL_CRITICAL;

	public static final int ERROR = JournalLogEntry.LEVEL_ERROR;

	public static final int WARNING = JournalLogEntry.LEVEL_WARNING;

	public static final int INFO = JournalLogEntry.LEVEL_INFO;

	public static final int DEBUG = JournalLogEntry.LEVEL_VERBOSE;

	public static final int TRACE = JournalLogEntry.LEVEL_VERBOSE4;

	public static final int FAC_GENERAL = GeneralLogger.getInstance().FACILITY_CODE;
	
	public static final int FAC_VALIDATION = ValidationLogger.getInstance().FACILITY_CODE;

	public static final int FAC_PARSING = ParsingLogger.getInstance().FACILITY_CODE;
	
	public static final int FAC_REPORTING = ReportingLogger.getInstance().FACILITY_CODE;
	public static final int FAC_CODESOURCE = CodeSourceLogger.getInstance().FACILITY_CODE;
	public static final int FAC_CORE = CoreLogger.getInstance().FACILITY_CODE;

	public static final String HIPAACOMPCODE = "HIPAA";

	protected static JournalLogProducer _logProducer = null;

	protected static Locale LOCALE = Locale.ENGLISH;

	
	public static Locale getDefaultLocale() {
		return LOCALE;
	}

	/**
	 * Method to get the message from the specified resource bundle.
	 * @param bundleName The fully qualified class name of the bundle from where to retrieve the message
	 * @param facilityCode The facility code used to identify the bundle
	 * @param minor The code used to pick up the particular message in the message bundle
	 * @param args The parameters for the message
	 * @return
	 */
	protected static String getMessage(String bundleName, final int facilityCode, final int minor,  final Object[] args) {

		if (bundleName == null) {
			return null;
		}

		MessageFormat f = null;
		final String str = getResource(bundleName, minor);
		if (str != null) {
			f = new MessageFormat(str);
		}
		if (f == null) {
			f = new MessageFormat("");
		}

		StringBuffer msg = new StringBuffer();
		try {
			if (f != null) {
				msg = f.format(args, msg, null);
			}
		} catch (final Exception e) {
			final String codeStr = Integer.toString(facilityCode) + " " + Integer.toString(minor);
			LoggerFactory.getGeneralLogger().logCritical(1001, new String[] { codeStr, e.toString() });
		}
		return msg.toString();
	}

	/**
	 * Initialization of the logger. Should be called at startup.
	 * @throws HipaaException
	 */
	@SuppressWarnings({ "deprecation", "unchecked" })
	public static void init() throws HipaaException {
		
		LoggerFactory.getGeneralLogger().logInfo(1001, (String)null);
		
		LOCALE = Locale.getDefault();
		//int[] facilities = { FAC_GENERAL, FAC_VALIDATION, FAC_PARSING,FAC_REPORTING};
		int[] facilities = { 
				GeneralLogger.getInstance().FACILITY_CODE,
				ValidationLogger.getInstance().FACILITY_CODE,
				ParsingLogger.getInstance().FACILITY_CODE,
				ReportingLogger.getInstance().FACILITY_CODE,
		                CodeSourceLogger.getInstance().FACILITY_CODE, CoreLogger.getInstance().FACILITY_CODE };
		JournalLogHandler handler = null;
		Map<String, int[]> prods = null;

		Map<String, String> FACILITYCODE_TBL;
		FACILITYCODE_TBL = new HashMap<String, String>(10);		
		FACILITYCODE_TBL.put("0000", HipaaFacilitiesBundle.FAC_GENERAL);
		FACILITYCODE_TBL.put("0001", HipaaFacilitiesBundle.FAC_VALIDATION);
		FACILITYCODE_TBL.put("0002", HipaaFacilitiesBundle.FAC_PARSING);
		FACILITYCODE_TBL.put("0003", HipaaFacilitiesBundle.FAC_REPORTING);
		FACILITYCODE_TBL.put("0004", HipaaFacilitiesBundle.FAC_CODESOURCE);
		FACILITYCODE_TBL.put("0005", HipaaFacilitiesBundle.FAC_CORE);

		synchronized (HIPAACOMPCODE) {
			// Get the Server JournalLogHandler
			handler = JournalLog.getHandler();
			if (handler == null) {
				String msg = LoggerFactory.getGeneralLogger().getMessage(1002);
				throw new HipaaException(msg);
			}

			// Get the registered Product codes/facilities for this Handler
			prods = handler.getFilterProductIds();

			if (prods != null) {
				facilities = prods.get(HIPAACOMPCODE);
			}

			if (facilities == null) {
				JournalLogger.registerComponent(HIPAACOMPCODE, HipaaFacilitiesBundle.HIPAA_COMP_DESC);
			}
			/*if (prods != null && (prods.get(HIPAACompCode)) != null) {
				return;
			}

			JournalLogger.registerComponent(HIPAACompCode, HIPAACompDesc,
			        "com.softwareag.estd.hipaa.logging.resources.HipaaFacilitiesBundle");*/
			
			final int fixFacilityCodes[] = new int[FACILITYCODE_TBL.size()];
			String facilityCode = null;
			String facilityDesc = null;
			final Set<String> facilityCodeSet = FACILITYCODE_TBL.keySet();
			final Iterator<String> facilityCodeSetIterator = facilityCodeSet.iterator();
			int i = 0;

			while (facilityCodeSetIterator.hasNext()) {
				facilityCode = facilityCodeSetIterator.next();
				fixFacilityCodes[i] = Integer.parseInt(facilityCode);

				facilityDesc = FACILITYCODE_TBL.get(facilityCode);
				// Register the facility under the TNS component in the Integration Server
				JournalLogger.registerFacility(HIPAACOMPCODE, new DecimalFormat("0000").format(fixFacilityCodes[i]), facilityDesc);
				i++;
			}
			
			// Register the new list of Facility codes for the  product
			handler.addFilterProductId(HIPAACOMPCODE, fixFacilityCodes);

			// Generate a JournalLogProducer for this Logger
			_logProducer = JournalLog.newProducer();
		}
	}
	
	protected static void log(String bundleName, final int severity, final String defaultMessage) {
		// log(severity, -1, -1, null, defaultMessage);
		log(bundleName, severity, GeneralLogger.getInstance().FACILITY_CODE, 1000, new String[] { defaultMessage }, null);
	}
	/**
	 * Generates a journal log entry with the given severity level, facility code, minor code, insertion
	 * arguments, and some default text if the minor code is not found in the ResourceBundle.
	 * 
	 * @param severity
	 *            An int representing the requested journal log level.<br>
	 *            Should be one of the static entries from this class. For example:
	 *            {@link com.wm.app.tn.err.SystemLog2#CRITICAL}, {@link com.wm.app.tn.err.SystemLog2#ERROR},
	 *            {@link com.wm.app.tn.err.SystemLog2#WARNING}.
	 * @param facilityCode
	 *            An int representing the facility code for this message.<br>
	 *            This is the key used to locate the ResourceBundle.
	 * @param minor
	 *            An int representing the minor code for this message.<br>
	 *            This is the key used to locate the journal log text in the ResourceBundle.
	 * @param args
	 *            An array of Strings that will be used as insertion parameters for the journal entry.<br>
	 * @param defaultText
	 *            A String to be used as the default message if the requested minor code is not found in the
	 *            ResourceBundle.<br>
	 */

	protected static void log(String bundleName, final int severity, final int facilityCode, final int minor, final String[] args,
	        final String defaultText) {
		if (_logProducer == null) {
			//Do Nothing
		} else {
			_logProducer.logEntry(bundleName, HIPAACOMPCODE, facilityCode, minor, severity, defaultText, args, false);
		}
	}

	/**
	 * Log an exception to the normal B2B server log. This will log the message of the 
	 * supplied exception, and log the exception.
	 * 
	 * @param priority
	 *            the priority of this message
	 * @param thr
	 *            the exception being logged
	 * @return nothing
	 */
	protected static void log(final int priority, final Throwable thr) {
		// TODO
		if (JournalLogger.getLevel() < priority) {
			return;
		}
		ServerAPI.logError(thr);
	}

	private static String getResource(String bundleName, final int minor) {
		if (bundleName == null) {
			return null;
		}
		ResourceBundle bundle = null;
		bundle = ResourceBundle.getBundle(bundleName, LOCALE);
		if (bundle == null) {
			return null;
		}

		final String val = (String) bundle.getObject(String.valueOf(minor));
		return val == null ? null : val;
	}

}
