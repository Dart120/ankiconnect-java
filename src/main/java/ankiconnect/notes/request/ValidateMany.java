package ankiconnect.notes.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code notes.validateMany}.
 *
 * @param notes the note inputs to validate
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ValidateMany(List<NoteInput> notes, SessionId session) {

    public ValidateMany {
        Objects.requireNonNull(notes, "notes must not be null");
    }

    public static ValidateMany of(List<NoteInput> notes) {
        return new ValidateMany(notes, null);
    }
}