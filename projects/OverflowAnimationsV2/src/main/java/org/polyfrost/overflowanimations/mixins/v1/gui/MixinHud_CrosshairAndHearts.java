

package org.polyfrost.overflowanimations.mixins.v1.gui;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
//? if 26.3 {
/*import com.mojang.renderpearl.api.pipeline.RenderPipeline;
*///?} elif <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline;
*///?}
import net.minecraft.client.CameraType;
//? if <26.2 {
/*import net.minecraft.client.gui.Gui;
*///?}
//? if <26.1 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?} else {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?}
//? if >=26.4
import net.minecraft.client.gui.GuiPipeline;
//? if >=26.2 {
import net.minecraft.client.gui.Hud;
//?}
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

//? if <26.2 {
/*@Mixin(Gui.class)
*///?} else {
@Mixin(Hud.class)
//?}
public abstract class MixinHud_CrosshairAndHearts {
    //? if <26.1 {
    /*@WrapOperation(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
    *///?} else {
    @WrapOperation(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
    //?}
    private boolean overflowanimations$crosshairInThirdPerson(final CameraType instance, final Operation<Boolean> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.thirdPersonCrosshair.isLegacy()) {
            return true;
        } else {
            return original.call(instance);
        }
    }

    //? if <26.1 {
    /*@WrapWithCondition(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    private boolean overflowanimations$fixHighAttackSpeedIndicator(final GuiGraphics instance, final RenderPipeline renderPipeline, final Identifier location, final int x, final int y, final int width, final int height, @Local(ordinal = 0) final float attackStrengthScale) {
    *///?} else {
    //? if 26.3 {
    /*@WrapWithCondition(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    *///?} elif <26.3 {
    /*@WrapWithCondition(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    *///?} else {
    @WrapWithCondition(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 2))
    //?}
    //~ if >=26.4 'RenderPipeline renderPipeline' -> 'GuiPipeline renderPipeline'
    private boolean overflowanimations$fixHighAttackSpeedIndicator(final GuiGraphicsExtractor instance, final GuiPipeline renderPipeline, final Identifier location, final int x, final int y, final int width, final int height, @Local(name = "attackStrengthScale") final float attackStrengthScale) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().fixes.fixHighAttackSpeedIndicator) {
            return (int) (attackStrengthScale * 17.0F) != 0;
        } else {
            return true;
        }
    }

    //? if <26.1 {
    /*@WrapWithCondition(method = "renderHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;renderHeart(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Gui$HeartType;IIZZZ)V"))
    private boolean overflowanimations$heartFlash(final Gui instance, final GuiGraphics graphics, final Gui.HeartType type, final int xo, final int yo, final boolean isHardcore, final boolean blinks, final boolean half) {
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().screen.healthBarFlashing.isOld() || !blinks || type == Gui.HeartType.CONTAINER;
    *///?} elif 26.1 {
    /*@WrapWithCondition(method = "extractHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;extractHeart(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Gui$HeartType;IIZZZ)V"))
    private boolean overflowanimations$heartFlash(final Gui instance, final GuiGraphicsExtractor graphics, final Gui.HeartType type, final int xo, final int yo, final boolean isHardcore, final boolean blinks, final boolean half) {
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().screen.healthBarFlashing.isOld() || !blinks || type == Gui.HeartType.CONTAINER;
    *///?} else {
    @WrapWithCondition(method = "extractHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;extractHeart(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Hud$HeartType;IIZZZ)V"))
    private boolean overflowanimations$heartFlash(final Hud instance, final GuiGraphicsExtractor graphics, final Hud.HeartType type, final int xo, final int yo, final boolean isHardcore, final boolean blinks, final boolean half) {
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().screen.healthBarFlashing.isOld() || !blinks || type == Hud.HeartType.CONTAINER;
    //?}
    }
}
