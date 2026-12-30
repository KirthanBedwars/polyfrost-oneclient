

package net.fabricmc.loom.test.integration.buildSrc.remapext

import org.objectweb.asm.ClassVisitor

import net.fabricmc.loom.api.remapping.RemapperContext
import net.fabricmc.loom.api.remapping.RemapperExtension
import net.fabricmc.loom.api.remapping.RemapperParameters
import net.fabricmc.loom.api.remapping.TinyRemapperExtension
import net.fabricmc.tinyremapper.TinyRemapper

class TestTinyRemapperExtension implements RemapperExtension<RemapperParameters.None>, TinyRemapperExtension {
	@Override
	ClassVisitor insertVisitor(String className, RemapperContext remapperContext, ClassVisitor classVisitor) {
		return classVisitor
	}

	TinyRemapper.AnalyzeVisitorProvider analyzeVisitorProvider = null
	TinyRemapper.ApplyVisitorProvider preApplyVisitor = null
	TinyRemapper.ApplyVisitorProvider PostApplyVisitor = null
}
