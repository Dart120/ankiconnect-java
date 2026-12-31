package ankiconnect.cards.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code cards.render}: renders a stored card with Anki rendering.
 *
 * @param id the card to render
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Render(EntityId id, SessionId session) {

    public Render {
        Objects.requireNonNull(id, "id must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static Render of(EntityId id) {
        return new Render(id, null);
    }
}