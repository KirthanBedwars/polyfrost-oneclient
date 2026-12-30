

package me.lucko.spark.common.util.classfinder;

import org.jspecify.annotations.Nullable;

/**
 * Uses {@link Class#forName(String)} to find a class reference for given class names.
 */
public enum FallbackClassFinder implements ClassFinder {
    INSTANCE;

    @Override
    public @Nullable Class<?> findClass(String className) {
        try {
            return Class.forName(className);
        } catch (Throwable e) {
            return null;
        }
    }

}
