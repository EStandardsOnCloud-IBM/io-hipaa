package com.softwareag.estd.hipaa.mocks;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.config.HipaaConfig;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

import mockit.Mock;
import mockit.MockUp;

public class HipaaConfigMock extends MockUp<HipaaConfig>
{
	private static Map<String,String> properties = new HashMap<String,String>();
	
	@Mock
	public void $init()
	{
		
	}
	
	@Mock
	public void $clinit(){
	}
	
	@Mock
	public static String getValue(final String key,final String defaultValue) 
	{ 
		if (key == null) 
		{
			String errMsg = LoggerFactory.getGeneralLogger().getMessage(5000);
			throw new HipaaException(errMsg);
		}
		String value = properties.get(key);
		if (HipaaStringUtils.isBlank(value)) 
		{
			value = defaultValue;
		}
		return value;
	}
	
	@Mock
	private static Properties loadConfigFromPackage(final String configFile) throws HipaaException 
	{
		properties.put("wm.hipaa.htmlreport.show.error","yes");
		properties.put("wm.hipaa.htmlreport.show.warning","yes");
		properties.put("wm.hipaa.htmlreport.show.information","yes");
		properties.put("wm.hipaa.htmlreport.show.ignore","no");
		return null;
	}	
	
	public static void setValue(String propertyKey, String prropertyValue) {
		properties.put(propertyKey, prropertyValue);
		if (!HipaaStringUtils.isBlank(prropertyValue) && !HipaaStringUtils.matchStringPattern(prropertyValue, HIPAAConstants.ROUNDOFF_PATTERN_REGEX)) 
		{
			properties.put(HIPAAConstants.ROUNDOFF_PATTERN_KEY, HIPAAConstants.ROUNDOFF_PATTERN_DEFAULT);
		}
	}
}