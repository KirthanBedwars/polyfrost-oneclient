

package org.polyfrost.overflowanimations.mixins.v1.entity.xp_orb;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ClientPacketListener.class)
public abstract class MixinClientPacketListener_XpOrbPosition {
    @ModifyArg(method = "handleAddEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;addEntity(Lnet/minecraft/world/entity/Entity;)V"))
    private Entity overflowanimations$xpOrbPosition(final Entity entity) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.xpOrbPosition && entity instanceof ExperienceOrb) {
            entity.setPos(entity.position().scale(32.0));
        }

        return entity;
    }
}
