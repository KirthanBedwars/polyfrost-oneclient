

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky.cloud_height;

//? if >=1.21.11 <26.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
*///?}

//? if >=1.21.11 <26.2 {
/*@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderer_LegacyCloudHeight {
    @Shadow
    private @Nullable ClientLevel level;
*///?}

//? if >=1.21.11 <26.1 {
/*@WrapOperation(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/attribute/EnvironmentAttributeProbe;getValue(Lnet/minecraft/world/attribute/EnvironmentAttribute;F)Ljava/lang/Object;", ordinal = 1))
*///?} elif 26.1 {
/*@WrapOperation(method = "extractLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/attribute/EnvironmentAttributeProbe;getValue(Lnet/minecraft/world/attribute/EnvironmentAttribute;F)Ljava/lang/Object;", ordinal = 1))
*///?}
//? if >=1.21.11 <26.2 {
/*private Object overflowanimations$cloudHeight(final EnvironmentAttributeProbe instance, final EnvironmentAttribute<?> attribute, final float partialTicks, final Operation<Object> original) {
    if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.cloudHeight && this.level != null && !this.level.dimensionType().hasCeiling()) {
        return 128.0F;
    } else {
        return original.call(instance, attribute, partialTicks);
    }
}
}
*///?}
