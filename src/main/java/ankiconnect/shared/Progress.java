package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Progress information of a running operation.
 *
 * @param completed the number of finished sub-steps
 * @param total the total number of sub-steps, or {@code null} when unknown
 * @param message a human-readable progress message
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Progress(int completed, Integer total, String message) {
}