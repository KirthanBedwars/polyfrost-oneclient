

package net.fabricmc.loom.configuration.providers.forge.mcpconfig;

import java.util.List;
import java.util.Map;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/**
 * Data extracted from the MCPConfig JSON file.
 *
 * @param version      the Minecraft version - the value of the {@code version} property
 * @param data         the value of the {@code data} property
 * @param mappingsPath the path to srg mappings inside the MCP zip
 * @param official     the value of the {@code official} property
 * @param steps        the MCP step definitions by environment type
 * @param functions    the MCP function definitions by name
 */
public record McpConfigData(
		String version,
		JsonObject data,
		String mappingsPath,
		boolean official,
		Map<String, List<McpConfigStep>> steps,
		Map<String, McpConfigFunction> functions
) {
	public static McpConfigData fromJson(JsonObject json) {
		String version = json.get("version").getAsString();
		JsonObject data = json.getAsJsonObject("data");
		String mappingsPath = data.get("mappings").getAsString();
		boolean official = json.has("official") && json.getAsJsonPrimitive("official").getAsBoolean();

		JsonObject stepsJson = json.getAsJsonObject("steps");
		ImmutableMap.Builder<String, List<McpConfigStep>> stepsBuilder = ImmutableMap.builder();

		for (String key : stepsJson.keySet()) {
			ImmutableList.Builder<McpConfigStep> stepListBuilder = ImmutableList.builder();

			for (JsonElement child : stepsJson.getAsJsonArray(key)) {
				stepListBuilder.add(McpConfigStep.fromJson(child.getAsJsonObject()));
			}

			stepsBuilder.put(key, stepListBuilder.build());
		}

		JsonObject functionsJson = json.getAsJsonObject("functions");
		ImmutableMap.Builder<String, McpConfigFunction> functionsBuilder = ImmutableMap.builder();

		for (String key : functionsJson.keySet()) {
			functionsBuilder.put(key, McpConfigFunction.fromJson(functionsJson.getAsJsonObject(key)));
		}

		return new McpConfigData(version, data, mappingsPath, official, stepsBuilder.build(), functionsBuilder.build());
	}
}
