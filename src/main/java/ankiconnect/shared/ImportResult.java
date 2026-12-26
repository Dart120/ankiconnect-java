package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The result of an import operation.
 *
 * @param completed whether the import completed
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ImportResult(boolean completed) {
}