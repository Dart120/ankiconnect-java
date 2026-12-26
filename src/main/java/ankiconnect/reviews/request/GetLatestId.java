package ankiconnect.reviews.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * Parameters for {@code reviews.getLatestId}: read the id of the latest review.
 * {@code cardIds} and {@code deck} are mutually exclusive; no selector means all history.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetLatestId(List<EntityId> cardIds,
                          Reference deck,
                          Membership membership,
                          SessionId session) {

    public GetLatestId {
        if (cardIds != null && deck != null) {
            throw new IllegalStateException("Either cardIds or deck can be defined, not both");
        }
        if (cardIds != null && cardIds.isEmpty()) {
            throw new IllegalStateException("cardIds must not be empty");
        }
    }

    /**
     * Creates a request for all history.
     */
    public static GetLatestId of() {
        return new GetLatestId(null, null, null, null);
    }

    /**
     * Creates a request for the given cards' history.
     */
    public static GetLatestId ofCards(List<EntityId> cardIds) {
        return new GetLatestId(cardIds, null, null, null);
    }

    /**
     * Creates a request for the given deck's history.
     */
    public static GetLatestId ofDeck(Reference deck) {
        return new GetLatestId(null, deck, null, null);
    }

    public GetLatestId withMembership(Membership membership) {
        return new GetLatestId(cardIds, deck, membership, session);
    }

    public GetLatestId withSession(SessionId session) {
        return new GetLatestId(cardIds, deck, membership, session);
    }
}