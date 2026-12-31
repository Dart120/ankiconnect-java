package ankiconnect.cards.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code cards.setSuspended}: suspends or restores cards idempotently.
 *
 * @param ids the cards to suspend or restore
 * @param suspended whether to suspend ({@code true}) or restore ({@code false}) the cards
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SetSuspended(List<EntityId> ids, boolean suspended, SessionId session) {

    public SetSuspended {
        Objects.requireNonNull(ids, "ids must not be null");
    }

    /**
     * Creates a request without a session.
     *
     * @param ids the cards to suspend or restore
     * @param suspended whether to suspend ({@code true}) or restore ({@code false}) the cards
     */
    public static SetSuspended of(List<EntityId> ids, boolean suspended) {
        return new SetSuspended(ids, suspended, null);
    }
}