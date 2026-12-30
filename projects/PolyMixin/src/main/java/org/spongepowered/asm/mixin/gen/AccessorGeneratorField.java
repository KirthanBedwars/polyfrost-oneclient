
package org.spongepowered.asm.mixin.gen;

import org.objectweb.asm.Type;
import org.objectweb.asm.tree.FieldNode;
import org.spongepowered.asm.util.Bytecode;

/**
 * Accessor generator for field accessors
 */
public abstract class AccessorGeneratorField extends AccessorGenerator {
    
    /**
     * The target field, identified by the accessor info
     */
    protected final FieldNode targetField;
    
    /**
     * The type of the target member
     */
    protected final Type targetType;

    public AccessorGeneratorField(AccessorInfo info) {
        super(info, Bytecode.isStatic(info.getTargetField()));
        this.targetField = info.getTargetField();
        this.targetType = info.getTargetFieldType();
        this.checkModifiers();
    }

}
