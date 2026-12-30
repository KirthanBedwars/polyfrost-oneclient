

package net.fabricmc.loom.test.integration.buildSrc.remapext

import javax.inject.Inject

import org.gradle.api.provider.MapProperty
import org.objectweb.asm.ClassVisitor

import net.fabricmc.loom.api.remapping.RemapperContext
import net.fabricmc.loom.api.remapping.RemapperExtension
import net.fabricmc.loom.api.remapping.RemapperParameters
import net.fabricmc.loom.util.Constants

abstract class TestRemapperExtension implements RemapperExtension<Params> {
	final Params parameters

	@Inject
	TestRemapperExtension(Params parameters) {
		this.parameters = parameters
	}

	@Override
	ClassVisitor insertVisitor(String className, RemapperContext remapperContext, ClassVisitor classVisitor) {
		def replacements = parameters.replacements.get()
		return new StringReplacementClassVisitor(Constants.ASM_VERSION, classVisitor, replacements)
	}

	interface Params extends RemapperParameters {
		MapProperty<String, String> getReplacements()
	}
}
