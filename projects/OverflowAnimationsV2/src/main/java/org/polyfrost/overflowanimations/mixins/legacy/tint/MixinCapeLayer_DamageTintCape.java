

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.render.entity.layer.CapeLayer;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.legacy.tint.LegacyDamageTint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CapeLayer.class)
public abstract class MixinCapeLayer_DamageTintCape {
    @ModifyReturnValue(method = "colorsWhenDamaged", at = @At("RETURN"))
    private boolean overflowanimations$tintCape(final boolean original) {
        return original || (OverflowAnimations.isEnabled() && LegacyDamageTint.config().damageTintCape);
    }
}
