

package me.lucko.spark.common.util.classfinder;

import org.jspecify.annotations.Nullable;

import java.util.List;

class CombinedClassFinder implements ClassFinder {
    private final List<ClassFinder> finders;

    CombinedClassFinder(List<ClassFinder> finders) {
        this.finders = finders;
    }

    @Override
    public @Nullable Class<?> findClass(String className) {
        for (ClassFinder finder : this.finders) {
            Class<?> clazz = finder.findClass(className);
            if (clazz != null) {
                return clazz;
            }
        }
        return null;
    }
}
