

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

//? if >=26.2 {
import com.moulberry.mixinconstraints.annotations.IfModAbsent;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsRenderTypes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@IfModAbsent("ichor")
@Mixin(targets = "net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer$Group")
public abstract class MixinRenderTypeFeatureRenderer_Group_HurtArmorDraws {
    @Shadow
    @Final
    private StagedVertexBuffer stagedBuffer;

    // TAIL is only reached for a new draw, not when an existing one is reused
    @Inject(method = "getOrAddDraw", at = @At("TAIL"))
    private void overflowanimations$addHurtArmor(final RenderType renderType, final CallbackInfoReturnable<StagedVertexBuffer.Draw> cir) {
        if (OverflowAnimationsRenderTypes.isHurtArmor(renderType)) {
            this.stagedBuffer.overflowanimations$addHurtArmor(cir.getReturnValue());
        }
    }
}
//?}
