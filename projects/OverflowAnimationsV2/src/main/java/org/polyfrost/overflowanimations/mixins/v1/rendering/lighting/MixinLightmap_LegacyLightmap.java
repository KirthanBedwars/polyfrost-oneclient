

package org.polyfrost.overflowanimations.mixins.v1.rendering.lighting;

//? if >=26.1 {
//?}
//? if >=26.1 <26.3 {
/*import com.mojang.blaze3d.textures.GpuTextureView;
*///?} elif >=26.3 {
import com.mojang.renderpearl.api.textures.GpuTextureView;
//?}
//? if >=26.1 {
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapRenderer;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapState;
//?}

//? if >=26.1 {
@Mixin(Lightmap.class)
public abstract class MixinLightmap_LegacyLightmap {
    @Shadow
    @Final
    private GpuTextureView textureView;
//?}

    //? if >=26.1 {
    @Unique
    private final LegacyLightmapRenderer overflowanimations$renderer = new LegacyLightmapRenderer();
    //?}

    //? if >=26.1 {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$legacyLightmap(final LightmapRenderState renderState, final CallbackInfo ci) {
        final LegacyLightmapState state = renderState.overflowanimations$getState();
        // null until the first extraction with the option turned on
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyLightmap && state != null) {
            this.overflowanimations$renderer.render(state, this.textureView);
            ci.cancel();
        }
    }
    //?}

    //? if >=26.1 {
    @Inject(method = "close", at = @At("TAIL"))
    private void overflowanimations$legacyLightmap$close(final CallbackInfo ci) {
        this.overflowanimations$renderer.close();
    }
}
    //?}
