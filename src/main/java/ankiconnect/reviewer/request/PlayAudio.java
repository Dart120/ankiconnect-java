package ankiconnect.reviewer.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code reviewer.playAudio}: play the shown card's audio.
 *
 * @param stateToken the state token for the shown card, from {@code reviewer.get}
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PlayAudio(String stateToken, SessionId session) {

    public PlayAudio {
        Objects.requireNonNull(stateToken, "stateToken must not be null");
        if (stateToken.isEmpty()) {
            throw new IllegalStateException("stateToken cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static PlayAudio of(String stateToken) {
        return new PlayAudio(stateToken, null);
    }

    public PlayAudio withSession(SessionId session) {
        return new PlayAudio(stateToken, session);
    }
}
