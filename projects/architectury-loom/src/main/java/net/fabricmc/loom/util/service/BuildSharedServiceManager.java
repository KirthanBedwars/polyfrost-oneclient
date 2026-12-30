

package net.fabricmc.loom.util.service;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.provider.Provider;
import org.gradle.api.services.BuildService;
import org.gradle.api.services.BuildServiceParameters;
import org.gradle.build.event.BuildEventsListenerRegistry;
import org.gradle.tooling.events.OperationCompletionListener;
import org.gradle.tooling.events.task.TaskOperationDescriptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.loom.LoomGradleExtension;

public abstract class BuildSharedServiceManager implements BuildService<BuildServiceParameters.None> {
	private static final Logger LOGGER = LoggerFactory.getLogger(BuildSharedServiceManager.class);
	private static final String NAME = "loom:sharedServiceManager";

	private SharedServiceManager sharedServiceManager = new BuildSharedServiceManagerImpl();
	private final AtomicInteger refCount = new AtomicInteger(0);

	public static Provider<BuildSharedServiceManager> createForTask(Task task, BuildEventsListenerRegistry buildEventsListenerRegistry) {
		Project project = task.getProject();
		String name = NAME;

		if (!LoomGradleExtension.get(project).multiProjectOptimisation()) {
			name += "-" + project.getPath();
		}

		Provider<BuildSharedServiceManager> provider = project.getGradle().getSharedServices().registerIfAbsent(name, BuildSharedServiceManager.class, spec -> {
		});
		task.usesService(provider);

		final BuildSharedServiceManager serviceManager = provider.get();
		buildEventsListenerRegistry.onTaskCompletion(registerTaskCompletion(task, serviceManager::onFinish));
		int count = serviceManager.refCount.incrementAndGet();
		LOGGER.debug("Creating shared service manager provider for task: {} count: {}", task.getName(), count);

		return provider;
	}

	public BuildSharedServiceManager() {
		LOGGER.debug("New BuildSharedServiceManager instance");
	}

	public SharedServiceManager get() {
		LOGGER.debug("Shared build service get");
		return Objects.requireNonNull(sharedServiceManager);
	}

	private void onFinish() {
		int count = refCount.decrementAndGet();

		LOGGER.debug("Build service finish. count: {}", count);

		if (count == 0) {
			sharedServiceManager.onFinish();
			sharedServiceManager = null;
		} else if (count < 0) {
			throw new IllegalStateException();
		}
	}

	private static Provider<OperationCompletionListener> registerTaskCompletion(Task task, Runnable runnable) {
		return task.getProject().provider(() -> event -> {
			if (event.getDescriptor() instanceof TaskOperationDescriptor taskDescriptor) {
				if (taskDescriptor.getTaskPath().equals(task.getPath())) {
					runnable.run();
				}
			}
		});
	}

	private static final class BuildSharedServiceManagerImpl extends SharedServiceManager {
	}
}
