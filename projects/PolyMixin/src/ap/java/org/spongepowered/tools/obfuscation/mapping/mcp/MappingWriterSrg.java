
package org.spongepowered.tools.obfuscation.mapping.mcp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.annotation.processing.Filer;
import javax.annotation.processing.Messager;

import org.spongepowered.asm.obfuscation.mapping.common.MappingField;
import org.spongepowered.asm.obfuscation.mapping.common.MappingMethod;
import org.spongepowered.tools.obfuscation.ObfuscationType;
import org.spongepowered.tools.obfuscation.mapping.IMappingConsumer.MappingSet;
import org.spongepowered.tools.obfuscation.mapping.IMappingConsumer.MappingSet.Pair;
import org.spongepowered.tools.obfuscation.mapping.common.MappingWriter;

/**
 * Writer for SRG mappings
 */
public class MappingWriterSrg extends MappingWriter {
    
    public MappingWriterSrg(Messager messager, Filer filer) {
        super(messager, filer);
    }

    @Override
    public void write(final String output, ObfuscationType type, MappingSet<MappingField> fields, MappingSet<MappingMethod> methods) {
        if (output == null) {
            return;
        }

        PrintWriter writer = null;
        
        try {
            writer = this.openFileWriter(output, type);
            this.writeHeader(writer);
            this.writeFieldMappings(writer, fields);
            this.writeMethodMappings(writer, methods);
        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (Exception ex) {
                    // oh well
                }
            }
        }
    }

    protected PrintWriter openFileWriter(String output, ObfuscationType type) throws IOException {
        return this.openFileWriter(output, type + " output SRGs");
    }

    protected void writeHeader(PrintWriter writer) {
        // stub
    }

    protected void writeFieldMappings(PrintWriter writer, MappingSet<MappingField> fields) {
        for (Pair<MappingField> field : fields) {
            writer.println(this.formatFieldMapping(field));
        }
    }

    protected void writeMethodMappings(PrintWriter writer, MappingSet<MappingMethod> methods) {
        for (Pair<MappingMethod> method : methods) {
            writer.println(this.formatMethodMapping(method));
        }
    }
    
    protected String formatFieldMapping(Pair<MappingField> mapping) {
        return String.format("FD: %s/%s %s/%s", mapping.from.getOwner(), mapping.from.getName(), mapping.to.getOwner(), mapping.to.getName());
    }
    
    protected String formatMethodMapping(Pair<MappingMethod> mapping) {
        return String.format("MD: %s %s %s %s", mapping.from.getName(), mapping.from.getDesc(), mapping.to.getName(), mapping.to.getDesc());
    }

}
