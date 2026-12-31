package ankiconnect.notes.request;

import ankiconnect.shared.DuplicatePolicy;
import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * Parameters for {@code notes.create}: creates a note together with its first card.
 *
 * @param noteType the note type to create
 * @param deck the deck to create the note in
 * @param fields the field values, keyed by field name
 * @param tags the note's tags
 * @param duplicates how to handle duplicate notes
 * @param rejectEmptyQuestions whether notes with empty question fields are rejected
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Create(Reference noteType,
                     Reference deck,
                     Map<String, String> fields,
                     List<String> tags,
                     DuplicatePolicy duplicates,
                     boolean rejectEmptyQuestions,
                     SessionId session) {

    public Create {
        Objects.requireNonNull(noteType, "noteType must not be null");
        Objects.requireNonNull(deck, "deck must not be null");
        Objects.requireNonNull(fields, "FieldValues must not be null");
    }

    public static Create defaultCreate(Reference noteType, Reference deck, Map<String, String> fieldValues) {
        return new Create(noteType, deck, fieldValues, List.of(), DuplicatePolicy.defaultDuplicatePolicy(), false, null);
    }

    public Create withNoteType(Reference noteType) {
        return new Create(noteType, deck, fields, tags, duplicates, rejectEmptyQuestions, session);
    }

    public Create withDeck(Reference deck) {
        return new Create(noteType, deck, fields, tags, duplicates, rejectEmptyQuestions, session);
    }

    public Create withFields(Map<String, String> fields) {
        return new Create(noteType, deck, fields, tags, duplicates, rejectEmptyQuestions, session);
    }

    public Create withTags(List<String> tags) {
        return new Create(noteType, deck, fields, tags, duplicates, rejectEmptyQuestions, session);
    }

    public Create withDuplicates(DuplicatePolicy duplicates) {
        return new Create(noteType, deck, fields, tags, duplicates, rejectEmptyQuestions, session);
    }

    public Create withRejectEmptyQuestions(boolean rejectEmptyQuestions) {
        return new Create(noteType, deck, fields, tags, duplicates, rejectEmptyQuestions, session);
    }

    public Create withSession(SessionId session) {
        return new Create(noteType, deck, fields, tags, duplicates, rejectEmptyQuestions, session);
    }
}