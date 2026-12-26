package ankiconnect.media.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The collection's media directory.
 *
 * @param path the directory path on the Anki host
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record MediaDirectory(String path) {
}