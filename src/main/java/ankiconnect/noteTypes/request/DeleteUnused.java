package ankiconnect.noteTypes.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code noteTypes.deleteUnused}: delete only the explicitly selected note types
 * whose use count is zero.
 *
 * @param noteTypes the note types to delete if unused
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DeleteUnused(List<Reference> noteTypes, SessionId session) {

    public DeleteUnused {
        Objects.requireNonNull(noteTypes, "noteTypes must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static DeleteUnused of(List<Reference> noteTypes) {
        return new DeleteUnused(noteTypes, null);
    }

    public DeleteUnused withSession(SessionId session) {
        return new DeleteUnused(noteTypes, session);
    }
}