

package net.fabricmc.loom.test.unit.fmj

import com.google.gson.Gson
import com.google.gson.JsonObject
import org.intellij.lang.annotations.Language
import spock.lang.Specification

import net.fabricmc.loom.util.Constants
import net.fabricmc.loom.util.fmj.FabricModJsonFactory
import net.fabricmc.loom.util.fmj.FabricModJsonSource
import net.fabricmc.loom.util.fmj.ModEnvironment

class FabricModJsonV1Test extends Specification {
	@Language("json")
	static String JSON = """
{
	"schemaVersion": 1,
	"id": "example-mod-id",
	"name": "Example mod name for testing",
	"version": "1.0.0",
	"environment": "client",
	"license": "Apache-2.0",
	"mixins": [
		{
		  "config": "test.client.mixins.json",
		  "environment": "client"
		},
		"test.mixins.json"
	],
	"accessWidener" : "modid.accesswidener",
	"custom": {
		"loom:injected_interfaces": {
		  "net/minecraft/class_123": ["net/test/TestClass"]
		}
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
		fmj.version == 1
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
			"test.client.mixins.json",
			"test.mixins.json"
		]
	}

	def "injected interfaces"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		def jsonObject = fmj.getCustom(Constants.CustomModJsonKeys.INJECTED_INTERFACE)
		then:
		jsonObject instanceof JsonObject
		jsonObject.has("net/minecraft/class_123")
	}

	def "access widener"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.getClassTweakers() == ["modid.accesswidener": ModEnvironment.UNIVERSAL]
	}

	def "hash code"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.hashCode() == 930565977
	}
}
