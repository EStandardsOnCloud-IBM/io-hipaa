/*******************************************************************************
 * Copyright (c) 2014 Software AG, Darmstadt, Germany and/or Software AG USA Inc., 
 *  Reston, VA, USA, and/or its subsidiaries and/or its affiliates and/or their licensors.
 *  Use, reproduction, transfer, publication or disclosure is prohibited except as specifically 
 *  provided for in your License Agreement with Software AG.
 ******************************************************************************/
package com.softwareag.estd.hipaa.caching;

import com.softwareag.estd.hipaa.logging.LoggerFactory;


/**
 * This is a singleton class to manage the Cache.
 * This creates an instance of EhCache to manage 'puts' and 'get's from cache
 * Any class which needs to access cache, should get an instance of this class
 * and call the 'get' and 'put' methods of this class. The cache should not be
 * accessed in any other way.
 * 
 * @author inste
 *
 */

public final class HipaaCacheManager {

	private static HipaaCacheManager manager = null;
	public static final String CACHE_KEY_DEFAULT = "DefaultCache";
	public static final String CACHE_KEY_CODESOURCE = "CodeSourceCache";
	static ICache m_cache = null;

	private HipaaCacheManager() {
	}
	
	public static void initialize() {
		manager = new HipaaCacheManager();
		m_cache = new EhCacheImpl();
	}

	public static synchronized HipaaCacheManager getInstance() {
		if (manager == null) {
			initialize();
		}
		return manager;
	}

	public void put(final Object key, final Object value) {
		m_cache.put(CACHE_KEY_DEFAULT, key, value);
	}

	public Object get(final Object key) {
		return m_cache.get(CACHE_KEY_DEFAULT, key);
	}

	public boolean remove(final Object key) {
		return m_cache.remove(CACHE_KEY_DEFAULT, key);
	}
	/**
	 * This method is used to insert a key/value into the specified cacheName
	 * 
	 * @param cacheName
	 *            ,key,value and timeToLiveinSeconds
	 */
	public void put(final String cacheName, final Object key, final Object value) {
		m_cache.put(cacheName, key, value);
	}

	public void shutdown() {
		
		if (m_cache != null) {
			// WMH-250 cache will shutdown while IS goes down. So skipping cache shutdown during reloading.
			//m_cache.shutdown();
			m_cache = null;
			manager = null;
			//LoggerFactory.getGeneralLogger().logInfo(1005);
		}
	}

	/**
	 * This method is used to insert key/value(whose eviction time is defined) into the specified cacheName
	 * 
	 * @param cacheName
	 *            ,key,value and timeToLiveinSeconds
	 */
	public void put(final String cacheName, final String key, final String value, final int timeinSec) {
		if (timeinSec > 0) {
			m_cache.put(cacheName, key, value, timeinSec);
		} else {
			m_cache.put(cacheName, key, value);
		}
	}

	public Object get(String cacheName, final Object key) {
		return m_cache.get(cacheName, key);
	}

	public boolean remove(String cacheName, final Object key) {
		return m_cache.remove(cacheName, key);
	}

}
