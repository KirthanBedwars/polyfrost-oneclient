

package org.polyfrost.overflowanimations.mixins.v1.entity.fishing;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting;

@Mixin(ItemModelResolver.class)
public abstract class MixinItemModelResolver {
    @Inject(method = "appendItemLayers", at = @At("HEAD"))
    private void overflowanimations$storeItemStack(final ItemStackRenderState output, final ItemStack item, final ItemDisplayContext displayContext, final Level level, final ItemOwner owner, final int seed, final CallbackInfo ci) {
        output.overflowanimations$setItemStack(item);
    }

    @ModifyExpressionValue(method = "appendItemLayers", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;"))
    private Object overflowanimations$stickModelWhenCastInThirdPerson(
            final Object original,
            final ItemStackRenderState output,
            final ItemStack item,
            final ItemDisplayContext displayContext,
            final Level level,
            final ItemOwner owner
    ) {
        // TODO/FIX
        if (OverflowAnimations.isEnabled() &&
                OverflowAnimationsConfig.instance().items.fishingRodVersion == FishingRodVersionSetting.V1_7 &&
                item.is(Items.FISHING_ROD) &&
                owner != null &&
                (owner.asLivingEntity() instanceof Player player && player.fishing != null) &&
                ((displayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND && player.getOffhandItem() == item) ||
                        (displayContext == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND && player.getMainHandItem() == item))) {
            return Identifier.withDefaultNamespace("stick");
        } else {
            return original;
        }
    }
}
