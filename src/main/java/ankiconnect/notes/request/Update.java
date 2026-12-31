package ankiconnect.notes.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code notes.update}.
 *
 * @param id the note to update
 * @param patch the properties to change
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Update(EntityId id, NotePatch patch, SessionId session) {

    public Update {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(patch, "patch must not be null");
    }

    public static Update of(EntityId id, NotePatch patch) {
        return new Update(id, patch, null);
    }
}