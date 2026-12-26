package ankiconnect.collection.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The final result of a {@code collection.checkIntegrity} operation.
 *
 * @param problems the problems found, as human-readable strings
 * @param repaired whether any problems were repaired
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record IntegrityResult(List<String> problems, boolean repaired) {
}