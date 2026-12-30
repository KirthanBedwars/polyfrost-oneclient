

package net.fabricmc.loom.util;

import groovy.lang.Closure;
import org.gradle.api.Action;

public record ClosureAction<T>(Closure closure) implements Action<T> {
	@Override
	public void execute(T t) {
		closure.setDelegate(t);
		closure.call(t);
	}
}
