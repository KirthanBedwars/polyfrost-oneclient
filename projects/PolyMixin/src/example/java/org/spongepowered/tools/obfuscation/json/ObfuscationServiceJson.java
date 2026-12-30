
package org.spongepowered.tools.obfuscation.json;

import java.util.Collection;
import java.util.Set;

import org.spongepowered.tools.obfuscation.interfaces.IMixinAnnotationProcessor;
import org.spongepowered.tools.obfuscation.mcp.ObfuscationServiceMCP;
import org.spongepowered.tools.obfuscation.service.IObfuscationService;
import org.spongepowered.tools.obfuscation.service.ObfuscationTypeDescriptor;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/**
 * An example obfuscation service which writes mappings to JSON files. For the
 * purposes of the example, we actually use an SRG mapping source and a JSON
 * mapping writer. However in practice a custom mapping provider would be
 * employed as well.
 */
public class ObfuscationServiceJson implements IObfuscationService {
    
    public static final String KEY = "json";
    public static final String OUTPUT_JSON_FILE = "outputJson";
    
    @Override
    public Set<String> getSupportedOptions() {
        return ImmutableSet.<String>of(
            ObfuscationServiceMCP.REOBF_SRG_FILE, // Use SRG file for mapping source
            ObfuscationServiceJson.OUTPUT_JSON_FILE
        );
    }

    @Override
    public Collection<ObfuscationTypeDescriptor> getObfuscationTypes(IMixinAnnotationProcessor ap) {
        return ImmutableList.<ObfuscationTypeDescriptor>of(
            new ObfuscationTypeDescriptor(
                ObfuscationServiceJson.KEY,
                ObfuscationServiceMCP.REOBF_SRG_FILE,
                ObfuscationServiceJson.OUTPUT_JSON_FILE,
                ObfuscationEnvironmentJson.class
            )
        );
    }

}
