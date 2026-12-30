

package me.lucko.spark.common.monitor;

import org.jspecify.annotations.NonNull;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Utility for reading from wmi (Windows Management Instrumentation) service via Powershell on Windows systems.
 */
public enum WindowsWmi {

    /**
     * Get the processor name.
     */
    PROCESSOR_NAME("(Get-CimInstance Win32_Processor).Name"),

    /**
     * Get the operating system caption.
     */
    OPERATING_SYSTEM_CAPTION("(Get-CimInstance Win32_OperatingSystem).Caption"),

    /**
     * Get the operating system version.
     */
    OPERATING_SYSTEM_VERSION("(Get-CimInstance Win32_OperatingSystem).Version");

    private static final boolean SUPPORTED = System.getProperty("os.name").startsWith("Windows");

    private final String command;

    WindowsWmi(String command) {
        this.command = command;
    }

    public @NonNull List<String> read() {
        if (SUPPORTED) {
            ProcessBuilder process = new ProcessBuilder(
                    "powershell.exe",
                    "-NoProfile",
                    "-NonInteractive",
                    "-Command",
                    this.command
            ).redirectErrorStream(true);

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

