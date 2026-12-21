package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;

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
