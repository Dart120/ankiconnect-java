package ankiconnect.reviewer.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code reviewer.showQuestion}: flip the shown card to its question side.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ShowQuestion(String stateToken, SessionId session) {

    public ShowQuestion {
        Objects.requireNonNull(stateToken, "stateToken must not be null");
        if (stateToken.isEmpty()) {
            throw new IllegalStateException("stateToken cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static ShowQuestion of(String stateToken) {
        return new ShowQuestion(stateToken, null);
    }

    public ShowQuestion withSession(SessionId session) {
        return new ShowQuestion(stateToken, session);
    }
}
