

package org.polyfrost.overflowanimations.mixins.v1.entity;

//? if >=26.3 {
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.component.SwingAnimation;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.polyfrost.overflowanimations.util.duck.SwingStateExt;
//?}

//? if >=26.3 {
@Mixin(LivingEntity.SwingState.class)
public abstract class MixinLivingEntity_SwingState_FakeIt implements SwingStateExt {
    @Shadow
    protected abstract void start(final InteractionHand hand, final SwingAnimation animation, final int durationTicks);
//?}

    //? if >=26.3 {
    @Shadow
    private LivingEntity.@Nullable SwingDescription currentSwing;
    //?}

    //? if >=26.3 {
    @Shadow
    private int ticks;
    //?}

    //? if >=26.3 {
    @Override
    public void overflowanimations$forceSwing(final InteractionHand hand, final SwingAnimation animation, final int duration) {
        if (this.overflowanimations$canStartSwing()) {
            this.start(hand, animation, duration);
        }
    }

    @Override
    public boolean overflowanimations$canStartSwing() {
        return this.currentSwing == null || this.ticks > this.currentSwing.durationTicks() / 2 || this.ticks <= 0;
    }
}
    //?}
