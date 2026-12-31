package ankiconnect.noteTypes.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code noteTypes.update}: change the nonstructural settings of a note type.
 *
 * @param noteType the note type to update, by id or name
 * @param patch the settings to change
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Update(Reference noteType, NoteTypePatch patch, SessionId session) {

    public Update {
        Objects.requireNonNull(noteType, "noteType must not be null");
        Objects.requireNonNull(patch, "patch must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Update of(Reference noteType, NoteTypePatch patch) {
        return new Update(noteType, patch, null);
    }

    public Update withSession(SessionId session) {
        return new Update(noteType, patch, session);
    }
}