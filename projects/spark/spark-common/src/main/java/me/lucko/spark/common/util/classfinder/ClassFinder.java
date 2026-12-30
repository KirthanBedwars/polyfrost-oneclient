

package me.lucko.spark.common.util.classfinder;

import com.google.common.collect.ImmutableList;
import org.jspecify.annotations.Nullable;

public interface ClassFinder {

    /**
     * Creates a ClassFinder that combines the results of multiple other finders.
     *
     * @param finders the other class finders
     * @return the combined class finder
     */
    static ClassFinder combining(ClassFinder... finders) {
        return new CombinedClassFinder(ImmutableList.copyOf(finders));
    }

    /**
     * Attempts to find a class by name.
     *
     * @param className the name of the class
     * @return the class, if found
     */
    @Nullable Class<?> findClass(String className);

}
