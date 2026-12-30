

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPacketListener.class)
public abstract class MixinClientPlayNetworkHandler_ItemEntities {
    @ModifyExpressionValue(method = "handleAddExperienceOrb", at = @At(value = "CONSTANT", args = "doubleValue=32.0"))
    private double overflowanimations$xpOrbPosition(final double original) {
        return OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.xpOrbPosition ? 1.0 : original;
    }

    @WrapWithCondition(method = "handleEntityPickup", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleEngine;add(Lnet/minecraft/client/particle/Particle;)V"))
    private boolean overflowanimations$disableItemPickupAnimation(final ParticleEngine instance, final Particle particle) {
        return !(OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.disableItemPickupAnimation);
    }
}
