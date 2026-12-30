

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky.cloud_height;

//? if >=26.2 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//?}

//? if >=26.2 {
@Mixin(LevelExtractor.class)
public abstract class MixinLevelExtractor_LegacyCloudHeight {
    @Shadow
    private @Nullable ClientLevel level;
//?}

    //? if >=26.2 {
    @WrapOperation(method = "extract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/attribute/EnvironmentAttributeProbe;getValue(Lnet/minecraft/world/attribute/EnvironmentAttribute;F)Ljava/lang/Object;", ordinal = 1))
    private Object overflowanimations$cloudHeight(final EnvironmentAttributeProbe instance, final EnvironmentAttribute<?> attribute, final float partialTicks, final Operation<Object> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.cloudHeight && this.level != null && !this.level.dimensionType().hasCeiling()) {
            return 128.0F;
        } else {
            return original.call(instance, attribute, partialTicks);
        }
    }
}
    //?}
