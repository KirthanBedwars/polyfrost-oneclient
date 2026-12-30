
package org.spongepowered.tools.obfuscation.mapping;

import org.spongepowered.asm.obfuscation.mapping.common.MappingField;
import org.spongepowered.asm.obfuscation.mapping.common.MappingMethod;
import org.spongepowered.tools.obfuscation.ObfuscationType;
import org.spongepowered.tools.obfuscation.mapping.IMappingConsumer.MappingSet;

/**
 * Mapping writer
 */
public interface IMappingWriter {

    /**
     * Instruct this writer to write the supplied collection of field and method
     * mappings to the output resource
     * 
     * @param output path to output resource
     * @param type obfuscation type to write
     * @param fields field mappings
     * @param methods method mappings
     */
    public abstract void write(String output, ObfuscationType type, MappingSet<MappingField> fields, MappingSet<MappingMethod> methods);

}
