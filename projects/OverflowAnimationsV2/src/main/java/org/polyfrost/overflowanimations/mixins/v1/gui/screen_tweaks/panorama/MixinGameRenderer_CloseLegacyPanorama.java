

package org.polyfrost.overflowanimations.mixins.v1.gui.screen_tweaks.panorama;

import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.handler.rendering.panorama.LegacyPanoramaRenderer;

// not hooked into GuiRenderer#close, since other mods (e.g. OneConfig) create and close their own GuiRenderers
@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer_CloseLegacyPanorama {
    @Inject(method = "close", at = @At("TAIL"))
    private void overflowanimations$closePanorama(final CallbackInfo ci) {
        LegacyPanoramaRenderer.INSTANCE.close();
    }
}
