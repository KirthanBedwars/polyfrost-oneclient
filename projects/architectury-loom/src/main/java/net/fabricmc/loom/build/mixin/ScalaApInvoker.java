

package net.fabricmc.loom.build.mixin;

import java.io.File;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableList;
import org.gradle.api.Project;
import org.gradle.api.tasks.SourceSet;
import org.gradle.api.tasks.scala.ScalaCompile;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.extension.MixinExtension;

public class ScalaApInvoker extends AnnotationProcessorInvoker<ScalaCompile> {
	public ScalaApInvoker(Project project) {
		super(
				project,
				// Scala just uses the java AP configuration afaik. This of course assumes the java AP also gets configured.
				ImmutableList.of(),
				getInvokerTasks(project),
				AnnotationProcessorInvoker.SCALA);
	}

	private static Map<SourceSet, ScalaCompile> getInvokerTasks(Project project) {
		MixinExtension mixin = LoomGradleExtension.get(project).getMixin();
		return mixin.getInvokerTasksStream(AnnotationProcessorInvoker.SCALA)
				.collect(Collectors.toMap(Map.Entry::getKey, entry -> Objects.requireNonNull((ScalaCompile) entry.getValue())));
	}

	@Override
	protected void passArgument(ScalaCompile compileTask, String key, String value) {
		compileTask.getOptions().getCompilerArgs().add("-A" + key + "=" + value);
	}

	@Override
	protected File getRefmapDestinationDir(ScalaCompile task) {
		return task.getDestinationDirectory().get().getAsFile();
	}
}
