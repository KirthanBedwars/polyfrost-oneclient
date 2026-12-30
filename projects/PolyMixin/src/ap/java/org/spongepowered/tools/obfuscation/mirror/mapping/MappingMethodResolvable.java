
package org.spongepowered.tools.obfuscation.mirror.mapping;

import org.spongepowered.asm.obfuscation.mapping.common.MappingMethod;
import org.spongepowered.tools.obfuscation.mirror.TypeHandle;
import org.spongepowered.tools.obfuscation.mirror.TypeUtils;

/**
 * A mapping method obtained from a {@link TypeHandle}. The context for this
 * mapping allows references in superclasses to be resolved when necessary since
 * the hierarchy information is available.
 */
public final class MappingMethodResolvable extends MappingMethod {
    
    private final TypeHandle ownerHandle;

    public MappingMethodResolvable(TypeHandle owner, String name, String desc) {
        super(owner.getName(), name, desc);
        this.ownerHandle = owner;
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.obfuscation.mapping.common.MappingMethod
     *      #getSuper()
     */
    @Override
    public MappingMethod getSuper() {
        if (this.ownerHandle == null) {
            return super.getSuper();
        }
        
        String name = this.getSimpleName();
        String desc = this.getDesc();
        String signature = TypeUtils.getJavaSignature(desc);
        
        TypeHandle superClass = this.ownerHandle.getSuperclass();
        if (superClass != null) {
            // Check whether superclass contains the method and return it
            if (superClass.findMethod(name, signature) != null) {
                return superClass.getMappingMethod(name, desc);
            }
        }
        
        // Check whether any interfaces contain the method and return it
        for (TypeHandle iface : this.ownerHandle.getInterfaces()) {
            if (iface.findMethod(name, signature) != null) {
                return iface.getMappingMethod(name, desc);
            }
        }
        
        // Otherwise if superclass is defined, try to look further up the hierarchy
        if (superClass != null) {
            return superClass.getMappingMethod(name, desc).getSuper();
        }
        
        return super.getSuper();
    }
    
    /**
     * Specialised version of <tt>move</tt> which allows this resolvable method
     * to be reparented to a new type handle
     * 
     * @param newOwner new owner
     * @return remapped method
     */
    public MappingMethod move(TypeHandle newOwner) {
        return new MappingMethodResolvable(newOwner, this.getSimpleName(), this.getDesc());
    }

    @Override
    public MappingMethod remap(String newName) {
        return new MappingMethodResolvable(this.ownerHandle, newName, this.getDesc());
    }
    
    @Override
    public MappingMethod transform(String newDesc) {
        return new MappingMethodResolvable(this.ownerHandle, this.getSimpleName(), newDesc);
    }

    @Override
    public MappingMethod copy() {
        return new MappingMethodResolvable(this.ownerHandle, this.getSimpleName(), this.getDesc());
    }

}
