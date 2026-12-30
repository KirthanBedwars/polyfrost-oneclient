

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import net.minecraft.client.renderer.GameRenderer;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.DebugCrosshairSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer_DebugCrosshair {
    @Inject(method = "renderAxisIndicators", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$debugCrosshairStyle(final float tickDelta, final CallbackInfo ci) {
        final DebugCrosshairSetting style = OverflowAnimationsConfig.instance().screen.debugCrosshairStyle;
        if (OverflowAnimations.isEnabled() && style != DebugCrosshairSetting.V1_8 && style != DebugCrosshairSetting.VANILLA) {
            ci.cancel();
        }
    }
}
