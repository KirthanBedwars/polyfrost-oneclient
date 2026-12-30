
package org.spongepowered.asm.mixin.transformer;

import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.ISyntheticClassInfo;

import com.google.common.base.Preconditions;

/**
 * Information bundle about a synthetic class provided by Mixin
 */
public abstract class SyntheticClassInfo implements ISyntheticClassInfo {
    
    /**
     * Mixin which provides this class
     */
    protected final IMixinInfo mixin;
    
    /**
     * Class name (internal name)
     */
    protected final String name;
    
    protected SyntheticClassInfo(IMixinInfo mixin, String name) {
        Preconditions.checkNotNull(mixin, "parent");
        Preconditions.checkNotNull(name, "name");
        
        this.mixin = mixin;
        this.name = name.replace('.', '/');;
    }

    @Override
    public final IMixinInfo getMixin() {
        return this.mixin;
    }

    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getClassName() {
        return this.name.replace('/', '.');
    }

}
