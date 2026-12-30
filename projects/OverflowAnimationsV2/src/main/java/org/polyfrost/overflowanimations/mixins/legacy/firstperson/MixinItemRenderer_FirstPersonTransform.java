

package org.polyfrost.overflowanimations.mixins.legacy.firstperson;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.render.entity.ItemRenderer;
import net.minecraft.client.render.model.block.BakedModel;
import net.minecraft.client.resource.model.ModelTransformations;
import net.minecraft.world.item.ItemStack;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemRenderer.class)
public abstract class MixinItemRenderer_FirstPersonTransform {
    @WrapOperation(method = "renderItemInHand(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/render/model/block/BakedModel;Lnet/minecraft/client/resource/model/ModelTransformations$Type;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resource/model/ModelTransformations;apply(Lnet/minecraft/client/resource/model/ModelTransformations$Type;)V"))
    private void overflowanimations$legacyFirstPersonTransform(final ModelTransformations instance, final ModelTransformations.Type type, final Operation<Void> original, final ItemStack stack, final BakedModel model) {
        if (type != ModelTransformations.Type.FIRST_PERSON || !LegacyFirstPerson.applyFirstPersonTransform(stack, model)) {
            original.call(instance, type);
        }
    }
}
