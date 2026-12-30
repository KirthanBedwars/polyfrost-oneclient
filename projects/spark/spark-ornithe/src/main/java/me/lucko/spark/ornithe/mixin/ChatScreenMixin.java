

package me.lucko.spark.ornithe.mixin;

import me.lucko.spark.ornithe.plugin.OrnitheClientSparkPlugin;
import net.minecraft.client.gui.screen.game.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {

    @Shadow private List<String> messageHistory;

    @Inject(method = "goThroughHistory(Ljava/lang/String;Ljava/lang/String;)V", at = @At("HEAD"), cancellable = true)
    private void spark$onRequestSuggestions(String text, String word, CallbackInfo ci) {
        List<String> suggestions = OrnitheClientSparkPlugin.onTabComplete(text);
        if (suggestions != null) {
            for (String suggestion : suggestions) {
                if (!suggestion.isEmpty()) {
                    this.messageHistory.add(suggestion);
                }
            }
            ci.cancel();
        }
    }

}
