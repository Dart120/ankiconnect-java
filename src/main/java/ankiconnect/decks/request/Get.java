package ankiconnect.decks.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code decks.get}: resolves a deck without creating it or falling back to
 * Default.
 *
 * @param deck the deck to resolve, by id or name
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(Reference deck, SessionId session) {

    public Get {
        Objects.requireNonNull(deck, "deck must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Get of(Reference deck) {
        return new Get(deck, null);
    }

    public Get withSession(SessionId session) {
        return new Get(deck, session);
    }
}