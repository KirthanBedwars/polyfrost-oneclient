

package net.fabricmc.loom.configuration.providers.forge;

import com.mojang.serialization.Codec;

/**
 * A string or a variable in a Forge configuration file, or an MCPConfig step or function.
 */
public sealed interface ConfigValue {
	/**
	 * The variable that refers to the current MCP step's output path.
	 */
	String OUTPUT = "output";
	/**
	 * A suffix that is appended to the name of an MCP step to get its output path.
	 */
	String PREVIOUS_OUTPUT_SUFFIX = "Output";
	/**
	 * The variable that refers to a log file for the MCP executor.
	 */
	String LOG = "log";

	Codec<ConfigValue> CODEC = Codec.STRING.xmap(ConfigValue::of, configValue -> {
		if (configValue instanceof Constant constant) {
			return constant.value();
		} else if (configValue instanceof Variable variable) {
			return "{" + variable.name() + "}";
		}

		throw new IllegalArgumentException("Unmatched config value");
	});

	String resolve(Resolver variableResolver);

	static ConfigValue of(String str) {
		if (str.startsWith("{") && str.endsWith("}")) {
			return new Variable(str.substring(1, str.length() - 1));
		}

		return new Constant(str);
	}

	@FunctionalInterface
	interface Resolver {
		String resolve(Variable variable);
	}

	record Constant(String value) implements ConfigValue {
		@Override
		public String resolve(Resolver variableResolver) {
			return value;
		}
	}

	record Variable(String name) implements ConfigValue {
		@Override
		public String resolve(Resolver variableResolver) {
			return variableResolver.resolve(this);
		}
	}
}
