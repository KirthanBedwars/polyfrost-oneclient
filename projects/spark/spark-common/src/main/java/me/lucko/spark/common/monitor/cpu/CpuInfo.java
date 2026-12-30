

package me.lucko.spark.common.monitor.cpu;

import me.lucko.spark.common.monitor.LinuxProc;
import me.lucko.spark.common.monitor.MacosSysctl;
import me.lucko.spark.common.monitor.WindowsWmi;

import java.util.regex.Pattern;

/**
 * Small utility to query the CPU model on Linux and Windows systems.
 */
public enum CpuInfo {
    ;

    private static final Pattern SPACE_COLON_SPACE_PATTERN = Pattern.compile("\\s+:\\s");

    /**
     * Queries the CPU model.
     *
     * @return the cpu model
     */
    public static String queryCpuModel() {
        for (String line : LinuxProc.CPUINFO.read()) {
            String[] splitLine = SPACE_COLON_SPACE_PATTERN.split(line);
            if (splitLine[0].equals("model name") || splitLine[0].equals("Processor")) {
                return splitLine[1];
            }
        }

        for (String line : WindowsWmi.PROCESSOR_NAME.read()) {
            return line;
        }

        for (String line : MacosSysctl.SYSCTL.read()) {
            if (line.startsWith("machdep.cpu.brand_string:")) {
                return line.substring("machdep.cpu.brand_string:".length()).trim();
            }
        }

        return "";
    }

}
