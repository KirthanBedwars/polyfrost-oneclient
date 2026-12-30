

package me.lucko.spark.sponge;

import com.google.common.collect.ImmutableMap;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import org.spongepowered.api.Game;
import org.spongepowered.plugin.PluginCandidate;
import org.spongepowered.plugin.PluginContainer;
import org.spongepowered.plugin.builtin.StandardPluginContainer;

import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class SpongeClassSourceLookup extends ClassSourceLookup.ByCodeSource {
    private final Path modsDirectory;
    private final Map<Path, String> pathToPluginMap;

    public SpongeClassSourceLookup(Game game) {
        this.modsDirectory = game.gameDirectory().resolve("mods").toAbsolutePath().normalize();
        this.pathToPluginMap = constructPathToPluginIdMap(game.pluginManager().plugins());
    }

    @Override
    public String identify(Path path) {
        String id = this.pathToPluginMap.get(path);
        if (id != null) {
            return id;
        }

        if (!path.startsWith(this.modsDirectory)) {
            return null;
        }

        return formatFileName(this.modsDirectory.relativize(path).toString());
    }

    // pretty nasty, but if it fails it doesn't really matter
    private static Map<Path, String> constructPathToPluginIdMap(Collection<PluginContainer> plugins) {
        Map<Path, String> map = new HashMap<>();

        try {
            Field candidateField = StandardPluginContainer.class.getDeclaredField("candidate");
            candidateField.setAccessible(true);

            for (PluginContainer plugin : plugins) {
                if (plugin instanceof StandardPluginContainer) {
                    PluginCandidate candidate = (PluginCandidate) candidateField.get(plugin);
                    Path path = candidate.resource().path().toAbsolutePath().normalize();
                    map.putIfAbsent(path, plugin.metadata().id());
                }
            }
        } catch (Exception e) {
            // ignore
        }

        return ImmutableMap.copyOf(map);
    }

}
