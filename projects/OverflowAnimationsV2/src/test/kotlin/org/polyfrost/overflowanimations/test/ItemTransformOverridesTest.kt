

package org.polyfrost.overflowanimations.test

//? if > 1.8.9 {
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import net.minecraft.resources.Identifier
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.polyfrost.overflowanimations.util.ItemTransformOverrides

class ItemTransformOverridesTest {
    private val sword = Identifier.parse("minecraft:sword")
    private val vanilla = mapOf(
        "items/sword.json" to """{"model":{"type":"minecraft:model","model":"minecraft:item/sword"}}""",
        "models/item/sword.json" to """{"parent":"minecraft:item/handheld","textures":{"layer0":"minecraft:item/sword"}}""",
        "models/item/handheld.json" to """{"display":{"firstperson_righthand":{"scale":[1,1,1]},"thirdperson_righthand":{"scale":[1,1,1]}}}""",
    )

    private fun reader(files: Map<String, String>): (Identifier) -> JsonObject? =
        { id -> files[id.path]?.let { JsonParser.parseString(it).asJsonObject } }

    private fun overridden(changes: Map<String, String>, context: String = "firstperson") =
        ItemTransformOverrides.differsFromVanilla(sword, context, reader(vanilla + changes), reader(vanilla))

    @Test
    fun `cached result only applies to the same model and context`() {
        val model = Any()
        ItemTransformOverrides.store(sword, "firstperson", model, true)
        assertEquals(true, ItemTransformOverrides.cached(sword, "firstperson", model))
        assertNull(ItemTransformOverrides.cached(sword, "thirdperson", model))
        assertNull(ItemTransformOverrides.cached(sword, "firstperson", Any()))
    }

    @Test
    fun `texture changes are not overrides`() {
        assertFalse(overridden(mapOf("models/item/sword.json" to """{"parent":"minecraft:item/handheld","textures":{"layer0":"pack:sword"}}""")))
    }

    @Test
    fun `display on the item model is an override`() {
        val model = """{"parent":"minecraft:item/handheld","display":{"firstperson_righthand":{"scale":[2,2,2]}}}"""
        assertTrue(overridden(mapOf("models/item/sword.json" to model)))
        assertFalse(overridden(mapOf("models/item/sword.json" to model), "thirdperson"))
    }

    @Test
    fun `display on a parent is an override`() {
        assertTrue(overridden(mapOf("models/item/handheld.json" to """{"display":{"firstperson_righthand":{"scale":[2,2,2]}}}""")))
    }

    @Test
    fun `items missing from vanilla are not overrides`() {
        assertFalse(ItemTransformOverrides.differsFromVanilla(Identifier.parse("minecraft:modded"), "firstperson", reader(vanilla), reader(vanilla)))
    }

    @Test
    fun `models shared by several frames are read once`() {
        val frames = """{"model":{"type":"minecraft:range_dispatch","entries":[{"model":{"model":"item/sword"}},{"model":{"model":"item/sword"}}]}}"""
        val handheld = """{"parent":"builtin/generated"}"""
        val files = vanilla + mapOf("items/sword.json" to frames, "models/item/handheld.json" to handheld)
        val reads = ArrayList<String>()
        ItemTransformOverrides.differsFromVanilla(sword, "firstperson", reader(files), { reads += it.path; reader(files)(it) })
        assertEquals(listOf("items/sword.json", "models/item/sword.json", "models/item/handheld.json", "models/builtin/generated.json"), reads)
    }

    @Test
    fun `parent cycles terminate`() {
        assertFalse(overridden(mapOf("models/item/handheld.json" to """{"parent":"minecraft:item/sword"}"""), "other"))
    }
}
//?}
