

package org.polyfrost.overflowanimations.mixins.legacy.compat;

import com.llamalad7.mixinextras.sugar.Local;
import dev.rdh.argentum.impl.render.blockentity.BlockEntityBaker;
import net.minecraft.client.render.model.block.BakedModel;
import org.joml.Matrix4f;
import org.polyfrost.overflowanimations.legacy.entity.LegacyItemRendering;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(value = BlockEntityBaker.class, remap = false)
public abstract class MixinBlockEntityBaker_Argentum {
    @Shadow
    @Final
    private Matrix4f partTransform;

    @Inject(method = "bakeFrame", at = @At(value = "INVOKE", target = "Lorg/joml/Matrix4f;mul(Lorg/joml/Matrix4fc;)Lorg/joml/Matrix4f;"))
    private void overflowanimations$flatItemOffset(final CallbackInfo ci, @Local(ordinal = 0) final BakedModel item) {
        if (LegacyItemRendering.isFlatModel(item)) {
            this.partTransform.translate(0.0F, 0.0F, -0.015625F);
        }
    }
}
