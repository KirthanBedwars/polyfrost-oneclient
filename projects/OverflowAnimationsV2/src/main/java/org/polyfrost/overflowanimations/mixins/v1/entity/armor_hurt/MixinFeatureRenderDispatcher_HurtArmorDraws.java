

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

//? if 26.1 {
/*import com.moulberry.mixinconstraints.annotations.IfModAbsent;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.HurtArmorMeshes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@IfModAbsent("ichor")
@Mixin(FeatureRenderDispatcher.class)
public abstract class MixinFeatureRenderDispatcher_HurtArmorDraws {
    @Shadow
    @Final
    private MultiBufferSource.BufferSource bufferSource;

    // The last armor or trim is still waiting in the shared buffer
    @Inject(method = "renderSolidFeatures", at = @At("TAIL"))
    private void overflowanimations$drawHurtOverlays(final CallbackInfo ci) {
        this.bufferSource.endLastBatch();
        HurtArmorMeshes.drawOverlays();
    }
}
*///?}
