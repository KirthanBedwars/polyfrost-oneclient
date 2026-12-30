
package org.spongepowered.asm.launch.platform;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Options passed in to Mixin via the command line
 */
public final class CommandLineOptions {
    
    private List<String> configs = new ArrayList<String>();
    
    private CommandLineOptions() {
    }
    
    public List<String> getConfigs() {
        return Collections.<String>unmodifiableList(this.configs);
    }

    /**
     * Read and parse command-line arguments
     * 
     * @param args command-line arguments
     */
    private void parseArgs(List<String> args) {
        boolean captureNext = false;
        for (String arg : args) {
            if (captureNext) {
                this.configs.add(arg);
            }
            captureNext = "--mixin".equals(arg) || "--mixin.config".equals(arg);
        }
    }
    
    /**
     * Create a CommandLineOptions with default args (read from system property)
     * 
     * @return CommandLineOptions instance
     */
    public static CommandLineOptions defaultArgs() {
        return CommandLineOptions.ofArgs(null);
    }
    
    /**
     * Create a CommandLineOptions using the supplied unparsed argument list.
     * Uses args from system property if 
     * 
     * @param args Argument list to parse, can be null
     * @return CommandLineOptions instance
     */
    public static CommandLineOptions ofArgs(List<String> args) {
        CommandLineOptions options = new CommandLineOptions();
        if (args == null) {
            String argv = System.getProperty("sun.java.command");
            if (argv != null) {
                args = Arrays.asList(argv.split(" "));
            }            
        }
        if (args != null) {
            options.parseArgs(args);
        }
        return options;
    }

    /**
     * Create a CommandLineOptions using the supplied list of pre-parsed configs
     * 
     * @param configs List of configs
     * @return CommandLineOptions instance
     */
    public static CommandLineOptions of(List<String> configs) {
        CommandLineOptions options = new CommandLineOptions();
        options.configs.addAll(configs);
        return options;
    }

}
