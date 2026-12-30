

package net.fabricmc.loom.decompilers.cache;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;

/**
 * Write a RIFF chunk to a file channel
 *
 * <p>Works by writing the chunk header and then reserving space for the chunk size.
 * The chunk size is then written after the chunk data has been written.
 */
public class RiffChunk implements AutoCloseable {
	private final long position;
	private final FileChannel fileChannel;

	public RiffChunk(String id, FileChannel fileChannel) throws IOException {
		if (id.length() != 4) {
			throw new IllegalArgumentException("ID must be 4 characters long");
		}

		// Write the chunk header and reserve space for the chunk size
		fileChannel.write(ByteBuffer.wrap(id.getBytes(StandardCharsets.US_ASCII)));
		this.position = fileChannel.position();
		fileChannel.write(ByteBuffer.allocate(4));

		// Store the position and file channel for later use
		this.fileChannel = fileChannel;
	}

	@Override
	public void close() throws IOException {
		long endPosition = fileChannel.position();
		long chunkSize = endPosition - position - 4;

		if (chunkSize > Integer.MAX_VALUE) {
			throw new IOException("Chunk size is too large");
		}

		fileChannel.position(position);
		fileChannel.write(ByteBuffer.allocate(Integer.BYTES).putInt((int) (chunkSize)).flip());
		fileChannel.position(endPosition);
	}
}
