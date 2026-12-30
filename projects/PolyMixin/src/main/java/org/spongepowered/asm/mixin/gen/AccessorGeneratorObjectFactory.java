
package org.spongepowered.asm.mixin.gen;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException;
import org.spongepowered.asm.util.Bytecode;
import org.spongepowered.asm.util.Constants;

/**
 * Generator for factory methods (constructor invokers)
 */
public class AccessorGeneratorObjectFactory extends AccessorGeneratorMethodProxy {

    public AccessorGeneratorObjectFactory(AccessorInfo info) {
        super(info, true);
        if (!info.isStatic()) {
            throw new InvalidInjectionException(info.getMixin(), String.format("%s is invalid. Factory method must be static.", this.info));
        }
    }

    @Override
    public MethodNode generate() {
        int returnSize = this.returnType.getSize();
        // size includes return size x2 since we immediately DUP the value to invoke the ctor on it
        int size = Bytecode.getArgsSize(this.argTypes) + (returnSize * 2);
        MethodNode method = this.createMethod(size, size);
        
        String className = this.info.getClassNode().name;
        method.instructions.add(new TypeInsnNode(Opcodes.NEW, className));
        method.instructions.add(new InsnNode(returnSize == 1 ? Opcodes.DUP : Opcodes.DUP2));
        Bytecode.loadArgs(this.argTypes, method.instructions, 0);
        method.instructions.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, className, Constants.CTOR, this.targetMethod.desc, false));
        method.instructions.add(new InsnNode(Opcodes.ARETURN));

        return method;
    }

}
