

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky.horizon_height;

// 26.4 removed the horizon height, so LevelUtil reimplements it with this check
//? if <26.4 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.LevelHeightAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ClientLevel.ClientLevelData.class)
public abstract class MixinClientLevel_ClientLevelData_OldMinY {
    @WrapOperation(method = "getHorizonHeight", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/LevelHeightAccessor;getMinY()I"))
    private int overflowanimations$skyHorizonHeight(final LevelHeightAccessor instance, final Operation<Integer> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldY0Height) {
            return 0;
        } else {
            return original.call(instance);
        }
    }
}
*///?}
