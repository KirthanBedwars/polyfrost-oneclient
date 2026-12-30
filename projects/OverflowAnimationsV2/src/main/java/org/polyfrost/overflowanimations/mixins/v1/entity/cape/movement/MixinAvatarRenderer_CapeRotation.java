

package org.polyfrost.overflowanimations.mixins.v1.entity.cape.movement;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Avatar;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting;

@Mixin(AvatarRenderer.class)
public abstract class MixinAvatarRenderer_CapeRotation<AvatarLikeEntity extends Avatar & ClientAvatarEntity> extends LivingEntityRenderer<AvatarLikeEntity, AvatarRenderState, PlayerModel> {
    public MixinAvatarRenderer_CapeRotation(final EntityRendererProvider.Context context, final PlayerModel model, final float shadow) {
        super(context, model, shadow);
    }

    @WrapOperation(method = "extractCapeState", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;rotLerp(FFF)F"))
    private static float overflowanimations$changeLerpMethod(final float delta, final float start, final float end, final Operation<Float> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.capeMovement == CapeMovementSetting.V1_12) {
            return Mth.lerp(delta, start, end);
        } else {
            return original.call(delta, start, end);
        }
    }

    @ModifyArg(method = "extractCapeState", at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(FFF)F", ordinal = 1), index = 2)
    private static float overflowanimations$uncapRotation(final float original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.disableCapeLean) {
            return Float.MAX_VALUE;
        } else {
            return original;
        }
    }

    @WrapWithCondition(method = "extractCapeState", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;capeLean:F", ordinal = 1, opcode = Opcodes.PUTFIELD))
    private static boolean overflowanimations$dontAssignLeanField(final AvatarRenderState instance, final float value) {
        return !OverflowAnimations.isEnabled() || OverflowAnimationsConfig.instance().movement.capeMovement != CapeMovementSetting.V1_12;
    }

    @WrapWithCondition(method = "extractCapeState", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;capeLean2:F", ordinal = 1, opcode = Opcodes.PUTFIELD))
    private static boolean overflowanimations$dontAssignLean2Field(final AvatarRenderState instance, final float value) {
        return !OverflowAnimations.isEnabled() || OverflowAnimationsConfig.instance().movement.capeMovement != CapeMovementSetting.V1_12;
    }
}
