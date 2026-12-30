

package me.lucko.spark.common.util;

import com.google.protobuf.AbstractMessageLite;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.zip.GZIPOutputStream;

/**
 * Utility for posting content to bytebin.
 *
 * @see <a href="https://github.com/lucko/bytebin">https://github.com/lucko/bytebin</a>
 */
public class BytebinClient {

    /** The bytebin URL */
    private final String url;
    /** The client user agent */
    private final String userAgent;

    public BytebinClient(String url, String userAgent) {
        this.url = url + (url.endsWith("/") ? "" : "/");
        this.userAgent = userAgent;
    }

    private Content postContent(String contentType, Consumer<OutputStream> consumer, String userAgentExtra) throws IOException {
        String userAgent = userAgentExtra != null
                ? this.userAgent + "/" + userAgentExtra
                : this.userAgent;

        URL url = new URL(this.url + "post");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        try {
            connection.setConnectTimeout((int) TimeUnit.SECONDS.toMillis(10));
            connection.setReadTimeout((int) TimeUnit.SECONDS.toMillis(10));

            connection.setDoOutput(true);
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", contentType);
            connection.setRequestProperty("User-Agent", userAgent);
            connection.setRequestProperty("Content-Encoding", "gzip");

            connection.connect();
            try (OutputStream output = connection.getOutputStream()) {
                consumer.accept(output);
            }

            String key = connection.getHeaderField("Location");
            if (key == null) {
                throw new IllegalStateException("Key not returned");
            }
            return new Content(key);
        } finally {
            connection.getInputStream().close();
            connection.disconnect();
        }
    }

    public Content postContent(AbstractMessageLite<?, ?> proto, String contentType, String userAgentExtra) throws IOException {
        return postContent(contentType, outputStream -> {
            try (OutputStream out = new GZIPOutputStream(outputStream)) {
                proto.writeTo(out);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }, userAgentExtra);
    }

    public Content postContent(AbstractMessageLite<?, ?> proto, String contentType) throws IOException {
        return postContent(proto, contentType, null);
    }

    public static final class Content {
        private final String key;

        Content(String key) {
            this.key = key;
        }

        public String key() {
            return this.key;
        }
    }

}
