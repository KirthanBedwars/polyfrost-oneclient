

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.render.entity.layer.ItemInHandLayer;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.legacy.tint.LegacyDamageTint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemInHandLayer.class)
public abstract class MixinItemInHandLayer_DamageTintItems {
    @ModifyReturnValue(method = "colorsWhenDamaged", at = @At("RETURN"))
    private boolean overflowanimations$tintItems(final boolean original) {
        return original || (OverflowAnimations.isEnabled() && LegacyDamageTint.config().damageTintHeldItems.hasThirdPerson());
    }
}
