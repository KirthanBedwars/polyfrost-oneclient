

package org.polyfrost.overflowanimations.mixins.v1.rendering.fog;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.fog.FogRenderer;
//? if >=26.3 {
import org.joml.Vector3fc;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.rendering.LegacyFogDarkness;

@Mixin(FogRenderer.class)
public abstract class MixinFogRenderer_Darkness {
    @WrapOperation(method = "computeFogColor", at = {
            //? if <26.3 {
            /*@At(value = "INVOKE", target = "Lnet/minecraft/util/ARGB;redFloat(I)F"),
            @At(value = "INVOKE", target = "Lnet/minecraft/util/ARGB;greenFloat(I)F"),
            @At(value = "INVOKE", target = "Lnet/minecraft/util/ARGB;blueFloat(I)F")
            *///?} else {
            @At(value = "INVOKE", target = "Lorg/joml/Vector3fc;x()F"),
            @At(value = "INVOKE", target = "Lorg/joml/Vector3fc;y()F"),
            @At(value = "INVOKE", target = "Lorg/joml/Vector3fc;z()F"),
            //?}
    })
    //? if <26.1 {
    /*private float overflowanimations$applyFogDarkness(final int color, final Operation<Float> original, final Camera camera, final float tickDelta) {
    *///?} elif >=26.1 <26.3 {
    /*private float overflowanimations$applyFogDarkness(final int color, final Operation<Float> original, final Camera camera, final float tickDelta) {
    *///?} else {
    private float overflowanimations$applyFogDarkness(final Vector3fc color, final Operation<Float> original, final Camera camera, final float tickDelta) {
    //?}
        float component = original.call(color);
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyFogDarkness) {
            component *= LegacyFogDarkness.getDarkness(tickDelta);
        }

        return component;
    }
}
