

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

//? if >=1.21.11 <26.3 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ArmedEntityRenderState.class)
public abstract class MixinArmedEntityRenderState_SwingLock {
    @WrapOperation(method = "extractArmedEntityRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getSwingAnimation()Lnet/minecraft/world/item/component/SwingAnimation;"))
    private static SwingAnimation overflowanimations$lockedSwingAnimation(final ItemStack instance, final Operation<SwingAnimation> original, final LivingEntity entity) {
        return entity.overflowanimations$swingAnimation(original.call(instance));
    }
}
*///?}
