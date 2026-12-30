

package org.polyfrost.overflowanimations.mixins.v1.rendering.blocks;

//? if <26.1 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.OverflowAnimationsConstants;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
*///?}

//? if <26.1 {
/*@Mixin(BlockRenderDispatcher.class)
public abstract class MixinBlockRenderDispatcher_FastGrassSide {
    @Shadow
    @Final
    private BlockModelShaper blockModelShaper;
*///?}

//? if <26.1 {
/*@WrapOperation(method = "getBlockModel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/block/BlockModelShaper;getBlockModel(Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/client/renderer/block/model/BlockStateModel;"))
private BlockStateModel overflowanimations$fastGrass(final BlockModelShaper instance, final BlockState state, final Operation<BlockStateModel> original) {
    if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.fastGrass && (state.is(Blocks.GRASS_BLOCK) && !state.getValue(GrassBlock.SNOWY))) {
        final BlockStateModel model = this.blockModelShaper.getModelManager().getModel(OverflowAnimationsConstants.FAST_GRASS_MODEL_KEY);
        if (model != null) {
            return model;
        }
    }
    return original.call(instance, state);
}
}
*///?}
