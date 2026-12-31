package ankiconnect.statistics.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code statistics.getHtml}: read the collection's statistics report.
 *
 * @param deck the deck to report on, or {@code null} for the whole collection
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetHtml(Reference deck, SessionId session) {

    /**
     * Creates a request for the whole collection.
     */
    public static GetHtml of() {
        return new GetHtml(null, null);
    }

    /**
     * Creates a request for a single deck.
     */
    public static GetHtml of(Reference deck) {
        return new GetHtml(deck, null);
    }

    public GetHtml withSession(SessionId session) {
        return new GetHtml(deck, session);
    }
}