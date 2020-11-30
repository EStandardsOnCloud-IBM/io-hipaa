/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.caching;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;

import net.sf.ehcache.Cache;
import net.sf.ehcache.CacheManager;
import net.sf.ehcache.Element;

import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.BaseLogger;
import com.softwareag.estd.hipaa.logging.LoggerFactory;
import com.wm.app.b2b.server.Server;
import com.wm.app.b2b.server.cache.CacheManagerUtil;
import com.wm.app.b2b.server.cluster.ClusterManager;

/**
 * This class is an implementation of EhCache. This class is a wrapper
 * class for EhCache APIs. Other class should not use the 'get' and 'put'
 * methods of this class directly. Rather the cache should be accessed
 * using the 'get' and 'put' of the CacheManager class.
 * 
 * @author inste
 *
 */
public class EhCacheImpl implements ICache {

	private CacheManager cacheManager = null;
	boolean isInitialized = false;
	private static BaseLogger logger = LoggerFactory.getGeneralLogger();
	public EhCacheImpl() {
		try {

			String cacheMgrNm = null;
			String cacheManagerName = null;
			if(ClusterManager.isClusterAware()) {
				cacheManagerName = "HIPAA_CLUSTER";
			} else {
				cacheManagerName = "HIPAA";
			}
			// Create the config file if not present			
			createConfig(cacheManagerName);
			cacheMgrNm = CacheManagerUtil.generateCacheManagerName(cacheManagerName);
			cacheManager = CacheManagerUtil.getCacheManager(cacheMgrNm);
			isInitialized = true;
			//EBMSLogger.logInfo(EBMSLogger.FAC_GENERAL, 1006);
		}catch (IOException t) {
			throw new HipaaException(t);
		}
	}

	@Override
	public Object get(String cacheName, Object key) {
		try {
			
			Cache cache = cacheManager.getCache(cacheName);
			if (cache != null) {
				Element ele = cache.get(key);
				if (ele != null) {
					return ele.getObjectValue();
				}
			}
		} catch (Exception e) {
			logger.logError(2006,e);
		}
		return null;
	}

	@Override
	public void put(String cacheName, Object key, Object value) {
		Cache cache = cacheManager.getCache(cacheName);
		if (cache != null) {
			Element e = new Element(key, value);
			cache.put(e);
		}
	}

	@Override
	public boolean remove(String cacheName, Object key) {
		try {
			Cache cache = cacheManager.getCache(cacheName);
			if (cache != null) {
				return cache.remove(key);
			}
		} catch (Exception e) {
			logger.logError(2006,e);	
		}
		return false;
	}
	
	public List<String> getKeys(String cacheName){
		try {
			Cache cache = cacheManager.getCache(cacheName);
			if (cache != null) {
				return (List<String>)cache.getKeys();
			}
		} catch (Exception e) {
			logger.logError(2006,e);
		} 
		return Collections.EMPTY_LIST;
	}

	public void shutdown() {
		if (cacheManager != null) {
			cacheManager.shutdown();
			cacheManager = null;
		}
	}

	private static void createCfgFile(File file, String cmName) throws IOException {

		if (!file.exists() && (!file.createNewFile())) {
			/*EBMSLogger.logError(
			        EBMSLogger.FAC_GENERAL,
			        3000,
			        new String[] { "Not able to create cache " + file.getName()
			        + " in the path " + file.getAbsolutePath() });*/
		}
		//EBMSLogger.logInfo("Creating ehcache config file " + file.getAbsolutePath() + " cacheManager Name : " + cmName);
		FileWriter fw = new FileWriter(file);
		PrintWriter pw = new PrintWriter(fw);

		pw.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
		pw.println();
		pw.println("<ehcache xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"");
		pw.println("         xsi:noNamespaceSchemaLocation=\"ehcache.xsd\"");
		pw.println("         name=\"" + cmName + "\"");
		pw.println("         updateCheck=\"false\" monitoring=\"on\"");
		pw.println("         dynamicConfig=\"true\">");
		pw.println();
		if (!ClusterManager.isClusterAware()) {
			pw.println("<diskStore path=\"./cacheStore/SoftwareAG-IS-HIPAA\">");
		} else {
			pw.println("<diskStore path=\"./cacheStore/SoftwareAG-IS-HIPAA_CLUSTER\">");
		}
		pw.println("</diskStore>");
		pw.println();
		pw.println();
		pw.println("    <cache name=\"DefaultCache\"");
		pw.println("            eternal=\"false\"");
		pw.println("            maxEntriesLocalHeap=\"50000\"");
		pw.println("            statistics=\"false\">");
		
		if (ClusterManager.isClusterAware()) {
			pw.println("    <terracotta clustered=\"true\">");
			pw.println("     <nonstop timeoutMillis=\"30000\">");
			pw.println("     </nonstop>");
			pw.println("    </terracotta> ");
		} 
		pw.println("    </cache>");
		
		
		pw.println("    <cache name=\"CodeSourceCache\"");
		pw.println("            eternal=\"false\"");
		pw.println("            maxEntriesLocalHeap=\"50000\"");
		pw.println("            statistics=\"false\">");
		if (ClusterManager.isClusterAware()) {
			pw.println("    <terracotta clustered=\"true\">");
			pw.println("     <nonstop timeoutMillis=\"30000\">");
			pw.println("     </nonstop>");
			pw.println("    </terracotta> ");
		} 
		pw.println("    </cache>");
		pw.println();
		pw.println("</ehcache>");
		pw.close();
	}

	private static void createConfig(String cmName) throws IOException {
		String cacheMgrNm = CacheManagerUtil.generateCacheManagerName(cmName);
		String cfgFileNm = "SoftwareAG-IS-" + cmName + ".xml";
		
		boolean cmExists = false;
		cmExists = CacheManagerUtil.cacheManagerExists(cacheMgrNm);
		if (!cmExists) {
			//EBMSLogger.logInfo("The cacheManager " + cmName + " is not present. Creating the ehcache config file");
			File cfgDir = Server.getResources().getCachingDir();
			File cfgFile = new File(cfgDir, cfgFileNm);
			createCfgFile(cfgFile, cacheMgrNm);
			CacheManagerUtil.saveConfiguration(cfgFile, false);
		}

		
	}

		@Override
	public void put(String cacheName, Object key, Object value, int timeToLiveSeconds) {
		Cache cache = cacheManager.getCache(cacheName);
		if (cache != null) {
			Element e = new Element(key, value);
			e.setTimeToLive(timeToLiveSeconds);
			cache.put(e);
		}
	}
}
