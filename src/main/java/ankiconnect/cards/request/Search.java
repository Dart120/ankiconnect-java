package ankiconnect.cards.request;

import ankiconnect.shared.SessionId;
import ankiconnect.shared.Sort;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code cards.search}: searches cards using Anki search syntax.
 *
 * @param query the Anki search query
 * @param limit the maximum number of ids to return; {@code null} applies the API default
 * @param cursor a pagination cursor from a previous page; {@code null} for the first page
 * @param sort the sort order for results; {@code null} applies the API default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Search(String query, Integer limit, String cursor, Sort sort, SessionId session) {

    public Search {
        Objects.requireNonNull(query, "query must not be null");
    }

    /**
     * Creates a request without optional parameters.
     *
     * @param query the Anki search query
     */
    public static Search of(String query) {
        return new Search(query, null, null, null, null);
    }
}