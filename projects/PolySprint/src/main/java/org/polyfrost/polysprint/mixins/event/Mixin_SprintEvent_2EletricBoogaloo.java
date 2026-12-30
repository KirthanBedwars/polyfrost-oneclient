

package org.polyfrost.polysprint.mixins.event;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.oneconfig.api.event.v1.EventManager;
import org.polyfrost.polysprint.client.SprintStateEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class Mixin_SprintEvent_2EletricBoogaloo {
    @Inject(method = "setSprinting", at = @At("HEAD"))
    private void polysprint$onSetSprinting(boolean sprinting, CallbackInfo ci) {
        // identity, not equality: only the client's own player drives the sprint state
        @SuppressWarnings("ReferenceEquality")
        boolean isPlayer = (Object) this == Minecraft.getInstance().player;
        if (!isPlayer) {
            return;
        }

        SprintStateEvent.Type type = SprintStateEvent.Type.SPRINT;
        EventManager.INSTANCE.post(sprinting ? new SprintStateEvent.Start(type) : new SprintStateEvent.End(type));
    }
}
