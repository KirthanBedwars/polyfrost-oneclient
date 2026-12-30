

package org.polyfrost.overflowanimations.mixins.v1.gui.debug;

//? if >=26.4 {
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.debug.DebugGroupContents;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(DebugGroupContents.class)
public abstract class MixinDebugGroupContents_ShadowAndBackground {
    // the remaining fills are the group's accent stripes
    @WrapWithCondition(method = "extract", at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V", ordinal = 0),
            @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V", ordinal = 1)
    })
    private boolean overflowanimations$removeDebugBackground(final GuiGraphicsExtractor instance, final int x0, final int y0, final int x1, final int y1, final int col) {
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().screen.disableDebugHudBackground;
    }

    @ModifyArg(method = "extract", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"), index = 5)
    private boolean overflowanimations$addDebugShadow$string(final boolean dropShadow) {
        return overflowanimations$addDebugShadow(dropShadow);
    }

    @ModifyArg(method = "extract", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V"), index = 5)
    private boolean overflowanimations$addDebugShadow$component(final boolean dropShadow) {
        return overflowanimations$addDebugShadow(dropShadow);
    }

    @Unique
    private static boolean overflowanimations$addDebugShadow(final boolean dropShadow) {
        return dropShadow || (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.debugHudTextShadow);
    }
}
//?}
