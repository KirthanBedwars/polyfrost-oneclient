

package net.fabricmc.loom.configuration.ide.idea;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import org.gradle.StartParameter;
import org.gradle.TaskExecutionRequest;
import org.gradle.api.Project;
import org.gradle.internal.DefaultTaskExecutionRequest;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.configuration.ide.RunConfigSettings;
import net.fabricmc.loom.task.LoomTasks;
import net.fabricmc.loom.util.gradle.GradleUtils;

public abstract class IdeaConfiguration implements Runnable {
	@Inject
	protected abstract Project getProject();

	public void run() {
		getProject().getTasks().register("ideaSyncTask", IdeaSyncTask.class, task -> {
			if (LoomGradleExtension.get(getProject()).getRunConfigs().stream().anyMatch(RunConfigSettings::isIdeConfigGenerated)) {
				task.dependsOn(LoomTasks.getIDELaunchConfigureTaskName(getProject()));
			} else {
				task.setEnabled(false);
			}
		});

		hookDownloadSources();

		if (!IdeaUtils.isIdeaSync()) {
			return;
		}

		final StartParameter startParameter = getProject().getGradle().getStartParameter();
		final List<TaskExecutionRequest> taskRequests = new ArrayList<>(startParameter.getTaskRequests());

		taskRequests.add(new DefaultTaskExecutionRequest(List.of("ideaSyncTask")));
		startParameter.setTaskRequests(taskRequests);
	}

	private void hookDownloadSources() {
		LoomGradleExtension extension = LoomGradleExtension.get(getProject());

		if (!extension.isRootProject()) {
			return;
		}

		if (!DownloadSourcesHook.hasInitScript(getProject())) {
			return;
		}

		getProject().getTasks().configureEach(task -> {
			if (task.getName().startsWith(DownloadSourcesHook.INIT_SCRIPT_NAME)) {
				getProject().allprojects(subProject -> {
					if (!GradleUtils.isLoomProject(subProject)) {
						return;
					}

					new DownloadSourcesHook(subProject, task).tryHook();
				});
			}
		});
	}
}
