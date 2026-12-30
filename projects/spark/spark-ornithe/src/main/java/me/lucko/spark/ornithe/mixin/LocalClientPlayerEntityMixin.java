

package me.lucko.spark.ornithe.mixin;

import me.lucko.spark.ornithe.plugin.OrnitheClientSparkPlugin;
import net.minecraft.client.entity.living.player.LocalClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalClientPlayerEntity.class)
public class LocalClientPlayerEntityMixin {

    @Inject(method = "sendChat", at = @At("HEAD"), cancellable = true)
    private void spark$onSendChat(String message, CallbackInfo ci) {
        if (OrnitheClientSparkPlugin.onChat(message)) {
            ci.cancel();
        }
    }

}
