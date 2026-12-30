

package org.polyfrost.overflowanimations.mixins.v1.gui.screen_tweaks.panorama;

//? if >=26.1 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.CubeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.rendering.panorama.LegacyPanoramaRenderer;
//?}

//? if >=26.1 {
@Mixin(GuiRenderer.class)
public abstract class MixinGuiRenderer_LegacyPanoramaRendering {
    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CubeMap;render(FF)V", ordinal = 0))
    private void overflowanimations$panoramaRendering(final CubeMap instance, final float rotXInDegrees, final float rotYInDegrees, final Operation<Void> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.panoramaRendering) {
            LegacyPanoramaRenderer.INSTANCE.render();
        } else {
            original.call(instance, rotXInDegrees, rotYInDegrees);
        }
    }
}
//?}
