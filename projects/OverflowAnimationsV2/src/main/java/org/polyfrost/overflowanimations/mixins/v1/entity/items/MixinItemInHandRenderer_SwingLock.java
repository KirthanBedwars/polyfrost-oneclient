

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

//? if >=1.21.11 <26.3 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemInHandRenderer.class)
public abstract class MixinItemInHandRenderer_SwingLock {
    @WrapOperation(method = {"renderArmWithItem", "submitArmWithItem"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getSwingAnimation()Lnet/minecraft/world/item/component/SwingAnimation;"))
    private SwingAnimation overflowanimations$lockedSwingAnimation(final ItemStack instance, final Operation<SwingAnimation> original, final AbstractClientPlayer player, final float frameInterp, final float xRot, final InteractionHand hand) {
        final SwingAnimation held = original.call(instance);
        return hand == player.swingingArm ? player.overflowanimations$swingAnimation(held) : held;
    }
}
*///?}
