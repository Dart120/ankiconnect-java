package ankiconnect.notes.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code notes.validate}.
 *
 * @param note the note input to validate
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Validate(NoteInput note, SessionId session) {

    public Validate {
        Objects.requireNonNull(note, "note must not be null");
    }

    public static Validate of(NoteInput note) {
        return new Validate(note, null);
    }
}