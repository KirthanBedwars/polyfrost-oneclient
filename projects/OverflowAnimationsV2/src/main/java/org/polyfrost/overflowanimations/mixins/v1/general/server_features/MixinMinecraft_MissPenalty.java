

package org.polyfrost.overflowanimations.mixins.v1.general.server_features;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures;
import org.polyfrost.overflowanimations.util.SwingUtilKt;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft_MissPenalty {
    @Shadow
    @Nullable
    public HitResult hitResult;

    @Shadow
    @Nullable
    public LocalPlayer player;

    @Shadow
    protected int missTime;

    @Inject(method = "startAttack", at = @At(value = "RETURN", ordinal = 0))
    private void overflowanimations$fakeMissPenaltySwing(final CallbackInfoReturnable<Boolean> cir) {
        if (!OverflowAnimations.isEnabled() || this.player == null || this.missTime > 10) {
            return;
        }
        if (OverflowAnimationsConfig.instance().items.fakeMissPenaltySwing) {
            SwingUtilKt.fakeHandSwing(this.player, InteractionHand.MAIN_HAND);
        }
        if (OverflowAnimationsConfig.instance().items.fakeMissPenaltyParticles && this.hitResult instanceof EntityHitResult entityHit) {
            SwingUtilKt.fakeAttackParticles(this.player, entityHit.getEntity());
        }
    }

    @ModifyExpressionValue(method = "startAttack", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;missTime:I", ordinal = 0, opcode = Opcodes.GETFIELD))
    private int overflowanimations$disableSwingMissPenalty(final int original) {
        if (this.hitResult != null && this.hitResult.getType() != HitResult.Type.BLOCK && ServerFeatureManager.isPresent(ServerFeatures.MISS_PENALTY)) {
            this.missTime = 0;
            return 0;
        } else {
            return original;
        }
    }
}
