package org.kirya343;

import java.nio.file.Path;

import io.github.kirya343.terminal.runtime.TerminalConfig;
import io.github.kirya343.terminal.runtime.TerminalRuntime;

public class KaiApplication {

	public static void main(String[] args) {

		TerminalConfig config = TerminalConfig.defaultConfig().logFile(Path.of("logs/application.log"));

		TerminalRuntime.builder(
				KaiSpringApplication.class, 
				args,
				new SpringAdapter()
			)
			.applicationName("kai music")
			.config(config)
			.launch();
	}
}