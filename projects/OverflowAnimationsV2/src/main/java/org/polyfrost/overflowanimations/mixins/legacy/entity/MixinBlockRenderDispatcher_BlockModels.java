

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.render.block.BlockRenderDispatcher;
import net.minecraft.client.render.model.block.BakedModel;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.entity.FastGrassModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockRenderDispatcher.class)
public abstract class MixinBlockRenderDispatcher_BlockModels {
    @ModifyExpressionValue(method = "getModel(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/client/render/model/block/BakedModel;", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;allowBlockAlternatives:Z"))
    private boolean overflowanimations$disableRandomBlockRotations(final boolean original) {
        return original && !(OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.disableRandomBlockRotations);
    }

    @ModifyReturnValue(method = "getModel(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/client/render/model/block/BakedModel;", at = @At("RETURN"))
    // items, materials and generator types are singletons, so identity is their equality
    @SuppressWarnings("ReferenceEquality")
    private BakedModel overflowanimations$fastGrass(final BakedModel model, final BlockState state) {
        return OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.fastGrass && state.getBlock() == Blocks.GRASS ? FastGrassModel.of(model) : model;
    }
}
