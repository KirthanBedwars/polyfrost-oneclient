

package org.polyfrost.overflowanimations.util

import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import net.minecraft.client.Minecraft
import net.minecraft.core.component.DataComponents
import net.minecraft.resources.FileToIdConverter
import net.minecraft.resources.Identifier
import net.minecraft.server.packs.resources.Resource
import net.minecraft.world.item.ItemStack
import java.lang.ref.WeakReference
import java.util.Optional

object ItemTransformOverrides {
    private val ITEM_DEFINITIONS = FileToIdConverter.json("items")
    private val MODELS = FileToIdConverter.json("models")
    private val cache = HashMap<String, HashMap<Identifier, CachedOverride>>()

    // A resource reload replaces every model, which invalidates the result. Weak so the old models can be collected.
    private class CachedOverride(model: Any, val overridden: Boolean) : WeakReference<Any>(model)

    internal fun cached(item: Identifier, context: String, model: Any): Boolean? {
        val entry = cache[context]?.get(item) ?: return null
        return if (entry.get() === model) entry.overridden else null
    }

    internal fun store(item: Identifier, context: String, model: Any, overridden: Boolean) {
        cache.getOrPut(context) { HashMap() }[item] = CachedOverride(model, overridden)
    }

    fun isOverridden(stack: ItemStack, context: String): Boolean {
        val id = stack.get(DataComponents.ITEM_MODEL) ?: return false
        val minecraft = Minecraft.getInstance()
        val model = minecraft.modelManager.getItemModel(id)
        cached(id, context, model)?.let { return it }

        val overridden = runCatching {
            //? if <26.3 {
            /*val vanilla = minecraft.vanillaPackResources.asProvider()
            *///?} else {
            val vanilla = minecraft.vanillaPackResources.asResourceManager()
            //?}
            val readVanilla = once { file -> vanilla.getResource(file).orElse(null)?.let(::read) }
            differsFromVanilla(
                id,
                context,
                { file ->
                    val resource = minecraft.resourceManager.getResource(file).orElse(null)
                    // most files aren't changed by any pack, so don't read those a second time
                    if (resource?.sourcePackId() == "vanilla") readVanilla(file) else resource?.let(::read)
                },
                readVanilla,
            )
        }.getOrDefault(false)
        store(id, context, model, overridden)
        return overridden
    }

    internal fun differsFromVanilla(
        item: Identifier,
        context: String,
        active: (Identifier) -> JsonObject?,
        vanilla: (Identifier) -> JsonObject?,
    ): Boolean {
        val vanillaTransforms = transforms(item, context, vanilla) ?: return false
        return transforms(item, context, active) != vanillaTransforms
    }

    private fun transforms(item: Identifier, context: String, read: (Identifier) -> JsonObject?): List<Map<String, JsonElement>>? {
        val definition = read(ITEM_DEFINITIONS.idToFile(item)) ?: return null
        // a compass lists each of its 32 models several times, and they all share their parents
        val readModel = once(read)
        return modelIds(definition).map { display(it, context, readModel) }
    }

    // files that don't exist are remembered too, since every flat item ends at the missing builtin/generated
    private fun once(read: (Identifier) -> JsonObject?): (Identifier) -> JsonObject? {
        val files = HashMap<Identifier, Optional<JsonObject>>()
        return { file -> files.getOrPut(file) { Optional.ofNullable(read(file)) }.orElse(null) }
    }

    private fun modelIds(json: JsonElement): List<Identifier> = when {
        json.isJsonArray -> json.asJsonArray.flatMap(::modelIds)

        json.isJsonObject -> json.asJsonObject.entrySet().flatMap { (key, value) ->
            if ((key == "model" || key == "base") && value.isJsonPrimitive) listOf(Identifier.parse(value.asString)) else modelIds(value)
        }

        else -> emptyList()
    }

    private fun display(model: Identifier, context: String, read: (Identifier) -> JsonObject?): Map<String, JsonElement> {
        val display = HashMap<String, JsonElement>()
        val visited = HashSet<Identifier>()
        var current: Identifier? = model
        while (current != null && visited.add(current)) {
            val json = read(MODELS.idToFile(current)) ?: break
            json.getAsJsonObject("display")?.entrySet()?.forEach { (key, value) ->
                if (key.startsWith(context)) display.putIfAbsent(key, value)
            }
            current = json.get("parent")?.asString?.let(Identifier::parse)
        }
        return display
    }

    private fun read(resource: Resource) = resource.openAsReader().use { JsonParser.parseReader(it).asJsonObject }
}
