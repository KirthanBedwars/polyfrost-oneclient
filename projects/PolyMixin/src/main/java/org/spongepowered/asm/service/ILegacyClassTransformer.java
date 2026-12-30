
package org.spongepowered.asm.service;

/**
 * Adapter interface for legacy class transformers. Legacy class transformers
 * operate on raw byte arrays.
 */
public interface ILegacyClassTransformer extends ITransformer {

    /**
     * Transform a class in byte array form.
     * 
     * @param name Class original name
     * @param transformedName Class name after being processed by the class name
     *      transformer
     * @param basicClass class byte array
     * @return transformed bytes
     */
    public abstract byte[] transformClassBytes(String name, String transformedName, byte[] basicClass);

}
