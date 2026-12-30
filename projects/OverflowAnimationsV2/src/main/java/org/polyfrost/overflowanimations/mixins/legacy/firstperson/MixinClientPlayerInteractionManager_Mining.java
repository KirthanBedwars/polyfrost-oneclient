

package org.polyfrost.overflowanimations.mixins.legacy.firstperson;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public abstract class MixinClientPlayerInteractionManager_Mining {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    private BlockPos target;

    @Shadow
    private float miningProgress;

    @Shadow
    private boolean isMiningBlock;

    @ModifyArg(method = "tickBlockMining", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;updateBlockMiningProgress(ILnet/minecraft/core/BlockPos;I)V"), index = 2)
    private int overflowanimations$modernBlockBreaking(final int progress) {
        if (OverflowAnimations.isEnabled() && !OverflowAnimationsConfig.instance().other.blockMiningProgress.isLegacy()) {
            return this.miningProgress > 0.0F ? (int) (this.miningProgress * 10.0F) : -1;
        }
        return progress;
    }

    @ModifyExpressionValue(method = "tickBlockMining", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isMiningBlock(Lnet/minecraft/core/BlockPos;)Z"))
    private boolean overflowanimations$requireMiningState(final boolean original) {
        return original && (this.isMiningBlock || !(OverflowAnimations.isEnabled() && LegacyFirstPerson.items().resetMiningOnUse));
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void overflowanimations$resetMiningOnUse(final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && this.isMiningBlock && LegacyFirstPerson.items().resetMiningOnUse && this.minecraft.player != null && this.minecraft.player.hasItemInUse()) {
            this.isMiningBlock = false;
            this.miningProgress = 0.0F;
            this.minecraft.level.updateBlockMiningProgress(this.minecraft.player.getId(), this.target, -1);
        }
    }
}
