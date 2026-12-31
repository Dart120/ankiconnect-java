package ankiconnect.cards.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code cards.move}: moves cards with {@code Collection.set_deck} and
 * target-preset invariants.
 *
 * @param ids the cards to move
 * @param deck the target deck, by id or name
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Move(List<EntityId> ids, Reference deck, SessionId session) {

    public Move {
        Objects.requireNonNull(ids, "ids must not be null");
        Objects.requireNonNull(deck, "deck must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Move of(List<EntityId> ids, Reference deck) {
        return new Move(ids, deck, null);
    }
}