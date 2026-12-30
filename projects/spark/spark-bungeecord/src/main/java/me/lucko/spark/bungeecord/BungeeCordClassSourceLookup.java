

package me.lucko.spark.bungeecord;

import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import net.md_5.bungee.api.plugin.PluginDescription;

import java.lang.reflect.Field;

public class BungeeCordClassSourceLookup extends ClassSourceLookup.ByClassLoader {
    private static final Class<?> PLUGIN_CLASS_LOADER;
    private static final Field DESC_FIELD;

    static {
        try {
            PLUGIN_CLASS_LOADER = Class.forName("net.md_5.bungee.api.plugin.PluginClassloader");
            DESC_FIELD = PLUGIN_CLASS_LOADER.getDeclaredField("desc");
            DESC_FIELD.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    @Override
    public String identify(ClassLoader loader) throws ReflectiveOperationException {
        if (PLUGIN_CLASS_LOADER.isInstance(loader)) {
            PluginDescription desc = (PluginDescription) DESC_FIELD.get(loader);
            return desc.getName();
        }
        return null;
    }
}

