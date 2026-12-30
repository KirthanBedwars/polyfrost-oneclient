

package net.fabricmc.loom.test.unit.processor.classes;

public interface SimpleInterface {
	default int injectedMethod() {
		return 123;
	}
}
