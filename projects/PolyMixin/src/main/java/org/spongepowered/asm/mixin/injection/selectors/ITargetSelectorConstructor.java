
package org.spongepowered.asm.mixin.injection.selectors;

/**
 * A target selector which can identify constructor types
 */
public interface ITargetSelectorConstructor extends ITargetSelectorByName {

    /**
     * Returns the <em>constructor type</em> represented by this selector
     */
    public abstract String toCtorType();
    
    /**
     * Returns the <em>constructor descriptor</em> represented by this
     * selector, returns null if no descriptor is present.
     */
    public abstract String toCtorDesc();

}
