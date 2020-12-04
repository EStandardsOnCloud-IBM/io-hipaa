package com.softwareag.estd.hipaa.core;


public class CoreTransportException extends RuntimeException
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Throwable cause;

	public CoreTransportException(String message)
	{
		super(message);
	}

	public CoreTransportException(Throwable e)
	
	{
		super(e);
		this.cause = e.getCause();
	}
	
	public CoreTransportException(String message, Throwable e)
	{
		super(message,e);
		this.cause = e.getCause();
	}
	
	public Throwable getCause() {
		return this.cause;
	}
}
