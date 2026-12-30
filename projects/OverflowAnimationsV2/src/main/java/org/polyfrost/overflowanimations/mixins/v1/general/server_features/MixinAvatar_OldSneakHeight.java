

package org.polyfrost.overflowanimations.mixins.v1.general.server_features;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures;

import java.util.Map;

@Mixin(Avatar.class)
public abstract class MixinAvatar_OldSneakHeight {
    @WrapOperation(method = "getDefaultDimensions", at = @At(value = "INVOKE", target = "Ljava/util/Map;getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object overflowanimations$oldSneakHeight(final Map<Pose, EntityDimensions> instance, final Object pose, final Object defaultValue, final Operation<EntityDimensions> original) {
        final EntityDimensions entityDimensions = original.call(instance, pose, defaultValue);
        if (ServerFeatureManager.isPresent(ServerFeatures.OLD_SNEAK_HEIGHT) && pose == Pose.CROUCHING) {
            return new EntityDimensions(entityDimensions.width(), 1.65F, 1.54F, entityDimensions.attachments(), entityDimensions.fixed());
        } else {
            return entityDimensions;
        }
    }
}
