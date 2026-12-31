package ankiconnect.decks.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code decks.getCounts}: gets native due-tree counts and total cards.
 *
 * @param deck the deck to count, by id or name
 * @param includeChildren whether subdecks are included; {@code null} applies the API default
 *                       ({@code true})
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetCounts(Reference deck, Boolean includeChildren, SessionId session) {

    public GetCounts {
        Objects.requireNonNull(deck, "deck must not be null");
    }

    /**
     * Creates a request without a session, leaving the subdeck inclusion at the API default.
     */
    public static GetCounts of(Reference deck) {
        return new GetCounts(deck, null, null);
    }

    public GetCounts withIncludeChildren(Boolean includeChildren) {
        return new GetCounts(deck, includeChildren, session);
    }

    public GetCounts withSession(SessionId session) {
        return new GetCounts(deck, includeChildren, session);
    }
}