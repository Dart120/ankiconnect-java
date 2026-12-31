package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code scheduling.predict}: predict the scheduler's answers for a card.
 *
 * @param cardId the card to predict answers for
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Predict(EntityId cardId, SessionId session) {

    public Predict {
        Objects.requireNonNull(cardId, "cardId must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Predict of(EntityId cardId) {
        return new Predict(cardId, null);
    }

    public Predict withSession(SessionId session) {
        return new Predict(cardId, session);
    }
}