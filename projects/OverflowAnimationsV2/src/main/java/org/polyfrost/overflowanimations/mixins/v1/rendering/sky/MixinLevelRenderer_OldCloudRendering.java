

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//? if >=26.3
import com.mojang.renderpearl.api.commands.RenderPass;
//? if 26.3
//import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.renderer.CloudRenderer;
import net.minecraft.client.renderer.LevelRenderer;
//? if 26.3 {
/*import net.minecraft.client.renderer.oit.OitRenderPassProvider;
import net.minecraft.client.renderer.oit.OitStage;
*///?}
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
//? if >=26.3 {
//?}
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.rendering.clouds.LegacyCloudRenderer;

@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderer_OldCloudRendering {
    @Inject(method = "close", at = @At("TAIL"))
    private void overflowanimations$closeLegacyClouds(final CallbackInfo ci) {
        LegacyCloudRenderer.INSTANCE.close();
    }

    //? if <26.2 {
    /*@WrapOperation(method = {"allChanged", "needsUpdate"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;markForRebuild()V"))
    *///?} else {
    @WrapOperation(method = "invalidateCompiledGeometry", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;markForRebuild()V"))
    //?}
    private void overflowanimations$markLegacyCloudsForRebuild$1(final CloudRenderer instance, final Operation<Void> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldCloudRendering) {
            LegacyCloudRenderer.INSTANCE.markForRebuild();
        } else {
            original.call(instance);
        }
    }

    //? if <26.1 {
    /*@WrapOperation(method = "method_62205", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;render(ILnet/minecraft/client/CloudStatus;FLnet/minecraft/world/phys/Vec3;JF)V"))
    private void overflowanimations$renderLegacyClouds(final CloudRenderer instance, final int color, final CloudStatus cloudStatus, final float bottomY, final Vec3 cameraPosition, final long gameTime, final float tickDelta, final Operation<Void> original) {
    *///?} elif >=26.1 <26.3 {
    /*@WrapOperation(method = "lambda$addCloudsPass$0", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;render(ILnet/minecraft/client/CloudStatus;FILnet/minecraft/world/phys/Vec3;JF)V"))
    private void overflowanimations$renderLegacyClouds(final CloudRenderer instance, final int color, final CloudStatus cloudStatus, final float bottomY, final int range, final Vec3 cameraPosition, final long gameTime, final float tickDelta, final Operation<Void> original) {
    *///?} else {
    // 26.4 prepares and draws the clouds in their own pass with improved transparency
    //~ if >=26.4 'method = "prepareTranslucents"' -> 'method = {"prepareTranslucents", "lambda$addCloudsPass$0"}'
    @WrapOperation(method = {"prepareTranslucents", "lambda$addCloudsPass$0"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;prepare(ILnet/minecraft/client/CloudStatus;FILnet/minecraft/world/phys/Vec3;JF)V"))
    private void overflowanimations$prepareLegacyClouds(final CloudRenderer instance, final int color, final CloudStatus cloudStatus, final float bottomY, final int range, final Vec3 cameraPosition, final long gameTime, final float tickDelta, final Operation<Void> original) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldCloudRendering) {
            //? if <26.3 {
            /*LegacyCloudRenderer.INSTANCE.render(color, cloudStatus, bottomY, cameraPosition, tickDelta);
            *///?} else {
            LegacyCloudRenderer.INSTANCE.prepare(color, cloudStatus, bottomY, cameraPosition, tickDelta);
            //?}
        } else {
            //? if <26.1 {
            /*original.call(instance, color, cloudStatus, bottomY, cameraPosition, gameTime, tickDelta);
            *///?} else {
            original.call(instance, color, cloudStatus, bottomY, range, cameraPosition, gameTime, tickDelta);
            //?}
        }
    }

    //? if >=26.3 {
    //~ if >=26.4 'method = "executeClassicTransparency"' -> 'method = {"executeClassicTransparency", "lambda$addCloudsPass$0"}'
    @WrapOperation(method = {"executeClassicTransparency", "lambda$addCloudsPass$0"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;render(Lnet/minecraft/client/CloudStatus;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"))
    private void overflowanimations$disableVanillaCloudRendering$normal(final CloudRenderer instance, final CloudStatus cloudStatus, final RenderPass renderPass, final Operation<Void> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldCloudRendering) {
            LegacyCloudRenderer.INSTANCE.render(renderPass);
        } else {
            original.call(instance, cloudStatus, renderPass);
        }
    }
    //?}

    //? if 26.3 {
    /*@WrapWithCondition(method = "executeOit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;renderOit(Lnet/minecraft/client/CloudStatus;Lnet/minecraft/client/renderer/oit/OitStage;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Lnet/minecraft/client/renderer/oit/OitRenderPassProvider$Parameters;)V"))
    private boolean overflowanimations$disableVanillaCloudRendering$oit(final CloudRenderer instance, final CloudStatus cloudStatus, final OitStage stage, final GpuTextureView mainDepthTextureView, final OitRenderPassProvider.Parameters params) {
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().other.oldCloudRendering;
    }
    *///?}

    @WrapWithCondition(method = "endFrame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/CloudRenderer;endFrame()V"))
    private boolean overflowanimations$endLegacyCloudsFrame(final CloudRenderer instance) {
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().other.oldCloudRendering;
    }
}
