

package net.fabricmc.loom.test.unit.processor.classes;

public interface FirstGenericInterface<T> {
	default T firstGenericInjectedMethod() {
		return null;
	}
}
