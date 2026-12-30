

package org.polyfrost.overflowanimations.mixins.v1.gui.loading_screen;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.renderer.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft_LoadOverlayTextures {
    @Unique
    private final ThreadLocal<Runnable> overflowanimations$loadOverlayTextures = ThreadLocal.withInitial(() -> null);

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/LoadingOverlay;registerTextures(Lnet/minecraft/client/renderer/texture/TextureManager;)V"))
    private void overflowanimations$disableVanillaLoading(final TextureManager textureManager, final Operation<Void> original) {
        final Runnable runnable = () -> original.call(textureManager);
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.legacyLoadingScreen) {
            this.overflowanimations$loadOverlayTextures.set(runnable);
        } else {
            runnable.run();
        }
    }

    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/packs/resources/ReloadableResourceManager;createReload(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Ljava/util/concurrent/CompletableFuture;Ljava/util/List;)Lnet/minecraft/server/packs/resources/ReloadInstance;", shift = At.Shift.AFTER))
    private void overflowanimations$loadOverlayTextures(final GameConfig gameConfig, final CallbackInfo ci) {
        final Runnable runnable = this.overflowanimations$loadOverlayTextures.get();
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.legacyLoadingScreen && runnable != null) {
            runnable.run();
        }
    }
}
