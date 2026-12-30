
package org.spongepowered.tools.obfuscation.fg3;

import java.util.Collection;
import java.util.Set;

import org.spongepowered.tools.obfuscation.SupportedOptions;
import org.spongepowered.tools.obfuscation.interfaces.IMixinAnnotationProcessor;
import org.spongepowered.tools.obfuscation.service.IObfuscationService;
import org.spongepowered.tools.obfuscation.service.ObfuscationTypeDescriptor;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.ImmutableSet;

/**
 * Obfuscation service for ForgeGradle 3.+
 */
public class ObfuscationServiceFG3 implements IObfuscationService {
    
    public static final String SEARGE                 = "searge";

    public static final String REOBF_TSRG_FILE        = "reobfTsrgFile";
    public static final String REOBF_EXTRA_TSRG_FILES = "reobfTsrgFiles";
    public static final String OUT_TSRG_SRG_FILE      = "outTsrgFile";
    public static final String TSRG_OUTPUT_BEHAVIOUR  = "mergeBehaviour";
    
    @Override
    public Set<String> getSupportedOptions() {
        return ImmutableSet.<String>of(
            ObfuscationServiceFG3.REOBF_TSRG_FILE,        
            ObfuscationServiceFG3.REOBF_EXTRA_TSRG_FILES,
            ObfuscationServiceFG3.OUT_TSRG_SRG_FILE,        
            ObfuscationServiceFG3.TSRG_OUTPUT_BEHAVIOUR
        );
    }

    @Override
    public Collection<ObfuscationTypeDescriptor> getObfuscationTypes(IMixinAnnotationProcessor ap) {
        Builder<ObfuscationTypeDescriptor> list = ImmutableList.<ObfuscationTypeDescriptor>builder();
        if (ap.getOptions(SupportedOptions.MAPPING_TYPES).contains("tsrg")) {
            list.add(
              new ObfuscationTypeDescriptor(
                  ObfuscationServiceFG3.SEARGE,
                  ObfuscationServiceFG3.REOBF_TSRG_FILE,
                  ObfuscationServiceFG3.REOBF_EXTRA_TSRG_FILES,
                  ObfuscationServiceFG3.OUT_TSRG_SRG_FILE,
                  ObfuscationEnvironmentFG3.class
              )
            );
        }
        return list.build();
    }
    
}
