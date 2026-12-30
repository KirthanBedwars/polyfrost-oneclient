

package org.polyfrost.overflowanimations.mixins.v1.gui.debug;

// 26.4 moved the debug text into DebugGroupContents, see MixinDebugGroupContents_ShadowAndBackground
//? if <26.4 {
/*import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
//? if <26.1 {
/^import net.minecraft.client.gui.GuiGraphics;
^///?} else {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?}
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(DebugScreenOverlay.class)
public abstract class MixinDebugScreenOverlay_ShadowAndBackground {
    //? if <26.1 {
    /^@WrapWithCondition(method = "renderLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V"))
    private boolean overflowanimations$removeDebugBackground(final GuiGraphics instance, final int x0, final int y0, final int x1, final int y1, final int col) {
    ^///?} else {
    @WrapWithCondition(method = "extractLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"))
    private boolean overflowanimations$removeDebugBackground(final GuiGraphicsExtractor instance, final int x0, final int y0, final int x1, final int y1, final int col) {
    //?}
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().screen.disableDebugHudBackground;
    }

    //? if <26.1 {
    /^@ModifyArg(method = "renderLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"), index = 5)
    ^///?} else {
    @ModifyArg(method = "extractLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"), index = 5)
    //?}
    private boolean overflowanimations$addDebugShadow(final boolean dropShadow) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.debugHudTextShadow) {
            return true;
        } else {
            return dropShadow;
        }
    }
}
*///?}
