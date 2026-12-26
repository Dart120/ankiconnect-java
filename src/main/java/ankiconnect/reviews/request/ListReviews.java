package ankiconnect.reviews.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * Parameters for {@code reviews.list}: read the review history. {@code cardIds} and {@code deck}
 * are mutually exclusive; no selector means all history.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ListReviews(List<EntityId> cardIds,
                          Reference deck,
                          Boolean includeChildren,
                          Membership membership,
                          EntityId afterId,
                          Boolean includeManual,
                          Integer limit,
                          String cursor,
                          SessionId session) {

    public ListReviews {
        if (cardIds != null && deck != null) {
            throw new IllegalStateException("Either cardIds or deck can be defined, not both");
        }
        if (cardIds != null && cardIds.isEmpty()) {
            throw new IllegalStateException("cardIds must not be empty");
        }
        if (limit != null && (limit < 1 || limit > 1000)) {
            throw new IllegalStateException("limit must be between 1 and 1000");
        }
    }

    /**
     * Creates a request for all history.
     */
    public static ListReviews of() {
        return new ListReviews(null, null, null, null, null, null, null, null, null);
    }

    /**
     * Creates a request for the given cards' history.
     */
    public static ListReviews ofCards(List<EntityId> cardIds) {
        return new ListReviews(cardIds, null, null, null, null, null, null, null, null);
    }

    /**
     * Creates a request for the given deck's history.
     */
    public static ListReviews ofDeck(Reference deck) {
        return new ListReviews(null, deck, null, null, null, null, null, null, null);
    }

    public ListReviews withIncludeChildren(boolean includeChildren) {
        return new ListReviews(cardIds, deck, includeChildren, membership, afterId, includeManual, limit, cursor, session);
    }

    public ListReviews withMembership(Membership membership) {
        return new ListReviews(cardIds, deck, includeChildren, membership, afterId, includeManual, limit, cursor, session);
    }

    public ListReviews withAfterId(EntityId afterId) {
        return new ListReviews(cardIds, deck, includeChildren, membership, afterId, includeManual, limit, cursor, session);
    }

    public ListReviews withIncludeManual(boolean includeManual) {
        return new ListReviews(cardIds, deck, includeChildren, membership, afterId, includeManual, limit, cursor, session);
    }

    public ListReviews withLimit(int limit) {
        return new ListReviews(cardIds, deck, includeChildren, membership, afterId, includeManual, limit, cursor, session);
    }

    public ListReviews withCursor(String cursor) {
        return new ListReviews(cardIds, deck, includeChildren, membership, afterId, includeManual, limit, cursor, session);
    }

    public ListReviews withSession(SessionId session) {
        return new ListReviews(cardIds, deck, includeChildren, membership, afterId, includeManual, limit, cursor, session);
    }
}