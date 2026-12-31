package ankiconnect.decks.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code decks.update}: renames a deck using native hierarchy handling.
 *
 * @param deck the deck to rename, by id or name
 * @param name the deck's new name
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Update(Reference deck, String name, SessionId session) {

    public Update {
        Objects.requireNonNull(deck, "deck must not be null");
        Objects.requireNonNull(name, "name must not be null");
        if (name.isEmpty()) {
            throw new IllegalStateException("name cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static Update of(Reference deck, String name) {
        return new Update(deck, name, null);
    }

    public Update withSession(SessionId session) {
        return new Update(deck, name, session);
    }
}