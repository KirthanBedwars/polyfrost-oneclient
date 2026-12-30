

package org.polyfrost.polysprint.mixins.event;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.KeyboardInput;
import org.polyfrost.oneconfig.api.event.v1.EventManager;
import org.polyfrost.polysprint.client.SprintState;
import org.polyfrost.polysprint.client.SprintStateEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(KeyboardInput.class)
public abstract class Mixin_SprintEvent {
    @Unique
    private boolean polysprint$sneaking = false;

    // tick reads isDown for forward back left right jump then sneak so ordinal 5 is the sneak read
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z", ordinal = 5))
    private boolean polysprint$inline$setSneakState(KeyMapping instance, Operation<Boolean> original) {
        boolean state = SprintState.isSneakingToggled(instance, original.call(instance));
        if (state != polysprint$sneaking) {
            polysprint$sneaking = state;
            SprintStateEvent.Type type = SprintStateEvent.Type.SNEAK;
            EventManager.INSTANCE.post(state ? new SprintStateEvent.Start(type) : new SprintStateEvent.End(type));
        }

        return state;
    }
}
