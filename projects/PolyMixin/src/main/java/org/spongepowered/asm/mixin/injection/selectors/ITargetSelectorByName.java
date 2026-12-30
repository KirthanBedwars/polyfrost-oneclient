
package org.spongepowered.asm.mixin.injection.selectors;

/**
 * A target selector which selects elements directly by name.
 */
public interface ITargetSelectorByName extends ITargetSelector {

    /**
     * Get the member owner, can be null
     */
    public abstract String getOwner();
    
    /**
     * Get the member name, can be null
     */
    public abstract String getName();
    
    /**
     * Get the member descriptor, can be null
     */
    public abstract String getDesc();

    /**
     * Get a representation of this selector as a complete descriptor
     */
    public abstract String toDescriptor();

    /**
     * Test whether this selector matches the supplied values. Null values are
     * ignored.

     * @param owner Owner to compare with, null to skip
     * @param name Name to compare with, null to skip
     * @param desc Signature to compare with, null to skip
     * @return true if all non-null values in this reference match non-null
     *      arguments supplied to this method
     */
    public abstract MatchResult matches(String owner, String name, String desc);

}
