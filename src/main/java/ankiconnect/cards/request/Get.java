package ankiconnect.cards.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code cards.get}: reads stored card state without rendering or predicting
 * answers.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(EntityId id, SessionId session) {

    public Get {
        Objects.requireNonNull(id, "id must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Get of(EntityId id) {
        return new Get(id, null);
    }

    public Get withSession(SessionId session) {
        return new Get(id, session);
    }
}