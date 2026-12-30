

package org.polyfrost.defrost.api.v0.tweak.transform;

import org.objectweb.asm.tree.ClassNode;

import java.util.jar.Manifest;

/**
 * @since 0.0.1
 */
public enum TransformationType {
    CLASS(ClassNode.class),
    RESOURCE(byte[].class),
    PACKAGE(Package.class),
    MANIFEST(Manifest.class),
    ;

    private final Class<?> type;

    TransformationType(Class<?> type) {
        this.type = type;
    }

    public Class<?> getTargetType() {
        return type;
    }
}
