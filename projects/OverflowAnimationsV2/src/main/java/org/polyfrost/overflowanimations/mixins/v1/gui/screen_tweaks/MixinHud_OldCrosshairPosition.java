

package org.polyfrost.overflowanimations.mixins.v1.gui.screen_tweaks;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
//? if <26.2 {
/*import net.minecraft.client.gui.Gui;
*///?}
//? if <26.1 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?} else {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?}
//? if >=26.2 {
import net.minecraft.client.gui.Hud;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

//? if <26.2 {
/*@Mixin(Gui.class)
*///?} else {
@Mixin(Hud.class)
//?}
public abstract class MixinHud_OldCrosshairPosition {
    //? if <26.1 {
    /*@Definition(id = "graphics", local = @Local(type = GuiGraphics.class, argsOnly = true))
    @Definition(id = "guiWidth", method = "Lnet/minecraft/client/gui/GuiGraphics;guiWidth()I")
    @Expression("(graphics.guiWidth() - 15) / 2")
    @ModifyExpressionValue(method = "renderCrosshair", at = @At("MIXINEXTRAS:EXPRESSION"))
    *///?} else {
    @Definition(id = "graphics", local = @Local(type = GuiGraphicsExtractor.class, argsOnly = true))
    @Definition(id = "guiWidth", method = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;guiWidth()I")
    @Expression("(graphics.guiWidth() - 15) / 2")
    @ModifyExpressionValue(method = "extractCrosshair", at = @At("MIXINEXTRAS:EXPRESSION"))
    //?}
    private int overflowanimations$oldCrosshairPosition(final int original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldCrosshairPosition) {
            return original + 1;
        } else {
            return original;
        }
    }
}
