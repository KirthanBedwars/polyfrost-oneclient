
package org.spongepowered.tools.obfuscation.json;

import javax.annotation.processing.Filer;
import javax.annotation.processing.Messager;

import org.spongepowered.tools.obfuscation.ObfuscationEnvironment;
import org.spongepowered.tools.obfuscation.ObfuscationType;
import org.spongepowered.tools.obfuscation.mapping.IMappingProvider;
import org.spongepowered.tools.obfuscation.mapping.IMappingWriter;
import org.spongepowered.tools.obfuscation.mapping.mcp.MappingProviderSrg;

/**
 * Obfuscation environment for the example JSON mapping type
 */
public class ObfuscationEnvironmentJson extends ObfuscationEnvironment {

    public ObfuscationEnvironmentJson(ObfuscationType type) {
        super(type);
    }

    @Override
    protected IMappingProvider getMappingProvider(Messager messager, Filer filer) {
        // Use SRG for mapping source for this example
        return new MappingProviderSrg(messager, filer);
    }

    @Override
    protected IMappingWriter getMappingWriter(Messager messager, Filer filer) {
        return new MappingWriterJson(messager, filer);
    }
}
