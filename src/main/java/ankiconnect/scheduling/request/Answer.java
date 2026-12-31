package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.Rating;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code scheduling.answer}: answer one card outside the reviewer.
 *
 * @param cardId the card to answer
 * @param rating the rating to answer with
 * @param stateToken the predicted state token from {@code scheduling.predict}, invalidated by
 *                   relevant writes
 * @param elapsedMs the time spent answering, in milliseconds, or {@code null} to omit it
 * @param session an optional session to pin the request to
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