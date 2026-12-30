

package me.lucko.spark.fabric.smap;

import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class SourceMapProvider {
    private final Map<String, SourceMap> cache = new HashMap<>();

    public @Nullable SourceMap getSourceMap(String className) {
        if (this.cache.containsKey(className)) {
            return this.cache.get(className);
        }

        SourceMap smap = null;
        try {
            String value = SourceDebugCache.getSourceDebugInfo(className);
            if (value != null) {
                value = value.replaceAll("\r\n?", "\n");
                if (value.startsWith("SMAP\n")) {
                    smap = new SourceMap(value);
                }
            }
        } catch (Exception e) {
            // ignore
        }

        this.cache.put(className, smap);
        return smap;
    }

}
