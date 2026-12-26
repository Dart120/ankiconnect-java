package ankiconnect.reviewer.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code reviewer.startTimer}: start the answer timer for the shown card.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record StartTimer(String stateToken, SessionId session) {

    public StartTimer {
        Objects.requireNonNull(stateToken, "stateToken must not be null");
        if (stateToken.isEmpty()) {
            throw new IllegalStateException("stateToken cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static StartTimer of(String stateToken) {
        return new StartTimer(stateToken, null);
    }

    public StartTimer withSession(SessionId session) {
        return new StartTimer(stateToken, session);
    }
}
