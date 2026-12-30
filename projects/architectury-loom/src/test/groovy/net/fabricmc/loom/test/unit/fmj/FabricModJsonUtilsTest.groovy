

package net.fabricmc.loom.test.unit.fmj

import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import org.intellij.lang.annotations.Language
import spock.lang.Specification

import net.fabricmc.loom.util.fmj.FabricModJsonUtils

class FabricModJsonUtilsTest extends Specification {
	// Test that the schemaVersion is moved to the first position
	def "optimize FMJ"() {
		given:
		// Matches LoomGradlePlugin
		def gson = new GsonBuilder().setPrettyPrinting().create()
		def json = gson.fromJson(INPUT_FMJ, JsonObject.class)
		when:
		def outputJson = FabricModJsonUtils.optimizeFmj(json)
		def output = gson.toJson(outputJson)
		then:
		output == OUTPUT_FMJ
		true
	}

	// schemaVersion is not first
	@Language("json")
	static String INPUT_FMJ = """
{
  "id": "modid",
  "version": "1.0.0",
  "name": "Example mod",
  "description": "This is an example description! Tell everyone what your mod is about!",
  "license": "CC0-1.0",
  "icon": "assets/modid/icon.png",
  "environment": "*",
  "entrypoints": {
    "main": [
      "com.example.ExampleMod"
    ],
    "client": [
      "com.example.ExampleModClient"
    ]
  },
  "schemaVersion": 1,
  "mixins": [
    "modid.mixins.json",
    {
      "config": "modid.client.mixins.json",
      "environment": "client"
    }
  ],
  "depends": {
    "fabricloader": "\\u003e\\u003d0.15.0",
    "minecraft": "~1.20.4",
    "java": "\\u003e\\u003d17",
    "fabric-api": "*"
  },
  "suggests": {
    "another-mod": "*"
  }
}

""".trim()

	// schemaVersion is first, everything else is unchanged
	@Language("json")
	static String OUTPUT_FMJ = """
{
  "schemaVersion": 1,
  "id": "modid",
  "version": "1.0.0",
  "name": "Example mod",
  "description": "This is an example description! Tell everyone what your mod is about!",
  "license": "CC0-1.0",
  "icon": "assets/modid/icon.png",
  "environment": "*",
  "entrypoints": {
    "main": [
      "com.example.ExampleMod"
    ],
    "client": [
      "com.example.ExampleModClient"
    ]
  },
  "mixins": [
    "modid.mixins.json",
    {
      "config": "modid.client.mixins.json",
      "environment": "client"
    }
  ],
  "depends": {
    "fabricloader": "\\u003e\\u003d0.15.0",
    "minecraft": "~1.20.4",
    "java": "\\u003e\\u003d17",
    "fabric-api": "*"
  },
  "suggests": {
    "another-mod": "*"
  }
}

""".trim()
}
