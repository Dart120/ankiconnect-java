package ankiconnect.editors.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code editors.openNote}: open the note editor. Runs as an operation.
 *
 * @param noteId the note to open
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record OpenNote(EntityId noteId, SessionId session) {

    public OpenNote {
        Objects.requireNonNull(noteId, "noteId must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static OpenNote of(EntityId noteId) {
        return new OpenNote(noteId, null);
    }

    public OpenNote withSession(SessionId session) {
        return new OpenNote(noteId, session);
    }
}