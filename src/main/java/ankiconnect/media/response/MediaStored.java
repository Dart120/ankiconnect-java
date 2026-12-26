package ankiconnect.media.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The result of a media store.
 *
 * @param filename the stored filename, or {@code null} when the store was skipped
 * @param status whether the file was stored or skipped
 * @param sha256 the SHA-256 digest of the stored bytes, hex-encoded
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record MediaStored(String filename, MediaStoreStatus status, String sha256) {
}