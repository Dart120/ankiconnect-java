package ankiconnect.media.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A media file's bytes.
 *
 * @param filename the media filename
 * @param data the file bytes, base64-encoded
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record MediaContent(String filename, String data) {
}