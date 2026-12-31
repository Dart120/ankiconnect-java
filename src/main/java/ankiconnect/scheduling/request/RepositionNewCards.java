package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code scheduling.repositionNewCards}: assign positions to active new cards.
 *
 * @param cardIds the new cards to reposition
 * @param startingFrom the first position to assign
 * @param stepSize the gap between assigned positions; {@code null} applies the API default
 * @param randomize whether to shuffle the cards before assigning positions; {@code null}
 *                  applies the API default
 * @param shiftExisting whether to shift existing cards at or after {@code startingFrom} to make
 *                      room; {@code null} applies the API default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RepositionNewCards(List<EntityId> cardIds,
                                 int startingFrom,
                                 Integer stepSize,
                                 Boolean randomize,
                                 Boolean shiftExisting,
                                 SessionId session) {

    public RepositionNewCards {
        Objects.requireNonNull(cardIds, "cardIds must not be null");
        if (cardIds.isEmpty()) {
            throw new IllegalStateException("cardIds must not be empty");
        }
        if (startingFrom < 0 || startingFrom > Integer.MAX_VALUE) {
            throw new IllegalStateException("startingFrom must be between 0 and 2147483647");
        }
        if (stepSize != null && (stepSize < 1 || stepSize > Integer.MAX_VALUE)) {
            throw new IllegalStateException("stepSize must be between 1 and 2147483647");
        }
    }

    /**
     * Creates a request with the default step size.
     */
    public static RepositionNewCards of(List<EntityId> cardIds, int startingFrom) {
        return new RepositionNewCards(cardIds, startingFrom, null, null, null, null);
    }

    public RepositionNewCards withStepSize(int stepSize) {
        return new RepositionNewCards(cardIds, startingFrom, stepSize, randomize, shiftExisting, session);
    }

    public RepositionNewCards withRandomize(boolean randomize) {
        return new RepositionNewCards(cardIds, startingFrom, stepSize, randomize, shiftExisting, session);
    }

    public RepositionNewCards withShiftExisting(boolean shiftExisting) {
        return new RepositionNewCards(cardIds, startingFrom, stepSize, randomize, shiftExisting, session);
    }

    public RepositionNewCards withSession(SessionId session) {
        return new RepositionNewCards(cardIds, startingFrom, stepSize, randomize, shiftExisting, session);
    }
}