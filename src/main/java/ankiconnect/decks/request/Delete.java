package ankiconnect.decks.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code decks.delete}: deletes decks and their cards with explicit
 * acknowledgement.
 *
 * <p>Includes native child-deck deletion and removal of resulting cardless notes.</p>
 *
 * @param decks the decks to delete, by id or name
 * @param deleteCards the acknowledgement flag; must be {@code true}, as deleting a deck
 *                    always deletes its cards
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Delete(List<Reference> decks, boolean deleteCards, SessionId session) {

    public Delete {
        Objects.requireNonNull(decks, "decks must not be null");
        if (!deleteCards) {
            throw new IllegalStateException("deleteCards must be true: decks.delete always deletes the decks' cards");
        }
    }

    /**
     * Creates a request without a session, with the card deletion acknowledged.
     */
    public static Delete of(List<Reference> decks) {
        return new Delete(decks, true, null);
    }

    public Delete withSession(SessionId session) {
        return new Delete(decks, deleteCards, session);
    }
}