package ankiconnect.packages.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The result of a package export.
 *
 * @param path the path of the exported {@code .apkg} file on the Anki host
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ExportResult(String path) {
}