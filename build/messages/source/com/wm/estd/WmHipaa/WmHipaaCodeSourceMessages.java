package com.wm.estd.WmHipaa;

//List of Imports
import java.util.ListResourceBundle;
import com.wm.distman.install.DistManUtils;

public class WmHipaaCodeSourceMessages extends ListResourceBundle {

	private static Object loadResource( String aResource ) {
		return DistManUtils.loadResource((com.wm.estd.WmHipaa.WmHipaaCodeSourceMessages.class).getClassLoader(), aResource );
	}

	public WmHipaaCodeSourceMessages() {
	}

	public Object[][] getContents() {
		return this.contents;
    }

    private static final Object[][] contents = {
		{ "wmHIPAACodeSource.core.displayName",					"Code Source"},
		{ "wmHIPAACodeSource.core.displayDesc",					"Contains code sets for Hipaa messages."},
		{ "wmHIPAACodeSource.core.displayGroup",				"eStandards/webMethods Module 9.6 for HIPAA"},
		{ "wmHIPAACodeSource.core.installMessage",				"WebMethods HIPAA Code Source Module requires Integration Server and HIPAA Module"},
		{ "wmHIPAACodeSource.core.UnInstallMessage",			"Uninstalling dependent products of WmHIPAACodeSource also uninstalls WmHIPAACodeSource"},

	};
}