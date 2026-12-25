package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Controls how the API handles duplicate notes during creation.
 *
 * @param allow whether duplicates are allowed at all
 * @param scope the scope in which duplicates are checked, or {@code null}
 * @param deck the deck reference the policy applies to, or {@code null}
 * @param includeChildren whether subdecks are included in the scope
 * @param acrossNoteTypes whether duplicates are checked across note types
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DuplicatePolicy(boolean allow, Scope scope, Reference deck, boolean includeChildren, boolean acrossNoteTypes) {

    public static DuplicatePolicy defaultDuplicatePolicy() {
        return new DuplicatePolicy(false, null, null, false, false);
    }

    public DuplicatePolicy withAllow(boolean allow) {
        return new DuplicatePolicy(allow, scope, deck, includeChildren, acrossNoteTypes);
    }

    public DuplicatePolicy withScope(Scope scope) {
        return new DuplicatePolicy(allow, scope, deck, includeChildren, acrossNoteTypes);
    }

    public DuplicatePolicy withDeck(Reference deck) {
        return new DuplicatePolicy(allow, scope, deck, includeChildren, acrossNoteTypes);
    }

    public DuplicatePolicy withIncludeChildren(boolean includeChildren) {
        return new DuplicatePolicy(allow, scope, deck, includeChildren, acrossNoteTypes);
    }

    public DuplicatePolicy withAcrossNoteTypes(boolean acrossNoteTypes) {
        return new DuplicatePolicy(allow, scope, deck, includeChildren, acrossNoteTypes);
    }
}
