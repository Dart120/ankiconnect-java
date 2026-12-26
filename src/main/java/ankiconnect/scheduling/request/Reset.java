package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code scheduling.reset}: reset cards to their pre-learning state.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Reset(List<EntityId> cardIds,
                    Boolean restorePosition,
                    Boolean resetCounts,
                    Boolean log,
                    SessionId session) {

    public Reset {
        Objects.requireNonNull(cardIds, "cardIds must not be null");
        if (cardIds.isEmpty()) {
            throw new IllegalStateException("cardIds must not be empty");
        }
    }

    /**
     * Creates a request with the native defaults.
     */
    public static Reset of(List<EntityId> cardIds) {
        return new Reset(cardIds, null, null, null, null);
    }

    public Reset withRestorePosition(boolean restorePosition) {
        return new Reset(cardIds, restorePosition, resetCounts, log, session);
    }

    public Reset withResetCounts(boolean resetCounts) {
        return new Reset(cardIds, restorePosition, resetCounts, log, session);
    }

    public Reset withLog(boolean log) {
        return new Reset(cardIds, restorePosition, resetCounts, log, session);
    }

    public Reset withSession(SessionId session) {
        return new Reset(cardIds, restorePosition, resetCounts, log, session);
    }
}