
package org.spongepowered.asm.mixin.transformer.ext;

import java.io.File;

/**
 * Interface to allow the actual decompiler to be loaded on-demand
 */
public interface IDecompiler {

    /**
     * Decompile a class file
     * 
     * @param file .class file to decompile
     */
    public abstract void decompile(File file);
    
}
