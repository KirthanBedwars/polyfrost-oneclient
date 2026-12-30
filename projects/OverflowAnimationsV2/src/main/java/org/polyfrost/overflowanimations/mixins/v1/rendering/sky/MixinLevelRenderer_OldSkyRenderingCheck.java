

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky;

//? if <26.4 {
/*import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
*///?} else
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.Minecraft;
//? if <26.4 {
/*import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Final;
*///?} else
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
//? if <26.4
//import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
//? if <26.4
//import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

// 26.4 moved the sky check from the GameRenderer into the LevelRenderer
//? if <26.4 {
/*@Mixin(GameRenderer.class)
public abstract class MixinLevelRenderer_OldSkyRenderingCheck {
    @Shadow
    @Final
    private Minecraft minecraft;
*///?} else {
@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderer_OldSkyRenderingCheck {
//?}

    //? if <26.1 {
    /*@ModifyArg(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"), index = 9)
    *///?} elif 26.1 {
    /*@ModifyArg(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZLnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;)V"), index = 7)
    *///?} elif 26.2 {
    /*@ModifyArg(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"), index = 7)
    *///?} elif 26.3 {
    /*@ModifyArg(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V"), index = 5)
    *///?} else {
    @ModifyReturnValue(method = "shouldRenderSky", at = @At("RETURN"))
    //?}
    //? if <26.4 {
    /*@Definition(id = "renderSky", local = @Local(type = boolean.class, ordinal = 1, argsOnly = true))
    @Expression("renderSky")
    *///?}
    private boolean overflowanimations$oldSkyRenderingCheck(final boolean original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().fixes.oldSkyRenderingCheck) {
            //~ if >=26.4 'this.minecraft' -> 'Minecraft.getInstance()'
            return original && Minecraft.getInstance().options.getEffectiveRenderDistance() >= 4;
        } else {
            return original;
        }
    }
}
