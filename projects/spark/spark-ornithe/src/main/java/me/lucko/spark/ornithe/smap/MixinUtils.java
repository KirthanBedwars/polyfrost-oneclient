

package me.lucko.spark.ornithe.smap;

import org.spongepowered.asm.mixin.transformer.Config;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public enum MixinUtils {
    ;

    private static final Map<String, Config> MIXIN_CONFIGS;

    static {
        Map<String, Config> configs;
        try {
            Field allConfigsField = Config.class.getDeclaredField("allConfigs");
            allConfigsField.setAccessible(true);

            //noinspection unchecked
            configs = (Map<String, Config>) allConfigsField.get(null);
        } catch (Exception e) {
            e.printStackTrace();
            configs = new HashMap<>();
        }
        MIXIN_CONFIGS = configs;
    }

    public static Map<String, Config> getMixinConfigs() {
        return MIXIN_CONFIGS;
    }
}
