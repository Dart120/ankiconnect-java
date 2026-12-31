package ankiconnect.deckPresets.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code deckPresets.get}.
 *
 * @param preset the preset to get
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(Reference preset, SessionId session) {

    public Get {
        Objects.requireNonNull(preset, "preset must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Get of(Reference preset) {
        return new Get(preset, null);
    }

    public Get withSession(SessionId session) {
        return new Get(preset, session);
    }
}