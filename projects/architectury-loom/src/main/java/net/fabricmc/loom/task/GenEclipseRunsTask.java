

package net.fabricmc.loom.task;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;
import org.gradle.api.tasks.TaskAction;
import org.gradle.plugins.ide.eclipse.model.EclipseModel;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.configuration.ide.RunConfig;
import net.fabricmc.loom.configuration.ide.RunConfigSettings;

public class GenEclipseRunsTask extends AbstractLoomTask {
	@TaskAction
	public void genRuns() throws IOException {
		EclipseModel eclipseModel = getProject().getExtensions().getByType(EclipseModel.class);
		LoomGradleExtension extension = getExtension();
		File dataRunConfigs = new File(getProject().getRootDir(), eclipseModel.getProject().getName() + "_data.launch");

		for (RunConfigSettings settings : extension.getRunConfigs()) {
			if (!settings.isIdeConfigGenerated()) {
				continue;
			}

			String name = settings.getName();

			File configs = new File(getProject().getProjectDir(), eclipseModel.getProject().getName() + "_" + name + ".launch");
			RunConfig configInst = RunConfig.runConfig(getProject(), settings);
			String config = configInst.fromDummy("eclipse_run_config_template.xml", false, getProject());

			if (!configs.exists()) {
				FileUtils.writeStringToFile(configs, config, StandardCharsets.UTF_8);
			}

			settings.makeRunDir();
		}
	}
}
