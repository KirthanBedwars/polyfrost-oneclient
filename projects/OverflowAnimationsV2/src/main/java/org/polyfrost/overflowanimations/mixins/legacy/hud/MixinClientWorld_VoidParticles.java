

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.level.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.entity.particle.ParticleType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.hud.VoidFog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Random;

@Mixin(ClientLevel.class)
public abstract class MixinClientWorld_VoidParticles {
    // items, materials and generator types are singletons, so identity is their equality
    @SuppressWarnings("ReferenceEquality")
    @WrapOperation(method = "animateTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;randomDisplayTick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Ljava/util/Random;)V"))
    private void overflowanimations$voidParticles(final Block instance, final Level world, final BlockPos pos, final BlockState state, final Random random, final Operation<Void> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.voidFog.hasParticles() && instance.getMaterial() == Material.AIR) {
            if (world.random.nextInt(8) > pos.getY() && VoidFog.hasVoidFog(world)) {
                world.addParticle(ParticleType.SUSPENDED_DEPTH, pos.getX() + world.random.nextFloat(), pos.getY() + world.random.nextFloat(), pos.getZ() + world.random.nextFloat(), 0.0, 0.0, 0.0);
            }
        } else {
            original.call(instance, world, pos, state, random);
        }
    }
}
