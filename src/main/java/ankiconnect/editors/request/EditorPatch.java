package ankiconnect.editors.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;

/**
 * A partial update to an editor draft; at least one property must be supplied.
 *
 * @param deck the draft's deck, or {@code null} to leave it unchanged
 * @param noteType the draft's note type, or {@code null} to leave it unchanged
 * @param fields field values to set, or {@code null} to leave them unchanged
 * @param tags tags to set or append, or {@code null} to leave them unchanged
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record EditorPatch(Reference deck,
                          Reference noteType,
                          Map<String, String> fields,
                          List<String> tags,
                          SessionId session) {

    public EditorPatch {
        int patches = (deck != null ? 1 : 0) + (noteType != null ? 1 : 0)
                + (fields != null ? 1 : 0) + (tags != null ? 1 : 0);
        if (patches == 0) {
            throw new IllegalStateException("At least one property must be supplied");
        }
    }

    public static EditorPatch ofDeck(Reference deck) {
        return new EditorPatch(deck, null, null, null, null);
    }

    public static EditorPatch ofNoteType(Reference noteType) {
        return new EditorPatch(null, noteType, null, null, null);
    }

    public static EditorPatch ofFields(Map<String, String> fields) {
        return new EditorPatch(null, null, fields, null, null);
    }

    public static EditorPatch ofTags(List<String> tags) {
        return new EditorPatch(null, null, null, tags, null);
    }

    public EditorPatch withSession(SessionId session) {
        return new EditorPatch(deck, noteType, fields, tags, session);
    }
}