

package org.polyfrost.polysprint.mixins;

//? if > 1.21.1 || = 1.8.9 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.KeyboardInput;
//? if = 1.8.9
//import net.minecraft.client.player.LocalPlayer;
import org.polyfrost.oneconfig.api.event.v1.EventManager;
import org.polyfrost.polysprint.client.SprintState;
import org.polyfrost.polysprint.client.SprintStateEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// On 1.21.1 KeyboardInput#tick has no keySprint.isDown() call and Mixin_SprintKeyDown handles it instead
//~ if = 1.8.9 'KeyboardInput' -> 'LocalPlayer'
@Mixin(KeyboardInput.class)
public class Mixin_ToggleSprint {
    @Unique
    private boolean polysprint$isToggleActive = false;

    //? if > 1.8.9 {
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z", ordinal = 6))
    //?} else
    //@WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z"))
    private boolean polysprint$inline$setSprintState(KeyMapping instance, Operation<Boolean> original) {
        boolean vanilla = original.call(instance);
        if (Minecraft.getInstance().player == null) return vanilla;

        if (SprintState.isSprintToggleActive() != polysprint$isToggleActive) {
            polysprint$isToggleActive = SprintState.isSprintToggleActive();
            if (SprintState.isSprintToggleActive() || !Minecraft.getInstance().player.isSprinting()) {
                SprintStateEvent.Type type = SprintStateEvent.Type.SPRINT;
                EventManager.INSTANCE.post(SprintState.isSprintToggleActive() ? new SprintStateEvent.Start(type) : new SprintStateEvent.End(type));
            }
        }

        return SprintState.isSprintingToggled(instance, vanilla);
    }
}
//?}
