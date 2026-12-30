

package org.polyfrost.overflowanimations.mixins.v1.rendering.blocks;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//? if <26.1 {
/*import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.resources.model.WeightedVariants;
*///?} else {
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.WeightedVariants;
//?}
import net.minecraft.util.random.WeightedList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

import java.util.List;

@Mixin(WeightedVariants.Unbaked.class)
public abstract class MixinWeightedVariantsUnbaked_DisableRandomBlockRotations {
    //? if <26.1 {
    /*@WrapOperation(method = "bake", at = @At(value = "NEW", target = "(Lnet/minecraft/util/random/WeightedList;)Lnet/minecraft/client/resources/model/WeightedVariants;"))
    *///?} else {
    @WrapOperation(method = "bake", at = @At(value = "NEW", target = "(Lnet/minecraft/util/random/WeightedList;)Lnet/minecraft/client/renderer/block/dispatch/WeightedVariants;"))
    //?}
    private WeightedVariants overflowanimations$disableRandomBlockRotations(final WeightedList<BlockStateModel> list, final Operation<WeightedVariants> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.disableRandomBlockRotations) {
            return new WeightedVariants(WeightedList.of(List.of(list.unwrap().getFirst())));
        } else {
            return original.call(list);
        }
    }
}
