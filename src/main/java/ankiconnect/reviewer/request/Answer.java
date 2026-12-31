package ankiconnect.reviewer.request;

import ankiconnect.shared.Rating;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code reviewer.answer}: answer the shown card. Runs as an operation.
 *
 * @param stateToken the state token for the shown card, from {@code reviewer.get}
 * @param rating the rating to answer with
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Answer(String stateToken, Rating rating, SessionId session) {

    public Answer {
        Objects.requireNonNull(stateToken, "stateToken must not be null");
        if (stateToken.isEmpty()) {
            throw new IllegalStateException("stateToken cannot be empty");
        }
        Objects.requireNonNull(rating, "rating must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Answer of(String stateToken, Rating rating) {
        return new Answer(stateToken, rating, null);
    }

    public Answer withSession(SessionId session) {
        return new Answer(stateToken, rating, session);
    }
}
