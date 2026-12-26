package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.Rating;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code scheduling.answer}: answer one card outside the reviewer.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Answer(EntityId cardId,
                     Rating rating,
                     String stateToken,
                     Integer elapsedMs,
                     SessionId session) {

    public Answer {
        Objects.requireNonNull(cardId, "cardId must not be null");
        Objects.requireNonNull(rating, "rating must not be null");
        Objects.requireNonNull(stateToken, "stateToken must not be null");
        if (stateToken.isEmpty()) {
            throw new IllegalStateException("stateToken cannot be empty");
        }
        if (elapsedMs != null && elapsedMs < 0) {
            throw new IllegalStateException("elapsedMs must not be negative");
        }
    }

    /**
     * Creates a request without elapsed time.
     */
    public static Answer of(EntityId cardId, Rating rating, String stateToken) {
        return new Answer(cardId, rating, stateToken, null, null);
    }

    public Answer withElapsedMs(int elapsedMs) {
        return new Answer(cardId, rating, stateToken, elapsedMs, session);
    }

    public Answer withSession(SessionId session) {
        return new Answer(cardId, rating, stateToken, elapsedMs, session);
    }
}