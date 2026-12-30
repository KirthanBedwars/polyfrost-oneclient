
package org.spongepowered.asm.mixin.extensibility;

/**
 * Interface for remap chain participants
 */
public interface IRemapper {

    /**
     * Map method name to the new name. Subclasses can override.
     * 
     * @param owner owner of the method.
     * @param name name of the method.
     * @param desc descriptor of the method.
     * @return new name of the method
     */
    public abstract String mapMethodName(String owner, String name, String desc);

    /**
     * Map field name to the new name. Subclasses can override.
     * 
     * @param owner owner of the field.
     * @param name name of the field
     * @param desc descriptor of the field
     * @return new name of the field.
     */
    public abstract String mapFieldName(String owner, String name, String desc);

    /**
     * Map type name to the new name. Subclasses can override.
     * 
     * @param typeName Class name to convert 
     * @return new name for the class
     */
    public abstract String map(String typeName);

    /**
     * Convert a mapped type name back to the original obfuscated name
     * 
     * @param typeName Class name to convert
     * @return old name for the class
     */
    public abstract String unmap(String typeName);
    
    /**
     * Convert a descriptor to remapped form
     * 
     * @param desc descriptor to convert
     * @return new descriptor
     */
    public abstract String mapDesc(String desc);

    /**
     * Convert a descriptor back to the original obfuscated form
     * 
     * @param desc descriptor to convert
     * @return old descriptor
     */
    public abstract String unmapDesc(String desc);
    
}
