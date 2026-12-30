

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.particle.EntityPickupParticle;
import net.minecraft.world.entity.Entity;
import org.objectweb.asm.Opcodes;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityPickupParticle.class)
public abstract class MixinEntityPickupParticle_PickupPosition {
    @Shadow
    private Entity collector;

    // the local player is compared by identity, Entity.equals compares network IDs
    @SuppressWarnings("ReferenceEquality")
    @ModifyExpressionValue(method = "render", at = @At(value = "FIELD", target = "Lnet/minecraft/client/entity/particle/EntityPickupParticle;offsetY:F", opcode = Opcodes.GETFIELD))
    private float overflowanimations$pickupTarget(final float offsetY) {
        if (!OverflowAnimations.isEnabled()) {
            return offsetY;
        }
        final ItemsConfigCategory items = OverflowAnimationsConfig.instance().items;
        final float target = items.itemPickupPosition ? (this.collector == Minecraft.getInstance().player ? 1.12F : -0.5F) : offsetY;
        return target + items.itemPickupOffset;
    }
}
