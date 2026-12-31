package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code scheduling.reset}: reset cards to their pre-learning state.
 *
 * @param cardIds the cards to reset
 * @param restorePosition whether to restore the card's original new-card position;
 *                        {@code null} applies the API default
 * @param resetCounts whether to reset the card's learning/review counts; {@code null} applies
 *                    the API default
 * @param log whether to log the reset as a revlog entry; {@code null} applies the API default
 * @param session an optional session to pin the request to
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