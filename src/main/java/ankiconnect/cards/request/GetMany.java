package ankiconnect.cards.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code cards.getMany}: gets cards in input order.
 *
 * @param ids the cards to get
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetMany(List<EntityId> ids, SessionId session) {

    public GetMany {
        Objects.requireNonNull(ids, "ids must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static GetMany of(List<EntityId> ids) {
        return new GetMany(ids, null);
    }
}