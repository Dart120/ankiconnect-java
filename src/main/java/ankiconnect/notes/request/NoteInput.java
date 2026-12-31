package ankiconnect.notes.request;

import ankiconnect.shared.DuplicatePolicy;
import ankiconnect.shared.Reference;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A note description used by the validate and createMany endpoints.
 *
 * @param noteType the note type to create
 * @param deck the deck to create the note in
 * @param fields the field values, keyed by field name
 * @param tags the note's tags
 * @param duplicates how to handle duplicate notes
 * @param rejectEmptyQuestions whether notes with empty question fields are rejected; {@code null}
 *                            applies the API default
 */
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