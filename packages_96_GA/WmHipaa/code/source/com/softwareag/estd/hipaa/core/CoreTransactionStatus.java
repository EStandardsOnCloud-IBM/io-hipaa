package com.softwareag.estd.hipaa.core;

public interface CoreTransactionStatus
{

	String WAITING_FOR_RESPONSE = "WAITING FOR RESPONSE";

	String ENVELOPE_ERROR = "CORE ENVELOPE ERROR";

	String FAULT_ERROR = "FAULT ERROR";

	String RESPONSE_RECEIVED = "RECEIVED RESPONSE";

	String RESPONSE = "RESPONSE";

	String CREATED = "CREATED";

	String RECEIVED_REQUEST = "RECEIVED_REQUEST";

	String SENT_RESPONSE = "SENT_RESPONSE";

	String SENT = "SENT";

}
