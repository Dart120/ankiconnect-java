package ankiconnect.browser.request;

import ankiconnect.shared.SessionId;
import ankiconnect.shared.Sort;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code browser.open}: open the card browser. Runs as an operation.
 *
 * @param query the Anki search query to open the browser with, or {@code null} for none
 * @param sort the sort order to open the browser with, or {@code null} for the browser's own
 *             default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Open(String query, Sort sort, SessionId session) {

    /**
     * Creates a request without a query or sort.
     */
    public static Open of() {
        return new Open(null, null, null);
    }

    /**
     * Creates a request with a query.
     */
    public static Open of(String query) {
        return new Open(query, null, null);
    }

    public Open withSort(Sort sort) {
        return new Open(query, sort, session);
    }

    public Open withSession(SessionId session) {
        return new Open(query, sort, session);
    }
}