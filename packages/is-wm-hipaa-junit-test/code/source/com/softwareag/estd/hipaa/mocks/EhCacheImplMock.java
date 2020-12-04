package com.softwareag.estd.hipaa.mocks;

import java.util.HashMap;

import mockit.Mock;
import mockit.MockUp;

import com.softwareag.estd.hipaa.caching.EhCacheImpl;

public class EhCacheImplMock extends MockUp<EhCacheImpl> {
	
	public static HashMap<String, Object> cacheData = new HashMap<String, Object>();
	@Mock
	public void $init(){
		
	}
	
	@Mock
	public Object get(String cacheName, Object key) {
		String cachekey = cacheName + key;
		return cacheData.get(cachekey);
	}
	
	@Mock
	public void put(String cacheName, Object key, Object value) {
		String cachekey = cacheName + key;
		cacheData.put(cachekey, value);
	}

	@Mock
	public boolean remove(String cacheName, Object key) {
		String cachekey = cacheName + key;
		cacheData.remove(cachekey);
		return true;
	}

}
