

package me.lucko.spark.common.platform;

import com.google.gson.JsonElement;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Function to export dynamic metadata to be displayed within the spark viewer.
 */
@FunctionalInterface
public interface MetadataProvider {

    /**
     * Produces a map of the metadata.
     *
     * @return the metadata
     */
    Map<String, JsonElement> get();

    default Map<String, String> export() {
        Map<String, String> map = new LinkedHashMap<>();
        get().forEach((key, value) -> map.put(key, value.toString()));
        return map;
    }

}
