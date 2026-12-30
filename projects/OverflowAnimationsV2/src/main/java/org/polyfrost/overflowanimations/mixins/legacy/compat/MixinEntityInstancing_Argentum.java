

package org.polyfrost.overflowanimations.mixins.legacy.compat;

import dev.rdh.argentum.impl.render.entity.instancing.EntityInstancing;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.legacy.tint.LegacyDamageTint;
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(value = EntityInstancing.class, remap = false)
public abstract class MixinEntityInstancing_Argentum {
    // Argentum renders hurt entities normally once it sees an overlay pass, which lets the 1.7 flat tint draw over them
    @Inject(method = "overlayPassDetected", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$flatTintPass(final CallbackInfoReturnable<Boolean> cir) {
        if (OverflowAnimations.isEnabled() && LegacyDamageTint.config().damageTintStyle == DamageTintSetting.V1_7) {
            cir.setReturnValue(true);
        }
    }
}
