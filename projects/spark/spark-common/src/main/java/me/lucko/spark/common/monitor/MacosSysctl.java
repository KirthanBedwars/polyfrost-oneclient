

package me.lucko.spark.common.monitor;

import org.jspecify.annotations.NonNull;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Utility for reading from sysctl on macOS systems.
 */
public enum MacosSysctl {

    SYSCTL("sysctl", "-a"),;

    private static final boolean SUPPORTED = System.getProperty("os.name").toLowerCase(Locale.ROOT).replace(" ", "").equals("macosx");

    private final String[] cmdArgs;

    MacosSysctl(String... cmdArgs) {
        this.cmdArgs = cmdArgs;
    }

    public @NonNull List<String> read() {
        if (SUPPORTED) {
            ProcessBuilder process = new ProcessBuilder(this.cmdArgs).redirectErrorStream(true);
            try (BufferedReader buf = new BufferedReader(new InputStreamReader(process.start().getInputStream()))) {
                List<String> lines = new ArrayList<>();

                String line;
                while ((line = buf.readLine()) != null) {
                    lines.add(line);
                }

                return lines;
            } catch (Exception e) {
                // ignore
            }
        }

        return Collections.emptyList();
    }
}

