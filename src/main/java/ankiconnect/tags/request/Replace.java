package ankiconnect.tags.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code tags.replace}: replace a tag on explicit notes or all notes.
 *
 * <p>Exactly one selector must be given: {@code noteIds} or {@code allNotes=true}; an omitted
 * selector is never interpreted as all notes.</p>
 *
 * @param from the tag to replace
 * @param to the tag to replace it with
 * @param noteIds the notes to replace the tag on, or {@code null} when using the
 *                {@code allNotes} selector
 * @param allNotes whether to replace the tag on all notes; must be {@code true} when used as the
 *                 selector, or {@code null} when selecting by note ids
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Replace(String from,
                      String to,
                      List<EntityId> noteIds,
                      Boolean allNotes,
                      SessionId session) {

    public Replace {
        Objects.requireNonNull(from, "from must not be null");
        if (from.isEmpty()) {
            throw new IllegalStateException("from cannot be empty");
        }
        Objects.requireNonNull(to, "to must not be null");
        if (to.isEmpty()) {
            throw new IllegalStateException("to cannot be empty");
        }
        boolean hasNoteIds = noteIds != null;
        boolean hasAllNotes = allNotes != null;
        if (hasNoteIds == hasAllNotes) {
            throw new IllegalStateException("Exactly one of noteIds or allNotes must be given");
        }
        if (hasAllNotes && !allNotes) {
            throw new IllegalStateException("allNotes must be true when used as the selector");
        }
    }

    /**
     * Creates a request replacing the tag on the given notes.
     *
     * @param to the tag to replace it with
     * @param noteIds the notes to replace the tag on
     */
    public static Replace of(String from, String to, List<EntityId> noteIds) {
        return new Replace(from, to, noteIds, null, null);
    }

    /**
     * Creates a request replacing the tag on all notes.
     *
     * @param to the tag to replace it with
     */
    public static Replace allNotes(String from, String to) {
        return new Replace(from, to, null, true, null);
    }
}