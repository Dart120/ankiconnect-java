package ankiconnect.cards.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code cards.setFlags}: sets the user flag through Anki native flag
 * persistence.
 *
 * @param ids the cards to flag
 * @param flag the flag to set, from 0 (no flag) to 7
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SetFlags(List<EntityId> ids, int flag, SessionId session) {

    public SetFlags {
        Objects.requireNonNull(ids, "ids must not be null");
        if (flag < 0 || flag > 7) {
            throw new IllegalStateException("flag must be between 0 and 7");
        }
    }

    /**
     * Creates a request without a session.
     *
     * @param flag the flag to set, from 0 (no flag) to 7
     */
    public static SetFlags of(List<EntityId> ids, int flag) {
        return new SetFlags(ids, flag, null);
    }
}