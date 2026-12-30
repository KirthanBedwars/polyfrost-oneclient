

package org.polyfrost.overflowanimations.mixins.v1.entity.xp_orb;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//? if >=1.21.9 <26.3 {
/*import java.util.Optional;
*///?} else {
import net.minecraft.world.entity.PositionPath;
//?}

@Mixin(Entity.class)
public abstract class MixinEntity_XpOrbPosition {
    //? if <26.3 {
    /*@Inject(method = "moveOrInterpolateTo(Ljava/util/Optional;Ljava/util/Optional;Ljava/util/Optional;)V", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$snapLegacyXpOrb(final Optional<Vec3> target, final Optional<Float> yRot, final Optional<Float> xRot, final CallbackInfo ci) {
        final Vec3 position = target.orElse(null);
    *///?} else {
    @Inject(method = "moveOrInterpolateTo(Lnet/minecraft/world/entity/PositionPath;FFZ)V", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$snapLegacyXpOrb(final PositionPath path, final float yRot, final float xRot, final boolean hasRotation, final CallbackInfo ci) {
        final Vec3 position = path == null ? null : path.endPosition();
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.xpOrbPosition && position != null && (Object) this instanceof ExperienceOrb orb && orb.position().distanceToSqr(position) > 4096.0) {
            orb.snapTo(position);
            ci.cancel();
        }
    }
}
