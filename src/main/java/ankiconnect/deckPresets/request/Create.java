package ankiconnect.deckPresets.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code deckPresets.create}: create a preset by cloning an existing preset or
 * the native defaults.
 *
 * @param name the new preset's name
 * @param cloneFrom the preset to clone, or {@code null} to clone the native defaults
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Create(String name, Reference cloneFrom, SessionId session) {

    public Create {
        if (name == null || name.isEmpty()) {
            throw new IllegalStateException("name cannot be empty");
        }
    }

    /**
     * Creates a request cloning the native defaults.
     */
    public static Create of(String name) {
        return new Create(name, null, null);
    }

    /**
     * Creates a request cloning the given preset.
     */
    public static Create of(String name, Reference cloneFrom) {
        return new Create(name, cloneFrom, null);
    }

    public Create withSession(SessionId session) {
        return new Create(name, cloneFrom, session);
    }
}