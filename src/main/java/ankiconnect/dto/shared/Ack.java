package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Acknowledgement of a mutation: whether anything actually changed.
 *
 * @param changed whether the operation changed any data
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Ack(boolean changed) {
}