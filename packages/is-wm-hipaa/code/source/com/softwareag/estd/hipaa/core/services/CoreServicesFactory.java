package com.softwareag.estd.hipaa.core.services;

import com.softwareag.estd.hipaa.core.doctype.DocTypesRepo;
import com.softwareag.estd.hipaa.core.services.tn.TNServices;

/**
 * This class is the Facade for Core module of hipaa. This will be container for all services and it takes care of 
 * creating and wiring between services.
 * @author SAPR
 *
 */
public class CoreServicesFactory
{
	private static TransportServices transportServices;

	private static TNServices tnServices;
	
	private static DocTypesRepo docTypesRepo;

	static
	{
		createDoctypeRepo();
		createTNServices();
		createTransportServices();
	}

	private static void createTransportServices()
	{
		transportServices = new TransportServices();
		transportServices.setTnServices(tnServices);
		transportServices.setDocTypesRepo(docTypesRepo);
	}

	private static void createDoctypeRepo()
	{
		docTypesRepo = new DocTypesRepo();
	}

	private static void createTNServices()
	{
		tnServices = new TNServices();
		tnServices.setDocTypesRepo(docTypesRepo);
	}
	
	public static TransportServices getTransportServices()
	{
		return transportServices;
	}
	
	public static TNServices getTnServices()
	{
		return tnServices;
	}

}
