
package org.spongepowered.asm.util;

import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;

/**
 * Utility class for working with method and field handles
 */
public final class Handles {
    
    private static final int[] H_OPCODES = {
        0,                          // invalid
        Opcodes.GETFIELD,           // H_GETFIELD
        Opcodes.GETSTATIC,          // H_GETSTATIC
        Opcodes.PUTFIELD,           // H_PUTFIELD
        Opcodes.PUTSTATIC,          // H_PUTSTATIC
        Opcodes.INVOKEVIRTUAL,      // H_INVOKEVIRTUAL
        Opcodes.INVOKESTATIC,       // H_INVOKESTATIC
        Opcodes.INVOKESPECIAL,      // H_INVOKESPECIAL
        Opcodes.INVOKESPECIAL,      // H_NEWINVOKESPECIAL
        Opcodes.INVOKEINTERFACE     // H_INVOKEINTERFACE
    };

    private Handles() {
    }

    public static boolean isField(Handle handle) {
        switch (handle.getTag()) {
            case Opcodes.H_INVOKEVIRTUAL:
            case Opcodes.H_INVOKESTATIC:
            case Opcodes.H_INVOKEINTERFACE:
            case Opcodes.H_INVOKESPECIAL:
            case Opcodes.H_NEWINVOKESPECIAL:
                return false;
            case Opcodes.H_GETFIELD:
            case Opcodes.H_GETSTATIC:
            case Opcodes.H_PUTFIELD:
            case Opcodes.H_PUTSTATIC:
                return true;
            default:
                throw new IllegalArgumentException("Invalid tag " + handle.getTag() + " for method handle " + handle + ".");
        }
    }

    public static int opcodeFromTag(int tag) {
        return (tag >= 0 && tag < Handles.H_OPCODES.length) ? Handles.H_OPCODES[tag] : 0;
    }
    
    public static int tagFromOpcode(int opcode) {
        for (int tag = 1; tag < Handles.H_OPCODES.length; tag++) {
            if (Handles.H_OPCODES[tag] == opcode) {
                return tag;
            }
        }
        return 0;
    }

}
