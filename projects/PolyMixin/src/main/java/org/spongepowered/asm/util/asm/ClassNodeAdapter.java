
package org.spongepowered.asm.util.asm;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.objectweb.asm.tree.ClassNode;

/**
 * Adapter for ClassNode to access members added after ASM 5 
 */
public final class ClassNodeAdapter {
    
    private static final String NEST_HOST_FIELD = "nestHostClass";
    private static final String NEST_MEMBERS_FIELD = "nestMembers";
    private static final String EXPERIMENTAL_SUFFIX = "Experimental";
    
    private static final Field fdNestHost = ClassNodeAdapter.getField(ClassNodeAdapter.NEST_HOST_FIELD);
    private static final Field fdNestMembers = ClassNodeAdapter.getField(ClassNodeAdapter.NEST_MEMBERS_FIELD);
    
    private static boolean notSupported = false;
    
    private ClassNodeAdapter() {
    }
    
    public static String getNestHostClass(ClassNode classNode) {
        if (ASM.isAtLeastVersion(7)) {
            return classNode.nestHostClass;
        }
        
        if (ClassNodeAdapter.fdNestHost == null || ClassNodeAdapter.notSupported) {
            return null;
        }
        
        try {
            return (String)ClassNodeAdapter.fdNestHost.get(classNode);
        } catch (ReflectiveOperationException ex) {
            ClassNodeAdapter.notSupported = true;
            return null;
        }
    }
    
    public static void setNestHostClass(ClassNode classNode, String nestHostClass) {
        if (ASM.isAtLeastVersion(7)) {
            classNode.nestHostClass = nestHostClass;
        }
        
        if (ClassNodeAdapter.fdNestHost == null || ClassNodeAdapter.notSupported) {
            return;
        }
        
        try {
            ClassNodeAdapter.fdNestHost.set(classNode, nestHostClass);
        } catch (ReflectiveOperationException ex) {
            ClassNodeAdapter.notSupported = true;
        }
    }
    
    @SuppressWarnings("unchecked")
    public static List<String> getNestMembers(ClassNode classNode) {
        if (ASM.isAtLeastVersion(7)) {
            return classNode.nestMembers;
        }
        
        if (ClassNodeAdapter.fdNestMembers == null || ClassNodeAdapter.notSupported) {
            return null;
        }
        
        try {
            return (List<String>)ClassNodeAdapter.fdNestMembers.get(classNode);
        } catch (ReflectiveOperationException ex) {
            ClassNodeAdapter.notSupported = true;
            return null;
        }
    }
    
    public static List<String> getNestMembersAsList(ClassNode classNode) {
        List<String> nestMembers = ClassNodeAdapter.getNestMembers(classNode);
        if (nestMembers == null) {
            nestMembers = new ArrayList<String>();
            ClassNodeAdapter.setNestMembers(classNode, nestMembers);
        }
        return nestMembers;
    }
    
    public static void setNestMembers(ClassNode classNode, List<String> nestMembers) {
        if (ASM.isAtLeastVersion(7)) {
            classNode.nestMembers = nestMembers;
            return;
        }
        
        if (ClassNodeAdapter.fdNestMembers == null || ClassNodeAdapter.notSupported) {
            return;
        }
        
        try {
            ClassNodeAdapter.fdNestMembers.set(classNode, nestMembers);
        } catch (ReflectiveOperationException ex) {
            ClassNodeAdapter.notSupported = true;
        }
    }

    private static Field getField(String fieldBaseName) {
        try {
            return ClassNode.class.getDeclaredField(fieldBaseName);
        } catch (NoSuchFieldException ex) {
            try {
                return ClassNode.class.getDeclaredField(fieldBaseName + ClassNodeAdapter.EXPERIMENTAL_SUFFIX);
            } catch (NoSuchFieldException ex1) {
                ClassNodeAdapter.notSupported = true;
            }
        }
        return null;
    }

}
