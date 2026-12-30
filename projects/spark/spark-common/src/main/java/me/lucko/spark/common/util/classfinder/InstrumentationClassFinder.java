

package me.lucko.spark.common.util.classfinder;

import me.lucko.spark.common.SparkPlugin;
import me.lucko.spark.common.util.JavaVersion;
import net.bytebuddy.agent.ByteBuddyAgent;
import org.jspecify.annotations.Nullable;

import java.lang.instrument.Instrumentation;
import java.lang.management.ManagementFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 * Uses {@link Instrumentation} to find a class reference for given class names.
 *
 * <p>This is necessary as we don't always have access to the classloader for a given class.</p>
 */
public class InstrumentationClassFinder implements ClassFinder {

    private static boolean warned = false;

    /**
     * This is the JVM flag the warning tells you to use.  
     *
     * <p>If this is set, Java will never give an admonition, so we shouldn't give a counter-admonition.
     */
    private static final boolean NO_WARNING_NEEDED = ManagementFactory.getRuntimeMXBean().getInputArguments().contains("-XX:+EnableDynamicAgentLoading");

    private static Instrumentation loadInstrumentation(SparkPlugin plugin) {
        Instrumentation instrumentation = null;
        try {
            instrumentation = ByteBuddyAgent.install();
            if (!NO_WARNING_NEEDED && !warned && JavaVersion.getJavaVersion() >= 21) {
                warned = true;
                plugin.log(Level.INFO, "If you see a warning above that says \"WARNING: A Java agent has been loaded dynamically\", it can be safely ignored.");
                plugin.log(Level.INFO, "See here for more information: https://spark.lucko.me/docs/misc/Java-agent-warning");
            }
        } catch (Exception e) {
            // ignored
        }
        return instrumentation;
    }

    private final Map<String, Class<?>> classes = new HashMap<>();

    public InstrumentationClassFinder(SparkPlugin plugin) {
        this(loadInstrumentation(plugin));
    }

    public InstrumentationClassFinder(Instrumentation instrumentation) {
        if (instrumentation == null) {
            return;
        }

        // obtain and cache loaded classes
        for (Class<?> loadedClass : instrumentation.getAllLoadedClasses()) {
            this.classes.put(loadedClass.getName(), loadedClass);
        }
    }

    @Override
    public @Nullable Class<?> findClass(String className) {
        return this.classes.get(className);
    }

}
