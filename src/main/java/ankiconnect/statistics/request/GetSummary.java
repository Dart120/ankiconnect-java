package ankiconnect.statistics.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code statistics.getSummary}: read collection or deck statistics.
 *
 * @param deck the deck to read statistics for, or {@code null} for the whole collection
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetSummary(Reference deck, SessionId session) {

    /**
     * Creates a request for the whole collection.
     */
    public static GetSummary of() {
        return new GetSummary(null, null);
    }

    /**
     * Creates a request for a single deck.
     */
    public static GetSummary of(Reference deck) {
        return new GetSummary(deck, null);
    }

    public GetSummary withSession(SessionId session) {
        return new GetSummary(deck, session);
    }
}