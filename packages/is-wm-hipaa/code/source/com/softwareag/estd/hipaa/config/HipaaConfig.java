package com.softwareag.estd.hipaa.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.softwareag.estd.hipaa.common.HIPAAConstants;
import com.softwareag.estd.hipaa.common.HipaaStringUtils;
import com.softwareag.estd.hipaa.exception.HipaaException;
import com.softwareag.estd.hipaa.logging.LoggerFactory;

/**
 * @author BKH
 *
 */
public class HipaaConfig 
{
	private static Properties properties = null;
	static
	{
		properties = loadConfigFromPackage(HIPAAConstants.CONFIGURATION_FILE_PATH);
	}
	
	
	/** This method returns the configuration parameter value for the provided key from 
	 *  the configuration
	 * @param key
	 * @return
	 */
	public static String getValue(final String key,final String defaultValue) 
	{ 
		if (key == null) 
		{
			String errMsg = LoggerFactory.getGeneralLogger().getMessage(5000);
			throw new HipaaException(errMsg);
		}
		String value = properties.getProperty(key);
		
		if (HipaaStringUtils.isBlank(value)) 
		{
			value = defaultValue;
		}
		return value;
	}
	
	/** This method reads all the configuration related parameter.
	 * @param configFile
	 * @return
	 * @throws HipaaException
	 */
	private static Properties loadConfigFromPackage(final String configFile) throws HipaaException 
	{
		Properties properties = null;
		try 
		{
			final File configFilePointer = new File(configFile);
			properties = new Properties();
			final FileInputStream inputStream = new FileInputStream(configFilePointer);
			properties.load(inputStream);
			inputStream.close();
		}
		catch (final IOException io) 
		{
			String errMsg = LoggerFactory.getGeneralLogger().getMessage(1000,io.getLocalizedMessage());
			throw new HipaaException(errMsg);
		}
		
		String value = properties.getProperty(HIPAAConstants.ROUNDOFF_PATTERN_KEY);
		if (!HipaaStringUtils.isBlank(value) && !HipaaStringUtils.matchStringPattern(value, HIPAAConstants.ROUNDOFF_PATTERN_REGEX)) 
		{
			properties.setProperty(HIPAAConstants.ROUNDOFF_PATTERN_KEY, HIPAAConstants.ROUNDOFF_PATTERN_DEFAULT);
		}
		return properties;
	}
	
	/** This method reloads all the configuration related parameter.
	 * @param configFile
	 * @return
	 * @throws HipaaException
	 */
	public static void reloadProperties(final String configFile)
	{
		properties = loadConfigFromPackage(configFile);
	}
}