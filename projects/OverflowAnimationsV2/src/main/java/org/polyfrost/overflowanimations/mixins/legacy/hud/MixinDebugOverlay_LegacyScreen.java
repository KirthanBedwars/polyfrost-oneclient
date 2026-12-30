

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.gui.Font;
import net.minecraft.client.render.Window;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.hud.LegacyDebugScreen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugScreenOverlay.class)
public abstract class MixinDebugOverlay_LegacyScreen {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    @Final
    private Font textRenderer;

    @Inject(method = "drawGameInfo", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$legacyGameInfo(final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.legacyDebugScreen) {
            LegacyDebugScreen.drawGameInfo(this.minecraft, this.textRenderer);
            ci.cancel();
        }
    }

    @Inject(method = "drawSystemInfo", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$legacySystemInfo(final Window window, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.legacyDebugScreen) {
            LegacyDebugScreen.drawSystemInfo(this.textRenderer, window);
            ci.cancel();
        }
    }

    @WrapWithCondition(method = {"drawGameInfo", "drawSystemInfo"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/DebugScreenOverlay;fill(IIIII)V"))
    private boolean overflowanimations$disableDebugHudBackground(final int x1, final int y1, final int x2, final int y2, final int color) {
        return !(OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.disableDebugHudBackground);
    }

    @WrapOperation(method = {"drawGameInfo", "drawSystemInfo"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;draw(Ljava/lang/String;III)I"))
    private int overflowanimations$debugHudTextShadow(final Font instance, final String text, final int x, final int y, final int color, final Operation<Integer> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.debugHudTextShadow) {
            return instance.draw(text, x, y, color, true);
        } else {
            return original.call(instance, text, x, y, color);
        }
    }
}
