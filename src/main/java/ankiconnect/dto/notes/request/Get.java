package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code notes.get}.
 *
 * @param id the note to retrieve
 * @param session an optional session id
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