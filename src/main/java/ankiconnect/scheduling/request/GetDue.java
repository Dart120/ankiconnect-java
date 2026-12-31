package ankiconnect.scheduling.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code scheduling.getDue}: check whether a card is due.
 *
 * @param cardId the card to check
 * @param includeLearnAhead whether to count learning cards within the learn-ahead window as
 *                          due; {@code null} applies the API default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetDue(EntityId cardId, Boolean includeLearnAhead, SessionId session) {

    public GetDue {
        Objects.requireNonNull(cardId, "cardId must not be null");
    }

    /**
     * Creates a request without learn-ahead.
     */
    public static GetDue of(EntityId cardId) {
        return new GetDue(cardId, null, null);
    }

    public GetDue withIncludeLearnAhead(boolean includeLearnAhead) {
        return new GetDue(cardId, includeLearnAhead, session);
    }

    public GetDue withSession(SessionId session) {
        return new GetDue(cardId, includeLearnAhead, session);
    }
}