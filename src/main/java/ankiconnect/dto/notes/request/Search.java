package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.SessionId;
import ankiconnect.dto.shared.Sort;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code notes.search}.
 *
 * @param query the Anki search query
 * @param limit the maximum number of ids to return; {@code null} applies the API default
 * @param cursor a pagination cursor from a previous page; {@code null} for the first page
 * @param sort an optional sort order
 * @param session an optional session id
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Search(String query, Integer limit, String cursor, Sort sort, SessionId session) {

    public Search {
        Objects.requireNonNull(query, "query must not be null");
    }

    public static Search of(String query) {
        return new Search(query, null, null, null, null);
    }
}