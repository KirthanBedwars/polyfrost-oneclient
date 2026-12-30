

package org.polyfrost.defrost.api.v0.tweak.transform;

import org.objectweb.asm.tree.ClassNode;

import java.util.function.Consumer;
import java.util.function.Predicate;

public interface GameTransformer<T> {
    /**
     * @return a consumer of {@link ClassNode} to be transformed
     */
    Consumer<T> getTransformer();

    /**
     * @return a predicate that matches the target name of the class to transform
     */
    Predicate<String> getTargetPredicate();

    /**
     * @return the type of transformation this transformer performs
     */
    TransformationType getType();
}
