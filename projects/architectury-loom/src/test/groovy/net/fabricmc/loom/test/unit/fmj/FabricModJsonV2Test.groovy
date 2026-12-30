

package net.fabricmc.loom.test.unit.fmj

import com.google.gson.Gson
import com.google.gson.JsonObject
import org.intellij.lang.annotations.Language
import spock.lang.Specification

import net.fabricmc.loom.util.Constants
import net.fabricmc.loom.util.fmj.FabricModJsonFactory
import net.fabricmc.loom.util.fmj.FabricModJsonSource
import net.fabricmc.loom.util.fmj.ModEnvironment

class FabricModJsonV2Test extends Specification {
	@Language("json")
	static String JSON = """
{
	"schemaVersion": 2,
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
		{
		  "config": "test.server.mixins.json",
		  "environment": "server"
		},
		"test.mixins.json"
	],
	"classTweakers": [
		{
		  "config": "client.ct",
		  "environment": "client"
		},
		{
		  "config": "server.ct",
		  "environment": "server"
		},
		"universal.ct"
	],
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
		fmj.version == 2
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
		new ArrayList<>(fmj.mixinConfigurations).sort() == [
			"test.client.mixins.json",
			"test.server.mixins.json",
			"test.mixins.json"
		].sort()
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

	def "class tweakers"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.getClassTweakers() == [
			"client.ct": ModEnvironment.CLIENT,
			"server.ct": ModEnvironment.SERVER,
			"universal.ct": ModEnvironment.UNIVERSAL
		]
	}

	def "hash code"() {
		given:
		def mockSource = Mock(FabricModJsonSource)
		when:
		def fmj = FabricModJsonFactory.create(JSON_OBJECT, mockSource)
		then:
		fmj.hashCode() == 930565978
	}
}
