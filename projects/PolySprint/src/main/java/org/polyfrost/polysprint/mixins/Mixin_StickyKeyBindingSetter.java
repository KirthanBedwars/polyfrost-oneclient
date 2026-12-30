

package org.polyfrost.polysprint.mixins;

//? if > 1.8.9 {
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.ToggleKeyMapping;
import org.polyfrost.polysprint.client.PolySprintConfig;
import org.polyfrost.polysprint.client.StickyKeyBindingSetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ToggleKeyMapping.class)
public abstract class Mixin_StickyKeyBindingSetter extends KeyMapping implements StickyKeyBindingSetter {
    //? if <1.21.10 {
    /*public Mixin_StickyKeyBindingSetter(String string, int i, String category) {
        super(string, i, category);
    }
    *///?} else {
    public Mixin_StickyKeyBindingSetter(String string, int i, KeyMapping.Category category) {
        super(string, i, category);
    }
    //?}

    @Override
    public void polySprint$toggle(boolean value) {
        super.setDown(value);
    }

    @WrapWithCondition(method = "setDown", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;setDown(Z)V", ordinal = 0))
    private boolean polysprint$toggleUnlessOwned(KeyMapping instance, boolean down) {
        if (!PolySprintConfig.isEnabled()) {
            return true;
        }

        Options options = Minecraft.getInstance().options;
        if (options == null) {
            return true;
        }

        // identity, not equality: other ToggleKeyMappings such as the vanilla Attack and Use toggles must keep native behavior
        @SuppressWarnings("ReferenceEquality")
        boolean owned = this == options.keySprint || this == options.keyShift;
        return !owned;
    }
}
//?}
