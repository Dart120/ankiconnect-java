package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code notes.delete}.
 *
 * @param ids the notes to delete
 * @param session an optional session id
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Delete(List<EntityId> ids, SessionId session) {

    public Delete {
        Objects.requireNonNull(ids, "ids must not be null");
    }

    public static Delete of(List<EntityId> ids) {
        return new Delete(ids, null);
    }
}