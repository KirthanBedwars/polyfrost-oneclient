

package org.polyfrost.overflowanimations.mixins.v1.entity.particles;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ARGB;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

import java.util.Map;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity_Particles extends Entity {
    @Shadow
    @Final
    private Map<Holder<MobEffect>, MobEffectInstance> activeEffects;

    public MixinLivingEntity_Particles(final EntityType<?> entityType, final Level level) {
        super(entityType, level);
    }

    @WrapOperation(method = "tickEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    //? if <26.1 {
    /*private void overflowanimations$blendPotionParticleColors(final Level instance, final ParticleOptions particle, final double x, final double y, final double z, final double velocityX, final double velocityY, final double velocityZ, final Operation<Void> original, @Local(ordinal = 0) final boolean hasAmbience) {
    *///?} else {
    private void overflowanimations$blendPotionParticleColors(final Level instance, final ParticleOptions particle, final double x, final double y, final double z, final double velocityX, final double velocityY, final double velocityZ, final Operation<Void> original, @Local(name = "isAmbient") final boolean hasAmbience) {
    //?}
        ParticleOptions options = particle;
        double red = velocityX;
        double green = velocityY;
        double blue = velocityZ;
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.restoreParticleBlending) {
            int color;
            if (this.activeEffects.isEmpty()) {
                color = 0xFF385DC6;
            } else {
                color = PotionContents.getColorOptional(this.activeEffects.values()).orElse(0);
            }

            if (color == 0) {
                return; // No potion particles are visible
            }

            options = ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, ARGB.color((int) ((hasAmbience ? 0.15F : 1.0F) * 255), color));
            red = ARGB.redFloat(color);
            green = ARGB.greenFloat(color);
            blue = ARGB.blueFloat(color);
        }

        original.call(instance, options, x, y, z, red, green, blue);
    }
}
