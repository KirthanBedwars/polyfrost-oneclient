

package org.polyfrost.polysprint.mixins;

//? if > 1.8.9 && < 1.21.5 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import org.polyfrost.polysprint.client.SprintState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
public class Mixin_SprintKeyDown {
    // Before 1.21.5 LocalPlayer#aiStep reads keySprint.isDown() directly and never hits the KeyboardInput
    // toggle wrap so route those reads through the same state resolution as newer versions
    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z"))
    private boolean polysprint$inline$sprintKeyDown(KeyMapping instance, Operation<Boolean> original) {
        return SprintState.isSprintingToggled(instance, original.call(instance));
    }
}
*///?}
