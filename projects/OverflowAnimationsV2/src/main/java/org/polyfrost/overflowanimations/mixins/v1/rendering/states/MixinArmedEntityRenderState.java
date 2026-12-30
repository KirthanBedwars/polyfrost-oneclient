

package org.polyfrost.overflowanimations.mixins.v1.rendering.states;

import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.util.states.UtilityRenderState;

@Mixin(ArmedEntityRenderState.class)
public abstract class MixinArmedEntityRenderState implements UtilityRenderState {
    @Shadow
    public ItemStack leftHandItemStack;

    @Shadow
    public ItemStack rightHandItemStack;

    @Unique
    private boolean overflowanimations$isFishing = false;

    @Unique
    private boolean overflowanimations$isSleeping = false;

    @Unique
    private @Nullable EntityDimensions overflowanimations$standingDimensions;

    @Inject(method = "extractArmedEntityRenderState", at = @At("TAIL"))
    private static void overflowanimations$storeData(final LivingEntity entity, final ArmedEntityRenderState state, final ItemModelResolver itemModelResolver, final float partialTicks, final CallbackInfo ci) {
        if (entity instanceof Player player && player.fishing != null) {
            state.overflowanimations$setFishing();
        }

        if (entity.isSleeping()) {
            state.overflowanimations$setSleeping();
        }

        if (entity instanceof Avatar avatar) {
            state.overflowanimations$setStandingDimensions(avatar.getDefaultDimensions(Pose.STANDING));
        }
    }

    @Override
    public ItemStack overflowanimations$getItemHeldByArm(final HumanoidArm arm) {
        if (arm == HumanoidArm.LEFT) {
            return this.leftHandItemStack;
        } else if (arm == HumanoidArm.RIGHT) {
            return this.rightHandItemStack;
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override
    public boolean overflowanimations$isFishing() {
        return overflowanimations$isFishing;
    }

    @Override
    public void overflowanimations$setFishing() {
        overflowanimations$isFishing = true;
    }

    @Override
    public boolean overflowanimations$isSleeping() {
        return overflowanimations$isSleeping;
    }

    @Override
    public void overflowanimations$setSleeping() {
        overflowanimations$isSleeping = true;
    }

    @Override
    public @Nullable EntityDimensions overflowanimations$getStandingDimensions() {
        return overflowanimations$standingDimensions;
    }

    @Override
    public void overflowanimations$setStandingDimensions(final EntityDimensions entityDimensions) {
        overflowanimations$standingDimensions = entityDimensions;
    }
}
