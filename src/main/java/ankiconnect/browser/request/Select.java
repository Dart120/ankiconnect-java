package ankiconnect.browser.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * Parameters for {@code browser.select}: select cards or notes in the browser. Exactly one of
 * {@code cardIds} or {@code noteIds} must be given. Runs as an operation.
 *
 * @param cardIds the cards to select, or {@code null} when selecting notes
 * @param noteIds the notes to select, or {@code null} when selecting cards
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Select(List<EntityId> cardIds, List<EntityId> noteIds, SessionId session) {

    public Select {
        if (cardIds != null && noteIds != null) {
            throw new IllegalStateException("Either cardIds or noteIds can be defined, not both");
        }
        if (cardIds == null && noteIds == null) {
            throw new IllegalStateException("Either cardIds or noteIds must be defined");
        }
    }

    /**
     * Creates a request selecting cards.
     */
    public static Select cards(List<EntityId> cardIds) {
        return new Select(cardIds, null, null);
    }

    /**
     * Creates a request selecting notes.
     */
    public static Select notes(List<EntityId> noteIds) {
        return new Select(null, noteIds, null);
    }

    public Select withSession(SessionId session) {
        return new Select(cardIds, noteIds, session);
    }
}