package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A count of entities affected by an operation.
 *
 * @param changedCount how many entities were changed
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Count(int changedCount) {
}