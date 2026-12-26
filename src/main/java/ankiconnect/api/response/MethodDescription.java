package ankiconnect.api.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One method entry of an {@code api.describe} result.
 *
 * @param name the method name, e.g. {@code "notes.create"}
 * @param available whether the method is available in the current runtime
 * @param reason why the method is unavailable, or {@code null} when it is available
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record MethodDescription(String name, boolean available, String reason) {
}