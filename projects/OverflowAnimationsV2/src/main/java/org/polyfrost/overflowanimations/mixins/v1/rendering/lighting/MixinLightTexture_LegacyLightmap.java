

package org.polyfrost.overflowanimations.mixins.v1.rendering.lighting;

//? if <26.1 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapExtractor;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapRenderer;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapState;
*///?}

//? if <26.1 {
/*@Mixin(LightTexture.class)
public abstract class MixinLightTexture_LegacyLightmap {
    @Shadow
    @Final
    private GpuTextureView textureView;
*///?}

//? if <26.1 {
/*@Shadow
@Final
private Minecraft minecraft;
*///?}

//? if <26.1 {
/*@Shadow
private float blockLightRedFlicker;
*///?}

//? if <26.1 {
/*@Unique
private final LegacyLightmapExtractor overflowanimations$extractor = new LegacyLightmapExtractor();
*///?}

//? if <26.1 {
/*@Unique
private final LegacyLightmapRenderer overflowanimations$renderer = new LegacyLightmapRenderer();
*///?}

//? if <26.1 {
/*@ModifyExpressionValue(method = "tick", at = @At(value = "CONSTANT", args = "floatValue=0.1"))
private float overflowanimations$legacyLightmap$changeFlickerDifference(final float original) {
    if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyLightmap) {
        return 1.0F;
    } else {
        return original;
    }
}
*///?}

//? if <26.1 {
/*@Inject(method = "tick", at = @At("TAIL"))
private void overflowanimations$legacyLightmap$tick(final CallbackInfo ci) {
    this.overflowanimations$extractor.tick(this.blockLightRedFlicker);
}
*///?}

//? if <26.1 {
/*@Inject(method = "updateLightTexture", at = @At("HEAD"), cancellable = true)
private void overflowanimations$legacyLightmap(final float tickDelta, final CallbackInfo ci) {
    if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyLightmap) {
        final LegacyLightmapState state = new LegacyLightmapState();
        this.overflowanimations$extractor.extract(this.minecraft, state, tickDelta);
        this.overflowanimations$renderer.render(state, this.textureView);
        ci.cancel();
    }
}
*///?}

//? if <26.1 {
/*@Inject(method = "close", at = @At("TAIL"))
private void overflowanimations$legacyLightmap$close(final CallbackInfo ci) {
    this.overflowanimations$renderer.close();
}
}
*///?}
