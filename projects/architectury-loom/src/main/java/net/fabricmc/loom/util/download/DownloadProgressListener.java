

package net.fabricmc.loom.util.download;

public interface DownloadProgressListener {
	void onStart();

	void onProgress(long bytesTransferred, long contentLength);

	void onEnd();

	DownloadProgressListener NONE = new DownloadProgressListener() {
		@Override
		public void onStart() {
		}

		@Override
		public void onProgress(long bytesTransferred, long contentLength) {
		}

		@Override
		public void onEnd() {
		}
	};
}
