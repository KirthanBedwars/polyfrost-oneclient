

package net.fabricmc.loom.util.service;

public final class ScopedSharedServiceManager extends SharedServiceManager implements AutoCloseable {
	public ScopedSharedServiceManager() {
	}

	@Override
	public void close() {
		onFinish();
	}
}
