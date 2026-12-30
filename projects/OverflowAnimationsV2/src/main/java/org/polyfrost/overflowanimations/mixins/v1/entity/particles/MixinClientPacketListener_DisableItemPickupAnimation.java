

package org.polyfrost.overflowanimations.mixins.v1.entity.particles;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ClientPacketListener.class)
public abstract class MixinClientPacketListener_DisableItemPickupAnimation {
    @WrapWithCondition(method = "handleTakeItemEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleEngine;add(Lnet/minecraft/client/particle/Particle;)V"))
    private boolean overflowanimations$disableItemPickupAnimation(final ParticleEngine instance, final Particle particle) {
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.disableItemPickupAnimation;
    }
}
