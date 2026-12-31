package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code scheduling.get}: read a card's scheduling state.
 *
 * @param cardId the card to read
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(EntityId cardId, SessionId session) {

    public Get {
        Objects.requireNonNull(cardId, "cardId must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Get of(EntityId cardId) {
        return new Get(cardId, null);
    }

    public Get withSession(SessionId session) {
        return new Get(cardId, session);
    }
}