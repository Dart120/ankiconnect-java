package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Validate(NoteInput note, SessionId session) {

    public Validate {
        Objects.requireNonNull(note, "note must not be null");
    }

    public static Validate of(NoteInput note) {
        return new Validate(note, null);
    }
}