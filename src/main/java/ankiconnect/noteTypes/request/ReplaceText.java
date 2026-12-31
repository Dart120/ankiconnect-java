package ankiconnect.noteTypes.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code noteTypes.replaceText}: replace literal text in the templates of explicit
 * note types or all note types.
 *
 * <p>Exactly one selector must be given: {@code noteTypes} or {@code allNoteTypes=true}; an
 * omitted selector is never interpreted as all note types.</p>
 *
 * @param find the literal text to find
 * @param replace the text to replace it with
 * @param noteTypes the note types to replace the text in, or {@code null} when using the
 *                  {@code allNoteTypes} selector
 * @param allNoteTypes whether to replace the text in all note types; must be {@code true} when
 *                     used as the selector, or {@code null} when selecting by note type
 * @param targets which template properties to replace the text in, or {@code null} for the API
 *                default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ReplaceText(String find,
                          String replace,
                          List<Reference> noteTypes,
                          Boolean allNoteTypes,
                          List<ReplaceTarget> targets,
                          SessionId session) {

    public ReplaceText {
        if (find == null || find.isEmpty()) {
            throw new IllegalStateException("find cannot be empty");
        }
        Objects.requireNonNull(replace, "replace must not be null");
        boolean hasNoteTypes = noteTypes != null;
        boolean hasAllNoteTypes = allNoteTypes != null;
        if (hasNoteTypes == hasAllNoteTypes) {
            throw new IllegalStateException("Exactly one of noteTypes or allNoteTypes must be given");
        }
        if (hasAllNoteTypes && !allNoteTypes) {
            throw new IllegalStateException("allNoteTypes must be true when used as the selector");
        }
        if (targets != null && targets.isEmpty()) {
            throw new IllegalStateException("targets cannot be empty");
        }
    }

    /**
     * Creates a request replacing text in the given note types.
     */
    public static ReplaceText of(String find, String replace, List<Reference> noteTypes) {
        return new ReplaceText(find, replace, noteTypes, null, null, null);
    }

    /**
     * Creates a request replacing text in all note types.
     */
    public static ReplaceText allNoteTypes(String find, String replace) {
        return new ReplaceText(find, replace, null, true, null, null);
    }

    public ReplaceText withTargets(List<ReplaceTarget> targets) {
        return new ReplaceText(find, replace, noteTypes, allNoteTypes, targets, session);
    }

    public ReplaceText withSession(SessionId session) {
        return new ReplaceText(find, replace, noteTypes, allNoteTypes, targets, session);
    }
}