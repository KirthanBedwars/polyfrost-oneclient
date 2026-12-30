

package org.polyfrost.polysprint.mixins;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.player.AbstractClientPlayer;
//? if > 1.8.9 {
import net.minecraft.client.multiplayer.ClientLevel;
//? if =1.21.1
//import net.minecraft.client.player.Input;
//? if >1.21.1
import net.minecraft.client.player.ClientInput;
//?} else {
/*import net.minecraft.client.entity.living.player.Input;
import net.minecraft.world.level.Level;
*///?}
import net.minecraft.client.player.LocalPlayer;
import org.polyfrost.polysprint.client.PolySprintConfig;
import org.polyfrost.polysprint.client.SprintState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if > 1.8.9 {
@Mixin(LocalPlayer.class)
public abstract class Mixin_SetFlyBoost extends AbstractClientPlayer {
    //? if =1.21.1
    //@Shadow public Input input;
    //? if >1.21.1
    @Shadow public ClientInput input;

    public Mixin_SetFlyBoost(ClientLevel level, GameProfile profile) {
        super(level, profile);
    }

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void polysprint$modifyFlightSpeed(CallbackInfo ci) {
        if (!SprintState.isFlyBoostEnabled()) {
            return;
        }

        final float base = 0.05f;

        if (!SprintState.isFlyBoosting()) {
            this.getAbilities().setFlyingSpeed(base);
            return;
        }

        float boost = PolySprintConfig.getFlyBoostAmount();
        this.getAbilities().setFlyingSpeed(base * boost);

        if (this.getAbilities().flying) {
            double yDelta = 0.0;
            //? if =1.21.1 {
            /*if (this.input.shiftKeyDown) {
            *///?} else {
            if (this.input.keyPresses.shift()) {
            //?}
                yDelta -= 0.15 * boost;
            }

            //? if =1.21.1 {
            /*if (this.input.jumping) {
            *///?} else {
            if (this.input.keyPresses.jump()) {
            //?}
                yDelta += 0.15 * boost;
            }

            if (yDelta != 0.0) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0, yDelta, 0.0));
            }
        }
    }
}
//?} else {
/*@Mixin(LocalPlayer.class)
public abstract class Mixin_SetFlyBoost extends AbstractClientPlayer {
    @Shadow public Input input;

    public Mixin_SetFlyBoost(Level world, GameProfile profile) {
        super(world, profile);
    }

    @Inject(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/entity/living/player/Input;tick()V", shift = At.Shift.AFTER))
    private void polysprint$modifyFlightSpeed(CallbackInfo ci) {
        if (!SprintState.isFlyBoostEnabled()) {
            return;
        }

        final float base = 0.05f;

        if (!SprintState.isFlyBoosting()) {
            this.abilities.setFlySpeed(base);
            return;
        }

        float boost = PolySprintConfig.getFlyBoostAmount();
        this.abilities.setFlySpeed(base * boost);
    }
}
*///?}
