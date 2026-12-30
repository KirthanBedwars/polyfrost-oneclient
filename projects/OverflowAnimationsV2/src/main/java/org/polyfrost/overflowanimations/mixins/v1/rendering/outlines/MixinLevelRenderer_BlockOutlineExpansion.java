

package org.polyfrost.overflowanimations.mixins.v1.rendering.outlines;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.LevelRenderer;
//? if <26.1 {
/*import net.minecraft.client.renderer.state.BlockOutlineRenderState;
*///?} else {
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
//?}
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.UtilsKt;
import org.jspecify.annotations.Nullable;

@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderer_BlockOutlineExpansion {
    @Unique
    private @Nullable VoxelShape overflowanimations$outlineShape;
    @Unique
    private @Nullable VoxelShape overflowanimations$expandedOutlineShape;

    // shapes are immutable and most blocks share one instance, so identity tells when a different block is targeted
    @SuppressWarnings("ReferenceEquality")
    //? if <26.1 {
    /*@WrapOperation(method = "renderHitOutline", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/state/BlockOutlineRenderState;shape()Lnet/minecraft/world/phys/shapes/VoxelShape;"))
    *///?} elif 26.1 {
    /*@WrapOperation(method = "renderHitOutline", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/state/level/BlockOutlineRenderState;shape()Lnet/minecraft/world/phys/shapes/VoxelShape;"))
    *///?} else {
    @WrapOperation(method = "submitHitOutline", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/state/level/BlockOutlineRenderState;shape()Lnet/minecraft/world/phys/shapes/VoxelShape;"))
    //?}
    private VoxelShape overflowanimations$blockOutlineRendering(final BlockOutlineRenderState instance, final Operation<VoxelShape> original) {
        final VoxelShape shape = original.call(instance);
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.blockOutlineRendering) {
            if (shape != this.overflowanimations$outlineShape || this.overflowanimations$expandedOutlineShape == null) {
                this.overflowanimations$outlineShape = shape;
                this.overflowanimations$expandedOutlineShape = UtilsKt.expandVoxelShape(shape, 0.0020000000949949026D); // Value sourced from older minecraft version
            }
            return this.overflowanimations$expandedOutlineShape;
        } else {
            return shape;
        }
    }
}
