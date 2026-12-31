package ankiconnect.editors.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code editors.openAdd}: open the add editor. Runs as an operation.
 *
 * @param note the draft to open the editor with, or {@code null} to open it empty
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record OpenAdd(DraftInput note, SessionId session) {

    /**
     * Creates a request opening the add editor empty.
     */
    public static OpenAdd of() {
        return new OpenAdd(null, null);
    }

    /**
     * Creates a request opening the add editor with a draft.
     */
    public static OpenAdd of(DraftInput note) {
        return new OpenAdd(note, null);
    }

    public OpenAdd withSession(SessionId session) {
        return new OpenAdd(note, session);
    }
}