package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code scheduling.setDueDate}: set the due date of cards.
 *
 * @param cardIds the cards to set the due date of
 * @param days the due date, as an Anki due-date range expression (e.g. {@code "0"}, {@code "1-3"})
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SetDueDates(List<EntityId> cardIds, String days, SessionId session) {

    public SetDueDates {
        Objects.requireNonNull(cardIds, "cardIds must not be null");
        if (cardIds.isEmpty()) {
            throw new IllegalStateException("cardIds must not be empty");
        }
        Objects.requireNonNull(days, "days must not be null");
        if (days.isEmpty()) {
            throw new IllegalStateException("days cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static SetDueDates of(List<EntityId> cardIds, String days) {
        return new SetDueDates(cardIds, days, null);
    }

    public SetDueDates withSession(SessionId session) {
        return new SetDueDates(cardIds, days, session);
    }
}