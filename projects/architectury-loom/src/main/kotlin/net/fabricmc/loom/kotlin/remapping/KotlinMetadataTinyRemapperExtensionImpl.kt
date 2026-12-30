

package net.fabricmc.loom.kotlin.remapping

import net.fabricmc.loom.util.kotlin.KotlinMetadataTinyRemapperExtension
import net.fabricmc.tinyremapper.TinyRemapper
import net.fabricmc.tinyremapper.api.TrClass
import org.objectweb.asm.ClassVisitor

object KotlinMetadataTinyRemapperExtensionImpl : KotlinMetadataTinyRemapperExtension {
    override fun insertApplyVisitor(
        cls: TrClass,
        next: ClassVisitor?,
    ): ClassVisitor {
        return KotlinMetadataRemappingClassVisitor(cls.environment.remapper, next)
    }

    override fun attach(builder: TinyRemapper.Builder) {
        builder.extraPreApplyVisitor(this)
    }
}
