
package org.spongepowered.tools.obfuscation.mapping.mcp;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

import javax.annotation.processing.Filer;
import javax.annotation.processing.Messager;

import org.spongepowered.asm.mixin.throwables.MixinException;
import org.spongepowered.asm.obfuscation.mapping.common.MappingField;
import org.spongepowered.asm.obfuscation.mapping.common.MappingMethod;
import org.spongepowered.asm.obfuscation.mapping.mcp.MappingFieldSrg;
import org.spongepowered.tools.obfuscation.mapping.common.MappingProvider;

import com.google.common.base.Strings;
import com.google.common.collect.BiMap;
import com.google.common.io.Files;
import com.google.common.io.LineProcessor;

/**
 * Ported from <strong>Srg2Source</strong> (
 * <a href=\"https://github.com/MinecraftForge/Srg2Source\">
 * github.com/MinecraftForge/Srg2Source</a>).
 */
public class MappingProviderSrg extends MappingProvider {

    public MappingProviderSrg(Messager messager, Filer filer) {
        super(messager, filer);
    }

    @Override
    public void read(final File input) throws IOException {
        // Locally scoped to avoid synthetic accessor
        final BiMap<String, String> packageMap = this.packageMap;
        final BiMap<String, String> classMap = this.classMap;
        final BiMap<MappingField, MappingField> fieldMap = this.fieldMap;
        final BiMap<MappingMethod, MappingMethod> methodMap = this.methodMap;

        Files.readLines(input, Charset.defaultCharset(), new LineProcessor<String>() {
            @Override
            public String getResult() {
                return null;
            }
            
            @Override
            public boolean processLine(String line) throws IOException {
                if (Strings.isNullOrEmpty(line) || line.startsWith("#")) {
                    return true;
                }
    
                String type = line.substring(0, 2);
                String[] args = line.substring(4).split(" ");
    
                if (type.equals("PK")) {
                    packageMap.forcePut(args[0], args[1]);
                } else if (type.equals("CL")) {
                    classMap.forcePut(args[0], args[1]);
                } else if (type.equals("FD")) {
                    fieldMap.forcePut(new MappingFieldSrg(args[0]).copy(), new MappingFieldSrg(args[1]).copy());
                } else if (type.equals("MD")) {
                    methodMap.forcePut(new MappingMethod(args[0], args[1]), new MappingMethod(args[2], args[3]));
                } else {
                    throw new MixinException("Invalid SRG file: " + input);
                }
                
                return true;
            }
        });
    }
    
    @Override
    public MappingField getFieldMapping(MappingField field) {
        // SRG fields do not have descriptors so strip the field descriptor before looking up
        if (field.getDesc() != null) {
            field = new MappingFieldSrg(field);
        }
        return this.fieldMap.get(field);
    }
}
