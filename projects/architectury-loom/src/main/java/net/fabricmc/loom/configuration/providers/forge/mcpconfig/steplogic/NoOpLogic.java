

package net.fabricmc.loom.configuration.providers.forge.mcpconfig.steplogic;

import java.io.IOException;

/**
 * A no-op step logic that is used for steps automatically executed by Loom earlier.
 */
public final class NoOpLogic implements StepLogic {
	@Override
	public void execute(ExecutionContext context) throws IOException {
	}
}
