

package me.lucko.spark.fabric.smap;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.service.IClassBytecodeProvider;
import org.spongepowered.asm.service.MixinService;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Caches the lookup of class -> source debug info for classes loaded on the JVM.
 *
 * The {@link me.lucko.spark.fabric.plugin.FabricSparkMixinPlugin} also supplements this cache with
 * extra information as classes are exported.
 */
public enum SourceDebugCache {
    ;

    // class name -> smap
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
            // ignore
        }

        CACHE.put(className, SmapValue.NULL);
        return null;
    }

    private record SmapValue(String value) {
        static final SmapValue NULL = new SmapValue(null);

        static SmapValue of(String value) {
            if (value == null) {
                return NULL;
            } else {
                return new SmapValue(value);
            }
        }

    }

}
