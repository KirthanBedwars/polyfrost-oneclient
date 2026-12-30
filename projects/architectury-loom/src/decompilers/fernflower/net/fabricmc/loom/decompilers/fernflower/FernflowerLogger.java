

package net.fabricmc.loom.decompilers.fernflower;

import java.io.IOException;

import org.jetbrains.java.decompiler.main.extern.IFernflowerLogger;

import net.fabricmc.loom.decompilers.LoomInternalDecompiler;

public class FernflowerLogger extends IFernflowerLogger {
	private final LoomInternalDecompiler.Logger logger;

	public FernflowerLogger(LoomInternalDecompiler.Logger logger) {
		this.logger = logger;
	}

	@Override
	public void writeMessage(String message, Severity severity) {
		if (message.contains("Inconsistent inner class entries for")) return;
		if (message.contains("Inconsistent generic signature in method")) return;
		System.err.println(message);
	}

	@Override
	public void writeMessage(String message, Severity severity, Throwable t) {
		writeMessage(message, severity);
	}

	private void write(String data) {
		try {
			logger.accept(data);
		} catch (IOException e) {
			throw new RuntimeException("Failed to log", e);
		}
	}

	@Override
	public void startReadingClass(String className) {
		write("Decompiling " + className);
	}

	@Override
	public void startClass(String className) {
		write("Decompiling " + className);
	}

	@Override
	public void startWriteClass(String className) {
		// Nope
	}

	@Override
	public void startMethod(String methodName) {
		// Nope
	}

	@Override
	public void endMethod() {
		// Nope
	}
}
