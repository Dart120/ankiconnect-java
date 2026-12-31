package ankiconnect.noteTypes.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code noteTypes.get} and {@code noteTypes.getTemplateUsage}: address a note
 * type by id or name.
 *
 * @param noteType the note type to address, by id or name
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(Reference noteType, SessionId session) {

    public Get {
        Objects.requireNonNull(noteType, "noteType must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Get of(Reference noteType) {
        return new Get(noteType, null);
    }

    public Get withSession(SessionId session) {
        return new Get(noteType, session);
    }
}