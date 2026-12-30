

package org.polyfrost.overflowanimations.mixins.v1.entity.particles;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.particle.ItemPickupParticle;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ItemPickupParticle.class)
public abstract class MixinItemPickupParticle_LegacyPickupPosition {
    @Shadow
    @Final
    private Entity target;

    @ModifyExpressionValue(method = "updatePosition", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getEyeY()D"))
    private double overflowanimations$itemPickupPosition(final double original) {
        // TODO: Check this setting, I think the description of it might of been wrong
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.itemPickupPosition) {
            return this.target.position().y;
        } else {
            return original;
        }
    }
}
