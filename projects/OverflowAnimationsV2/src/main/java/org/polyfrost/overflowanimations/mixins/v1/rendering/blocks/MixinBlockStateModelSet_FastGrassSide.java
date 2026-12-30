

package org.polyfrost.overflowanimations.mixins.v1.rendering.blocks;

//? if >=26.1 {
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockStateModelSet;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.OverflowAnimationsConstants;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//?}

//? if >=26.1 {
@Mixin(BlockStateModelSet.class)
public abstract class MixinBlockStateModelSet_FastGrassSide {
    @Inject(method = "get", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$fastGrass(final BlockState state, final CallbackInfoReturnable<BlockStateModel> cir) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.fastGrass && (state.is(Blocks.GRASS_BLOCK) && !state.getValue(GrassBlock.SNOWY))) {
            final BlockStateModel model = Minecraft.getInstance().getModelManager().getModel(OverflowAnimationsConstants.FAST_GRASS_MODEL_KEY);
            if (model != null) {
                cir.setReturnValue(model);
            }
        }
    }
}
//?}
