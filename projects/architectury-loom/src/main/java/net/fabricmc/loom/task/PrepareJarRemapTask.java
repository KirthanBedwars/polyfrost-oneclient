

package net.fabricmc.loom.task;

import java.nio.file.Path;

import javax.inject.Inject;

import org.gradle.api.file.RegularFileProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.InputFile;
import org.gradle.api.tasks.TaskAction;
import org.gradle.workers.WorkAction;
import org.gradle.workers.WorkParameters;
import org.gradle.workers.WorkQueue;
import org.gradle.workers.WorkerExecutor;

import net.fabricmc.loom.task.service.TinyRemapperService;
import net.fabricmc.loom.util.service.UnsafeWorkQueueHelper;

/**
 * The prepare remap task runs before all other jar remap tasks, should be used to setup tiny remapper.
 */
public abstract class PrepareJarRemapTask extends AbstractLoomTask {
	private final RemapJarTask remapJarTask;
	@InputFile
	public abstract RegularFileProperty getInputFile();

	@Inject
	public PrepareJarRemapTask(RemapJarTask remapJarTask) {
		this.remapJarTask = remapJarTask;

		getInputFile().set(remapJarTask.getInputFile());
		// TODO can this be up-to-date when the main task is up-to date?
		getOutputs().upToDateWhen((o) -> false);

		getProject().getGradle().allprojects(project -> {
			project.getTasks().withType(PrepareJarRemapTask.class, otherTask -> {
				if (otherTask == this) return;

				// Ensure that all other prepare tasks inputs have completed
				dependsOn(otherTask.getInputs());
				mustRunAfter(otherTask.getInputs());
			});
		});
	}

	@Inject
	protected abstract WorkerExecutor getWorkerExecutor();

	@TaskAction
	public void run() {
		final WorkQueue workQueue = getWorkerExecutor().noIsolation();

		workQueue.submit(ReadInputsAction.class, params -> {
			params.getTinyRemapperBuildServiceUuid().set(UnsafeWorkQueueHelper.create(remapJarTask.getTinyRemapperService()));
			params.getInputFile().set(getInputFile());
		});
	}

	public interface ReadInputsParams extends WorkParameters {
		Property<String> getTinyRemapperBuildServiceUuid();
		RegularFileProperty getInputFile();
	}

	public abstract static class ReadInputsAction implements WorkAction<ReadInputsParams> {
		private final TinyRemapperService tinyRemapperService;

		public ReadInputsAction() {
			this.tinyRemapperService = UnsafeWorkQueueHelper.get(getParameters().getTinyRemapperBuildServiceUuid(), TinyRemapperService.class);
		}

		@Override
		public void execute() {
			final Path inputFile = getParameters().getInputFile().getAsFile().get().toPath();
			prepare(tinyRemapperService, inputFile);
		}
	}

	static void prepare(TinyRemapperService tinyRemapperService, Path inputFile) {
		tinyRemapperService.getTinyRemapperForInputs().readInputsAsync(tinyRemapperService.getOrCreateTag(inputFile), inputFile);
	}
}
