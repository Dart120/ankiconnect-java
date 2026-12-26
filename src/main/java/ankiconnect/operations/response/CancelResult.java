package ankiconnect.operations.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The result of {@code operations.cancel}.
 *
 * @param requested whether cancellation was requested; already terminal operations return
 *                  {@code false}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record CancelResult(boolean requested) {
}