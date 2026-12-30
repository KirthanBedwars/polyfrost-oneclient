
package org.spongepowered.tools.obfuscation;

import java.util.Set;

import org.spongepowered.tools.obfuscation.service.ObfuscationServices;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSet.Builder;

/**
 * Supported options for the annotation processor. Not an enum mainly so that
 * the string tokens can be inlined.
 */
public final class SupportedOptions {
    
    public static final String TOKENS                    = "tokens";
    public static final String OUT_REFMAP_FILE           = "outRefMapFile";
    public static final String DISABLE_TARGET_VALIDATOR  = "disableTargetValidator";
    public static final String DISABLE_TARGET_EXPORT     = "disableTargetExport";
    public static final String DISABLE_OVERWRITE_CHECKER = "disableOverwriteChecker";
    public static final String OVERWRITE_ERROR_LEVEL     = "overwriteErrorLevel";
    public static final String DEFAULT_OBFUSCATION_ENV   = "defaultObfuscationEnv";
    public static final String DEPENDENCY_TARGETS_FILE   = "dependencyTargetsFile";
    public static final String MAPPING_TYPES             = "mappingTypes";
    public static final String PLUGIN_VERSION            = "pluginVersion";
    public static final String QUIET                     = "quiet";
    
    private SupportedOptions() {}

    /**
     * Return all supported options
     */
    public static Set<String> getAllOptions() {
        Builder<String> options = ImmutableSet.<String>builder();
        options.add(
            SupportedOptions.TOKENS,
            SupportedOptions.OUT_REFMAP_FILE,
            SupportedOptions.DISABLE_TARGET_VALIDATOR,
            SupportedOptions.DISABLE_TARGET_EXPORT,
            SupportedOptions.DISABLE_OVERWRITE_CHECKER,
            SupportedOptions.OVERWRITE_ERROR_LEVEL,
            SupportedOptions.DEFAULT_OBFUSCATION_ENV,
            SupportedOptions.DEPENDENCY_TARGETS_FILE,
            SupportedOptions.MAPPING_TYPES,
            SupportedOptions.PLUGIN_VERSION,
            SupportedOptions.QUIET
        );
        options.addAll(
            ObfuscationServices.getInstance().getSupportedOptions()
        );
        return options.build();
    }
}
