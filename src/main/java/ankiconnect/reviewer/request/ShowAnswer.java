package ankiconnect.reviewer.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code reviewer.showAnswer}: flip the shown card to its answer side.
 *
 * @param stateToken the state token for the shown card, from {@code reviewer.get}
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ShowAnswer(String stateToken, SessionId session) {

    public ShowAnswer {
        Objects.requireNonNull(stateToken, "stateToken must not be null");
        if (stateToken.isEmpty()) {
            throw new IllegalStateException("stateToken cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static ShowAnswer of(String stateToken) {
        return new ShowAnswer(stateToken, null);
    }

    public ShowAnswer withSession(SessionId session) {
        return new ShowAnswer(stateToken, session);
    }
}
