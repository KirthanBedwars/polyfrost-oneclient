

package net.fabricmc.loom.configuration.accesswidener;

import java.io.IOException;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.accesswidener.AccessWidenerVisitor;
import net.fabricmc.loom.util.LazyCloseable;
import net.fabricmc.loom.util.fmj.ModEnvironment;
import net.fabricmc.tinyremapper.TinyRemapper;

public interface AccessWidenerEntry {
	ModEnvironment environment();

	/**
	 * @return The mod id to be used in {@link TransitiveAccessWidenerMappingsProcessor} or null when this entry does not contain transitive entries.
	 */
	@Nullable
	String mappingId();

	String getSortKey();

	void read(AccessWidenerVisitor visitor, LazyCloseable<TinyRemapper> remapper) throws IOException;
}
