

package net.fabricmc.loom.configuration.providers.mappings.parchment;

import java.io.IOException;
import java.util.Locale;

import net.fabricmc.mappingio.MappingVisitor;
import net.fabricmc.mappingio.adapter.ForwardingMappingVisitor;

public final class ParchmentPrefixStripingMappingVisitor extends ForwardingMappingVisitor {
	protected ParchmentPrefixStripingMappingVisitor(MappingVisitor next) {
		super(next);
	}

	@Override
	public boolean visitMethodArg(int argPosition, int lvIndex, String srcName) throws IOException {
		return super.visitMethodArg(argPosition, lvIndex, stripMethodArg(srcName));
	}

	public static String stripMethodArg(String arg) {
		if (arg.length() > 1 && arg.startsWith("p") && Character.isUpperCase(arg.charAt(1))) {
			String a2 = arg.substring(1); // Remove p
			return a2.substring(0, 1).toLowerCase(Locale.ROOT) + a2.substring(1); // Make first char lowercase
		}

		return arg;
	}
}
