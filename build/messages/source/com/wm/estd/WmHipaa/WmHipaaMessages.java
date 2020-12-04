package com.wm.estd.WmHipaa;

//List of Imports
import java.util.ListResourceBundle;
import com.wm.distman.install.DistManUtils;

public class WmHipaaMessages extends ListResourceBundle {

	private static Object loadResource( String aResource ) {
		return DistManUtils.loadResource((com.wm.estd.WmHipaa.WmHipaaMessages.class).getClassLoader(), aResource );
	}

	public WmHipaaMessages() {
	}

	public Object[][] getContents() {
		return this.contents;
    }

    private static final Object[][] contents = {
		{ "wmHIPAA.core.displayName",					"Program Files"},
		{ "wmHIPAA.core.displayDesc",					""},
		{ "wmHIPAA.core.displayGroup",					"eStandards/webMethods Module 9.6 for HIPAA"},
		{ "wmHIPAA.core.installMessage",				"WebMethods HIPAA Module requires Integration Server"},
		{ "wmHIPAA.core.UnInstallMessage",				"Uninstalling dependent products of WmHIPAA also uninstalls WmHIPAA"},

	};
}