

package net.fabricmc.loom.test.unit.providers

import java.nio.file.Path
import java.util.jar.Attributes
import java.util.jar.Manifest

import spock.lang.Specification
import spock.lang.TempDir

import net.fabricmc.loom.configuration.providers.mappings.tiny.TinyJarInfo
import net.fabricmc.loom.util.ZipUtils

class TinyJarInfoTest extends Specification {
	@TempDir
	Path tempDir
	Path v1MappingsJar
	Path v2MappingsJar

	def setup() {
		v1MappingsJar = tempDir.resolve('mappings-v1.jar')
		v2MappingsJar = tempDir.resolve('mappings-v2.jar')
		ZipUtils.add(v1MappingsJar, 'mappings/mappings.tiny', 'v1\tintermediary\tnamed\n')
		ZipUtils.add(v2MappingsJar, 'mappings/mappings.tiny', 'tiny\t2\t0\tintermediary\tnamed\n')
	}

	def "v1 without minecraft version"() {
		when:
		def jarInfo = TinyJarInfo.get(v1MappingsJar)

		then:
		jarInfo == new TinyJarInfo(false, Optional.empty())
	}

	def "v2 without minecraft version"() {
		when:
		def jarInfo = TinyJarInfo.get(v2MappingsJar)

		then:
		jarInfo == new TinyJarInfo(true, Optional.empty())
	}

	def "v1 with minecraft version"() {
		setup:
		def manifest = new Manifest()
		manifest.mainAttributes.put(Attributes.Name.MANIFEST_VERSION, '1.0')
		manifest.mainAttributes.putValue('Minecraft-Version-Id', '18w50a')
		def out = new ByteArrayOutputStream()
		manifest.write(out)
		ZipUtils.add(v1MappingsJar, 'META-INF/MANIFEST.MF', out.toByteArray())

		when:
		def jarInfo = TinyJarInfo.get(v1MappingsJar)

		then:
		jarInfo == new TinyJarInfo(false, Optional.of('18w50a'))
	}

	def "v2 with minecraft version"() {
		setup:
		def manifest = new Manifest()
		manifest.mainAttributes.put(Attributes.Name.MANIFEST_VERSION, '1.0')
		manifest.mainAttributes.putValue('Minecraft-Version-Id', '18w50a')
		def out = new ByteArrayOutputStream()
		manifest.write(out)
		ZipUtils.add(v2MappingsJar, 'META-INF/MANIFEST.MF', out.toByteArray())

		when:
		def jarInfo = TinyJarInfo.get(v2MappingsJar)

		then:
		jarInfo == new TinyJarInfo(true, Optional.of('18w50a'))
	}
}
