
package org.spongepowered.asm.transformers;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.spongepowered.asm.mixin.transformer.ClassInfo;

/**
 * ClassWriter which resolves common superclasses using Mixin's metadata instead
 * of calling Class.forName
 */
public class MixinClassWriter extends ClassWriter {

    public MixinClassWriter(int flags) {
        super(flags);
    }

    public MixinClassWriter(ClassReader classReader, int flags) {
        super(classReader, flags);
    }

    /* (non-Javadoc)
     * @see org.objectweb.asm.ClassWriter#getCommonSuperClass(java.lang.String,
     *      java.lang.String)
     */
    @Override
    protected String getCommonSuperClass(final String type1, final String type2) {
        return ClassInfo.getCommonSuperClass(type1, type2).getName();
    }

}
