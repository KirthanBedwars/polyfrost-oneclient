

package me.lucko.spark.common.platform.serverconfig;

import com.google.gson.JsonElement;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public interface ConfigParser {

    JsonElement load(String file, ExcludedConfigFilter filter) throws IOException;

    default Map<String, Object> parse(Path file) throws IOException {
        if (!Files.exists(file)) {
            return null;
        }

        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            return this.parse(reader);
        }
    }

     Map<String, Object> parse(BufferedReader reader) throws IOException;

}
