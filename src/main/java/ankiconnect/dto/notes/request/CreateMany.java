package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code notes.createMany}: creates several notes in one call.
 *
 * @param notes the notes to create
 * @param atomic whether the whole batch fails on the first error; {@code null} applies the API
 *               default
 * @param session an optional session id
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreateMany(List<NoteInput> notes, Boolean atomic, SessionId session) {

    public CreateMany {
        Objects.requireNonNull(notes, "notes must not be null");
    }

    public static CreateMany of(List<NoteInput> notes) {
        return new CreateMany(notes, null, null);
    }
}