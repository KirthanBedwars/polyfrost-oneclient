
package org.spongepowered.asm.util.asm;

import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.util.Bytecode;

/**
 * MethodVisitor with some extra convenience functionality
 */
public class MethodVisitorEx extends MethodVisitor {

    public MethodVisitorEx(MethodVisitor mv) {
        super(ASM.API_VERSION, mv);
    }

    /**
     * Visit a byte constant instruction. The most specific constant instruction
     * will be used where possible 
     * 
     * @param constant constant value to visit
     */
    public void visitConstant(byte constant) {
        if (constant > -2 && constant < 6) {
            this.visitInsn(Bytecode.CONSTANTS_INT[constant + 1]);
            return;
        }
        this.visitIntInsn(Opcodes.BIPUSH, constant);
    }
    
}
