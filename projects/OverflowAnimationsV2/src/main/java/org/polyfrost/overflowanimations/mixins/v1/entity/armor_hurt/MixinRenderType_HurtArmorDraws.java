

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

//? if <26.2 {
/*import com.moulberry.mixinconstraints.annotations.IfModAbsent;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsRenderTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
*///?}
//? if <26.1 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderPass;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsPipelines;
*///?} elif 26.1 {
/*import com.mojang.blaze3d.vertex.MeshData;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.HurtArmorMeshes;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

//? if <26.2 {
/*// Has to run inside Polydium's wrapper of drawIndexed, which shifts the indices and resets its vertex offset afterwards
@IfModAbsent("ichor")
@Mixin(value = RenderType.class, priority = 900)
public abstract class MixinRenderType_HurtArmorDraws {
*///?}
//? if <26.1 {
/*@WrapOperation(method = "draw", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;drawIndexed(IIII)V"))
private void overflowanimations$drawHurtOverlay(final RenderPass renderPass, final int baseVertex, final int firstIndex, final int indexCount, final int instanceCount, final Operation<Void> original) {
    original.call(renderPass, baseVertex, firstIndex, indexCount, instanceCount);
    if (OverflowAnimationsRenderTypes.isHurtArmor((RenderType) (Object) this)) {
        renderPass.setPipeline(OverflowAnimationsPipelines.SHARED_ARMOR_HURT_OVERLAY);
        renderPass.drawIndexed(baseVertex, firstIndex, indexCount, instanceCount);
    }
}
*///?} elif 26.1 {
/*@Inject(method = "draw", at = @At("HEAD"))
private void overflowanimations$addHurtArmor(final MeshData mesh, final CallbackInfo ci) {
    if (OverflowAnimationsRenderTypes.isHurtArmor((RenderType) (Object) this)) {
        HurtArmorMeshes.add(mesh);
    }
}
*///?}
//? if <26.2 {
/*}
*///?}
