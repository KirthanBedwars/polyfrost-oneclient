

package net.fabricmc.loom.configuration.providers.forge.mcpconfig.steplogic;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.stream.Stream;

import net.fabricmc.loom.configuration.providers.forge.ConfigValue;
import net.fabricmc.loom.util.FileSystemUtil;

public final class InjectLogic implements StepLogic {
	@Override
	public void execute(ExecutionContext context) throws IOException {
		Path injectedFiles = Path.of(context.resolve(new ConfigValue.Variable("inject")));
		Path input = Path.of(context.resolve(new ConfigValue.Variable("input")));
		Path output = context.setOutput("output.jar");
		Files.copy(input, output, StandardCopyOption.REPLACE_EXISTING);

		try (FileSystemUtil.Delegate targetFs = FileSystemUtil.getJarFileSystem(output, false)) {
			FileSystem fs = targetFs.get();

			try (Stream<Path> paths = Files.walk(injectedFiles)) {
				Iterator<Path> iter = paths.filter(Files::isRegularFile).iterator();

				while (iter.hasNext()) {
					Path from = iter.next();
					Path relative = injectedFiles.relativize(from);
					Path to = fs.getPath(relative.toString().replace(relative.getFileSystem().getSeparator(), "/"));

					if (to.getParent() != null) {
						Files.createDirectories(to.getParent());
					}

					Files.copy(from, to, StandardCopyOption.REPLACE_EXISTING);
				}
			}
		}
	}
}
