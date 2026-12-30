

package net.fabricmc.loom.task;

import javax.inject.Inject;

import net.fabricmc.loom.configuration.ide.RunConfig;
import net.fabricmc.loom.configuration.ide.RunConfigSettings;

public abstract class RunGameTask extends AbstractRunTask {
	@Inject
	public RunGameTask(RunConfigSettings settings) {
		super(proj -> RunConfig.runConfig(proj, settings));

		// Defaults to empty, forwards stdin to mc.
		setStandardInput(System.in);
	}
}
