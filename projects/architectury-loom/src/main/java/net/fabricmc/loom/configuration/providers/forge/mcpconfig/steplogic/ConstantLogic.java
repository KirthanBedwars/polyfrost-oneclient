

package net.fabricmc.loom.configuration.providers.forge.mcpconfig.steplogic;

import java.io.IOException;
import java.nio.file.Path;
import java.util.function.Supplier;

/**
 * A no-op step logic that is used for steps automatically executed by Loom earlier.
 * This one returns a file.
 */
public final class ConstantLogic implements StepLogic {
	private final Supplier<Path> path;

	public ConstantLogic(Supplier<Path> path) {
		this.path = path;
	}

	@Override
	public void execute(ExecutionContext context) throws IOException {
		context.setOutput(path.get());
	}
}
