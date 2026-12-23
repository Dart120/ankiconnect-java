package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Validation(boolean valid, List<Issue> issues, List<EntityId> duplicateNoteIds) {
}