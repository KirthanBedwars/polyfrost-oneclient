

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky.the_void;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.LevelUtilKt;

@Mixin(ClientLevel.class)
public abstract class MixinClientLevel_VoidParticles {
    // TODO: Fix minY
    @WrapOperation(method = "doAnimateTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;animateTick(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V"))
    private void overflowanimations$voidParticles(final Block instance, final BlockState state, final Level level, final BlockPos pos, final RandomSource random, final Operation<Void> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.voidFog.hasParticles() && state.isAir() && random.nextInt(8) > pos.getY() && LevelUtilKt.hasVoidFog((ClientLevel) level)) {
            // NOTE: Depth Suspend particle as a thing doesn't exist anymore
            // But its class still does as it's used by HappyVillager/Composter/Etc
            // And MYCELIUM is literally just Depth Suspend
            // as it's just the raw provider!
            level.addParticle(
                    ParticleTypes.MYCELIUM,
                    pos.getX() + random.nextFloat(),
                    pos.getY() + random.nextFloat(),
                    pos.getZ() + random.nextFloat(),
                    0.0,
                    0.0,
                    0.0
            );
        } else {
            original.call(instance, state, level, pos, random);
        }
    }
}
