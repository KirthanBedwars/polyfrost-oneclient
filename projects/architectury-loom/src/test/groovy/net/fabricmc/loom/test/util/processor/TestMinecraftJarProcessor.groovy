

package net.fabricmc.loom.test.util.processor

import java.nio.file.Path

import groovy.transform.Immutable

import net.fabricmc.loom.api.processor.MinecraftJarProcessor
import net.fabricmc.loom.api.processor.ProcessorContext
import net.fabricmc.loom.api.processor.SpecContext

@Immutable
class TestMinecraftJarProcessor implements MinecraftJarProcessor<Spec> {
	String input

	final String name = "TestProcessor"

	@Override
	Spec buildSpec(SpecContext context) {
		if (input == null) {
			return null
		}

		return new Spec(input)
	}

	@Immutable
	class Spec implements MinecraftJarProcessor.Spec {
		String input
	}

	@Override
	void processJar(Path jar, Spec spec, ProcessorContext context) throws IOException {
	}
}
