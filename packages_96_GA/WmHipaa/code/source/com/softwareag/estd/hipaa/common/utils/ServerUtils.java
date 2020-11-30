package com.softwareag.estd.hipaa.common.utils;

import java.io.File;

import com.wm.app.b2b.server.Server;

public final class ServerUtils
{
	private static final boolean IS_SERVER_RUNNING;
	private static final boolean IS_JUNIT_RUNNING;
	
	private static final File HOME_DIR;
	
	static
	{
		IS_SERVER_RUNNING = Server.isRunning();
		HOME_DIR = Server.getHomeDir();
		IS_JUNIT_RUNNING = false;
	}
	
	private ServerUtils()
	{
		
	}
	
	public static final boolean isServerRunning()
	{
		return IS_SERVER_RUNNING;
	}
	
	public static final File getHomeDirectory()
	{
		return HOME_DIR;
	}
	
	public static final boolean isJunitRunning()
	{
		return IS_JUNIT_RUNNING;
	}
}