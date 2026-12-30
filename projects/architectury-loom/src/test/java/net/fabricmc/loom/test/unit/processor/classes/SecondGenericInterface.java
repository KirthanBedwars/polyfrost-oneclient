

package net.fabricmc.loom.test.unit.processor.classes;

public interface SecondGenericInterface<T> {
	default T secondGenericInjectedMethod() {
		return null;
	}
}
