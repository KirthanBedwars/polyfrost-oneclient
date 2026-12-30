

package net.fabricmc.loom.test.unit.fmj

import com.google.gson.Gson
import com.google.gson.JsonObject
import org.intellij.lang.annotations.Language
import spock.lang.Specification

import net.fabricmc.loom.util.Constants
import net.fabricmc.loom.util.fmj.FabricModJsonFactory
import net.fabricmc.loom.util.fmj.FabricModJsonSource

class FabricModJsonV0Test extends Specification {
	// I think this is the old v0 format ¯\_(ツ)_/¯
	@Language("json")
	static String JSON = """
{
	"id": "example-mod-id",
	"name": "Example mod name for testing",
	"version": "1.0.0",
	"side": "universal",
	"initializers": [
	],
	"mixins": {
		"client": "mixins.client.json",
		"common": [
			"mixins.common.json"
		]
	}
}
"""

	static JsonObject JSON_OBJECT = new Gson().fromJson(JSON, JsonObject.class)

	def "version"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.version == 0
		fmj.modVersion == "1.0.0"
	}

	def "id"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.id == "example-mod-id"
	}

	def "mixins"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.mixinConfigurations == [
			"mixins.client.json",
			"mixins.common.json"
		]
	}

	// Not supported in this version
	def "injected interfaces"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		def jsonObject = fmj.getCustom(Constants.CustomModJsonKeys.INJECTED_INTERFACE)
		then:
		jsonObject == null
	}

	// Not supported in this version
	def "class tweaker"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.getClassTweakers() == [:]
	}

	def "hash code"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.hashCode() == 930565976
	}
}
