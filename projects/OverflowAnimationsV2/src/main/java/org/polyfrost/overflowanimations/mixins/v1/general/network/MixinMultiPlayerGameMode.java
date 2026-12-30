

package org.polyfrost.overflowanimations.mixins.v1.general.network;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(MultiPlayerGameMode.class)
public abstract class MixinMultiPlayerGameMode {
    @Shadow
    private float destroyProgress;

    @Shadow
    private GameType localPlayerMode;

    @ModifyReturnValue(method = "getDestroyStage", at = @At("RETURN"))
    private int overflowanimations$blockMiningProgress(final int original) {
        return OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.blockMiningProgress.isLegacy() ? ((int) (this.destroyProgress * 10.0F)) - 1 : original;
    }

    @WrapOperation(method = "performUseItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;"))
    private InteractionResult overflowanimations$fixFireballClientsideVisual(final ItemStack instance, final UseOnContext context, final Operation<InteractionResult> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().fixes.fixFireballClientsideVisual && !instance.isEmpty() && instance.is(Items.FIRE_CHARGE) && context.getLevel().isClientSide() && !this.localPlayerMode.isCreative()) {
            return InteractionResult.SUCCESS;
        } else {
            return original.call(instance, context);
        }
    }
}
