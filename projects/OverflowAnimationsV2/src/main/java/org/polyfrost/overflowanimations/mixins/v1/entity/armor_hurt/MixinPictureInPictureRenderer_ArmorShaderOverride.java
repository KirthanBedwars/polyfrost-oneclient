

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.ArmorShaderOverride;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PictureInPictureRenderer.class)
public abstract class MixinPictureInPictureRenderer_ArmorShaderOverride {
    @Inject(method = "prepare", at = @At("HEAD"))
    private void overflowanimations$startGuiEntities(final CallbackInfo ci) {
        ArmorShaderOverride.isDrawingGui = true;
    }

    @Inject(method = "prepare", at = @At("RETURN"))
    private void overflowanimations$endGuiEntities(final CallbackInfo ci) {
        ArmorShaderOverride.isDrawingGui = false;
    }
}
