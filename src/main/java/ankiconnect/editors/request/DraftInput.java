package ankiconnect.editors.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The initial content of an add-editor draft.
 *
 * @param noteType the note type to add
 * @param deck the deck to add the note to
 * @param fields the field values, keyed by field name
 * @param tags the note's tags
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DraftInput(Reference noteType,
                         Reference deck,
                         Map<String, String> fields,
                         List<String> tags,
                         SessionId session) {

    public DraftInput {
        Objects.requireNonNull(noteType, "noteType must not be null");
        Objects.requireNonNull(deck, "deck must not be null");
    }

    /**
     * Creates a draft without field values or tags.
     */
    public static DraftInput of(Reference noteType, Reference deck) {
        return new DraftInput(noteType, deck, null, null, null);
    }

    public DraftInput withFields(Map<String, String> fields) {
        return new DraftInput(noteType, deck, fields, tags, session);
    }

    public DraftInput withTags(List<String> tags) {
        return new DraftInput(noteType, deck, fields, tags, session);
    }

    public DraftInput withSession(SessionId session) {
        return new DraftInput(noteType, deck, fields, tags, session);
    }
}