

package org.polyfrost.overflowanimations.mixins.v1.rendering.fog;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.environment.WaterFogEnvironment;
//? if <26.3 {
/*import net.minecraft.util.ARGB;
*///?}
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
//? if >=26.3 {
import org.joml.Vector3f;
import org.joml.Vector3fc;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(WaterFogEnvironment.class)
public abstract class MixinWaterFogEnvironment_OldWaterColor {
    @ModifyReturnValue(method = "getBaseColor", at = @At("RETURN"))
    //? if <26.1 {
    /*private int overflowanimations$oldWaterFogColor(final int original, final ClientLevel level, final Camera camera) {
    *///?} elif >=26.1 <26.3 {
    /*private int overflowanimations$oldWaterFogColor(final int original, final ClientLevel level, final Camera camera) {
    *///?} else {
    private Vector3fc overflowanimations$oldWaterFogColor(final Vector3fc original, final ClientLevel level, final Camera camera) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldWaterColorFog) {
            float value = 0.0F;
            if (camera.entity() instanceof LivingEntity livingEntity) {
                value = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(Enchantments.RESPIRATION), livingEntity) * 0.2F;
                if (livingEntity.hasEffect(MobEffects.WATER_BREATHING)) {
                    value *= 0.9F;
                }
            }

            //? if <26.3 {
            /*return ARGB.colorFromFloat(1.0F, 0.02F + value, 0.02F + value, 0.2F + value);
            *///?} else {
            return new Vector3f(0.02F + value, 0.02F + value, 0.2F + value);
            //?}
        } else {
            return original;
        }
    }
}
