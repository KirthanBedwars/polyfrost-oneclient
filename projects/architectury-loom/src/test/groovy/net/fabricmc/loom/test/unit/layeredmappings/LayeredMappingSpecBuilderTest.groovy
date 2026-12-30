

package net.fabricmc.loom.test.unit.layeredmappings

import net.fabricmc.loom.configuration.providers.mappings.LayeredMappingSpec
import net.fabricmc.loom.configuration.providers.mappings.LayeredMappingSpecBuilderImpl
import net.fabricmc.loom.configuration.providers.mappings.file.FileMappingsSpec
import net.fabricmc.loom.configuration.providers.mappings.intermediary.IntermediaryMappingsSpec
import net.fabricmc.loom.configuration.providers.mappings.mojmap.MojangMappingsSpec
import net.fabricmc.loom.configuration.providers.mappings.parchment.ParchmentMappingsSpec
import net.fabricmc.loom.configuration.providers.mappings.utils.MavenFileSpec
import net.fabricmc.loom.util.ClosureAction

class LayeredMappingSpecBuilderTest extends LayeredMappingsSpecification {
	def "simple mojmap" () {
		when:
		def spec = layered {
			officialMojangMappings()
		}
		def layers = spec.layers()
		then:
		layers.size() == 2
		spec.version == "layered+hash.40545"
		layers[0].class == IntermediaryMappingsSpec
		layers[1].class == MojangMappingsSpec
	}

	def "simple mojmap with parchment" () {
		when:
		def dep = "I like cake"
		def spec = layered() {
			officialMojangMappings()
			parchment(dep)
		}
		def layers = spec.layers()
		def parchment = layers[2] as ParchmentMappingsSpec
		then:
		spec.version == "layered+hash.864941508"
		layers.size() == 3
		layers[0].class == IntermediaryMappingsSpec
		layers[1].class == MojangMappingsSpec
		layers[2].class == ParchmentMappingsSpec
		(parchment.fileSpec() as MavenFileSpec).dependencyNotation() == "I like cake"
		parchment.removePrefix() == true
	}

	def "simple mojmap with parchment keep prefix" () {
		when:
		def spec = layered() {
			officialMojangMappings()
			parchment("I like cake") {
				it.removePrefix = false
			}
		}
		def layers = spec.layers()
		def parchment = layers[2] as ParchmentMappingsSpec
		then:
		spec.version == "layered+hash.864941514"
		layers.size() == 3
		layers[0].class == IntermediaryMappingsSpec
		layers[1].class == MojangMappingsSpec
		layers[2].class == ParchmentMappingsSpec
		(parchment.fileSpec() as MavenFileSpec).dependencyNotation() == "I like cake"
		parchment.removePrefix() == false
	}

	def "simple mojmap with parchment keep prefix alternate hash" () {
		when:
		def spec = layered {
			officialMojangMappings()
			parchment("I really like cake") {
				it.removePrefix = false
			}
		}
		def layers = spec.layers()
		def parchment = layers[2] as ParchmentMappingsSpec
		then:
		spec.version == "layered+hash.1143238383"
		layers.size() == 3
		layers[0].class == IntermediaryMappingsSpec
		layers[1].class == MojangMappingsSpec
		layers[2].class == ParchmentMappingsSpec
		(parchment.fileSpec() as MavenFileSpec).dependencyNotation() == "I really like cake"
		parchment.removePrefix() == false
	}

	def "yarn through file mappings"() {
		when:
		def spec = layered {
			mappings("net.fabricmc:yarn:1.18.1+build.1:v2")
		}
		def layers = spec.layers()
		then:
		spec.version == "layered+hash.1133958200"
		layers.size() == 2
		layers[0].class == IntermediaryMappingsSpec
		layers[1].class == FileMappingsSpec
		((layers[1] as FileMappingsSpec).fileSpec() as MavenFileSpec).dependencyNotation() == "net.fabricmc:yarn:1.18.1+build.1:v2"
	}

	LayeredMappingSpec layered(@DelegatesTo(LayeredMappingSpecBuilderImpl) Closure cl) {
		LayeredMappingSpecBuilderImpl builder = new LayeredMappingSpecBuilderImpl(null)
		new ClosureAction(cl).execute(builder)
		return builder.build()
	}
}
