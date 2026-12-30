

package org.spongepowered.asm.lib.tree;

import java.util.Collections;
import java.util.List;

import org.spongepowered.asm.lib.ClassVisitor;
import org.spongepowered.asm.mixin.throwables.CompanionPluginError;

//CHECKSTYLE:OFF

/**
 * Compatibility shim for <tt>IMixinConfigPlugin</tt>. Some of the basic fields
 * are stubbed out so that (for example) simple uses of <tt>classNode.name</tt>
 * will still work but any attempt to <em>write</em> to a field will fail and
 * any access to fields or methods will raise an error which can be caught by
 * the PluginHandle and marshalled to a useful(ish) error message.
 * 
 * <p>This is mainly provided so that mixin companions compiled for 0.7.x will
 * still work with 0.8 but will only crash if they access members of the
 * ClassNode provided in <tt>preApply</tt> and <tt>postApply</tt> (which they
 * might not). This provides a small degree of backward compatibility, or at
 * least as much as is possible without running everything through a transformer
 * to change the renamed ASM references to native ASM classes.</p> 
 */
public class ClassNode extends ClassVisitor {
    
    public final int version;
    public final int access;

    public final String name;
    public final String signature;

    public final String superName;

    public final List<String> interfaces;

    public final String sourceFile;
    public final String sourceDebug;

    public final String outerClass;
    public final String outerMethod;
    public final String outerMethodDesc;

    public ClassNode(org.objectweb.asm.tree.ClassNode classNode) {
        this.version = classNode.version;
        this.access = classNode.access;

        this.name = classNode.name;
        this.signature = classNode.signature;

        this.superName = classNode.superName;
        this.interfaces = Collections.<String>unmodifiableList(classNode.interfaces);

        this.sourceFile = classNode.sourceFile;
        this.sourceDebug = classNode.sourceDebug;

        this.outerClass = classNode.outerClass;
        this.outerMethod = classNode.outerMethod;
        this.outerMethodDesc = classNode.outerMethodDesc;
    }

    public void check(final int api) {
        throw new CompanionPluginError("ClassNode.check");
    }

    public void accept(final ClassVisitor cv) {
        throw new CompanionPluginError("ClassNode.accept");
    }
    
}
