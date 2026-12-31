package ankiconnect.decks.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code decks.create}: creates a normal deck, returning the existing deck for
 * an exact existing name.
 *
 * @param name the deck's name
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Create(String name, SessionId session) {

    public Create {
        Objects.requireNonNull(name, "name must not be null");
        if (name.isEmpty()) {
            throw new IllegalStateException("name cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static Create of(String name) {
        return new Create(name, null);
    }

    public Create withSession(SessionId session) {
        return new Create(name, session);
    }
}