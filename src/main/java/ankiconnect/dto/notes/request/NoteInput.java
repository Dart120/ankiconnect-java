package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.DuplicatePolicy;
import ankiconnect.dto.shared.Reference;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record NoteInput(Reference noteType,
                        Reference deck,
                        Map<String, String> fields,
                        List<String> tags,
                        DuplicatePolicy duplicates,
                        Boolean rejectEmptyQuestions) {

    public NoteInput {
        Objects.requireNonNull(noteType, "noteType must not be null");
        Objects.requireNonNull(deck, "deck must not be null");
        Objects.requireNonNull(fields, "fields must not be null");
    }

    public static NoteInput of(Reference noteType, Reference deck, Map<String, String> fields) {
        return new NoteInput(noteType, deck, fields, List.of(), DuplicatePolicy.defaultDuplicatePolicy(), null);
    }
}