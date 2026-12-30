

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
//? if <26.3 {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
*///?} else {
import net.minecraft.client.renderer.texture.UvMapping;
//?}
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.HumanoidArm;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(AvatarRenderer.class)
public abstract class MixinAvatarRenderer_HeldItemArmLogic<AvatarLikeEntity extends Avatar & ClientAvatarEntity> extends LivingEntityRenderer<AvatarLikeEntity, AvatarRenderState, PlayerModel> {
    public MixinAvatarRenderer_HeldItemArmLogic(final EntityRendererProvider.Context context, final PlayerModel model, final float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Shadow
    private static HumanoidModel.ArmPose getArmPose(final Avatar avatar, final HumanoidArm arm) {
        throw new AssertionError();
    }

    //~ if >=26.4 'renderHand' -> 'submitHand'
    @Inject(method = "submitHand", at = @At(value = "FIELD", target = "Lnet/minecraft/client/model/geom/ModelPart;visible:Z", ordinal = 2, opcode = Opcodes.PUTFIELD))
    private void overflowanimations$heldItemArmLogic(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final Identifier skinTexture, final ModelPart arm, final boolean hasSleeve, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.heldItemArmLogic) {
            final HumanoidArm humanoidArm = arm == model.rightArm ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
            final LocalPlayer player = Minecraft.getInstance().player;
            if (player != null && getArmPose(player, humanoidArm) == HumanoidModel.ArmPose.ITEM) {
                // Adapted from the ITEM arm pose rotations in HumanoidModel#poseRightArm/poseLeftArm
                arm.xRot = arm.xRot * 0.5F - (float) (Math.PI / 10);
                arm.yRot = 0.0F;
            }
        }
    }

    //? if <26.3 {
    /*@WrapOperation(method = "renderHand", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModelPart(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IILnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V"))
    private void overflowanimations$damageTintArm(final SubmitNodeCollector instance, final ModelPart modelPart, final PoseStack poseStack, final RenderType renderType, final int packedLight, final int packedOverlay, final TextureAtlasSprite textureAtlasSprite, final Operation<Void> original) {
    *///?} else {
    //~ if >=26.4 'renderHand' -> 'submitHand'
    @WrapOperation(method = "submitHand", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModelPart(Lnet/minecraft/client/model/geom/ModelPart;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IILnet/minecraft/client/renderer/texture/UvMapping;)V"))
    private void overflowanimations$damageTintArm(final SubmitNodeCollector instance, final ModelPart modelPart, final PoseStack poseStack, final RenderType renderType, final int packedLight, final int packedOverlay, final UvMapping uvMapping, final Operation<Void> original) {
    //?}
        final LocalPlayer player = Minecraft.getInstance().player;
        int overlay = packedOverlay;
        if (OverflowAnimations.isEnabled() && player != null && OverflowAnimationsConfig.instance().other.damageTintHeldItems.hasFirstPerson()) {
            overlay = OverlayTexture.pack(0, OverlayTexture.v(player.hurtTime > 0 || player.deathTime > 0));
        }
        //? if <26.3 {
        /*original.call(instance, modelPart, poseStack, renderType, packedLight, overlay, textureAtlasSprite);
        *///?} else {
        original.call(instance, modelPart, poseStack, renderType, packedLight, overlay, uvMapping);
        //?}
    }
}
