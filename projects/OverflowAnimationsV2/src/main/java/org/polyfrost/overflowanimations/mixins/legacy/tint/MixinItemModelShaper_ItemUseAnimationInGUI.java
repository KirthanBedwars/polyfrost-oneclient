

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.render.item.ItemModelShaper;
import net.minecraft.client.render.model.block.BakedModel;
import net.minecraft.client.resource.model.ModelIdentifier;
import net.minecraft.client.resource.model.ModelManager;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import org.polyfrost.overflowanimations.legacy.entity.LegacyItemRendering;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemModelShaper.class)
public abstract class MixinItemModelShaper_ItemUseAnimationInGUI {
    @Shadow
    public abstract ModelManager getManager();

    @ModifyReturnValue(method = "getModel(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/client/render/model/block/BakedModel;", at = @At("RETURN"))
    private BakedModel overflowanimations$useModel(final BakedModel original, final @Nullable ItemStack item) {
        final String model = item == null ? null : LegacyItemRendering.guiUseModel(item);
        return model == null ? original : this.getManager().getModel(new ModelIdentifier(model, "inventory"));
    }
}
