package ankiconnect.media.request;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * The source bytes of a media file to store: inline base64 data, a path on the Anki host, or an
 * HTTP(S) URL. Exactly one of the three is set.
 *
 * @param data the file bytes, base64-encoded, or {@code null}
 * @param path the path on the Anki host, or {@code null}
 * @param url the HTTP(S) URL, or {@code null}
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record MediaSource(String data, String path, String url) {

    public MediaSource {
        int sources = (data != null ? 1 : 0) + (path != null ? 1 : 0) + (url != null ? 1 : 0);
        if (sources != 1) {
            throw new IllegalStateException("Exactly one of data, path, or url must be set");
        }
    }

    /**
     * Creates a source from inline base64 data.
     */
    public static MediaSource fromBase64(String data) {
        Objects.requireNonNull(data, "data must not be null");
        return new MediaSource(data, null, null);
    }

    /**
     * Creates a source from a path on the Anki host.
     */
    public static MediaSource fromPath(String path) {
        Objects.requireNonNull(path, "path must not be null");
        return new MediaSource(null, path, null);
    }

    /**
     * Creates a source from an HTTP(S) URL.
     */
    public static MediaSource fromUrl(String url) {
        Objects.requireNonNull(url, "url must not be null");
        return new MediaSource(null, null, url);
    }
}