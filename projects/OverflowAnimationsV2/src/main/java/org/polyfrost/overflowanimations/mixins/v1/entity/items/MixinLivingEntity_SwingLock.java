

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

//? if >=1.21.11 <26.3 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import org.jspecify.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.duck.SwingLockExt;
import org.polyfrost.overflowanimations.util.enums.SwapSwingAnimationSetting;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity_SwingLock implements SwingLockExt {
    @Shadow
    public boolean swinging;

    @Unique
    private @Nullable SwingAnimation overflowanimations$lockedSwing;

    @Inject(method = "swing(Lnet/minecraft/world/InteractionHand;Z)V", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/LivingEntity;swingingArm:Lnet/minecraft/world/InteractionHand;", opcode = Opcodes.PUTFIELD))
    private void overflowanimations$lockSwingAnimation(final InteractionHand hand, final boolean sendToSwingingEntity, final CallbackInfo ci) {
        this.overflowanimations$lockSwing(hand);
    }

    @Override
    public void overflowanimations$lockSwing(final InteractionHand hand) {
        this.overflowanimations$lockedSwing = ((LivingEntity) (Object) this).getItemInHand(hand).getSwingAnimation();
    }

    @WrapOperation(method = "getCurrentSwingDuration", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getSwingAnimation()Lnet/minecraft/world/item/component/SwingAnimation;"))
    private SwingAnimation overflowanimations$lockedSwingDuration(final ItemStack instance, final Operation<SwingAnimation> original) {
        return this.overflowanimations$swingAnimation(original.call(instance));
    }

    @Override
    public SwingAnimation overflowanimations$swingAnimation(final SwingAnimation held) {
        final SwingAnimation locked = this.overflowanimations$lockedSwing;
        return this.swinging
                && locked != null
                && ((LivingEntity) (Object) this).level().isClientSide()
                && OverflowAnimations.isEnabled()
                && OverflowAnimationsConfig.instance().items.swapSwingAnimation == SwapSwingAnimationSetting.V26_3
                        ? locked : held;
    }
}
*///?}
