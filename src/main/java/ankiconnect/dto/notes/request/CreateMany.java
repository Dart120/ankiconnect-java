package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreateMany(List<NoteInput> notes, Boolean atomic, SessionId session) {

    public CreateMany {
        Objects.requireNonNull(notes, "notes must not be null");
    }

    public static CreateMany of(List<NoteInput> notes) {
        return new CreateMany(notes, null, null);
    }
}