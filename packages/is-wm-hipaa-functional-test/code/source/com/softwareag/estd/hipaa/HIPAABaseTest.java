package com.softwareag.estd.hipaa;

import com.softwareag.estd.hipaa.validation.validators.HIPAA.utils.CodeSourceHandler;

import junit.framework.TestCase;

public class HIPAABaseTest extends TestCase {
	
	static {
		initCodeSources();
	}

	public static void initCodeSources() {
		CodeSourceHandler handler =  CodeSourceHandler.getInstance();
		handler.importCodeSource("135", null, null, ".\\code_source\\135.txt");
		handler.importCodeSource("131", null, null, ".\\code_source\\131.txt");
		handler.importCodeSource("235", null, null, ".\\code_source\\235.txt");
		handler.importCodeSource("236", null, null, ".\\code_source\\236.txt");
		handler.importCodeSource("843", null, null, ".\\code_source\\843.txt");
		handler.importCodeSource("537", null, null, ".\\code_source\\537.txt");
		handler.importCodeSource("540", null, null, ".\\code_source\\540.txt");
		handler.importCodeSource("130", null, null, ".\\code_source\\130.txt");
	}
}
