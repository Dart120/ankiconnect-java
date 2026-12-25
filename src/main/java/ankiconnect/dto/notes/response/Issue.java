package ankiconnect.dto.notes.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A single validation issue found in a note.
 *
 * @param type the type of the issue
 * @param message a human-readable description
 * @param field the field the issue relates to, or {@code null} if not field-specific
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Issue(String type, String message, String field) {
}