package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetMany(List<EntityId> ids, SessionId session) {

    public GetMany {
        Objects.requireNonNull(ids, "ids must not be null");
    }

    public static GetMany of(List<EntityId> ids) {
        return new GetMany(ids, null);
    }
}