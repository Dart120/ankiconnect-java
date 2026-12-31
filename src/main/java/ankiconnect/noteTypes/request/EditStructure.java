package ankiconnect.noteTypes.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code noteTypes.editStructure}: apply ordered structural edits to a note type
 * and persist once. Edits are validated on a copy before saving; removing the last field or
 * template is rejected.
 *
 * @param noteType the note type to edit, by id or name
 * @param edits the structural edits to apply, in order
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record EditStructure(Reference noteType, List<StructureEdit> edits, SessionId session) {

    public EditStructure {
        Objects.requireNonNull(noteType, "noteType must not be null");
        Objects.requireNonNull(edits, "edits must not be null");
        if (edits.isEmpty()) {
            throw new IllegalStateException("edits cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static EditStructure of(Reference noteType, List<StructureEdit> edits) {
        return new EditStructure(noteType, edits, null);
    }

    public EditStructure withSession(SessionId session) {
        return new EditStructure(noteType, edits, session);
    }
}