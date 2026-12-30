

package net.fabricmc.loom.task.launch;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import dev.architectury.loom.util.ForgeLoggerConfig;
import org.gradle.api.tasks.TaskAction;

import net.fabricmc.loom.task.AbstractLoomTask;

public abstract class GenerateLog4jConfigTask extends AbstractLoomTask {
	@TaskAction
	public void run() {
		Path outputFile = getExtension().getFiles().getDefaultLog4jConfigFile().toPath();

		if (getExtension().isForge() && getExtension().getForge().getUseForgeLoggerConfig().get()) {
			ForgeLoggerConfig.copyToPath(getProject(), outputFile);
			return;
		}

		try (InputStream is = GenerateLog4jConfigTask.class.getClassLoader().getResourceAsStream("log4j2.fabric.xml")) {
			Files.deleteIfExists(outputFile);
			Files.copy(is, outputFile);
		} catch (IOException e) {
			throw new RuntimeException("Failed to generate log4j config", e);
		}
	}
}
