

package me.lucko.spark.velocity;

import com.velocitypowered.api.plugin.PluginContainer;
import com.velocitypowered.api.plugin.PluginManager;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class VelocityClassSourceLookup extends ClassSourceLookup.ByClassLoader {
    private static final Class<?> PLUGIN_CLASS_LOADER;

    static {
        try {
            PLUGIN_CLASS_LOADER = Class.forName("com.velocitypowered.proxy.plugin.PluginClassLoader");
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private final Map<ClassLoader, String> pluginClassLoaders;

    public VelocityClassSourceLookup(PluginManager pluginManager) {
        this.pluginClassLoaders = new HashMap<>();
        for (PluginContainer plugin : pluginManager.getPlugins()) {
            String id = plugin.getDescription().getId();
            Object instance = plugin.getInstance().orElse(null);
            if (instance != null) {
                this.pluginClassLoaders.put(instance.getClass().getClassLoader(), id);
            }
        }
    }

    @Override
    public @Nullable String identify(ClassLoader loader) {
        if (PLUGIN_CLASS_LOADER.isInstance(loader)) {
            return this.pluginClassLoaders.get(loader);
        }
        return null;
    }
}
