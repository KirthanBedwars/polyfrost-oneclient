

package net.fabricmc.loom.configuration.providers.forge.mcpconfig.steplogic;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;

/**
 * Lists the Minecraft libraries into the output file.
 */
public final class ListLibrariesLogic implements StepLogic {
	@Override
	public void execute(ExecutionContext context) throws IOException {
		context.logger().lifecycle(":downloading minecraft libraries, this may take a while...");

		try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(context.setOutput("libraries.txt")))) {
			for (File lib : context.getMinecraftLibraries()) {
				writer.println("-e=" + lib.getAbsolutePath());
			}
		}
	}
}
