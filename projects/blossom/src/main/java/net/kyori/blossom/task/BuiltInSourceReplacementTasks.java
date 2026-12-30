
package net.kyori.blossom.task;

import net.kyori.blossom.Blossom;
import org.gradle.api.file.SourceDirectorySet;
import org.gradle.api.internal.plugins.DslObject;
import org.gradle.api.tasks.*;

/**
 * Interface for registering the built in source replacement tasks.
 */
public interface BuiltInSourceReplacementTasks {
  /**
   * Setup the default Java source replacement task.
   *
   * @param blossom       blossom instance
   * @param mainSourceSet source set
   */
  static void setupJava(final Blossom blossom, final SourceSet mainSourceSet) {
    blossom.setupSourceReplacementTask("blossomSourceReplacementJava", mainSourceSet.getJava(), "sources/java/", mainSourceSet.getCompileJavaTaskName());
  }

  /**
   * Setup the default Scala source replacement task.
   *
   * @param blossom       blossom instance
   * @param mainSourceSet source set
   */
  static void setupScala(final Blossom blossom, final SourceSet mainSourceSet) {
    final ScalaSourceDirectorySet set = new DslObject(mainSourceSet).getExtensions().getByType(ScalaSourceDirectorySet.class);
    blossom.setupSourceReplacementTask("blossomSourceReplacementScala", set, "sources/scala/", mainSourceSet.getCompileTaskName("scala"));
  }

  /**
   * Setup the default Groovy source replacement task.
   *
   * @param blossom       blossom instance
   * @param mainSourceSet source set
   */
  static void setupGroovy(final Blossom blossom, final SourceSet mainSourceSet) {
    final GroovySourceDirectorySet set = new DslObject(mainSourceSet).getExtensions().getByType(GroovySourceDirectorySet.class);
    blossom.setupSourceReplacementTask("blossomSourceReplacementGroovy", set, "sources/groovy/", mainSourceSet.getCompileTaskName("groovy"));
  }

  /**
   * Setup the default Kotlin source replacement task.
   *
   * @param blossom       blossom instance
   * @param mainSourceSet source set
   */
  static void setupKotlin(final Blossom blossom, final SourceSet mainSourceSet) {
    final SourceDirectorySet set = ((SourceDirectorySet) new DslObject(mainSourceSet).getExtensions().findByName("kotlin"));
    blossom.setupSourceReplacementTask("blossomSourceReplacementKotlin", set, "sources/kotlin/", mainSourceSet.getCompileTaskName("kotlin"));
  }
}
