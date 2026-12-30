

package org.polyfrost.overflowanimations.mixins.legacy.model;

import net.minecraft.client.player.RemotePlayer;
import org.polyfrost.overflowanimations.legacy.model.HeadYawLerp;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RemotePlayer.class)
public abstract class MixinRemoteClientPlayerEntity_SmoothHeadYaw {
    @Inject(method = "aiStep", at = @At("HEAD"))
    private void overflowanimations$onRemoteMobTick(final CallbackInfo ci) {
        ((HeadYawLerp) this).overflowanimations$tickHeadLerp();
    }
}
