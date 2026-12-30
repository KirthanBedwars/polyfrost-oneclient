

package me.lucko.spark.ornithe.smap;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.service.IClassBytecodeProvider;
import org.spongepowered.asm.service.MixinService;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public enum SourceDebugCache {
    ;

    private static final Map<String, SmapValue> CACHE = new ConcurrentHashMap<>();

    public static void put(String className, ClassNode node) {
        if (className == null || node == null) {
            return;
        }
        className = className.replace('/', '.');
        CACHE.put(className, SmapValue.of(node.sourceDebug));
    }

    public static String getSourceDebugInfo(String className) {
        SmapValue cached = CACHE.get(className);
        if (cached != null) {
            return cached.value();
        }

        try {
            IClassBytecodeProvider provider = MixinService.getService().getBytecodeProvider();
            ClassNode classNode = provider.getClassNode(className.replace('.', '/'));

            if (classNode != null) {
                put(className, classNode);
                return classNode.sourceDebug;
            }

        } catch (Exception e) {
        }

        CACHE.put(className, SmapValue.NULL);
        return null;
    }

    private static final class SmapValue {
        static final SmapValue NULL = new SmapValue(null);

        static SmapValue of(String value) {
            if (value == null) {
                return NULL;
            } else {
                return new SmapValue(value);
            }
        }

        private final String value;

        private SmapValue(String value) {
            this.value = value;
        }

        String value() {
            return this.value;
        }
    }

}
