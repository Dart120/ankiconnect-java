package ankiconnect.notes.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code notes.get}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(EntityId id, SessionId session) {

    public Get {
        Objects.requireNonNull(id, "id must not be null");
    }

    public static Get defaultGet(EntityId id) {
        return new Get(id, null);
    }

    public Get withSession(SessionId session) {
        return new Get(id, session);
    }
}