package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ValidateMany(List<NoteInput> notes, SessionId session) {

    public ValidateMany {
        Objects.requireNonNull(notes, "notes must not be null");
    }

    public static ValidateMany of(List<NoteInput> notes) {
        return new ValidateMany(notes, null);
    }
}