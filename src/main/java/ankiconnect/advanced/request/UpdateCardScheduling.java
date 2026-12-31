package ankiconnect.advanced.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code advanced.cards.update}: patch a card's raw scheduling fields.
 *
 * @param cardId the card to patch
 * @param patch the scheduling fields to change
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateCardScheduling(EntityId cardId, RawCardPatch patch, SessionId session) {

    public UpdateCardScheduling {
        Objects.requireNonNull(cardId, "cardId must not be null");
        Objects.requireNonNull(patch, "patch must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static UpdateCardScheduling of(EntityId cardId, RawCardPatch patch) {
        return new UpdateCardScheduling(cardId, patch, null);
    }

    public UpdateCardScheduling withSession(SessionId session) {
        return new UpdateCardScheduling(cardId, patch, session);
    }
}