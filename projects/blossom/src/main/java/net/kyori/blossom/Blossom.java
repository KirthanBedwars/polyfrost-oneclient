
package net.kyori.blossom;

import java.io.File;
import java.lang.reflect.Field;
import net.kyori.blossom.task.BuiltInSourceReplacementTasks;
import net.kyori.blossom.task.SourceReplacementTask;
import net.kyori.mammoth.ProjectPlugin;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.gradle.api.Project;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.SourceDirectorySet;
import org.gradle.api.plugins.ExtensionContainer;
import org.gradle.api.plugins.JavaPluginExtension;
import org.gradle.api.plugins.PluginContainer;
import org.gradle.api.tasks.SourceSet;
import org.gradle.api.tasks.TaskContainer;
import org.gradle.api.tasks.TaskProvider;
import org.gradle.api.tasks.compile.AbstractCompile;

/**
 * The blossom plugin.
 */
public final class Blossom implements ProjectPlugin {
  /**
   * The name of the blossom extension.
   */
  public static final String EXTENSION_NAME = "blossom";
  /**
   * The current project.
   */
  private @MonotonicNonNull Project project;

  @Override
  public void apply(
    final @NonNull Project project,
    final @NonNull PluginContainer plugins,
    final @NonNull ExtensionContainer extensions,
    final @NonNull TaskContainer tasks
  ) {
    this.project = project;

    plugins.apply("java");

    final BlossomExtension extension = extensions.create(EXTENSION_NAME, BlossomExtension.class, this);
    project.afterEvaluate(p -> {
      this.setupSourceReplacementTasks();
      // Configure tasks with extension data
      tasks.withType(SourceReplacementTask.class, task -> {
        task.setTokenReplacementsGlobal(extension.getTokenReplacementsGlobal());
        task.setTokenReplacementsGlobalLocations(extension.getTokenReplacementsGlobalLocations());
        task.setTokenReplacementsByFile(extension.getTokenReplacementsByFile());
      });
    });
  }

  private void setupSourceReplacementTasks() {
    final JavaPluginExtension javaPluginExtension = this.project.getExtensions().getByType(JavaPluginExtension.class);
    final SourceSet mainSourceSet = javaPluginExtension.getSourceSets().getByName(SourceSet.MAIN_SOURCE_SET_NAME);

    BuiltInSourceReplacementTasks.setupJava(this, mainSourceSet);

    if(this.project.getPlugins().hasPlugin("scala")) {
      BuiltInSourceReplacementTasks.setupScala(this, mainSourceSet);
    }

    if(this.project.getPlugins().hasPlugin("groovy")) {
      BuiltInSourceReplacementTasks.setupGroovy(this, mainSourceSet);
    }

    if(this.project.getPlugins().hasPlugin("kotlin")) {
      BuiltInSourceReplacementTasks.setupKotlin(this, mainSourceSet);
    }
  }

  /**
   * Sets up a source replacement task.
   *
   * @param name            name for the task
   * @param inputSource     input sources
   * @param outputPath      output path
   * @param compileTaskName name of compile task
   */
  public void setupSourceReplacementTask(final String name, final SourceDirectorySet inputSource, final String outputPath, final String compileTaskName) {
    final File outputDirectory = new File(this.project.getBuildDir(), outputPath);

    final TaskProvider<SourceReplacementTask> sourceReplacementTask = this.project.getTasks().register(name, SourceReplacementTask.class, task -> {
      task.setInput(inputSource);
      task.setOutput(outputDirectory);
    });

    this.project.getTasks().named(compileTaskName, task -> {
      task.dependsOn(sourceReplacementTask);
      if(task instanceof AbstractCompile) {
        ((AbstractCompile) task).setSource(outputDirectory);
      } else {
        // Else assume Kotlin 1.7+
        try {
          final Class<?> abstractKotlinCompileTool = Class.forName("org.jetbrains.kotlin.gradle.tasks.AbstractKotlinCompileTool");
          final Field sourceFilesField = abstractKotlinCompileTool.getDeclaredField("sourceFiles");
          sourceFilesField.setAccessible(true);
          final ConfigurableFileCollection sourceFiles = (ConfigurableFileCollection) sourceFilesField.get(task);
          sourceFiles.setFrom(outputDirectory);
        } catch(final ReflectiveOperationException ex) {
          throw new RuntimeException(ex);
        }
      }
    });
  }

  Project getProject() {
    return this.project;
  }
}
