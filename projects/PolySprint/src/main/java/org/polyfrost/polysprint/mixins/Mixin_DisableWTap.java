

package org.polyfrost.polysprint.mixins;

import net.minecraft.client.player.LocalPlayer;
import org.polyfrost.polysprint.client.PolySprintConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class Mixin_DisableWTap {
    @Shadow
    protected int sprintTriggerTime;

    //~ if = 1.8.9 'tick' -> 'aiStep'
    @Inject(method = "tick", at = @At("HEAD"))
    private void polysprint$disableDoubleTap(CallbackInfo ci) {
        if (PolySprintConfig.isEnabled() && PolySprintConfig.getDisableWTapSprint()) {
            this.sprintTriggerTime = 0;
        }
    }
}
