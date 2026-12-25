package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The result of {@code notes.validate}.
 *
 * @param valid whether the note is valid
 * @param issues the issues found in the note
 * @param duplicateNoteIds the ids of existing notes that this note would duplicate
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Validation(boolean valid, List<Issue> issues, List<EntityId> duplicateNoteIds) {
}