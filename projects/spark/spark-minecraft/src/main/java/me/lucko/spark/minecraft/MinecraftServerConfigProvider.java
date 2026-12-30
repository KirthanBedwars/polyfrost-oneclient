

package me.lucko.spark.minecraft;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import me.lucko.spark.common.platform.serverconfig.ConfigParser;
import me.lucko.spark.common.platform.serverconfig.PropertiesConfigParser;
import me.lucko.spark.common.platform.serverconfig.ServerConfigProvider;

import java.util.Collection;
import java.util.Map;

public class MinecraftServerConfigProvider extends ServerConfigProvider {

    /** A map of provided files and their type */
    private static final Map<String, ConfigParser> FILES;
    /** A collection of paths to be excluded from the files */
    private static final Collection<String> HIDDEN_PATHS;

    public MinecraftServerConfigProvider() {
        super(FILES, HIDDEN_PATHS);
    }

    static {
        ImmutableSet.Builder<String> hiddenPaths = ImmutableSet.<String>builder()
                .addAll(BASE_HIDDEN_PATHS)
                .addAll(getSystemPropertyList("spark.serverconfigs.hiddenpaths"));

        FILES = ImmutableMap.of("server.properties", PropertiesConfigParser.INSTANCE);
        HIDDEN_PATHS = hiddenPaths.build();
    }

}
