
package org.spongepowered.tools.obfuscation.mirror;

import org.spongepowered.asm.obfuscation.mapping.IMapping;

/**
 * Abstract base class for element handles
 * 
 * @param <T> mapping type
 */
public abstract class MemberHandle<T extends IMapping<T>> {
    
    private final String owner;
    
    private final String name;
    
    private final String desc;

    protected MemberHandle(String owner, String name, String desc) {
        this.owner = owner;
        this.name = name;
        this.desc = desc;
    }
    
    public final String getOwner() {
        return this.owner;
    }
    
    public final String getName() {
        return this.name;
    }
    
    public final String getDesc() {
        return this.desc;
    }

    /**
     * Get the visibility level for this member
     */
    public abstract Visibility getVisibility();

    /**
     * Return this handle as a mapping
     * 
     * @param includeOwner include the owner in the generated mapping, false to
     *      only include name and desc
     * @return this handle as a mapping of appropriate type
     */
    public abstract T asMapping(boolean includeOwner);
}
